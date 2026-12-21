/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.accounts.Account;
import android.os.IBinder;
import android.os.IInterface;
import java.lang.reflect.Method;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import top.bienvenido.date_24323.b0;
import top.bienvenido.date_24323.d2;
import top.bienvenido.date_24323.o3;

public final class ym93_
extends d2 {
    public final Function1 ym0_;

    public ym93_(Function1 function1) {
        this.ym0_ = function1;
    }

    public static final Unit ym0_(Object[] objectArray, ym93_ ym93_2, b0 b02) {
        Object object = (IInterface)objectArray[0];
        object = object != null ? object.asBinder() : null;
        ym93_ ym93_3 = ym93_2;
        ym93_2 = (Account)objectArray[1];
        b02.ym0_((IBinder)object, (Account)ym93_2, ((Boolean)ym93_3.ym0_.invoke((Object)objectArray)).booleanValue());
        return Unit.INSTANCE;
    }

    public final Object ym0_(Object object, Method method, Object[] objectArray) {
        return o3.ym8_ziweiym9_piyanym10_.ym0_(arg_0 -> ym93_.ym0_(objectArray, this, arg_0));
    }
}
