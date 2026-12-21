/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.accounts.Account;
import java.lang.reflect.Method;
import top.bienvenido.date_24323.b0;
import top.bienvenido.date_24323.d2;
import top.bienvenido.date_24323.o3;

public final class ym44_
extends d2 {
    public static final Account[] ym0_(Object[] object, b0 b02) {
        object = (object = object[0]) != null ? object.toString() : null;
        return b02.ym21_((String)object);
    }

    @Override
    public final Object ym0_(Object object, Method method, Object[] objectArray) {
        Account[] accountArray = (Account[])o3.ym8_ziweiym9_piyanym10_.ym0_(arg_0 -> ym44_.ym0_(objectArray, arg_0));
        if (accountArray == null) {
            return new Account[0];
        }
        return accountArray;
    }
}

