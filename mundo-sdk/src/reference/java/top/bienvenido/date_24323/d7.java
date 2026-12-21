/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import java.lang.reflect.Method;
import top.bienvenido.date_24323.b3;
import top.bienvenido.date_24323.d2;
import top.bienvenido.date_24323.e5;
import top.bienvenido.date_24323.p0;

public final class d7
extends d2 {
    public static final boolean ym0_(String string, p0 p02) {
        return p02.ym12_(string);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public final Object ym0_(Object object, Method method, Object[] objectArray) {
        boolean bl;
        Object object2;
        block6: {
            block5: {
                try {
                    object2 = objectArray[0];
                    if (object2 == null) break block5;
                }
                catch (Exception exception) {
                    return method.invoke(object, objectArray);
                }
                {
                    object2 = object2.toString();
                    break block6;
                }
            }
            object2 = null;
        }
        if (object2 == null) return method.invoke(object, objectArray);
        {
            object2 = (Boolean)e5.ym8_ziweiym9_piyanym10_.ym0_(arg_0 -> d7.ym0_((String)object2, arg_0));
            bl = object2 != null ? (Boolean)object2 : false;
        }
        {
            if (!bl) return method.invoke(object, objectArray);
            objectArray[0] = b3.ym2_;
        }
        return method.invoke(object, objectArray);
    }
}

