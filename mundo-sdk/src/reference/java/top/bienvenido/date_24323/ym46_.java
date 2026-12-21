/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.os.IBinder;
import android.os.IInterface;
import java.lang.reflect.Method;
import kotlin.Unit;
import top.bienvenido.date_24323.b0;
import top.bienvenido.date_24323.d2;
import top.bienvenido.date_24323.o3;

public final class ym46_
extends d2 {
    public static final Unit ym0_(Object[] object, b0 b02) {
        Object object2 = (IInterface)object[0];
        object2 = object2 != null ? object2.asBinder() : null;
        object = (String)object[1];
        b02.ym0_((IBinder)object2, (String)object, (String[])object[2]);
        return Unit.INSTANCE;
    }

    @Override
    public final Object ym0_(Object object, Method method, Object[] objectArray) {
        return o3.ym8_ziweiym9_piyanym10_.ym0_(arg_0 -> ym46_.ym0_(objectArray, arg_0));
    }
}

