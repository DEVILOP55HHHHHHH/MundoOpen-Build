/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import java.lang.reflect.Field;
import top.bienvenido.date_24323.ca;
import top.bienvenido.date_24323.d1;
import top.bienvenido.date_24323.d2;
import top.bienvenido.date_24323.fa;
import top.bienvenido.date_24323.j6;
import top.bienvenido.date_24323.r2;
import top.bienvenido.date_24323.s2;
import top.bienvenido.date_24323.u2;
import top.bienvenido.date_24323.u4;

public abstract class q {
    public static final Object ym0_(int n10, d2 d22, Object object) {
        d1 d12 = new d1(object, u4.ym0_);
        d12.ym0_.ym0_(n10, d22);
        return d12.ym12_;
    }

    public static j6 ym0_(int n10, d2 d22) {
        return new j6(arg_0 -> q.ym0_(n10, d22, arg_0));
    }

    /*
     * Unable to fully structure code
     */
    public static boolean ym0_(Class var0, String var1_3) {
        block10: {
            block9: {
                var0 = var0.getDeclaredField((String)var1_3);
                var0.setAccessible(true);
                if ((var0.getModifiers() & 8) != 0) break block9;
                if (!var0.getType().isPrimitive()) ** GOTO lbl13
            }
            var1_3 = v0;
            v0 = new r2((Field)var0);
            break block10;
lbl13:
            // 1 sources

            var0_1 = ca.ym0_.objectFieldOffset((Field)var0);
            var2_4 = v1;
            try {
                v1 = new s2(var0_1);
                var1_3 = var2_4;
            }
            catch (Exception v2) {
                var1_3 = u2.ym0_;
            }
        }
        var0_2 = var1_3.ym0_(null);
        if (var0_2 != null) {
            v3 = new d1(var0_2, u4.ym0_);
            var0_2 = q.ym0_(-1850562866, fa.ym2_);
            v3.ym0_.ym0_(-89840621, var0_2);
            var0_2 = q.ym0_(774213295, u4.ym1_);
            v3.ym0_.ym0_(-1315692475, var0_2);
            var1_3.ym0_((Object)null, v3.ym12_);
            return true;
        }
        return false;
    }
}

