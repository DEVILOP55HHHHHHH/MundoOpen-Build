/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import java.lang.reflect.Method;
import java.util.List;
import top.bienvenido.date_24323.d2;
import top.bienvenido.date_24323.f4;
import top.bienvenido.date_24323.l6;
import top.bienvenido.date_24323.s0;

public final class a4
extends d2 {
    public static final List ym0_(Object[] object, s0 s02) {
        int n10 = (object = object[0]) instanceof Number ? ((Number)object).intValue() : 0;
        return s02.ym0_((long)f4.ym1_ & 0xFFFFFFFFL | (long)n10 << 32 & 0xFFFFFFFF00000000L);
    }

    @Override
    public final Object ym0_(Object object, Method method, Object[] objectArray) {
        if (f4.ym0_ && (this = (List)l6.ym8_ziweiym9_piyanym10_.ym0_(arg_0 -> a4.ym0_(objectArray, arg_0))) != null) {
            return this;
        }
        return method.invoke(object, objectArray);
    }
}

