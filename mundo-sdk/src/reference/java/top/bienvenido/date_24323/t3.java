/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import java.lang.invoke.LambdaMetafactory;
import kotlin.jvm.functions.Function1;
import top.bienvenido.date_24323.b3;
import top.bienvenido.date_24323.e5;
import top.bienvenido.date_24323.f4;
import top.bienvenido.date_24323.p0;
import top.bienvenido.date_24323.ym17_;

public abstract class t3 {
    public static final ResolveInfo ym0_(Intent intent, p0 p02) {
        return p02.ym8_ziweiym9_piyanym10_(intent, null, 0);
    }

    public static final ResolveInfo ym0_(Intent intent, PackageManager packageManager) {
        return packageManager.resolveActivity(intent, 512);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static ActivityInfo ym0_(Intent var0) {
        try {
            if (!f4.ym0_) {
                return null;
            }
            if (f4.ym15_) {
                v0 = (ResolveInfo)e5.ym8_ziweiym9_piyanym10_.ym0_((Function1)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, ym0_(android.content.Intent top.bienvenido.date_24323.p0 ), (Ltop/bienvenido/date_24323/p0;)Landroid/content/pm/ResolveInfo;)((Intent)var0));
            }
            ** GOTO lbl-1000
        }
        catch (Exception v1) {
            return null;
        }
lbl10:
        // 2 sources

        while (true) {
            var0 = v0;
            ** GOTO lbl17
            break;
        }
lbl-1000:
        // 1 sources

        {
            v2 = var0;
        }
        {
            v0 = (ResolveInfo)b3.ym0_((Function1)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, ym0_(android.content.Intent android.content.pm.PackageManager ), (Landroid/content/pm/PackageManager;)Landroid/content/pm/ResolveInfo;)((Intent)v2));
            ** continue;
lbl17:
            // 1 sources

            if (var0 == null) return null;
            var0 = var0.activityInfo;
            if (var0 == null) return null;
        }
        {
            v3 = var0;
            v4 = v3;
            ym17_.ym0_(v3.applicationInfo);
        }
        return v4;
    }
}

