/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.content.pm.ParceledListSlice;
import java.lang.reflect.Method;
import java.util.List;
import top.bienvenido.date_24323.f4;
import top.bienvenido.date_24323.g1;
import top.bienvenido.date_24323.ym63_;
import top.bienvenido.mundo.blockade.sm.ym0_;

public final class r6
extends ym0_ {
    @Override
    public final Object ym0_(Object object, Method method, Object[] objectArray) {
        block6: {
            block7: {
                Object object2 = super.ym0_(object, method, objectArray);
                try {
                    if (!f4.ym0_) break block6;
                }
                catch (Exception exception) {}
                object = g1.ym0_(object2);
                if (object == null) break block6;
                Object object3 = object;
                ym63_.ym0_((List)object3, f4.ym2_);
                if (!ParceledListSlice.class.isAssignableFrom(method.getReturnType())) break block7;
                return g1.ym0_((List)object);
            }
            return object;
        }
        return object2;
    }
}

