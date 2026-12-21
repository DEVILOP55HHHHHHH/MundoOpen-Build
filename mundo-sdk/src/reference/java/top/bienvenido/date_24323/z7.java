/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;
import top.bienvenido.date_24323.b3;
import top.bienvenido.date_24323.e5;
import top.bienvenido.date_24323.f4;
import top.bienvenido.date_24323.p0;
import top.bienvenido.mundo.blockade.sm.ym0_;

public final class z7
extends ym0_ {
    public static final boolean ym0_(Object object, p0 p02) {
        return p02.ym12_(object.toString());
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public final Object ym0_(Object object, Method method, Object[] objectArray) {
        try {
            Object object2 = objectArray[0];
            if (object2 == null) return super.ym0_(object, method, objectArray);
            if (Intrinsics.areEqual((Object)f4.ym2_, (Object)object2)) {
                if (f4.ym15_) return b3.ym2_;
            }
            if (!Intrinsics.areEqual((Object)e5.ym8_ziweiym9_piyanym10_.ym0_(arg_0 -> z7.ym0_(object2, arg_0)), (Object)Boolean.TRUE)) return super.ym0_(object, method, objectArray);
            return b3.ym2_;
        }
        catch (Exception exception) {
            return super.ym0_(object, method, objectArray);
        }
    }
}

