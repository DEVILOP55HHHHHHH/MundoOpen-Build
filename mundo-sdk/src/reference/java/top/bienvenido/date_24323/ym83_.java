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

public final class ym83_
extends d2 {
    public static final String[] ym0_(Object object, p0 p02) {
        return p02.ym1_(((Number)object).intValue());
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object ym0_(Object object, Method method, Object[] objectArray) {
        String[] stringArray;
        try {
            stringArray = objectArray[0];
            if (!f4.ym0_) return method.invoke(object, objectArray);
            if (!(stringArray instanceof Integer)) return method.invoke(object, objectArray);
            if (Intrinsics.areEqual((Object)stringArray, (Object)b3.ym5_)) {
                return new String[]{f4.ym2_};
            }
        }
        catch (Exception exception) {
            return method.invoke(object, objectArray);
        }
        {
            stringArray = (String[])e5.ym8_ziweiym9_piyanym10_.ym0_(arg_0 -> ym83_.ym0_(stringArray, arg_0));
            if (stringArray == null) return method.invoke(object, objectArray);
        }
        {
            if (stringArray.length != 0) return stringArray;
            return method.invoke(object, objectArray);
        }
    }
}
