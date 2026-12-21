package net_62v.external;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;

import net_62v.external.internal.OAuthEngine;
import net_62v.external.internal.OAuthPrefs;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Public, dependency-free Google / X (Twitter) sign-in facade for the Mundo SDK.
 *
 * <p>Google and X (Twitter) use OAuth 2.0 Authorization Code + PKCE in the
 * system browser and return through {@code <applicationId>.mundoauth://callback},
 * declared by this library's manifest. Facebook uses Meta's official Android
 * SDK (see {@link FacebookLogin}) because Facebook does not accept arbitrary
 * custom-scheme redirects for manual flows.</p>
 *
 * <h3>Usage</h3>
 * <pre>{@code
 * SocialLogin.configure(this, SocialLogin.Provider.GOOGLE,
 *         SocialLogin.config("YOUR_GOOGLE_CLIENT_ID", ""));
 * SocialLogin.signIn(activity, SocialLogin.Provider.GOOGLE, result -> {
 *     if (result.success) Log.d("login", result.email);
 * });
 * }</pre>
 *
 * <p>All network I/O happens on a background thread; callbacks are delivered
 * on the main thread. Requires INTERNET (already declared by this module).</p>
 */
public final class SocialLogin {

    public enum Provider {
        GOOGLE("google", "openid email profile"),
        TWITTER("twitter", "tweet.read users.read offline.access"),
        FACEBOOK("facebook", "public_profile,email");

        public final String key;
        public final String defaultScope;

        Provider(String key, String defaultScope) {
            this.key = key;
            this.defaultScope = defaultScope;
        }
    }

    /** OAuth client credentials. clientSecret may be empty for public clients. */
    public static final class Config {
        public final String clientId;
        public final String clientSecret;
        public final String scope;
        public final String redirectUri; // null => <package>.mundoauth://callback

        public Config(String clientId, String clientSecret, String scope, String redirectUri) {
            this.clientId = clientId;
            this.clientSecret = clientSecret;
            this.scope = scope;
            this.redirectUri = redirectUri;
        }
    }

    /** Result of a completed (or failed) sign-in attempt. */
    public static final class Result {
        public final boolean success;
        public final Provider provider;
        public final String accessToken;
        public final String refreshToken;
        public final String idToken;
        public final String userId;
        public final String name;
        public final String email;
        public final String username;
        public final String picture;
        public final String error;

        Result(boolean success, Provider provider, String accessToken, String refreshToken,
               String idToken, String userId, String name, String email, String username,
               String picture, String error) {
            this.success = success;
            this.provider = provider;
            this.accessToken = accessToken;
            this.refreshToken = refreshToken;
            this.idToken = idToken;
            this.userId = userId;
            this.name = name;
            this.email = email;
            this.username = username;
            this.picture = picture;
            this.error = error;
        }

        public static Result ok(Provider p, String accessToken, String refreshToken, String idToken,
                                String userId, String name, String email, String username,
                                String picture) {
            return new Result(true, p, accessToken, refreshToken, idToken, userId, name,
                    email, username, picture, null);
        }

        public static Result error(Provider p, String message) {
            return new Result(false, p, null, null, null, null, null, null, null, null,
                    TextUtils.isEmpty(message) ? "unknown error" : message);
        }

        @Override
        public String toString() {
            if (!success) return provider.key + ": ERROR " + error;
            return provider.key + ": " + (name == null ? "" : name)
                    + (email == null ? "" : " <" + email + ">")
                    + (username == null ? "" : " @" + username);
        }
    }

    public interface Callback {
        void onResult(Result result);
    }

    private static final Map<Provider, Callback> CALLBACKS = new ConcurrentHashMap<Provider, Callback>();
    private static final Handler MAIN = new Handler(Looper.getMainLooper());

    private SocialLogin() {
    }

    public static Config config(String clientId, String clientSecret) {
        return new Config(clientId, clientSecret, null, null);
    }

    public static Config config(String clientId, String clientSecret, String scope,
                                String redirectUri) {
        return new Config(clientId, clientSecret, scope, redirectUri);
    }

    /** Store credentials once; afterwards signIn(activity, provider, ...) is enough. */
    public static void configure(Context context, Provider provider, Config config) {
        if (context == null || provider == null || config == null) {
            throw new IllegalArgumentException("context, provider and config are required");
        }
        if (TextUtils.isEmpty(config.clientId)) {
            throw new IllegalArgumentException("clientId must not be empty");
        }
        OAuthPrefs.saveConfig(context, provider, config);
    }

    public static Config getConfig(Context context, Provider provider) {
        return OAuthPrefs.getConfig(context, provider);
    }

    /**
     * Registers (or clears, when {@code callback} is null) the one-shot result
     * callback for a provider. Used by SDK-based providers such as Facebook
     * that do not go through the browser redirect activity.
     */
    static void registerCallback(Provider provider, Callback callback) {
        if (provider == null) return;
        if (callback == null) CALLBACKS.remove(provider);
        else CALLBACKS.put(provider, callback);
    }

    /** Exact redirect URI to register in the Google Cloud / X developer console. */
    public static String redirectUri(Context context, Provider provider) {
        Config c = OAuthPrefs.getConfig(context, provider);
        if (c != null && !TextUtils.isEmpty(c.redirectUri)) return c.redirectUri;
        return OAuthEngine.defaultRedirectUri(context, provider);
    }

    /**
     * Starts the browser sign-in flow. Result is delivered to {@code callback}
     * and also cached (see {@link #getLastResult}).
     */
    public static void signIn(final Activity activity, final Provider provider,
                              final Callback callback) {
        if (activity == null || provider == null) {
            throw new IllegalArgumentException("activity and provider are required");
        }
        if (callback != null) CALLBACKS.put(provider, callback);
        else CALLBACKS.remove(provider);
        Config config = OAuthPrefs.getConfig(activity, provider);
        if (config == null || TextUtils.isEmpty(config.clientId)) {
            deliver(activity, provider, Result.error(provider,
                    "OAuth clientId not configured. Call SocialLogin.configure() first."));
            return;
        }
        try {
            Intent intent = new Intent(Intent.ACTION_VIEW,
                    Uri.parse(OAuthEngine.buildAuthorizationUri(activity, provider, config)));
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            activity.startActivity(intent);
        } catch (Exception e) {
            OAuthPrefs.clearPending(activity, provider);
            deliver(activity, provider, Result.error(provider,
                    "Cannot open browser: " + (e.getMessage() == null ? e.toString() : e.getMessage())));
        }
    }

    /** Cached last result (survives process/activity recreation). */
    public static Result getLastResult(Context context, Provider provider) {
        return OAuthPrefs.getResult(context, provider);
    }

    public static void signOut(Context context, Provider provider) {
        OAuthPrefs.clearResult(context, provider);
        OAuthPrefs.clearPending(context, provider);
    }

    /** Called by the redirect activity after the browser returns. */
    static void deliver(final Provider provider, final Result result) {
        deliver(null, provider, result);
    }

    /** Persists the result and delivers it to the registered callback (if any). */
    public static void deliver(Context context, final Provider provider, final Result result) {
        OAuthPrefs.saveResult(context, provider, result);
        final Callback cb = CALLBACKS.remove(provider);
        if (cb == null) return;
        MAIN.post(new Runnable() {
            @Override
            public void run() {
                cb.onResult(result);
            }
        });
    }
}
