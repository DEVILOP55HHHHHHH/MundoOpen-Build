# Social Login (Google / X / Facebook)

The SDK exposes a single result type (`net_62v.external.SocialLogin.Result`) and
one callback interface (`SocialLogin.Callback`) for all three providers. Every
flow is asynchronous; callbacks are posted to the main thread and the last
result is cached in the app's private `SharedPreferences` so it survives
process/activity recreation.

No login provider can work without **your own registered app credentials** —
the code below is complete, but the IDs/tokens must come from your provider
dashboards. The included `login-demo` module is a working harness: paste your
credentials, tap the button, and the returned profile/tokens are displayed.

## 1. Google

Uses OAuth 2.0 Authorization Code + PKCE in the system browser. Google
**Desktop / Installed** clients register only `http://localhost` as a redirect,
so the SDK starts a one-shot loopback HTTP server on a free local port and uses
`http://localhost:<port>` as the redirect URI. No custom scheme needs to be
whitelisted in the Cloud Console. The bundled demo is pre-filled with a working
installed-app client ID/secret, so tapping **Google Sign-In** works immediately.

1. In [Google Cloud Console](https://console.cloud.google.com/apis/credentials)
   create an OAuth client **ID** for a *Desktop app* (or use the bundled one).
2. Make sure `http://localhost` is in its *Authorized redirect URIs* (this is the
   default for Desktop clients). Any loopback port is accepted.
3. The client secret is not really secret for installed apps; the SDK sends it
   with the token exchange when present.

```java
// null redirect => loopback flow (correct for Desktop / Installed clients)
GoogleLogin.configure(context, "YOUR_CLIENT_ID.apps.googleusercontent.com", "");
GoogleLogin.signIn(activity, result -> { /* result.success, result.email, ... */ });

// Web clients with a registered custom scheme can supply it explicitly:
GoogleLogin.configure(context, "CLIENT_ID", "SECRET", "com.example.app.mundoauth://google");
```

`SocialLogin.redirectUri(context, Provider.GOOGLE)` returns `http://localhost`
for the loopback flow; `OAuthRedirectActivity` still handles explicit custom
scheme redirects for clients that register one.

## 2. X / Twitter

Uses OAuth 2.0 Authorization Code + PKCE with a **public client** (no secret
needed, leave it blank).

1. Create an app in the [X Developer Portal](https://developer.x.com/en/portal/dashboard),
   enable **User authentication settings → OAuth 2.0**, type *Native app*,
   and set the callback URL / redirect URI to:
   `<your.application.id>.mundoauth://twitter`.
2. Request scopes `tweet.read users.read offline.access` (the default).

```java
TwitterLogin.configure(context, "YOUR_X_CLIENT_ID", "");
TwitterLogin.signIn(activity, result -> { /* result.username, ... */ });
```

## 3. Facebook

Implemented with Meta's official Android SDK (`com.facebook.android:facebook-login:19.1.0`),
because Facebook does **not** accept arbitrary custom-scheme redirects for
manually built login flows. The SDK performs the PKCE code flow through
`fb<app-id>://authorize`, which Facebook recognises natively.

1. Create an app at [Meta for Developers](https://developers.facebook.com/apps/),
   add the **Facebook Login** product, and grab its **App ID** and **Client Token**
   (*Settings → Basic*). No redirect URI needs to be whitelisted for the SDK flow.
2. Enable PKCE / OIDC code flow for the app if your app requires it.

```java
FacebookLogin.configure(context, "YOUR_FACEBOOK_APP_ID", "YOUR_CLIENT_TOKEN");
FacebookLogin.signIn(activity, result -> { /* result.email, result.picture, ... */ });

// The Activity must forward the result (required by LoginManager):
@Override
protected void onActivityResult(int requestCode, int resultCode, Intent data) {
    super.onActivityResult(requestCode, resultCode, data);
    FacebookLogin.onActivityResult(requestCode, resultCode, data);
}
```

`FacebookLogin.configure()` may be called any time; credentials are cached and
re-applied automatically after a process restart. A host app can also override
the SDK's `facebook_app_id` / `facebook_client_token` string resources instead
of calling `configure()`.

## Common API

```java
SocialLogin.Result r = GoogleLogin.getLastResult(context);     // or Twitter/Facebook
SocialLogin.Result r = SocialLogin.getLastResult(context, SocialLogin.Provider.GOOGLE);
GoogleLogin.signOut(context);                                 // clear cached session
```

`Result` fields: `success`, `provider`, `accessToken`, `refreshToken`,
`idToken`, `userId`, `name`, `email`, `username`, `picture`, `error`.
On failure `error` is always populated.

## Manifest requirements

The library manifest already declares:

- `INTERNET` and `ACCESS_NETWORK_STATE`
- `OAuthRedirectActivity` with `<applicationId>.mundoauth://google` and
  `...://twitter` callback filters (X / Twitter and any explicitly configured
  Google custom scheme; the default Google loopback flow needs no activity)
- (via the Facebook SDK's own manifest) `FacebookActivity`, `CustomTabActivity`
  and `FacebookInitProvider`

Nothing needs to be added to the host app manifest for these flows.
