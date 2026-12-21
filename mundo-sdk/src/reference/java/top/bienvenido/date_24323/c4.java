/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import java.lang.invoke.LambdaMetafactory;
import java.lang.reflect.Method;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import top.bienvenido.date_24323.a4;
import top.bienvenido.date_24323.b4;
import top.bienvenido.date_24323.d1;
import top.bienvenido.date_24323.d2;
import top.bienvenido.date_24323.f4;
import top.bienvenido.date_24323.l6;
import top.bienvenido.date_24323.r8;
import top.bienvenido.date_24323.s0;
import top.bienvenido.date_24323.y3;
import top.bienvenido.date_24323.z3;
import top.bienvenido.date_24323.ym24_SMym25_;
import top.bienvenido.date_24323.ym4_;
import top.bienvenido.mundo.blockade.sm.ym0_;

public final class c4
extends ym0_ {
    public static final c4 ym2_ = new c4();

    public static final Intent ym0_(IBinder iBinder, Intent intent, Object[] objectArray, s0 s02) {
        int n10 = f4.ym1_;
        Number number = (Number)d2.ym0_(objectArray, Number.class);
        boolean bl = (number != null ? number.intValue() : -1) >= 0;
        return s02.ym0_(iBinder, intent, n10, bl);
    }

    public final void ym0_(d1 d12) {
        b4 b42;
        a4 a42;
        z3 z32;
        y3 y32;
        d12.ym0_(new int[]{-1528850031, 1188583438, -1938750181, 1002006553, -764358898, -932892417, 1441231458}, d22);
        if (ym4_.ym23_) {
            ym24_SMym25_.ym0_();
        }
        d1 d13 = d12;
        d2 d22 = y32;
        y32 = new y3();
        d13.ym0_.ym0_(1076229154, d22);
        d22 = z32;
        z32 = new z3();
        d13.ym0_.ym0_(-346076689, d22);
        d22 = a42;
        a42 = new a4();
        d13.ym0_.ym0_(1965957592, d22);
        d22 = b42;
        b42 = new b4();
        d13.ym0_.ym0_(1621249213, d22);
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
        block8: {
            if (f4.ym0_ == false) return super.ym0_(var1_1, var2_2, var3_3);
            try {
                var4_4 = var2_2.getParameterTypes();
                var5_7 = Intent.class;
                var7_9 = var3_3.length;
                for (var6_8 = 0; var6_8 < var7_9; ++var6_8) {
                    if (!var5_7.isInstance(var3_3[var6_8])) {
                        continue;
                    }
                    break block8;
                }
            }
            catch (Exception v0) {
                return super.ym0_(var1_1, var2_2, var3_3);
            }
            var6_8 = -1;
        }
        if (var6_8 < 0) return super.ym0_(var1_1, var2_2, var3_3);
        {
            var4_5 = ArraysKt.indexOf((Object[])var4_4, IBinder.class);
            var4_6 = var4_5 >= 0 ? (IBinder)var3_3[var4_5] : null;
        }
        {
            var5_7 = (Intent)var3_3[var6_8];
            var4_6 = (Intent)l6.ym8_ziweiym9_piyanym10_.ym0_((Function1)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, ym0_(android.os.IBinder android.content.Intent java.lang.Object[] top.bienvenido.date_24323.s0 ), (Ltop/bienvenido/date_24323/s0;)Landroid/content/Intent;)((IBinder)var4_6, (Intent)var5_7, (Object[])var3_3));
            if (var4_6 == null) ** GOTO lbl40
        }
        {
            var3_3[var6_8] = var4_6;
            if (ym4_.ym18_5ym19_ == false) return super.ym0_(var1_1, var2_2, var3_3);
            var4_6 = (Bundle)d2.ym0_(var3_3, Bundle.class);
            if (var4_6 == null) return super.ym0_(var1_1, var2_2, var3_3);
        }
        {
            v1 = var4_6;
            v1.remove("android.activity.activityType");
            v1.remove("android.activity.launchTypeBubble");
            v1.remove("android.activity.alwaysOnTop");
            v1.remove("android:activity.remoteTransition");
            v1.remove("android:activity.remoteAnimationAdapter");
            v1.remove("android.activity.dismissKeyguardIfInsecure");
            v1.remove("android:activity.overrideTaskTransition");
            v1.remove("android:activity.lockTaskMode");
            v1.remove("android.activity.launchDisplayId");
            v1.remove("android.activity.launchTaskDisplayAreaToken");
            v1.remove("android.activity.transientLaunch");
            v1.remove("android.activity.launchTaskId");
            v1.remove("android.activity.disableStarting");
            return super.ym0_(var1_1, var2_2, var3_3);
lbl40:
            // 1 sources

            var3_3[var6_8] = r8.ym0_(var5_7);
        }
        return super.ym0_(var1_1, var2_2, var3_3);
    }
}

