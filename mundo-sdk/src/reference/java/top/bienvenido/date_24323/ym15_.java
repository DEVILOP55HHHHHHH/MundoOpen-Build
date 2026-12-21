/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.accounts.Account;
import java.lang.reflect.Method;
import top.bienvenido.date_24323.b0;
import top.bienvenido.date_24323.d2;
import top.bienvenido.date_24323.o3;

public final class ym15_
extends d2 {
    public static final String ym0_(Object[] account, b0 b02) {
        Account account2 = account;
        account = (Account)account2[0];
        Object object = account2[1];
        object = object != null ? object.toString() : null;
        return b02.ym2_(account, (String)object);
    }

    @Override
    public final Object ym0_(Object object, Method method, Object[] objectArray) {
        return o3.ym8_ziweiym9_piyanym10_.ym0_(arg_0 -> ym15_.ym0_(objectArray, arg_0));
    }
}

