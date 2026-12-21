/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.accounts.Account;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import java.lang.reflect.Method;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import top.bienvenido.date_24323.b0;
import top.bienvenido.date_24323.d2;
import top.bienvenido.date_24323.o3;

public final class ym13_djym14_
extends d2 {
    public static final Unit ym0_(Object[] objectArray, b0 b02) {
        Object object = (IInterface)objectArray[0];
        object = object != null ? object.asBinder() : null;
        Account account = (Account)objectArray[1];
        Object object2 = objectArray[2];
        object2 = object2 != null ? object2.toString() : null;
        b0 b03 = b02;
        boolean bl = Intrinsics.areEqual((Object)objectArray[3], (Object)Boolean.TRUE);
        b02 = (Bundle)objectArray[4];
        b03.ym0_((IBinder)object, account, (String)object2, bl, (Bundle)b02);
        return Unit.INSTANCE;
    }

    public final Object ym0_(Object object, Method method, Object[] objectArray) {
        return o3.ym8_ziweiym9_piyanym10_.ym0_(arg_0 -> ym13_djym14_.ym0_(objectArray, arg_0));
    }
}
