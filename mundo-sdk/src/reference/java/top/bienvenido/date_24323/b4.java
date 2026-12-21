/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.content.pm.ParceledListSlice;
import java.lang.invoke.LambdaMetafactory;
import java.lang.reflect.Method;
import java.util.List;
import kotlin.jvm.functions.Function1;
import top.bienvenido.date_24323.d2;
import top.bienvenido.date_24323.f4;
import top.bienvenido.date_24323.g1;
import top.bienvenido.date_24323.l6;
import top.bienvenido.date_24323.s0;

public final class b4
extends d2 {
    public static final List ym0_(Object[] object, s0 s02) {
        Object object2 = object[0];
        int n10 = object2 instanceof Number ? ((Number)object2).intValue() : 0;
        object = object[1];
        long l10 = object instanceof Number ? ((Number)object).intValue() : 0;
        return s02.ym0_(l10 & 0xFFFFFFFFL | (long)n10 << 32 & 0xFFFFFFFF00000000L, f4.ym1_);
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public final Object ym0_(Object var1_1, Method var2_2, Object[] var3_3) {
        block6: {
            block7: {
                try {
                    if (!f4.ym0_) break block6;
                }
lbl3:
                // 5 sources

                catch (Exception v0) {}
                this = (List)l6.ym8_ziweiym9_piyanym10_.ym0_((Function1)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, ym0_(java.lang.Object[] top.bienvenido.date_24323.s0 ), (Ltop/bienvenido/date_24323/s0;)Ljava/util/List;)((Object[])var3_3));
                if (this == null) ** GOTO lbl16
                ** try [egrp 2[TRYBLOCK] [2 : 26->29)] { 
lbl8:
                // 1 sources

                if (!ParceledListSlice.class.isAssignableFrom(var2_2.getReturnType())) break block7;
                return g1.ym0_(this);
                break block6;
            }
            return this;
        }
        return var2_2.invoke(var1_1, var3_3);
    }
}

