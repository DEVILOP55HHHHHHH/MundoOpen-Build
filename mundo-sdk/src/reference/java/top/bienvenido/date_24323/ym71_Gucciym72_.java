/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import java.lang.reflect.Method;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import top.bienvenido.date_24323.b0;
import top.bienvenido.date_24323.d2;
import top.bienvenido.date_24323.o3;

public final class ym71_Gucciym72_
extends d2 {
    public static final Unit ym0_(Object[] objectArray, b0 b02) {
        Object object = (IInterface)objectArray[0];
        object = object != null ? object.asBinder() : null;
        Object object2 = objectArray[1];
        object2 = object2 != null ? object2.toString() : null;
        Object object3 = objectArray[2];
        object3 = object3 != null ? object3.toString() : null;
        IInterface iInterface = object;
        objectArray = (String[])objectArray[3];
        boolean bl = Intrinsics.areEqual((Object)objectArray[4], (Object)Boolean.TRUE);
        object = (Bundle)objectArray[5];
        b02.ym0_((IBinder)iInterface, (String)object2, (String)object3, (String[])objectArray, bl, (Bundle)object);
        return Unit.INSTANCE;
    }

    @Override
    public final Object ym0_(Object object, Method method, Object[] objectArray) {
        return o3.ym8_ziweiym9_piyanym10_.ym0_(arg_0 -> ym71_Gucciym72_.ym0_(objectArray, arg_0));
    }
}

