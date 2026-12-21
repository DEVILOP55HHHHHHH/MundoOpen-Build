/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import java.lang.reflect.Method;
import kotlin.jvm.functions.Function2;
import top.bienvenido.date_24323.b3;
import top.bienvenido.date_24323.d2;
import top.bienvenido.mundo.blockade.sm.ym0_;

public final class z4
extends ym0_ {
    public final Class ym2_;
    public final Function2 ym5_;
    public final Object ym12_;

    public z4(Class clazz, Function2 function2, String string) {
        this.ym2_ = clazz;
        this.ym5_ = function2;
        this.ym12_ = string;
    }

    public z4(Class clazz, Function2 function2) {
        z4 z42 = string;
        String string = b3.ym2_;
        z42.ym2_ = clazz;
        z42.ym5_ = function2;
        z42.ym12_ = string;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public final Object ym0_(Object object, Method method, Object[] objectArray) {
        Object object2;
        try {
            object2 = d2.ym0_(objectArray, this.ym2_);
            if (object2 == null) return super.ym0_(object, method, objectArray);
        }
        catch (Throwable throwable) {}
        this.ym5_.invoke(object2, this.ym12_);
        return super.ym0_(object, method, objectArray);
    }
}

