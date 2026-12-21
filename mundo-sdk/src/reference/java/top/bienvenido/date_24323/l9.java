/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.util.Singleton;
import top.bienvenido.date_24323.ca;
import top.bienvenido.date_24323.r2;
import top.bienvenido.date_24323.s2;
import top.bienvenido.date_24323.u2;

public abstract class l9 {
    public static final u2 ym0_;

    /*
     * Unable to fully structure code
     */
    static {
        block9: {
            block8: {
                var0 = Singleton.class.getDeclaredField("mInstance");
                var0.setAccessible(true);
                if ((var0.getModifiers() & 8) != 0) break block8;
                if (!var0.getType().isPrimitive()) ** GOTO lbl13
            }
            var1_2 = v0;
            v0 = new r2(var0);
            break block9;
lbl13:
            // 1 sources

            var0_1 = ca.ym0_.objectFieldOffset(var0);
            var2_3 = v1;
            try {
                v1 = new s2(var0_1);
                var1_2 = var2_3;
            }
            catch (Exception v2) {
                var1_2 = u2.ym0_;
            }
        }
        l9.ym0_ = var1_2;
    }
}

