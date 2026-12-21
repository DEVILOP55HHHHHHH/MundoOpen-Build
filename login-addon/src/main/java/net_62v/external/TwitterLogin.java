package net_62v.external;

import android.app.Activity;
import android.content.Context;

/** Convenience wrapper around {@link SocialLogin} for X / Twitter sign-in. */
public final class TwitterLogin {

    private TwitterLogin() {
    }

    public static void configure(Context context, String clientId, String clientSecret) {
        SocialLogin.configure(context, SocialLogin.Provider.TWITTER,
                SocialLogin.config(clientId, clientSecret));
    }

    public static void signIn(Activity activity, SocialLogin.Callback callback) {
        SocialLogin.signIn(activity, SocialLogin.Provider.TWITTER, callback);
    }

    public static SocialLogin.Result getLastResult(Context context) {
        return SocialLogin.getLastResult(context, SocialLogin.Provider.TWITTER);
    }

    public static void signOut(Context context) {
        SocialLogin.signOut(context, SocialLogin.Provider.TWITTER);
    }
}
