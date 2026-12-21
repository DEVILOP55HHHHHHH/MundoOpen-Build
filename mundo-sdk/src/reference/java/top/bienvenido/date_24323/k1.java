/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import java.lang.invoke.LambdaMetafactory;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import top.bienvenido.date_24323.b3;
import top.bienvenido.date_24323.e5;
import top.bienvenido.date_24323.f4;
import top.bienvenido.date_24323.n9;
import top.bienvenido.date_24323.p0;
import top.bienvenido.date_24323.ym17_;

public final class k1 {
    public static final k1 ym0_ = new k1();
    public static n9 ym2_ = new n9(0);

    public static final PackageInfo ym0_(String string, p0 p02) {
        return p02.ym5_(string, 1);
    }

    public static final PackageInfo ym0_(String string, PackageManager packageManager) {
        return packageManager.getPackageInfo(string, 513);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void ym0_() {
        try {
            block12: {
                this = f4.ym2_;
                var1_1 = f4.ym5_;
                if (!f4.ym15_) break block12;
                v0 = (PackageInfo)e5.ym8_ziweiym9_piyanym10_.ym0_((Function1)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, ym0_(java.lang.String top.bienvenido.date_24323.p0 ), (Ltop/bienvenido/date_24323/p0;)Landroid/content/pm/PackageInfo;)((String)this));
                ** GOTO lbl14
            }
            v1 = this;
        }
        catch (Exception v2) {
            return;
        }
        v0 = (PackageInfo)b3.ym0_((Function1)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, ym0_(java.lang.String android.content.pm.PackageManager ), (Landroid/content/pm/PackageManager;)Landroid/content/pm/PackageInfo;)((String)v1));
lbl14:
        // 2 sources

        this = v0;
        if (this == null) return;
        this = this.activities;
        if (this.activities == null) return;
        v3 = this;
        v4 = this;
        var2_2 = v5;
        v5 = new n9(this.length);
        var3_3 = v3[0].applicationInfo;
        ym17_.ym0_(var3_3);
        var5_5 = v4.length;
        for (var4_4 = 0; var4_4 < var5_5; ++var4_4) {
            var6_6 = this[var4_4];
            {
                if (!Intrinsics.areEqual((Object)var6_6.processName, (Object)var1_1) && (var6_6.flags & 1) == 0) continue;
                v6 = var2_2;
                v7 = var6_6;
                var7_7 = var6_6.name.hashCode();
                v7.applicationInfo = var3_3;
                v7.enabled = true;
                v8 = var7_7;
            }
            {
                v6.ym0_(v8, var6_6);
            }
        }
        {
            k1.ym2_ = var2_2;
            return;
        }
    }
}

