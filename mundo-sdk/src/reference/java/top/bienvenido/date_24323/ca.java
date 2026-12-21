/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import java.lang.reflect.Method;
import sun.misc.Unsafe;
import top.bienvenido.date_24323.i;

public abstract class ca {
    public static final Unsafe ym0_;

    static {
        Class[] classArray = i.ym2_;
        Method method = Unsafe.class.getDeclaredMethod("getUnsafe", classArray);
        method.setAccessible(true);
        ym0_ = (Unsafe)method.invoke(null, i.ym5_);
    }
}

