package net_62v.external.internal;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;

import net_62v.external.SocialLogin;
import net_62v.external.SocialLogin.Config;
import net_62v.external.SocialLogin.Provider;
import net_62v.external.SocialLogin.Result;

import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/** OAuth 2.0 Authorization Code + PKCE implementation (Google and X / Twitter). */
public final class OAuthEngine {

    private static final String GOOGLE_AUTH = "https://accounts.google.com/o/oauth2/v2/auth";
    private static final String GOOGLE_TOKEN = "https://oauth2.googleapis.com/token";
    private static final String GOOGLE_USERINFO = "https://www.googleapis.com/oauth2/v3/userinfo";
    private static final String X_AUTH = "https://x.com/i/oauth2/authorize";
    private static final String X_TOKEN = "https://api.x.com/2/oauth2/token";
    private static final String X_USERINFO = "https://api.x.com/2/users/me?user.fields=name,username,profile_image_url";

    /** Registered redirect for Google "Desktop / Installed" OAuth clients. */
    private static final String LOCALHOST_REDIRECT = "http://localhost";
    /** How long the one-shot loopback server waits for the browser callback. */
    private static final int LOOPBACK_TIMEOUT_MS = 5 * 60 * 1000;

    private static final ExecutorService IO = Executors.newSingleThreadExecutor();
    private static final SecureRandom RANDOM = new SecureRandom();

    private OAuthEngine() {
    }

    /**
     * Default redirect URI. Google "Desktop / Installed" clients only register
     * {@code http://localhost}, so their flow is completed by a local loopback
     * HTTP server (see {@link #startLoopbackServer}). X / Twitter keeps the
     * custom scheme declared by the library manifest.
     */
    public static String defaultRedirectUri(Context context, Provider provider) {
        if (provider == Provider.GOOGLE) return LOCALHOST_REDIRECT;
        String host = provider == Provider.TWITTER ? "twitter" : "facebook";
        return context.getPackageName() + ".mundoauth://" + host;
    }

    /** Builds the authorization URL and persists the pending PKCE request. */
    public static String buildAuthorizationUri(Context context, Provider provider, Config config) {
        String state = randomHex(16);
        String verifier = randomUrlSafe(32);
        String redirect = TextUtils.isEmpty(config.redirectUri)
                ? defaultRedirectUri(context, provider) : config.redirectUri;
        if (provider == Provider.GOOGLE && isLoopbackRedirect(redirect)) {
            // Bind the port before the browser is launched so no callback is lost.
            redirect = startLoopbackServer(context, provider);
        }
        String scope = TextUtils.isEmpty(config.scope) ? provider.defaultScope : config.scope;

        OAuthPrefs.Pending pending = new OAuthPrefs.Pending(provider, state, verifier, redirect,
                config.clientId, config.clientSecret, scope);
        OAuthPrefs.savePending(context, provider, pending);

        final String challenge;
        try {
            challenge = pkceChallenge(verifier);
        } catch (Exception e) {
            throw new IllegalStateException("SHA-256 is required for OAuth PKCE", e);
        }
        StringBuilder url;
        if (provider == Provider.GOOGLE) {
            url = new StringBuilder(GOOGLE_AUTH)
                    .append("?client_id=").append(enc(config.clientId))
                    .append("&redirect_uri=").append(enc(redirect))
                    .append("&response_type=code")
                    .append("&scope=").append(enc(scope))
                    .append("&state=").append(enc(state))
                    .append("&code_challenge=").append(enc(challenge))
                    .append("&code_challenge_method=S256")
                    .append("&access_type=offline")
                    .append("&prompt=consent");
        } else {
            url = new StringBuilder(X_AUTH)
                    .append("?response_type=code")
                    .append("&client_id=").append(enc(config.clientId))
                    .append("&redirect_uri=").append(enc(redirect))
                    .append("&scope=").append(enc(scope))
                    .append("&state=").append(enc(state))
                    .append("&code_challenge=").append(enc(challenge))
                    .append("&code_challenge_method=S256");
        }
        return url.toString();
    }

    /** True for the loopback redirect URIs used by installed/desktop OAuth clients. */
    private static boolean isLoopbackRedirect(String redirect) {
        if (TextUtils.isEmpty(redirect)) return false;
        String r = redirect.toLowerCase(java.util.Locale.US);
        return r.equals(LOCALHOST_REDIRECT) || r.startsWith(LOCALHOST_REDIRECT + ":")
                || r.equals("http://127.0.0.1") || r.startsWith("http://127.0.0.1:");
    }

    /**
     * Starts a one-shot HTTP server bound to 127.0.0.1 on a free port and returns
     * the redirect URI to put in the authorization request. When Google redirects
     * the browser back to it, the query string is forwarded to
     * {@link #complete(Context, Uri)} — the same state/code validation and token
     * exchange path used by the custom-scheme callback activity.
     */
    private static String startLoopbackServer(final Context context, final Provider provider) {
        final ServerSocket server;
        try {
            server = new ServerSocket(0, 1, InetAddress.getByName("127.0.0.1"));
            server.setSoTimeout(LOOPBACK_TIMEOUT_MS);
        } catch (Exception e) {
            throw new IllegalStateException("Cannot start OAuth loopback listener", e);
        }
        final int port = server.getLocalPort();
        Thread t = new Thread(new Runnable() {
            @Override
            public void run() {
                serveLoopback(server, context, provider, port);
            }
        }, "mundo-oauth-loopback");
        t.setDaemon(true);
        t.start();
        return LOCALHOST_REDIRECT + ":" + port;
    }

    private static void serveLoopback(ServerSocket server, Context context,
                                      Provider provider, int port) {
        try {
            while (true) {
                Socket socket = server.accept();
                String requestLine;
                try {
                    BufferedReader reader = new BufferedReader(new InputStreamReader(
                            socket.getInputStream(), StandardCharsets.US_ASCII));
                    requestLine = reader.readLine();
                } catch (Exception e) {
                    requestLine = null;
                }
                String target = "";
                if (requestLine != null) {
                    String[] parts = requestLine.split(" ");
                    if (parts.length >= 2) target = parts[1];
                }
                int q = target.indexOf('?');
                String query = q >= 0 ? target.substring(q + 1) : "";
                if (!query.contains("code=") && !query.contains("error=")) {
                    sendHtml(socket, "<html><body><h3>Waiting for sign-in...</h3></body></html>");
                    close(socket);
                    continue;
                }
                // Answer the browser first; the token exchange may take a while.
                sendHtml(socket, "<html><body><h2>Sign-in complete.</h2>"
                        + "<p>You can close this window and return to the app.</p></body></html>");
                close(socket);
                complete(context, Uri.parse(LOCALHOST_REDIRECT + ":" + port + "/?" + query));
                return;
            }
        } catch (SocketTimeoutException e) {
            OAuthPrefs.clearPending(context, provider);
            SocialLogin.deliver(context, provider, Result.error(provider,
                    "Google sign-in timed out. Please try again."));
        } catch (Exception e) {
            OAuthPrefs.clearPending(context, provider);
            SocialLogin.deliver(context, provider, Result.error(provider,
                    "Local callback error: " + (e.getMessage() == null ? e.toString() : e.getMessage())));
        } finally {
            close(server);
        }
    }

    private static void sendHtml(Socket socket, String html) {
        try {
            byte[] body = html.getBytes(StandardCharsets.UTF_8);
            OutputStream out = socket.getOutputStream();
            out.write(("HTTP/1.1 200 OK\r\n"
                    + "Content-Type: text/html; charset=utf-8\r\n"
                    + "Cache-Control: no-store\r\n"
                    + "Content-Length: " + body.length + "\r\n"
                    + "Connection: close\r\n\r\n").getBytes(StandardCharsets.US_ASCII));
            out.write(body);
            out.flush();
        } catch (Exception ignored) {
        }
    }

    private static void close(Socket socket) {
        if (socket != null) {
            try {
                socket.close();
            } catch (Exception ignored) {
            }
        }
    }

    private static void close(ServerSocket server) {
        if (server != null) {
            try {
                server.close();
            } catch (Exception ignored) {
            }
        }
    }

    /** Handles the browser redirect: validates state, exchanges code, loads profile. */
    public static void complete(final Context context, final Uri uri) {
        if (uri == null) return;
        String providerParam = uri.getQueryParameter("provider");
        Provider resolved = resolveProvider(providerParam);
        if (resolved == null) {
            // The redirect host/scheme also identifies the provider.
            String scheme = uri.getScheme() == null ? "" : uri.getScheme();
            String host = uri.getHost() == null ? "" : uri.getHost();
            if (scheme.contains("twitter") || host.contains("twitter")) {
                resolved = Provider.TWITTER;
            } else {
                resolved = Provider.GOOGLE;
            }
        }
        final Provider p = resolved;
        final String state = uri.getQueryParameter("state");
        final String code = uri.getQueryParameter("code");
        final String error = uri.getQueryParameter("error");
        final String errorDesc = uri.getQueryParameter("error_description");
        final OAuthPrefs.Pending pending = OAuthPrefs.getPending(context, p);

        if (!TextUtils.isEmpty(error)) {
            OAuthPrefs.clearPending(context, p);
            SocialLogin.deliver(context, p, Result.error(p,
                    TextUtils.isEmpty(errorDesc) ? error : error + ": " + errorDesc));
            return;
        }
        if (pending == null || TextUtils.isEmpty(pending.state)
                || !pending.state.equals(state) || TextUtils.isEmpty(code)) {
            OAuthPrefs.clearPending(context, p);
            SocialLogin.deliver(context, p, Result.error(p,
                    "Invalid OAuth callback (state mismatch or missing code)"));
            return;
        }
        IO.execute(new Runnable() {
            @Override
            public void run() {
                Result result = finishFlow(context, p, pending, code);
                OAuthPrefs.clearPending(context, p);
                SocialLogin.deliver(context, p, result);
            }
        });
    }

    private static Provider resolveProvider(String raw) {
        if (TextUtils.isEmpty(raw)) return null;
        try {
            return Provider.valueOf(raw.toUpperCase());
        } catch (Exception e) {
            return null;
        }
    }

    private static Result finishFlow(Context context, Provider p, OAuthPrefs.Pending pending,
                                     String code) {
        HttpURLConnection tokenConn = null;
        HttpURLConnection userConn = null;
        try {
            String endpoint = p == Provider.GOOGLE ? GOOGLE_TOKEN : X_TOKEN;
            StringBuilder body = new StringBuilder();
            body.append("grant_type=authorization_code")
                    .append("&code=").append(enc(code))
                    .append("&redirect_uri=").append(enc(pending.redirectUri))
                    .append("&code_verifier=").append(enc(pending.verifier));

            if (p == Provider.GOOGLE) {
                body.append("&client_id=").append(enc(pending.clientId));
                if (!TextUtils.isEmpty(pending.clientSecret)) {
                    body.append("&client_secret=").append(enc(pending.clientSecret));
                }
                tokenConn = post(endpoint, body.toString(), null);
            } else {
                body.append("&client_id=").append(enc(pending.clientId));
                String auth = null;
                if (!TextUtils.isEmpty(pending.clientSecret)) {
                    auth = "Basic " + Base64.encodeToString(
                            (pending.clientId + ":" + pending.clientSecret)
                                    .getBytes(StandardCharsets.UTF_8), Base64.NO_WRAP);
                }
                tokenConn = post(endpoint, body.toString(), auth);
            }

            String tokenJson = readAll(tokenConn);
            JSONObject t = new JSONObject(tokenJson);
            String access = t.optString("access_token", "");
            if (TextUtils.isEmpty(access)) {
                String msg = t.optString("error_description", t.optString("error", "token exchange failed"));
                return Result.error(p, msg);
            }
            String refresh = t.optString("refresh_token", null);
            String idToken = t.optString("id_token", null);

            String profileUrl = p == Provider.GOOGLE ? GOOGLE_USERINFO : X_USERINFO;
            userConn = get(profileUrl, access);
            JSONObject u = new JSONObject(readAll(userConn));

            String userId = firstNonEmpty(u, "sub", "id");
            String name = firstNonEmpty(u, "name");
            String email = firstNonEmpty(u, "email");
            String username = firstNonEmpty(u, "username", "screen_name");
            String picture = firstNonEmpty(u, "picture", "profile_image_url");
            return Result.ok(p, access, refresh, idToken, userId, name, email, username, picture);
        } catch (Exception e) {
            return Result.error(p, e.getMessage() == null ? e.toString() : e.getMessage());
        } finally {
            close(tokenConn);
            close(userConn);
        }
    }

    private static String firstNonEmpty(JSONObject o, String... keys) {
        for (String key : keys) {
            String v = o.optString(key, "");
            if (!TextUtils.isEmpty(v)) return v;
        }
        return null;
    }

    private static HttpURLConnection post(String url, String body, String authorization)
            throws Exception {
        HttpURLConnection conn = (HttpURLConnection) new URL(url).openConnection();
        conn.setConnectTimeout(20000);
        conn.setReadTimeout(20000);
        conn.setRequestMethod("POST");
        conn.setDoOutput(true);
        conn.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
        conn.setRequestProperty("Accept", "application/json");
        if (!TextUtils.isEmpty(authorization)) {
            conn.setRequestProperty("Authorization", authorization);
        }
        OutputStream out = conn.getOutputStream();
        try {
            out.write(body.getBytes(StandardCharsets.UTF_8));
            out.flush();
        } finally {
            out.close();
        }
        return conn;
    }

    private static HttpURLConnection get(String url, String accessToken) throws Exception {
        HttpURLConnection conn = (HttpURLConnection) new URL(url).openConnection();
        conn.setConnectTimeout(20000);
        conn.setReadTimeout(20000);
        conn.setRequestMethod("GET");
        conn.setRequestProperty("Accept", "application/json");
        conn.setRequestProperty("Authorization", "Bearer " + accessToken);
        return conn;
    }

    private static String readAll(HttpURLConnection conn) throws Exception {
        if (conn == null) return "";
        int code = conn.getResponseCode();
        InputStream in = code >= 400 ? conn.getErrorStream() : conn.getInputStream();
        if (in == null) return "";
        BufferedReader reader = new BufferedReader(new InputStreamReader(in, StandardCharsets.UTF_8));
        try {
            StringBuilder sb = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) sb.append(line);
            return sb.toString();
        } finally {
            reader.close();
        }
    }

    private static void close(HttpURLConnection conn) {
        if (conn != null) conn.disconnect();
    }

    private static String enc(String s) {
        try {
            return URLEncoder.encode(s == null ? "" : s, "UTF-8").replace("+", "%20");
        } catch (Exception e) {
            return s == null ? "" : s;
        }
    }

    private static String randomHex(int bytes) {
        byte[] b = new byte[bytes];
        RANDOM.nextBytes(b);
        StringBuilder sb = new StringBuilder(b.length * 2);
        for (byte value : b) sb.append(String.format("%02x", value & 0xff));
        return sb.toString();
    }

    private static String randomUrlSafe(int bytes) {
        byte[] b = new byte[bytes];
        RANDOM.nextBytes(b);
        return Base64.encodeToString(b, Base64.URL_SAFE | Base64.NO_WRAP | Base64.NO_PADDING);
    }

    private static String pkceChallenge(String verifier) throws Exception {
        MessageDigest md = MessageDigest.getInstance("SHA-256");
        byte[] digest = md.digest(verifier.getBytes(StandardCharsets.US_ASCII));
        return Base64.encodeToString(digest, Base64.URL_SAFE | Base64.NO_WRAP | Base64.NO_PADDING);
    }
}
