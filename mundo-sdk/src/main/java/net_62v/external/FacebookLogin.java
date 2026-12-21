package net_62v.external;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;

import com.facebook.AccessToken;
import com.facebook.CallbackManager;
import com.facebook.FacebookCallback;
import com.facebook.FacebookException;
import com.facebook.FacebookSdk;
import com.facebook.GraphRequest;
import com.facebook.login.LoginManager;
import com.facebook.login.LoginResult;

import net_62v.external.SocialLogin.Callback;
import net_62v.external.SocialLogin.Provider;
import net_62v.external.SocialLogin.Result;
import net_62v.external.internal.OAuthPrefs;

import org.json.JSONObject;

import java.util.Arrays;

/**
 * Facebook sign-in for the Mundo SDK, backed by Meta's official Android SDK.
 *
 * <p>Facebook does not allow arbitrary custom-scheme redirect URIs for manually
 * built login flows (the dashboard only accepts https URIs or the SDK-managed
 * {@code fb<app-id>://authorize} scheme). Using {@link LoginManager} is therefore
 * the reliable native path: it performs the PKCE code flow in a Chrome Custom
 * Tab / the Facebook app and handles the callback for us.</p>
 *
 * <h3>Usage</h3>
 * <pre>{@code
 * FacebookLogin.configure(this, "YOUR_FACEBOOK_APP_ID", "YOUR_CLIENT_TOKEN");
 * FacebookLogin.signIn(activity, result -> { ... });
 *
 * // Activity must forward the result:
 * @Override protected void onActivityResult(int req, int res, Intent data) {
 *     super.onActivityResult(req, res, data);
 *     FacebookLogin.onActivityResult(req, res, data);
 * }
 * }</pre>
 *
 * <p>Credentials are cached in the SDK's private preferences, so after a
 * process restart {@link #signIn} re-initialises the SDK automatically. All
 * network calls are asynchronous and the callback is delivered on the main
 * thread. Requires INTERNET (already declared by this module).</p>
 */
public final class FacebookLogin {

    private static final String[] PERMISSIONS = {"public_profile", "email"};

    private static volatile CallbackManager callbackManager;

    private FacebookLogin() {
    }

    /** Store the app credentials and initialise the Facebook SDK. */
    public static void configure(Context context, String appId, String clientToken) {
        if (context == null) {
            throw new IllegalArgumentException("context is required");
        }
        if (TextUtils.isEmpty(appId) || TextUtils.isEmpty(appId.trim())) {
            throw new IllegalArgumentException("Facebook appId must not be empty");
        }
        String id = appId.trim();
        String token = clientToken == null ? "" : clientToken.trim();
        OAuthPrefs.saveFacebookConfig(context, id, token);
        applySdkConfig(context, id, token);
    }

    /** Cached credentials, or null if {@link #configure} was never called. */
    public static OAuthPrefs.FacebookConfig getConfig(Context context) {
        return OAuthPrefs.getFacebookConfig(context);
    }

    /** Re-apply cached credentials after the host process was recreated. */
    public static void restore(Context context) {
        OAuthPrefs.FacebookConfig c = OAuthPrefs.getFacebookConfig(context);
        if (c != null) {
            applySdkConfig(context, c.appId, c.clientToken);
        }
    }

    private static void applySdkConfig(Context context, String appId, String clientToken) {
        FacebookSdk.setApplicationId(appId);
        if (!TextUtils.isEmpty(clientToken)) {
            FacebookSdk.setClientToken(clientToken);
        }
        // Auto-init normally runs at app start; calling this here makes runtime
        // configuration (user pastes an app id in the demo) effective as well.
        FacebookSdk.sdkInitialize(context.getApplicationContext());
    }

    /**
     * Starts Facebook Login. Result is delivered to {@code callback} and also
     * cached (see {@link #getLastResult}).
     */
    public static void signIn(final Activity activity, final Callback callback) {
        if (activity == null) {
            throw new IllegalArgumentException("activity is required");
        }
        restore(activity);
        SocialLogin.registerCallback(Provider.FACEBOOK, callback);

        String id;
        try {
            id = FacebookSdk.getApplicationId();
        } catch (Throwable t) {
            id = null;
        }
        if (TextUtils.isEmpty(id)) {
            SocialLogin.deliver(activity, Provider.FACEBOOK, Result.error(Provider.FACEBOOK,
                    "Facebook App ID not configured. Call FacebookLogin.configure() first."));
            return;
        }

        try {
            final CallbackManager cm = CallbackManager.Factory.create();
            callbackManager = cm;
            LoginManager.getInstance().registerCallback(cm, new FacebookCallback<LoginResult>() {
                @Override
                public void onSuccess(LoginResult loginResult) {
                    loadProfile(activity, loginResult.getAccessToken());
                }

                @Override
                public void onCancel() {
                    SocialLogin.deliver(activity, Provider.FACEBOOK,
                            Result.error(Provider.FACEBOOK, "Facebook login cancelled"));
                }

                @Override
                public void onError(FacebookException error) {
                    String message = error == null ? "Facebook login failed" : error.getMessage();
                    SocialLogin.deliver(activity, Provider.FACEBOOK,
                            Result.error(Provider.FACEBOOK, message));
                }
            });
            LoginManager.getInstance().logInWithReadPermissions(activity, Arrays.asList(PERMISSIONS));
        } catch (Throwable t) {
            SocialLogin.deliver(activity, Provider.FACEBOOK,
                    Result.error(Provider.FACEBOOK,
                            "Cannot start Facebook login: " + (t.getMessage() == null ? t.toString() : t.getMessage())));
        }
    }

    /**
     * Forward {@code Activity.onActivityResult} here so LoginManager can
     * complete the flow. Safe to call even when no login is in progress.
     *
     * @return true when the result belonged to a Facebook login.
     */
    public static boolean onActivityResult(int requestCode, int resultCode, Intent data) {
        CallbackManager cm = callbackManager;
        if (cm == null) {
            return false;
        }
        return cm.onActivityResult(requestCode, resultCode, data);
    }

    private static void loadProfile(final Context context, final AccessToken token) {
        if (token == null) {
            SocialLogin.deliver(context, Provider.FACEBOOK,
                    Result.error(Provider.FACEBOOK, "Facebook returned no access token"));
            return;
        }
        try {
            GraphRequest request = GraphRequest.newMeRequest(token,
                    new GraphRequest.GraphJSONObjectCallback() {
                        @Override
                        public void onCompleted(JSONObject me, com.facebook.GraphResponse response) {
                            Result result;
                            if (me == null) {
                                String message = response == null || response.getError() == null
                                        ? "Could not load Facebook profile"
                                        : response.getError().getErrorMessage();
                                result = Result.error(Provider.FACEBOOK, message);
                            } else {
                                String picture = null;
                                JSONObject data = me.optJSONObject("picture");
                                if (data != null) {
                                    JSONObject d = data.optJSONObject("data");
                                    if (d != null) picture = d.optString("url", null);
                                }
                                result = Result.ok(Provider.FACEBOOK, token.getToken(),
                                        null, null, me.optString("id", null),
                                        me.optString("name", null), me.optString("email", null),
                                        null, picture);
                            }
                            SocialLogin.deliver(context, Provider.FACEBOOK, result);
                        }
                    });
            Bundle params = new Bundle();
            params.putString("fields", "id,name,email,picture");
            request.setParameters(params);
            request.executeAsync();
        } catch (Throwable t) {
            SocialLogin.deliver(context, Provider.FACEBOOK, Result.error(Provider.FACEBOOK,
                    "Facebook profile request failed: " + (t.getMessage() == null ? t.toString() : t.getMessage())));
        }
    }

    /** Cached last result (survives process/activity recreation). */
    public static Result getLastResult(Context context) {
        return SocialLogin.getLastResult(context, Provider.FACEBOOK);
    }

    public static void signOut(Context context) {
        try {
            LoginManager.getInstance().logOut();
        } catch (Throwable ignored) {
        }
        SocialLogin.signOut(context, Provider.FACEBOOK);
    }
}
