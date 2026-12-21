/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import java.lang.reflect.Field;
import java.util.Map;
import java.util.Set;
import top.bienvenido.date_24323.ca;
import top.bienvenido.date_24323.p2;
import top.bienvenido.date_24323.r2;
import top.bienvenido.date_24323.s2;
import top.bienvenido.date_24323.u2;

public final class d9 {
    public final p2 ym0_;
    public final p2 ym2_;

    public d9() {
        p2 p22;
        p2 p23;
        Object object = p23;
        p23 = new p2("mAllFields");
        v1.ym0_ = object;
        object = p22;
        p22 = new p2("mReadableFieldsWithMaxTargetSdk");
        v1.ym2_ = object;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void ym0_(Class var1_1) {
        v0 = var1_1;
        v1 = "sNameValueCache";
        try {
            var1_1 = v0.getDeclaredField(v1);
            var1_1.setAccessible(true);
            if ((var1_1.getModifiers() & 8) == 0 && !var1_1.getType().isPrimitive()) ** GOTO lbl33
        }
        catch (Exception v2) {
            block13: {
                block12: {
                    try {
                        var2_2 = u2.ym0_;
lbl11:
                        // 3 sources

                        var1_1 = var2_2.ym0_(null);
                        if (var1_1 != null) break block12;
                        return;
                    }
                    catch (Exception v3) {
                        return;
                    }
                }
                var2_2 = (Set)this.ym0_.ym2_.ym0_(var1_1);
                if (var2_2 == null) break block13;
                var2_2.clear();
            }
            this = (Map)this.ym2_.ym2_.ym0_(var1_1);
            if (this == null) return;
            this.clear();
            return;
        }
        var2_2 = v4;
        v4 = new r2((Field)var1_1);
        ** GOTO lbl11
lbl33:
        // 1 sources

        var2_3 = ca.ym0_.objectFieldOffset((Field)var1_1);
        var1_1 = v5;
        v5 = new s2(var2_3);
        var2_2 = var1_1;
        ** GOTO lbl11
    }
}

