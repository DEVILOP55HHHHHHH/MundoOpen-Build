/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.os.IBinder;
import java.lang.reflect.Method;
import kotlin.Unit;
import top.bienvenido.date_24323.d2;
import top.bienvenido.date_24323.l6;
import top.bienvenido.date_24323.s0;
import top.bienvenido.date_24323.ym11_;

public final class ym95_
extends d2 {
    public static final Unit ym0_(IBinder iBinder, s0 s02) {
        s02.ym15_(iBinder);
        return Unit.INSTANCE;
    }

    public static final void ym0_(IBinder iBinder) {
        l6.ym8_ziweiym9_piyanym10_.ym0_(arg_0 -> ym95_.ym0_(iBinder, arg_0));
    }

    public final Object ym0_(Object object, Method method, Object[] objectArray) {
        ym95_ ym95_2 = (IBinder)d2.ym0_((Object[])objectArray, IBinder.class);
        if (ym95_2 != null) {
            ym11_.ym0_.execute(() -> ym95_.ym0_((IBinder)ym95_2));
        }
        return method.invoke(object, objectArray);
    }
}
