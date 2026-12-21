/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.content.IIntentReceiver;
import android.content.IntentFilter;
import java.lang.reflect.Method;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import top.bienvenido.date_24323.d2;
import top.bienvenido.date_24323.e4;
import top.bienvenido.date_24323.f0;
import top.bienvenido.date_24323.f4;
import top.bienvenido.date_24323.ym11_;
import top.bienvenido.date_24323.ym4_;
import top.bienvenido.mundo.blockade.sm.ym0_;

public final class ym110_
extends ym0_ {
    public static final Unit ym0_(IIntentReceiver iIntentReceiver, IntentFilter intentFilter, f0 f02) {
        int n = f4.ym1_;
        f02.ym0_(n, iIntentReceiver.asBinder(), intentFilter);
        return Unit.INSTANCE;
    }

    public static final void ym0_(IIntentReceiver iIntentReceiver, IntentFilter intentFilter) {
        e4.ym8_ziweiym9_piyanym10_.ym0_(arg_0 -> ym110_.ym0_(iIntentReceiver, intentFilter, arg_0));
    }

    public final Object ym0_(Object object, Method method, Object[] objectArray) {
        block18: {
            int n;
            IntentFilter intentFilter;
            block19: {
                if (!f4.ym0_) break block18;
                Object[] objectArray2 = objectArray;
                intentFilter = method.getParameterTypes();
                n = objectArray2.length - 1;
                if (!ym4_.ym6_) break block19;
                Object object2 = objectArray[n];
                if (!(object2 instanceof Integer)) break block19;
                if ((((Number)object2).intValue() & 2) != 0) break block19;
                if ((((Number)object2).intValue() & 4) != 0) break block19;
                Object[] objectArray3 = objectArray;
                int n2 = n;
                int n3 = ((Number)object2).intValue();
                objectArray3[n2] = n3 | 2;
            }
            while (n > 0) {
                int n4;
                block20: {
                    int n5 = n;
                    n4 = n5 + -1;
                    if (!Intrinsics.areEqual((Object)intentFilter[n5], String.class)) break block20;
                    objectArray[n] = null;
                    break;
                }
                n = n4;
            }
            try {
                intentFilter = (IntentFilter)d2.ym0_((Object[])objectArray, IntentFilter.class);
            }
            catch (Exception exception) {}
            IIntentReceiver iIntentReceiver = (IIntentReceiver)d2.ym0_((Object[])objectArray, IIntentReceiver.class);
            if (intentFilter == null || iIntentReceiver == null) break block18;
            IIntentReceiver iIntentReceiver2 = iIntentReceiver;
            IntentFilter intentFilter2 = intentFilter;
            ym11_.ym0_.execute(() -> ym110_.ym0_(iIntentReceiver2, intentFilter2));
        }
        return super.ym0_(object, method, objectArray);
    }
}
