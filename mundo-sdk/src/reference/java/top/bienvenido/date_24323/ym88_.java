/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.os.IBinder;
import java.lang.reflect.Method;
import top.bienvenido.date_24323.d2;
import top.bienvenido.date_24323.l6;
import top.bienvenido.date_24323.s0;

public final class ym88_
extends d2 {
    public static final String ym0_(IBinder iBinder, s0 s02) {
        return s02.ym20_(iBinder);
    }

    public final Object ym0_(Object object, Method method, Object[] objectArray) {
        block3: {
            try {
                ym88_ ym88_2 = (IBinder)objectArray[0];
                if (ym88_2 == null) break block3;
            }
            catch (Exception exception) {}
            return l6.ym8_ziweiym9_piyanym10_.ym0_(arg_0 -> ym88_.ym0_((IBinder)ym88_2, arg_0));
        }
        return method.invoke(object, objectArray);
    }
}
