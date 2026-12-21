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

public final class ym7_
extends d2 {
    public static final Unit ym0_(Object[] object, b0 b02) {
        Object object2 = (IInterface)object[0];
        object2 = object2 != null ? object2.asBinder() : null;
        Account account = (Account)object[1];
        Object object3 = object[2];
        object3 = object3 != null ? object3.toString() : null;
        IInterface iInterface = object2;
        Object[] objectArray = object;
        object = Boolean.TRUE;
        boolean bl = Intrinsics.areEqual((Object)objectArray[3], (Object)object);
        boolean bl2 = Intrinsics.areEqual((Object)objectArray[4], (Object)object);
        object2 = (Bundle)object[5];
        b02.ym0_((IBinder)iInterface, account, (String)object3, bl, bl2, (Bundle)object2);
        return Unit.INSTANCE;
    }

    public final Object ym0_(Object object, Method method, Object[] objectArray) {
        return o3.ym8_ziweiym9_piyanym10_.ym0_(arg_0 -> ym7_.ym0_(objectArray, arg_0));
    }
}
