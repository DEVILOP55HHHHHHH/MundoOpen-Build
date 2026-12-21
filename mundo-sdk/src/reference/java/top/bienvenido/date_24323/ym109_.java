/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.content.IIntentReceiver;
import java.lang.reflect.Method;
import kotlin.Unit;
import top.bienvenido.date_24323.d2;
import top.bienvenido.date_24323.e4;
import top.bienvenido.date_24323.f0;
import top.bienvenido.date_24323.f4;
import top.bienvenido.date_24323.ym11_;
import top.bienvenido.mundo.blockade.sm.ym0_;

public final class ym109_
extends ym0_ {
    public static final Unit ym0_(IIntentReceiver iIntentReceiver, f0 f02) {
        f02.ym2_(iIntentReceiver.asBinder());
        return Unit.INSTANCE;
    }

    public static final void ym0_(IIntentReceiver iIntentReceiver) {
        e4.ym8_ziweiym9_piyanym10_.ym0_(arg_0 -> ym109_.ym0_(iIntentReceiver, arg_0));
    }

    @Override
    public final Object ym0_(Object object, Method method, Object[] objectArray) {
        block5: {
            try {
                if (!f4.ym0_) break block5;
            }
            catch (Exception exception) {}
            IIntentReceiver iIntentReceiver = (IIntentReceiver)d2.ym0_(objectArray, IIntentReceiver.class);
            if (iIntentReceiver == null) break block5;
            IIntentReceiver iIntentReceiver2 = iIntentReceiver;
            ym11_.ym0_.execute(() -> ym109_.ym0_(iIntentReceiver2));
        }
        return super.ym0_(object, method, objectArray);
    }
}

