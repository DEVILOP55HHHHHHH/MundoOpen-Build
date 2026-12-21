/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.os.Parcelable;
import java.lang.reflect.Field;
import kotlin.jvm.functions.Function1;
import top.bienvenido.date_24323.ca;
import top.bienvenido.date_24323.m4;
import top.bienvenido.date_24323.r2;
import top.bienvenido.date_24323.s2;
import top.bienvenido.date_24323.u2;

public abstract class l4 {
    /*
     * Unable to fully structure code
     */
    public static void ym0_(Class var0, Function1 var1_1) {
        block9: {
            block8: {
                var0 = var0.getDeclaredField("CREATOR");
                var0.setAccessible(true);
                if ((var0.getModifiers() & 8) != 0) break block8;
                if (!var0.getType().isPrimitive()) ** GOTO lbl13
            }
            var2_2 = v0;
            v0 = new r2((Field)var0);
            break block9;
lbl13:
            // 1 sources

            var2_3 = ca.ym0_.objectFieldOffset((Field)var0);
            var0 = v1;
            try {
                v1 = new s2(var2_3);
                var2_2 = var0;
            }
            catch (Exception v2) {
                var2_2 = u2.ym0_;
            }
        }
        var0 = v3;
        v3 = new m4((Parcelable.Creator)var2_2.ym0_(null), var1_1);
        var2_2.ym0_((Object)null, var0);
    }
}

