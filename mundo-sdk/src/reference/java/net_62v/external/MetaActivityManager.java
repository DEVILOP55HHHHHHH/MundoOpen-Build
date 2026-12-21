/*
 * Decompiled with CFR 0.152.
 */
package net_62v.external;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import java.util.List;
import top.bienvenido.date_24323.e4;
import top.bienvenido.date_24323.e5;
import top.bienvenido.date_24323.f0;
import top.bienvenido.date_24323.l6;
import top.bienvenido.date_24323.p0;
import top.bienvenido.date_24323.r1;
import top.bienvenido.date_24323.s0;
import top.bienvenido.date_24323.x5;
import top.bienvenido.mundo.manifest.MundoSplashLauncher;

public final class MetaActivityManager {
    public static void launchAppWithSplash(Context context, String string) {
        MetaActivityManager.launchAppWithSplash(context, string, "0");
    }

    public static void launchAppWithSplash(Context context, String string, String string2) {
        if ((string = MetaActivityManager.obtainSplashLaunchIntent(string2, string, context)) != null) {
            string.addFlags(0x10000000);
            context.startActivity((Intent)string);
            return;
        }
    }

    public static Intent obtainSplashLaunchIntent(String string, Context context) {
        return MetaActivityManager.obtainSplashLaunchIntent("0", string, context);
    }

    public static void launchApp(String string) {
        MetaActivityManager.launchApp("0", string);
    }

    public static void launchActivityExistingAppProcess(String string) {
        MetaActivityManager.launchActivityExistingAppProcess(string, "0");
    }

    public static void launchActivityExistingAppProcess(String string, String string2) {
        ((s0)l6.ym8_ziweiym9_piyanym10_.ym0_()).ym1_(string, string2);
    }

    public static void initialize(Context context) {
        r1.ym0_ = context;
        x5.ym0_();
    }

    public static boolean isAppRunning(String string) {
        return MetaActivityManager.isAppRunning(string, "0");
    }

    public static boolean isAppRunning(String string, String string2) {
        return ((f0)e4.ym8_ziweiym9_piyanym10_.ym0_()).ym15_(string, string2);
    }

    public static void launchExistingApp(String string, String string2) {
        ((s0)l6.ym8_ziweiym9_piyanym10_.ym0_()).ym1_(string, string2);
    }

    public static boolean isAppRunning(String string, int n10) {
        return MetaActivityManager.isAppRunning(string, String.valueOf(n10));
    }

    public static void killAllApps() {
        ((f0)e4.ym8_ziweiym9_piyanym10_.ym0_()).ym12_((String)null, (String)null);
    }

    public static void launchApp(int n10, String string) {
        MetaActivityManager.launchApp(String.valueOf(n10), string);
    }

    public static void launchApp(String string, String string2) {
        ((s0)l6.ym8_ziweiym9_piyanym10_.ym0_()).ym1_(string2, string);
    }

    public static Intent obtainSplashLaunchIntent(int n10, String string, Context context) {
        return MetaActivityManager.obtainSplashLaunchIntent(String.valueOf(n10), string, context);
    }

    public static Intent obtainSplashLaunchIntent(String string, String string2, Context context) {
        if (!((p0)e5.ym8_ziweiym9_piyanym10_.ym0_()).ym8_ziweiym9_piyanym10_(string2)) {
            MetaActivityManager.launchApp(string, string2);
            return null;
        }
        if (((s0)l6.ym8_ziweiym9_piyanym10_.ym0_()).ym2_(string2, string)) {
            return null;
        }
        Intent intent = new Intent(context, MundoSplashLauncher.class);
        intent.putExtra("mundo_base_string", string2);
        intent.putExtra("mundo_base_bundle", string);
        return intent;
    }

    public static void launchIntent(Intent intent) {
        MetaActivityManager.launchIntent(intent, "0");
    }

    public static void launchIntent(Intent intent, int n10) {
        MetaActivityManager.launchIntent(intent, String.valueOf(n10));
    }

    public static void launchIntent(Intent intent, String string) {
        ((s0)l6.ym8_ziweiym9_piyanym10_.ym0_()).ym0_(intent, string);
    }

    public static void startService(Intent intent, String string) {
        ((f0)e4.ym8_ziweiym9_piyanym10_.ym0_()).ym8_ziweiym9_piyanym10_(intent, string);
    }

    public static void startService(Intent intent, int n10) {
        MetaActivityManager.startService(intent, String.valueOf(n10));
    }

    public static void killAppByPkg(String string) {
        ((f0)e4.ym8_ziweiym9_piyanym10_.ym0_()).ym12_(string, null);
    }

    public static int broadcastIntentAsUser(Intent intent, String string) {
        return ((f0)e4.ym8_ziweiym9_piyanym10_.ym0_()).ym2_(intent, string);
    }

    public static int broadcastIntentAsUser(Intent intent, int n10) {
        return MetaActivityManager.broadcastIntentAsUser(intent, String.valueOf(n10));
    }

    public static void killAppByPkg(String string, String string2) {
        ((f0)e4.ym8_ziweiym9_piyanym10_.ym0_()).ym12_(string2, string);
    }

    public static void killAppByPkg(int n10, String string) {
        MetaActivityManager.killAppByPkg(String.valueOf(n10), string);
    }

    public static void acquirePreloadNextProcess() {
        ((f0)e4.ym8_ziweiym9_piyanym10_.ym0_()).ym12_();
    }

    public static List<ActivityManager.RunningAppProcessInfo> getRunningProcessInfo(String string) {
        return ((f0)e4.ym8_ziweiym9_piyanym10_.ym0_()).ym15_(0);
    }

    public static void finishApplicationActivity(String string, String string2) {
        ((s0)l6.ym8_ziweiym9_piyanym10_.ym0_()).ym8_ziweiym9_piyanym10_(string, string2);
    }

    public static String[] getRunningAppInfoByPid(int n10) {
        return ((f0)e4.ym8_ziweiym9_piyanym10_.ym0_()).ym12_(n10);
    }

    public static void setAppProxyUri(String string) {
        ((f0)e4.ym8_ziweiym9_piyanym10_.ym0_()).ym18_5ym19_(string);
    }

    public static void setAppProxyUri(String string, String string2, String string3) {
        ((f0)e4.ym8_ziweiym9_piyanym10_.ym0_()).ym0_(string, string2, string3);
    }
}

