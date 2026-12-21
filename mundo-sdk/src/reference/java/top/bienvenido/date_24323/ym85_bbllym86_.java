/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;
import top.bienvenido.date_24323.b3;
import top.bienvenido.date_24323.d2;
import top.bienvenido.date_24323.e5;
import top.bienvenido.date_24323.f4;
import top.bienvenido.date_24323.p0;

public final class ym85_bbllym86_
extends d2 {
    public static final String ym0_(Object object, p0 p02) {
        return p02.ym0_(((Number)object).intValue());
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object ym0_(Object object, Method method, Object[] objectArray) {
        Object object2;
        try {
            object2 = objectArray[0];
            if (!f4.ym0_) return method.invoke(object, objectArray);
            if (!(object2 instanceof Integer)) return method.invoke(object, objectArray);
            if (Intrinsics.areEqual((Object)object2, (Object)b3.ym5_)) {
                return f4.ym2_;
            }
        }
        catch (Exception exception) {
            return method.invoke(object, objectArray);
        }
        {
            object2 = (String)e5.ym8_ziweiym9_piyanym10_.ym0_(arg_0 -> ym85_bbllym86_.ym0_(object2, arg_0));
            if (object2 == null) return method.invoke(object, objectArray);
        }
        {
            if (((String)object2).length() != 0) return object2;
            return method.invoke(object, objectArray);
        }
    }
}
