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

public final class ym45_
extends d2 {
    public static final Unit ym0_(Object[] account, b0 b02) {
        Object object = (IInterface)account[0];
        object = object != null ? object.asBinder() : null;
        Account account2 = account;
        account = (Account)account2[1];
        b02.ym0_((IBinder)object, account, (String[])account2[2]);
        return Unit.INSTANCE;
    }

    @Override
    public final Object ym0_(Object object, Method method, Object[] objectArray) {
        return o3.ym8_ziweiym9_piyanym10_.ym0_(arg_0 -> ym45_.ym0_(objectArray, arg_0));
    }
}

