/*
 * Decompiled with CFR 0.152.
 */
package net_62v.external;

import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.ResolveInfo;
import java.util.Arrays;
import java.util.List;
import top.bienvenido.date_24323.e5;
import top.bienvenido.date_24323.p0;

public final class MetaPackageManager {
    @Deprecated
    public static void deleteAppCache(String string) {
    }

    @Deprecated
    public static void deleteAllAppCache() {
    }

    public static List<String> getInstalledInnerApps() {
        return ((p0)e5.ym8_ziweiym9_piyanym10_.ym0_()).ym2_();
    }

    public static List<PackageInfo> getInstalledPackageInfos() {
        return ((p0)e5.ym8_ziweiym9_piyanym10_.ym0_()).ym5_(0);
    }

    public static List<ApplicationInfo> getInstalledApplicationInfos() {
        return ((p0)e5.ym8_ziweiym9_piyanym10_.ym0_()).ym8_ziweiym9_piyanym10_(0);
    }

    public static boolean isAppInstalledAsInternal(String string) {
        return ((p0)e5.ym8_ziweiym9_piyanym10_.ym0_()).ym12_(string);
    }

    public static ActivityInfo resolveIntentActivity(Intent intent) {
        intent = ((p0)e5.ym8_ziweiym9_piyanym10_.ym0_()).ym8_ziweiym9_piyanym10_(intent, null, 0);
        if (intent != null) {
            return intent.activityInfo;
        }
        return null;
    }

    public static boolean isInnerAppInstalled(String string) {
        return ((p0)e5.ym8_ziweiym9_piyanym10_.ym0_()).ym23_(string);
    }

    public static void waitForBackgroundScanner() {
        ((p0)e5.ym8_ziweiym9_piyanym10_.ym0_()).ym1_();
    }

    public static void uninstallAppFully(String string) {
        ((p0)e5.ym8_ziweiym9_piyanym10_.ym0_()).ym5_(string, null);
    }

    public static PackageInfo getPackageInfo(String string) {
        return ((p0)e5.ym8_ziweiym9_piyanym10_.ym0_()).ym5_(string, 0);
    }

    public static ApplicationInfo getApplicationInfo(String string) {
        return ((p0)e5.ym8_ziweiym9_piyanym10_.ym0_()).ym2_(string, 0);
    }

    public static ActivityInfo getReceiverInfo(ComponentName componentName) {
        return ((p0)e5.ym8_ziweiym9_piyanym10_.ym0_()).ym12_(componentName);
    }

    public static void acquireObtainAppSplash() {
        ((p0)e5.ym8_ziweiym9_piyanym10_.ym0_()).ym2_(0);
    }

    public static void acquireReleaseAppSplash() {
        ((p0)e5.ym8_ziweiym9_piyanym10_.ym0_()).ym2_(1);
    }

    public static boolean isAppSplashExists(String string) {
        return ((p0)e5.ym8_ziweiym9_piyanym10_.ym0_()).ym8_ziweiym9_piyanym10_(string);
    }

    public static PackageInfo getInnerAppPackageInfo(String string, int n10) {
        return ((p0)e5.ym8_ziweiym9_piyanym10_.ym0_()).ym5_(string, n10);
    }

    public static Intent getLaunchIntentForPackage(Intent object) {
        ComponentName componentName;
        if ((object = MetaPackageManager.resolveIntentActivity(object)) == null) {
            return null;
        }
        Intent intent = new Intent();
        ComponentName componentName2 = componentName;
        Intent intent2 = object;
        object = intent2.packageName;
        componentName = new ComponentName((String)object, intent2.name);
        intent.setComponent(componentName2);
        intent.setAction("android.intent.action.MAIN");
        return intent;
    }

    public static String[] getInstalledUserName(String string) {
        return ((p0)e5.ym8_ziweiym9_piyanym10_.ym0_()).ym1_(string);
    }

    public static void createEmptyUser(String string, String string2) {
        ((p0)e5.ym8_ziweiym9_piyanym10_.ym0_()).ym20_(string, string2);
    }

    /*
     * Exception decompiling
     */
    public static int[] getInstalledUserId(String var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Back jump on a try block [egrp 7[TRYBLOCK] [7 : 101->109)] java.lang.Exception
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.insertExceptionBlocks(Op02WithProcessedDataAndRefs.java:2283)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:415)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    public static void createEmptyUserById(String string) {
        int[] nArray = MetaPackageManager.getInstalledUserId(string);
        int n10 = 0;
        while (true) {
            if (Arrays.binarySearch(nArray, n10) < 0) break;
            ++n10;
            continue;
            break;
        }
        try {
            MetaPackageManager.createEmptyUser(string, String.valueOf(n10));
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    public static void createEmptyUser(String string, int n10) {
        block3: {
            try {
                if (Arrays.binarySearch(MetaPackageManager.getInstalledUserId(string), n10) >= 0) break block3;
            }
            catch (Exception exception) {}
            MetaPackageManager.createEmptyUser(string, String.valueOf(n10));
            return;
        }
    }

    public static void cleanPackageDataAsUser(String string, String string2) {
        ((p0)e5.ym8_ziweiym9_piyanym10_.ym0_()).ym5_(string, string2);
    }

    public static void cleanPackageDataAsUser(String string, int n10) {
        ((p0)e5.ym8_ziweiym9_piyanym10_.ym0_()).ym5_(string, String.valueOf(n10));
    }

    public static List<ResolveInfo> queryIntentActivities(Intent intent, String string, int n10) {
        return ((p0)e5.ym8_ziweiym9_piyanym10_.ym0_()).ym5_(intent, string, n10);
    }

    public static List<ResolveInfo> queryIntentReceivers(Intent intent, String string, int n10) {
        return ((p0)e5.ym8_ziweiym9_piyanym10_.ym0_()).ym0_(intent, string, n10);
    }

    public static List<ResolveInfo> queryIntentProviders(Intent intent, String string, int n10) {
        return ((p0)e5.ym8_ziweiym9_piyanym10_.ym0_()).ym15_(intent, string, n10);
    }

    public static List<ResolveInfo> queryIntentServices(Intent intent, String string, int n10) {
        return ((p0)e5.ym8_ziweiym9_piyanym10_.ym0_()).ym2_(intent, string, n10);
    }

    public static ActivityInfo resolveActivityInfo(Intent intent) {
        intent = ((p0)e5.ym8_ziweiym9_piyanym10_.ym0_()).ym8_ziweiym9_piyanym10_(intent, null, 131072);
        if (intent != null) {
            return intent.activityInfo;
        }
        return null;
    }

    public static ActivityInfo resolveActivityInfo(ComponentName componentName) {
        return ((p0)e5.ym8_ziweiym9_piyanym10_.ym0_()).ym2_(componentName);
    }

    public static Intent getLaunchIntent(String string) {
        Intent intent;
        Intent intent2;
        Intent intent3 = intent2 = intent;
        intent3("android.intent.action.MAIN");
        intent3.addCategory("android.intent.category.INFO");
        intent.setPackage(string);
        e5 e52 = e5.ym8_ziweiym9_piyanym10_;
        ResolveInfo resolveInfo = ((p0)e52.ym0_()).ym8_ziweiym9_piyanym10_(intent2, null, 131072);
        if (resolveInfo == null) {
            Intent intent4 = intent2;
            intent4.removeCategory("android.intent.category.INFO");
            intent4.addCategory("android.intent.category.LAUNCHER");
            intent2.setPackage(string);
            resolveInfo = ((p0)e52.ym0_()).ym8_ziweiym9_piyanym10_(intent2, null, 131072);
        }
        if (resolveInfo == null) {
            return null;
        }
        Intent intent5 = intent2;
        intent2.setFlags(0x10000000);
        ActivityInfo activityInfo = resolveInfo.activityInfo;
        string = activityInfo.packageName;
        intent5.setClassName(string, activityInfo.name);
        return intent5;
    }

    public static boolean fixInternalAppAndReinstall(String string) {
        return ((p0)e5.ym8_ziweiym9_piyanym10_.ym0_()).ym2_(string);
    }

    public static void reloadAllApps() {
        ((p0)e5.ym8_ziweiym9_piyanym10_.ym0_()).ym2_((String)null);
    }
}

