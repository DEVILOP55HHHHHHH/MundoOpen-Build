package net_62v.external.internal;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;

import net_62v.external.SocialLogin.Config;
import net_62v.external.SocialLogin.Provider;
import net_62v.external.SocialLogin.Result;

import org.json.JSONException;
import org.json.JSONObject;

/** SharedPreferences-backed store for OAuth configs, pending requests and last results. */
public final class OAuthPrefs {

    private static final String PREFS = "mundo_social_login";

    private OAuthPrefs() {
    }

    private static SharedPreferences prefs(Context context) {
        if (context == null) return null;
        return context.getApplicationContext().getSharedPreferences(PREFS, Context.MODE_PRIVATE);
    }

    // ---------------- config ----------------

    public static void saveConfig(Context context, Provider p, Config c) {
        SharedPreferences sp = prefs(context);
        if (sp == null || p == null || c == null) return;
        sp.edit()
                .putString("cfg." + p.key + ".id", c.clientId)
                .putString("cfg." + p.key + ".secret", c.clientSecret == null ? "" : c.clientSecret)
                .putString("cfg." + p.key + ".scope", c.scope == null ? "" : c.scope)
                .putString("cfg." + p.key + ".redirect", c.redirectUri == null ? "" : c.redirectUri)
                .apply();
    }

    public static Config getConfig(Context context, Provider p) {
        SharedPreferences sp = prefs(context);
        if (sp == null || p == null) return null;
        String id = sp.getString("cfg." + p.key + ".id", "");
        if (TextUtils.isEmpty(id)) return null;
        String secret = sp.getString("cfg." + p.key + ".secret", "");
        String scope = sp.getString("cfg." + p.key + ".scope", "");
        String redirect = sp.getString("cfg." + p.key + ".redirect", "");
        return new Config(id, secret, TextUtils.isEmpty(scope) ? null : scope,
                TextUtils.isEmpty(redirect) ? null : redirect);
    }

    // ---------------- pending request ----------------

    public static void savePending(Context context, Provider p, Pending pending) {
        SharedPreferences sp = prefs(context);
        if (sp == null || p == null || pending == null) return;
        try {
            JSONObject o = new JSONObject();
            o.put("provider", p.name());
            o.put("state", pending.state);
            o.put("verifier", pending.verifier);
            o.put("redirect", pending.redirectUri);
            o.put("clientId", pending.clientId);
            o.put("clientSecret", pending.clientSecret == null ? "" : pending.clientSecret);
            o.put("scope", pending.scope);
            sp.edit().putString("pending." + p.key, o.toString()).apply();
        } catch (JSONException ignore) {
        }
    }

    public static Pending getPending(Context context, Provider p) {
        SharedPreferences sp = prefs(context);
        if (sp == null || p == null) return null;
        String raw = sp.getString("pending." + p.key, "");
        if (TextUtils.isEmpty(raw)) return null;
        try {
            JSONObject o = new JSONObject(raw);
            return new Pending(
                    Provider.valueOf(o.optString("provider", p.name())),
                    o.optString("state", ""),
                    o.optString("verifier", ""),
                    o.optString("redirect", ""),
                    o.optString("clientId", ""),
                    o.optString("clientSecret", ""),
                    o.optString("scope", ""));
        } catch (Exception e) {
            return null;
        }
    }

    public static void clearPending(Context context, Provider p) {
        SharedPreferences sp = prefs(context);
        if (sp != null && p != null) sp.edit().remove("pending." + p.key).apply();
    }

    // ---------------- last result ----------------

    public static void saveResult(Context context, Provider p, Result r) {
        SharedPreferences sp = prefs(context);
        if (sp == null || p == null || r == null) return;
        try {
            JSONObject o = new JSONObject();
            o.put("success", r.success);
            o.put("provider", p.name());
            put(o, "accessToken", r.accessToken);
            put(o, "refreshToken", r.refreshToken);
            put(o, "idToken", r.idToken);
            put(o, "userId", r.userId);
            put(o, "name", r.name);
            put(o, "email", r.email);
            put(o, "username", r.username);
            put(o, "picture", r.picture);
            put(o, "error", r.error);
            sp.edit().putString("result." + p.key, o.toString()).apply();
        } catch (JSONException ignore) {
        }
    }

    public static Result getResult(Context context, Provider p) {
        SharedPreferences sp = prefs(context);
        if (sp == null || p == null) return null;
        String raw = sp.getString("result." + p.key, "");
        if (TextUtils.isEmpty(raw)) return null;
        try {
            JSONObject o = new JSONObject(raw);
            boolean ok = o.optBoolean("success", false);
            if (ok) {
                return Result.ok(p, str(o, "accessToken"), str(o, "refreshToken"),
                        str(o, "idToken"), str(o, "userId"), str(o, "name"),
                        str(o, "email"), str(o, "username"), str(o, "picture"));
            }
            return Result.error(p, str(o, "error"));
        } catch (Exception e) {
            return null;
        }
    }

    public static void clearResult(Context context, Provider p) {
        SharedPreferences sp = prefs(context);
        if (sp != null && p != null) sp.edit().remove("result." + p.key).apply();
    }

    private static void put(JSONObject o, String key, String value) throws JSONException {
        if (value != null) o.put(key, value);
    }

    private static String str(JSONObject o, String key) {
        String v = o.optString(key, "");
        return TextUtils.isEmpty(v) ? null : v;
    }

    // ---------------- Facebook SDK credentials ----------------

    /** Facebook does not use the browser flow; its app id / client token live here. */
    public static void saveFacebookConfig(Context context, String appId, String clientToken) {
        SharedPreferences sp = prefs(context);
        if (sp == null) return;
        sp.edit()
                .putString("cfg.facebook.id", appId == null ? "" : appId)
                .putString("cfg.facebook.token", clientToken == null ? "" : clientToken)
                .apply();
    }

    public static FacebookConfig getFacebookConfig(Context context) {
        SharedPreferences sp = prefs(context);
        if (sp == null) return null;
        String id = sp.getString("cfg.facebook.id", "");
        if (TextUtils.isEmpty(id)) return null;
        return new FacebookConfig(id, sp.getString("cfg.facebook.token", ""));
    }

    /** Cached Facebook app credentials. */
    public static final class FacebookConfig {
        public final String appId;
        public final String clientToken;

        public FacebookConfig(String appId, String clientToken) {
            this.appId = appId;
            this.clientToken = clientToken == null ? "" : clientToken;
        }
    }

    /** Pending authorization request persisted across the browser round-trip. */
    public static final class Pending {
        public final Provider provider;
        public final String state;
        public final String verifier;
        public final String redirectUri;
        public final String clientId;
        public final String clientSecret;
        public final String scope;

        public Pending(Provider provider, String state, String verifier, String redirectUri,
                       String clientId, String clientSecret, String scope) {
            this.provider = provider;
            this.state = state;
            this.verifier = verifier;
            this.redirectUri = redirectUri;
            this.clientId = clientId;
            this.clientSecret = clientSecret;
            this.scope = scope;
        }
    }
}
