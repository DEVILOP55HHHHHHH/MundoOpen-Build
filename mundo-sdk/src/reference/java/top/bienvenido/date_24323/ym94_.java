/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.accounts.Account;
import java.lang.reflect.Method;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import top.bienvenido.date_24323.b0;
import top.bienvenido.date_24323.d2;
import top.bienvenido.date_24323.o3;

public final class ym94_
extends d2 {
    public final Function1 ym0_;

    public ym94_(Function1 function1) {
        this.ym0_ = function1;
    }

    public static final Unit ym0_(Object[] objectArray, ym94_ ym94_2, b0 b02) {
        b02.ym0_((Account)objectArray[0], (String)ym94_2.ym0_.invoke((Object)objectArray));
        return Unit.INSTANCE;
    }

    public final Object ym0_(Object object, Method method, Object[] objectArray) {
        return o3.ym8_ziweiym9_piyanym10_.ym0_(arg_0 -> ym94_.ym0_(objectArray, this, arg_0));
    }
}
