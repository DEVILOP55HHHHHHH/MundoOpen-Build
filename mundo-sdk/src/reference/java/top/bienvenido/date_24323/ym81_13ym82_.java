/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import java.lang.reflect.Method;
import top.bienvenido.date_24323.d2;
import top.bienvenido.date_24323.e5;
import top.bienvenido.date_24323.f4;
import top.bienvenido.date_24323.p0;

public final class ym81_13ym82_
extends d2 {
    public static final String[] ym0_(Object object, p0 p02) {
        return p02.ym0_((int[])object);
    }

    @Override
    public final Object ym0_(Object object, Method method, Object[] objectArray) {
        block7: {
            String[] stringArray;
            try {
                stringArray = objectArray[0];
            }
            catch (Exception exception) {}
            if (!f4.ym0_) break block7;
            if (!(stringArray instanceof int[])) break block7;
            stringArray = (String[])e5.ym8_ziweiym9_piyanym10_.ym0_(arg_0 -> ym81_13ym82_.ym0_(stringArray, arg_0));
            if (stringArray == null) break block7;
            if (stringArray.length != 0) {
                return stringArray;
            }
        }
        return method.invoke(object, objectArray);
    }
}

