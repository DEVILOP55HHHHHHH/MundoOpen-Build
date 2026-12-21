/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.accounts.Account;
import java.lang.reflect.Method;
import kotlin.Unit;
import top.bienvenido.date_24323.b0;
import top.bienvenido.date_24323.d2;
import top.bienvenido.date_24323.o3;

public final class ym1_
extends d2 {
    public static final Unit ym0_(Object[] object, b0 b02) {
        Account account = (Account)object[0];
        Object object2 = object[1];
        object2 = object2 != null ? object2.toString() : null;
        object = object[2];
        object = object != null ? object.toString() : null;
        b02.ym2_(account, (String)object2, (String)object);
        return Unit.INSTANCE;
    }

    @Override
    public final Object ym0_(Object object, Method method, Object[] objectArray) {
        return o3.ym8_ziweiym9_piyanym10_.ym0_(arg_0 -> ym1_.ym0_(objectArray, arg_0));
    }
}

