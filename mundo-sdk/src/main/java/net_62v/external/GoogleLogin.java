package net_62v.external;

import android.app.Activity;
import android.content.Context;

/** Convenience wrapper around {@link SocialLogin} for Google sign-in. */
public final class GoogleLogin {

    private GoogleLogin() {
    }

    public static void configure(Context context, String clientId, String clientSecret) {
        SocialLogin.configure(context, SocialLogin.Provider.GOOGLE,
                SocialLogin.config(clientId, clientSecret));
    }

    public static void signIn(Activity activity, SocialLogin.Callback callback) {
        SocialLogin.signIn(activity, SocialLogin.Provider.GOOGLE, callback);
    }

    public static SocialLogin.Result getLastResult(Context context) {
        return SocialLogin.getLastResult(context, SocialLogin.Provider.GOOGLE);
    }

    public static void signOut(Context context) {
        SocialLogin.signOut(context, SocialLogin.Provider.GOOGLE);
    }
}
