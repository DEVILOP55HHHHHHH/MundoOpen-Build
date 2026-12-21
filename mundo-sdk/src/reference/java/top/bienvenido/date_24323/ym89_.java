/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.content.ComponentName;
import android.os.IBinder;
import java.lang.reflect.Method;
import top.bienvenido.date_24323.d2;
import top.bienvenido.date_24323.l6;
import top.bienvenido.date_24323.s0;

public final class ym89_
extends d2 {
    public static final ComponentName ym0_(IBinder iBinder, s0 s02) {
        return s02.ym0_(iBinder);
    }

    public final Object ym0_(Object object, Method method, Object[] objectArray) {
        block3: {
            try {
                ym89_ ym89_2 = (IBinder)objectArray[0];
                if (ym89_2 == null) break block3;
            }
            catch (Exception exception) {}
            return l6.ym8_ziweiym9_piyanym10_.ym0_(arg_0 -> ym89_.ym0_((IBinder)ym89_2, arg_0));
        }
        return method.invoke(object, objectArray);
    }
}
