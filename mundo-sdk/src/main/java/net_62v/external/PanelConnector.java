package net_62v.external;

import android.content.Context;
import android.os.Build;

import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

/**
 * Minimal activation / status connector for the SDK panel URL
 * (e.g. https://f-bx.in/api/connect/<key>).
 *
 * SCOPE: this only reports identity + activation status and reads the panel's
 * JSON verdict. It intentionally does NOT execute any server-supplied commands,
 * tasks or configuration — remote execution is not wired up.
 *
 * Runs network I/O synchronously: call from a background thread, never the UI
 * thread. Requires the INTERNET permission (declared by this module).
 */
public final class PanelConnector {

    public static final String DEFAULT_SERVER_URL = "https://f-bx.in/api/connect/AKSHIT001";

    private static String serverUrl = DEFAULT_SERVER_URL;

    private PanelConnector() {
    }

    public static void setServerUrl(String url) {
        if (url == null || url.isEmpty()) {
            throw new IllegalArgumentException("server url must not be empty");
        }
        serverUrl = url;
    }

    public static String getServerUrl() {
        return serverUrl;
    }

    /** Result of one panel round-trip. */
    public static final class Result {
        public final String status;
        public final String message;
        public final String raw;

        Result(String status, String message, String raw) {
            this.status = status;
            this.message = message;
            this.raw = raw;
        }

        public boolean ok() {
            return status != null
                    && (status.equalsIgnoreCase("success")
                    || status.equalsIgnoreCase("ok")
                    || status.equalsIgnoreCase("activated"));
        }

        public static Result ok(String message, String raw) {
            return new Result("success", message, raw);
        }

        public static Result error(String message, String raw) {
            return new Result("error", message, raw);
        }
    }

    /**
     * One-shot connect: pings the panel with app identity and returns its verdict.
     */
    public static Result connect(Context context, String key, String appPackage, String deviceId) {
        return request("connect", context, key, appPackage, deviceId);
    }

    /**
     * Heartbeat: quiet status ping used to keep a session visible on the panel.
     */
    public static Result heartbeat(Context context, String key, String appPackage, String deviceId) {
        return request("heartbeat", context, key, appPackage, deviceId);
    }

    private static Result request(String act, Context context, String key, String appPackage, String deviceId) {
        HttpURLConnection conn = null;
        try {
            StringBuilder sb = new StringBuilder(serverUrl);
            String encodedKey = URLEncoder.encode(key, "UTF-8");
            if (!serverUrl.endsWith("/" + encodedKey) && !serverUrl.endsWith("/" + key)) {
                if (!serverUrl.endsWith("/")) {
                    sb.append('/');
                }
                sb.append(encodedKey);
            }
            sb.append("?act=").append(URLEncoder.encode(act, "UTF-8"));
            sb.append("&app=").append(URLEncoder.encode(appPackage, "UTF-8"));
            sb.append("&did=").append(URLEncoder.encode(deviceId, "UTF-8"));
            sb.append("&pkg_ver=").append(URLEncoder.encode(context.getPackageName(), "UTF-8"));
            sb.append("&os=android&os_ver=").append(URLEncoder.encode(Build.VERSION.RELEASE, "UTF-8"));

            conn = (HttpURLConnection) new URL(sb.toString()).openConnection();
            conn.setConnectTimeout(15000);
            conn.setReadTimeout(15000);
            conn.setRequestMethod("GET");
            conn.setRequestProperty("Accept", "application/json");
            conn.setRequestProperty("User-Agent", "mundo-sdk/1.0");

            int code = conn.getResponseCode();
            InputStream in = code >= 400 ? conn.getErrorStream() : conn.getInputStream();
            String raw = readAll(in);
            if (raw == null || raw.isEmpty()) {
                return Result.error("empty response (http " + code + ")", null);
            }
            try {
                JSONObject json = new JSONObject(raw);
                String status = json.optString("status", "unknown");
                String message = json.optString("message", "");
                return new Result(status, message, raw);
            } catch (Exception ignore) {
                return Result.ok(String.valueOf(code), raw);
            }
        } catch (Exception e) {
            return Result.error(e.getMessage() == null ? e.toString() : e.getMessage(), null);
        } finally {
            if (conn != null) {
                conn.disconnect();
            }
        }
    }

    private static String readAll(InputStream in) {
        if (in == null) {
            return null;
        }
        try {
            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(in, StandardCharsets.UTF_8));
            StringBuilder sb = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                sb.append(line).append('\n');
            }
            return sb.toString();
        } catch (Exception e) {
            return null;
        } finally {
            try {
                in.close();
            } catch (Exception ignore) {
            }
        }
    }
}