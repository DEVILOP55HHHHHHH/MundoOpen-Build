/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.content.Intent;
import android.os.IBinder;
import java.lang.reflect.Method;
import top.bienvenido.date_24323.e4;
import top.bienvenido.date_24323.f0;
import top.bienvenido.date_24323.f4;
import top.bienvenido.mundo.blockade.sm.ym0_;

public final class ym75_
extends ym0_ {
    public static final IBinder ym0_(Object[] objectArray, f0 f02) {
        return f02.ym12_((Intent)objectArray[0], f4.ym12_);
    }

    @Override
    public final Object ym0_(Object object, Method method, Object[] objectArray) {
        IBinder iBinder;
        if (f4.ym0_ && (iBinder = (IBinder)e4.ym8_ziweiym9_piyanym10_.ym0_(arg_0 -> ym75_.ym0_(objectArray, arg_0))) != null) {
            return iBinder;
        }
        return super.ym0_(object, method, objectArray);
    }
}

