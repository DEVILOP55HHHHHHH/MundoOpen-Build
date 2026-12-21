/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.content.ComponentName;
import android.os.IBinder;
import java.lang.reflect.Method;
import top.bienvenido.date_24323.d2;
import top.bienvenido.date_24323.e4;
import top.bienvenido.date_24323.f0;
import top.bienvenido.date_24323.f4;
import top.bienvenido.mundo.blockade.sm.ym0_;

public final class ym79_avym80_
extends ym0_ {
    public static final boolean ym0_(ComponentName componentName, IBinder iBinder, Integer n10, f0 f02) {
        int n11 = n10 != null ? n10 : -1;
        return f02.ym0_(componentName, iBinder, n11);
    }

    @Override
    public final Object ym0_(Object object, Method method, Object[] objectArray) {
        block8: {
            try {
                if (!f4.ym0_) break block8;
            }
            catch (Exception exception) {}
            Object[] objectArray2 = objectArray;
            Object[] objectArray3 = objectArray;
            Object object2 = (ComponentName)d2.ym0_(objectArray, ComponentName.class);
            IBinder iBinder = (IBinder)d2.ym0_(objectArray3, IBinder.class);
            Integer n10 = (Integer)d2.ym0_(objectArray2, Integer.class);
            object2 = (Boolean)e4.ym8_ziweiym9_piyanym10_.ym0_(arg_0 -> ym79_avym80_.ym0_((ComponentName)object2, iBinder, n10, arg_0));
            if (object2 == null) break block8;
            if (!((Boolean)object2).booleanValue()) break block8;
            return Boolean.TRUE;
        }
        return super.ym0_(object, method, objectArray);
    }
}

