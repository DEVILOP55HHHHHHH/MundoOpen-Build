/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.os.IBinder;
import java.lang.reflect.Method;
import top.bienvenido.date_24323.d2;
import top.bienvenido.date_24323.l6;
import top.bienvenido.date_24323.s0;

public final class ym103_
extends d2 {
    public static final boolean ym0_(Object[] objectArray, s0 s02) {
        return s02.ym12_((IBinder)objectArray[0]);
    }

    public final Object ym0_(Object object, Method method, Object[] objectArray) {
        Boolean bl = (Boolean)l6.ym8_ziweiym9_piyanym10_.ym0_(arg_0 -> ym103_.ym0_(objectArray, arg_0));
        if (bl != null ? bl : false) {
            return Boolean.TRUE;
        }
        return method.invoke(object, objectArray);
    }
}
