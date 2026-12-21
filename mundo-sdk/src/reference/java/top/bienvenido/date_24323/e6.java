/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import java.lang.reflect.Field;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.TypeIntrinsics;
import top.bienvenido.date_24323.ca;
import top.bienvenido.date_24323.d6;
import top.bienvenido.date_24323.r2;
import top.bienvenido.date_24323.s2;
import top.bienvenido.date_24323.t2;
import top.bienvenido.date_24323.u2;
import top.bienvenido.date_24323.ym4_;

public final class e6 {
    public final u2 ym0_ = t2.ym0_("android.app.PropertyInvalidatedCache", "mCache");
    public final Function1 ym2_;

    public e6() {
        Function1 function1;
        if (ym4_.ym23_) {
            d6 d62;
            function1 = d62;
            d62 = new d6();
        } else {
            function1 = e6::ym0_;
        }
        this.ym2_ = function1;
    }

    public static final Unit ym0_(Object object) {
        TypeIntrinsics.asMutableMap((Object)object).clear();
        return Unit.INSTANCE;
    }

    /*
     * Unable to fully structure code
     */
    public final void ym0_(Class var1_1, String var2_2) {
        block10: {
            block9: {
                v0 = var1_1;
                v1 = this;
                this = v1.ym2_;
                var1_1 = v1.ym0_;
                var2_2 = v0.getDeclaredField((String)var2_2);
                var2_2.setAccessible(true);
                if ((var2_2.getModifiers() & 8) != 0) break block9;
                if (!var2_2.getType().isPrimitive()) ** GOTO lbl17
            }
            var3_3 = v2;
            v2 = new r2((Field)var2_2);
            break block10;
lbl17:
            // 1 sources

            var3_4 = ca.ym0_.objectFieldOffset((Field)var2_2);
            var2_2 = v3;
            try {
                v3 = new s2(var3_4);
                var3_3 = var2_2;
            }
            catch (Exception v4) {
                var3_3 = u2.ym0_;
            }
        }
        var2_2 = var3_3.ym0_(null);
        if (var2_2 == null) {
            return;
        }
        this.invoke(var1_1.ym0_(var2_2));
    }
}

