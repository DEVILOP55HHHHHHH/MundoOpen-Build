/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.content.Intent;
import java.lang.invoke.LambdaMetafactory;
import java.lang.reflect.Method;
import kotlin.jvm.functions.Function1;
import top.bienvenido.date_24323.d2;
import top.bienvenido.date_24323.f4;
import top.bienvenido.date_24323.l6;
import top.bienvenido.date_24323.q1;
import top.bienvenido.date_24323.s0;
import top.bienvenido.date_24323.ym4_;
import top.bienvenido.mundo.blockade.sm.ym0_;

public final class z0
extends ym0_ {
    public static final z0 ym2_ = new z0();

    public static final Intent ym0_(int n10, Intent intent, s0 s02) {
        return s02.ym0_((long)f4.ym1_ & 0xFFFFFFFFL | (long)n10 << 32 & 0xFFFFFFFF00000000L, intent);
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public final Object ym0_(Object var1_1, Method var2_2, Object[] var3_3) {
        block21: {
            var4_4 = (Intent[])d2.ym0_(var3_3, Intent[].class);
            if (!f4.ym0_ || var4_4 == null) break block21;
            v0 = var4_4;
            var5_5 = (Integer)var3_3[0];
            var7_7 = v0.length;
            for (var6_6 = 0; var6_6 < var7_7; ++var6_6) {
                block23: {
                    block22: {
                        try {
                            var8_8 = var4_4[var6_6];
                            if (var5_5 == 1 || var5_5 == 2 || var5_5 == 4 || var5_5 == 5) break block22;
                            var9_9 = null;
                            break block23;
                        }
                        catch (Exception v1) {}
                    }
                    var9_9 = (Intent)l6.ym8_ziweiym9_piyanym10_.ym0_((Function1)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, ym0_(int android.content.Intent top.bienvenido.date_24323.s0 ), (Ltop/bienvenido/date_24323/s0;)Landroid/content/Intent;)((int)var5_5, (Intent)var8_8));
                }
                v2 = var9_9;
                v3 = var3_3;
                var10_11 = var3_3.length - 3;
                var11_12 = v3[var10_11];
                if (v2 == null) ** GOTO lbl38
                var4_4[var6_6] = var9_9;
                if (!(var11_12 instanceof Integer)) continue;
                v4 = var3_3;
                v5 = var10_11;
                v6 = ((Number)var11_12).intValue();
                v4[v5] = v6 & -67108865 | 0x3000000;
                continue;
lbl38:
                // 1 sources

                if (!ym4_.ym7_) continue;
                if (!(var11_12 instanceof Integer)) continue;
                var9_10 = ((Number)var11_12).intValue();
                if (q1.ym0_(var9_10, 0x20000000)) continue;
                if (!q1.ym0_(var9_10, 0x2000000)) continue;
                if (var8_8.getComponent() != null) continue;
                if (var8_8.getPackage() != null) continue;
                v7 = var3_3;
                v8 = var10_11;
                v9 = ((Number)var11_12).intValue();
                v7[v8] = v9 & -33554433 | 0x5000000;
                continue;
                break;
            }
        }
        return super.ym0_(var1_1, var2_2, var3_3);
    }
}

