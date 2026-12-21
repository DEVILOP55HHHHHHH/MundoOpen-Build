package net_62v.external;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.util.Base64;
import android.util.Log;
import android.widget.Toast;

import org.json.JSONObject;

import java.io.File;
import java.io.FileWriter;
import java.io.InputStream;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.security.MessageDigest;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/**
 * Activation / licence gate, ported from the working Elite build into the
 * MundoOpen SDK. Talks to the panel at
 * https://f-bx.in/api/connect/AKSHIT001 and caches the licence server-side as
 * an HMAC-signed blob so activation survives process restarts.
 *
 * SCOPE: this only decides whether the SDK functions are allowed to run
 * (server online + valid signed licence). It never executes server-supplied
 * commands.
 *
 * Gotcha: the SDK module has no Application of its own. Call
 * {@link #init(Context)} once from the host app (or rely on
 * {@link #loadSavedStatus()} once a context is available).
 */
public final class nk {

    private static final String TAG = "nk";

    private static volatile boolean serverOnline = false;
    private static volatile String msg = "Ready";

    private static final String PREFERENCE_NAME = "license_cache";
    private static final String KEY_BLOB = "lic_blob";
    private static final String KEY_SIG = "lic_sig";
    private static final String KEY_SERVER_STATUS = "server_status";

    private static final String LEGACY_ACTIVATED = "activated";
    private static final String LEGACY_EXPIRY = "expiry";

    public static final String ActivationUrl = "https://f-bx.in/api/connect/AKSHIT001";

    private static final String SIG_SECRET = "FLAKER~ELITE~9X27~VAULT";

    private static Context appContext;

    private nk() {
    }

    /** Set once from the host app / SDK bootstrap before using the gate. */
    public static synchronized void init(Context ctx) {
        if (ctx != null) {
            appContext = ctx.getApplicationContext();
        }
    }

    public static String getServerMessage() {
        return msg;
    }

    public static void setMsg(String s) {
        if (s != null && !s.isEmpty()) {
            msg = s;
        }
    }

    public static String getUrlHidden() {
        return ActivationUrl;
    }

    public static void syncServerStatus(String status) {
        if (status == null) {
            return;
        }
        boolean online = "online".equalsIgnoreCase(status);
        serverOnline = online;
        msg = online ? "\u2705 Server Online" : "\u274c Server " + status + " - Functions Blocked";
        try {
            Context ctx = appContext;
            if (ctx != null) {
                ctx.getSharedPreferences(PREFERENCE_NAME, Context.MODE_PRIVATE)
                        .edit().putString(KEY_SERVER_STATUS, online ? "online" : status).apply();
            }
        } catch (Exception ignored) {
        }
    }

    /**
     * Verify a key against the SDK panel exactly like the working Elite build:
     * POST user_key/package_name/app_name/device_id/sdk_version and treat
     * status == "success" as activation. Runs synchronously on a background
     * thread (never the UI thread).
     *
     * @return human-readable result message (also exposed via
     *         {@link #getServerMessage()})
     */
    public static String verifyKey(String key) {
        Context ctx = appContext;
        if (ctx == null) {
            msg = "SDK not initialized";
            return msg;
        }
        if (key == null || key.trim().isEmpty()) {
            msg = "Empty key";
            return msg;
        }

        String userkey = key.trim();
        HttpURLConnection conn = null;
        try {
            String pkg = ctx.getPackageName() != null ? ctx.getPackageName() : "";
            String appName = pkg;
            String deviceId;
            try {
                String aid = Settings.Secure.getString(ctx.getContentResolver(), Settings.Secure.ANDROID_ID);
                deviceId = aid != null ? aid : "unknown";
            } catch (Throwable e) {
                deviceId = "unknown";
            }

            String pd = "user_key=" + URLEncoder.encode(userkey, "UTF-8") +
                    "&package_name=" + URLEncoder.encode(pkg, "UTF-8") +
                    "&app_name=" + URLEncoder.encode(appName, "UTF-8") +
                    "&device_id=" + URLEncoder.encode(deviceId, "UTF-8") +
                    "&sdk_version=2.0.0";
            byte[] pdb = pd.getBytes("UTF-8");

            conn = (HttpURLConnection) new URL(ActivationUrl).openConnection();
            conn.setConnectTimeout(30000);
            conn.setReadTimeout(30000);
            conn.setInstanceFollowRedirects(false);
            conn.setUseCaches(false);
            conn.setRequestProperty("Connection", "close");
            conn.setRequestProperty("Accept-Encoding", "identity");
            conn.setRequestProperty("User-Agent", "FLAKER-SDK/2.0-Protected");
            conn.setRequestMethod("POST");
            conn.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
            conn.setRequestProperty("Content-Length", String.valueOf(pdb.length));
            conn.setDoOutput(true);
            conn.getOutputStream().write(pdb);
            conn.getOutputStream().flush();

            int code = conn.getResponseCode();
            InputStream in = code >= 400 ? conn.getErrorStream() : conn.getInputStream();
            String raw = (in != null) ? readAll(in) : "";
            logStep("PANEL", "verifyKey '" + userkey + "' http=" + code + " body=" + raw);
            if (code != HttpURLConnection.HTTP_OK || raw == null || raw.isEmpty()) {
                syncServerStatus("offline");
                msg = "Server Error: Http " + code;
                return msg;
            }

            JSONObject json = new JSONObject(raw);
            String serverMode = json.optString("server_mode", "online");
            String serverMessage = json.optString("message", json.optString("reason", ""));
            if ("maintenance".equalsIgnoreCase(serverMode)) {
                setHiddenStatus("offline");
                msg = "\u2699\ufe0f Server Maintenance: " + (serverMessage.isEmpty() ? "Try later" : serverMessage);
                return msg;
            }
            if ("offline".equalsIgnoreCase(serverMode)) {
                setHiddenStatus("offline");
                msg = "\u274c Server Offline: " + (serverMessage.isEmpty() ? "No connectivity" : serverMessage);
                return msg;
            }

            boolean ok = "success".equalsIgnoreCase(json.optString("status", ""));
            if (ok) {
                setHiddenStatus("online");
                String exp = json.optString("expiry", "");
                int toggleExpiry = json.optInt("toggle_expiry", 0);
                int feature1 = json.optInt("feature1", 0);
                int feature2 = json.optInt("feature2", 0);
                saveActivationState(true, exp, toggleExpiry, feature1, feature2);
                msg = "\u2705 Sdk Activated Successfully" +
                        (exp.isEmpty() ? "" : " (Expiry: " + exp + ")");
                Log.i(TAG, "Key verified via panel: " + userkey);
            } else {
                setHiddenStatus("offline");
                String reason = json.optString("reason", "Unknown error");
                msg = "\u274c ACTIVATE Failed: " + reason;
            }
            return msg;
        } catch (Exception e) {
            setHiddenStatus("offline");
            msg = "Error: " + (e.getMessage() == null ? e.toString() : e.getMessage());
            logStep("PANEL", "verifyKey EX: " + msg);
            return msg;
        } finally {
            if (conn != null) conn.disconnect();
        }
    }

    private static String readAll(InputStream in) {
        StringBuilder sb = new StringBuilder();
        try {
            java.io.BufferedReader r = new java.io.BufferedReader(
                    new java.io.InputStreamReader(in, "UTF-8"));
            String line;
            while ((line = r.readLine()) != null) sb.append(line).append('\n');
            r.close();
        } catch (Exception ignored) {
        }
        return sb.toString();
    }

    private static void setHiddenStatus(String status) {
        try {
            serverOnline = "online".equalsIgnoreCase(status);
            Context ctx = appContext;
            if (ctx != null) {
                ctx.getSharedPreferences(PREFERENCE_NAME, Context.MODE_PRIVATE)
                        .edit().putString(KEY_SERVER_STATUS, status).apply();
            }
        } catch (Exception ignored) {
        }
    }

    private static boolean isServerOnline() {
        if (serverOnline) {
            return true;
        }
        // Fall back to the persisted server status so any freshly started
        // process (SDK server / vbox process) still treats a previously-online
        // server as online. Otherwise the SDK rejects game launch after a
        // relaunch until app data is cleared.
        try {
            Context ctx = appContext;
            if (ctx == null) {
                return true;
            }
            String saved = ctx.getSharedPreferences(PREFERENCE_NAME, Context.MODE_PRIVATE)
                    .getString(KEY_SERVER_STATUS, "online");
            return saved == null || "online".equalsIgnoreCase(saved);
        } catch (Exception ignored) {
            return false;
        }
    }

    public static void ismsg(String text) {
        if (text == null) {
            return;
        }
        final Context ctx = appContext;
        if (ctx == null) {
            return;
        }
        Handler handler = new Handler(Looper.getMainLooper());
        handler.post(new Runnable() {
            @Override
            public void run() {
                try {
                    Toast.makeText(ctx, text, Toast.LENGTH_LONG).show();
                } catch (Exception ignored) {
                }
            }
        });
    }

    private static String deviceBinding(Context ctx) {
        try {
            String aid = Settings.Secure.getString(ctx.getContentResolver(), Settings.Secure.ANDROID_ID);
            if (aid == null) {
                aid = "";
            }
            String pkg = ctx.getPackageName() != null ? ctx.getPackageName() : "";
            return aid + "|" + pkg;
        } catch (Exception ignored) {
            String pkg = ctx != null && ctx.getPackageName() != null ? ctx.getPackageName() : "";
            return "|" + pkg;
        }
    }

    private static byte[] hmacKey(Context ctx) {
        String seed = SIG_SECRET + "|" + deviceBinding(ctx);
        try {
            return MessageDigest.getInstance("SHA-256").digest(seed.getBytes("UTF-8"));
        } catch (Exception e) {
            return seed.getBytes();
        }
    }

    private static String computeSig(byte[] key, String data) {
        try {
            Mac mac = Mac.getInstance("HmacSHA256");
            mac.init(new SecretKeySpec(key, "HmacSHA256"));
            return Base64.encodeToString(mac.doFinal(data.getBytes("UTF-8")), Base64.NO_WRAP);
        } catch (Exception e) {
            return "";
        }
    }

    private static long expiryToEpoch(String expiry) {
        if (expiry == null || expiry.isEmpty()) {
            return 0L;
        }
        try {
            java.util.Date d = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US).parse(expiry);
            return d != null ? d.getTime() : 0L;
        } catch (Exception ignored) {
            return 0L;
        }
    }

    public static void saveActivationState(boolean activated, String expiry,
                                           int toggleExpiry, int feature1, int feature2) {
        try {
            Context ctx = appContext;
            if (ctx == null) {
                return;
            }
            JSONObject obj = new JSONObject();
            obj.put("a", activated);
            obj.put("e", expiry != null ? expiry : "");
            obj.put("ee", expiryToEpoch(expiry));
            obj.put("it", System.currentTimeMillis());
            obj.put("te", toggleExpiry);
            obj.put("f1", feature1);
            obj.put("f2", feature2);
            String dataStr = obj.toString();
            ctx.getSharedPreferences(PREFERENCE_NAME, Context.MODE_PRIVATE)
                    .edit()
                    .putString(KEY_BLOB, Base64.encodeToString(dataStr.getBytes("UTF-8"), Base64.NO_WRAP))
                    .putString(KEY_SIG, computeSig(hmacKey(ctx), dataStr))
                    .remove(LEGACY_ACTIVATED)
                    .remove(LEGACY_EXPIRY)
                    .apply();
        } catch (Exception ignored) {
        }
    }

    private static JSONObject loadVerifiedState() {
        try {
            Context ctx = appContext;
            if (ctx == null) {
                return null;
            }
            android.content.SharedPreferences sp =
                    ctx.getSharedPreferences(PREFERENCE_NAME, Context.MODE_PRIVATE);
            String blob = sp.getString(KEY_BLOB, null);
            String sig = sp.getString(KEY_SIG, null);
            if (blob == null || sig == null) {
                migrateLegacy(sp);
                blob = sp.getString(KEY_BLOB, null);
                sig = sp.getString(KEY_SIG, null);
                if (blob == null || sig == null) {
                    return null;
                }
            }
            String dataStr = new String(Base64.decode(blob, Base64.NO_WRAP), "UTF-8");
            String expected = computeSig(hmacKey(ctx), dataStr);
            if (!MessageDigest.isEqual(sig.getBytes("UTF-8"), expected.getBytes("UTF-8"))) {
                msg = "\u26a0\ufe0f Tampered licence detected";
                Log.e(TAG, "Tampered licence data detected (HMAC mismatch)");
                return null;
            }
            return new JSONObject(dataStr);
        } catch (Exception ignored) {
            return null;
        }
    }

    private static void migrateLegacy(android.content.SharedPreferences sp) {
        try {
            if (!sp.contains(LEGACY_ACTIVATED)) {
                return;
            }
            boolean legacyActivated = sp.getBoolean(LEGACY_ACTIVATED, false);
            String legacyExpiry = sp.getString(LEGACY_EXPIRY, "");
            saveActivationState(legacyActivated, legacyExpiry, 0, 0, 0);
        } catch (Exception ignored) {
        }
    }

    public static boolean getActivatedSdk() {
        if (!isServerOnline()) {
            msg = "Server Offline";
            return false;
        }
        JSONObject st = loadVerifiedState();
        if (st == null) {
            if ("Ready".equals(msg)) {
                msg = "SDK Not Activated";
            }
            return false;
        }
        if (!st.optBoolean("a", false)) {
            msg = "SDK Not Activated";
            return false;
        }
        long epoch = st.optLong("ee", 0L);
        if (epoch <= 0L) {
            msg = "Licence Valid (No Expiry)";
            return true;
        }
        long now = System.currentTimeMillis();
        if (now < epoch) {
            long days = (epoch - now) / (1000L * 60L * 60L * 24L);
            msg = "Licence Valid (" + days + " days remaining)";
            return true;
        }
        saveActivationState(false, st.optString("e"), st.optInt("te", 0), st.optInt("f1", 0), st.optInt("f2", 0));
        msg = "\u26a0\ufe0f LICENCE EXPIRED on " + st.optString("e");
        Log.d(TAG, "Licence expired on " + st.optString("e"));
        return false;
    }

    private static boolean isClean() {
        // Lightweight hook-detection: looks for known hooking framework
        // packages in the installed list. If none are found the environment is
        // considered clean without blocking the user's own usage.
        try {
            Context ctx = appContext;
            if (ctx == null) {
                return true;
            }
            String[] markers = {
                    "de.robv.android.xposed",
                    "io.github.lsposed.lsparanoid",
                    "com.saurik.substrate",
                    "com.swift.sandhook",
                    "piper.hook"
            };
            PackageManager pm = ctx.getPackageManager();
            for (String m : markers) {
                try {
                    pm.getPackageInfo(m, 0);
                } catch (Exception e) {
                    continue;
                }
                return false;
            }
            return true;
        } catch (Exception ignored) {
            return true;
        }
    }

    private static String threatName() {
        return "hook tool";
    }

    private static void showPopup() {
        try {
            nk.ismsg(msg);
        } catch (Exception ignored) {
        }
    }

    public static boolean isSystemApp() {
        if (!isClean()) {
            msg = "\u274c Security Threat Detected";
            Log.e(TAG, "Access blocked, hook tool detected: " + threatName());
            try {
                showPopup();
            } catch (Exception ignored) {
            }
            return false;
        }
        if (!isServerOnline()) {
            msg = "\u274c Server Offline - Functions Blocked";
            Log.d(TAG, "Access blocked: server offline");
            try {
                showPopup();
            } catch (Exception ignored) {
            }
            return false;
        }
        boolean isActivated = getActivatedSdk();
        if (!isActivated) {
            try {
                showPopup();
            } catch (Exception ignored) {
            }
            return false;
        }
        msg = "\u2705 Server Online & Licence Valid";
        return true;
    }

    public static String checkExpiryManually() {
        JSONObject st = loadVerifiedState();
        if (st == null) {
            return "No licence data";
        }
        long epoch = st.optLong("ee", 0L);
        if (epoch <= 0L) {
            return "Valid (No expiry)";
        }
        long now = System.currentTimeMillis();
        if (now < epoch) {
            long remaining = epoch - now;
            long days = remaining / (1000L * 60L * 60L * 24L);
            long hours = (remaining % (1000L * 60L * 60L * 24L)) / (1000L * 60L * 60L);
            return "Valid for " + days + "d " + hours + "h";
        }
        return "EXPIRED " + ((now - epoch) / (1000L * 60L * 60L * 24L)) + " days ago";
    }

    public static void loadSavedStatus() {
        try {
            Context ctx = appContext;
            if (ctx == null) {
                return;
            }
            String savedStatus = ctx.getSharedPreferences(PREFERENCE_NAME, Context.MODE_PRIVATE)
                    .getString(KEY_SERVER_STATUS, "online");
            syncServerStatus(savedStatus);
            getActivatedSdk();
        } catch (Exception ignored) {
        }
    }

    public static String diagNative() {
        StringBuilder sb = new StringBuilder();
        try {
            Class<?> mn = Class.forName("top.bienvenido.mundo.common.initialize.MNative");
            java.lang.reflect.Method ioctl = mn.getMethod("ioctl", int.class, Object.class);
            Object before = ioctl.invoke(null, 62427, null);
            sb.append("prepared_before=").append(before).append('\n');
            Object prep = ioctl.invoke(null, 62426, "0L6MV386HBC6BQRV");
            sb.append("prepare_ioctl=").append(prep).append('\n');
            Object after = ioctl.invoke(null, 62427, null);
            sb.append("prepared_after=").append(after).append('\n');
        } catch (Throwable t) {
            sb.append("err=").append(t);
        }
        Log.e("NK_DIAG", sb.toString());
        return sb.toString();
    }

    public static void installCrashDump() {
        try {
            Thread.setDefaultUncaughtExceptionHandler((thread, throwable) -> {
                StringWriter sw = new StringWriter();
                PrintWriter pw = new PrintWriter(sw);
                throwable.printStackTrace(pw);
                String dump = sw.toString();
                Log.e("NK_CRASH", dump);
                try {
                    Context ctx = appContext;
                    File dir = ctx != null ? ctx.getFilesDir() : new File("/data/data/net_62v");
                    if (dir != null && !dir.exists()) dir.mkdirs();
                    File f = new File(dir, "nk_crash.txt");
                    FileWriter w = new FileWriter(f, true);
                    w.write(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US).format(new Date()) + "\n" + dump + "\n\n");
                    w.close();
                    Toast.makeText(ctx, "SDK crashed! See /nk_crash.txt\n" + throwable.getMessage(), Toast.LENGTH_LONG).show();
                } catch (Throwable ignored) {
                }
                Thread.UncaughtExceptionHandler old = Thread.getDefaultUncaughtExceptionHandler();
                if (old != null) old.uncaughtException(thread, throwable);
            });
        } catch (Throwable ignored) {
        }
    }

    public static void logStep(String tag, String step) {
        Log.e("NK_TRACE_" + tag, step);
    }
}