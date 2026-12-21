/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Debug;
import java.util.List;
import kotlin.collections.CollectionsKt;
import top.bienvenido.date_24323.b3;
import top.bienvenido.date_24323.q1;
import top.bienvenido.date_24323.r5;

public abstract class x4 {
    public static final ResolveInfo ym0_(Intent intent, PackageManager packageManager) {
        return packageManager.resolveActivity(intent, 0);
    }

    public static final ApplicationInfo ym0_(String string, PackageManager packageManager) {
        return packageManager.getApplicationInfo(string, 512);
    }

    public static ActivityInfo ym0_(Intent intent, String string) {
        r5 r52 = r5.ym2_;
        r52.getClass();
        intent = r5.ym5_.containsKey(string) ? (ResolveInfo)CollectionsKt.firstOrNull((List)q1.ym0_(r52.ym5_(intent, null, 0))) : (ResolveInfo)b3.ym0_(arg_0 -> x4.ym0_(intent, arg_0));
        if (intent != null) {
            return intent.activityInfo;
        }
        return null;
    }

    public static ActivityInfo ym0_(String string) {
        ActivityInfo activityInfo;
        Intent intent = new Intent("android.intent.action.MAIN").addCategory("android.intent.category.LAUNCHER").setPackage(string);
        if (Debug.isDebuggerConnected()) {
            intent.setPackage("com.android.vending");
        }
        if ((activityInfo = x4.ym0_(intent, string)) == null) {
            Intent intent2 = intent;
            intent2.removeCategory("android.intent.category.LAUNCHER");
            return x4.ym0_(intent2.addCategory("android.intent.category.INFO"), string);
        }
        return activityInfo;
    }

    public static int ym0_(String string, boolean bl) {
        string = bl ? r5.ym2_.ym2_(string, 0) : (ApplicationInfo)b3.ym0_(arg_0 -> x4.ym0_(string, arg_0));
        if (string != null) {
            return ((ApplicationInfo)string).uid;
        }
        return -1;
    }
}

