/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.accounts.Account;
import android.os.IBinder;
import android.os.IInterface;
import java.lang.reflect.Method;
import kotlin.Unit;
import top.bienvenido.date_24323.b0;
import top.bienvenido.date_24323.d2;
import top.bienvenido.date_24323.o3;

public final class ym8_ziweiym9_piyanym10_
extends d2 {
    public static final Unit ym0_(Object[] objectArray, b0 b02) {
        Object object = (IInterface)objectArray[0];
        object = object != null ? object.asBinder() : null;
        b02.ym0_((IBinder)object, (Account)objectArray[1]);
        return Unit.INSTANCE;
    }

    @Override
    public final Object ym0_(Object object, Method method, Object[] objectArray) {
        return o3.ym8_ziweiym9_piyanym10_.ym0_(arg_0 -> ym8_ziweiym9_piyanym10_.ym0_(objectArray, arg_0));
    }
}

