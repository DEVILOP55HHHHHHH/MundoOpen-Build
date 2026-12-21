/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import java.lang.reflect.Method;
import top.bienvenido.date_24323.d2;
import top.bienvenido.date_24323.e5;
import top.bienvenido.date_24323.f4;
import top.bienvenido.date_24323.p0;

public final class ym84_
extends d2 {
    public static final int ym0_(String string, p0 p02) {
        return p02.ym15_(string);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object ym0_(Object object, Method method, Object[] objectArray) {
        try {
            Object object2 = objectArray[0];
            object2 = object2 != null ? object2.toString() : null;
            if (!f4.ym0_) return method.invoke(object, objectArray);
            if (object2 == null) return method.invoke(object, objectArray);
            if ((object2 = (Integer)e5.ym8_ziweiym9_piyanym10_.ym0_(arg_0 -> ym84_.ym0_((String)object2, arg_0))) == null) return method.invoke(object, objectArray);
        }
        catch (Exception exception) {
            return method.invoke(object, objectArray);
        }
        int n = ((Number)object2).intValue();
        if (n < 0) return method.invoke(object, objectArray);
        return n;
    }
}
