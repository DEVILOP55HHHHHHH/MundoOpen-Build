/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.content.Intent;
import java.lang.invoke.LambdaMetafactory;
import java.lang.reflect.Method;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import top.bienvenido.date_24323.b3;
import top.bienvenido.date_24323.d2;
import top.bienvenido.date_24323.e4;
import top.bienvenido.date_24323.f0;
import top.bienvenido.date_24323.f4;
import top.bienvenido.mundo.blockade.sm.ym0_;

public final class ym67_bym68_
extends ym0_ {
    public static final int ym0_(Intent intent, f0 f02) {
        return f02.ym5_(intent, f4.ym12_);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public final Object ym0_(Object var1_1, Method var2_2, Object[] var3_3) {
        try {
            if (f4.ym0_ == false) return super.ym0_(var1_1, var2_2, var3_3);
            var4_4 = (Intent)d2.ym0_(var3_3, Intent.class);
            if (var4_4 == null) return super.ym0_(var1_1, var2_2, var3_3);
        }
        catch (Exception v0) {
            return super.ym0_(var1_1, var2_2, var3_3);
        }
        {
            var5_6 /* !! */  = var4_4.getComponent();
        }
        {
            if (var5_6 /* !! */  != null && (var5_6 /* !! */  = var5_6 /* !! */ .getPackageName()) != null) ** GOTO lbl11
        }
        {
            var5_6 /* !! */  = var4_4.getPackage();
lbl11:
            // 2 sources

            if (Intrinsics.areEqual((Object)var5_6 /* !! */ , (Object)b3.ym2_) != false) return super.ym0_(var1_1, var2_2, var3_3);
            var4_5 = (var4_4 = (Integer)e4.ym8_ziweiym9_piyanym10_.ym0_((Function1)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, ym0_(android.content.Intent top.bienvenido.date_24323.f0 ), (Ltop/bienvenido/date_24323/f0;)Ljava/lang/Integer;)((Intent)var4_4))) != null ? var4_4.intValue() : -1;
        }
        {
            if (var4_5 < 0) return super.ym0_(var1_1, var2_2, var3_3);
            return var4_5;
        }
    }
}

