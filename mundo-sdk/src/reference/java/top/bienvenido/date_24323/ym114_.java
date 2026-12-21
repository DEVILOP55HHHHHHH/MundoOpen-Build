/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.app.IServiceConnection;
import java.lang.reflect.Method;
import top.bienvenido.date_24323.d2;
import top.bienvenido.date_24323.e4;
import top.bienvenido.date_24323.f0;
import top.bienvenido.date_24323.f4;
import top.bienvenido.mundo.blockade.sm.ym0_;

public final class ym114_
extends ym0_ {
    public static final boolean ym0_(IServiceConnection iServiceConnection, f0 f02) {
        return f02.ym5_(iServiceConnection.asBinder());
    }

    public final Object ym0_(Object object, Method method, Object[] objectArray) {
        block6: {
            try {
                if (!f4.ym0_) break block6;
            }
            catch (Throwable throwable) {}
            Object object2 = (IServiceConnection)d2.ym0_((Object[])objectArray, IServiceConnection.class);
            if (object2 == null) break block6;
            object2 = (Boolean)e4.ym8_ziweiym9_piyanym10_.ym0_(arg_0 -> ym114_.ym0_((IServiceConnection)object2, arg_0));
            if (object2 == null) break block6;
            if (!((Boolean)object2).booleanValue()) break block6;
            return Boolean.TRUE;
        }
        return super.ym0_(object, method, objectArray);
    }
}
