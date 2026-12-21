/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import java.lang.reflect.Method;
import java.util.List;
import kotlin.Unit;
import top.bienvenido.date_24323.e5;
import top.bienvenido.date_24323.f4;
import top.bienvenido.date_24323.p0;
import top.bienvenido.mundo.blockade.sm.ym0_;

public final class f7
extends ym0_ {
    public static final Unit ym0_(List list, p0 p02) {
        p02.ym0_(list);
        return Unit.INSTANCE;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public final Object ym0_(Object object, Method method, Object[] objectArray) {
        block4: {
            if (f4.ym0_) {
                try {
                    List list = (List)objectArray[0];
                    if (list == null) break block4;
                    e5.ym8_ziweiym9_piyanym10_.ym0_(arg_0 -> f7.ym0_(list, arg_0));
                }
                catch (Exception exception) {}
                return null;
            }
        }
        return super.ym0_(object, method, objectArray);
    }
}

