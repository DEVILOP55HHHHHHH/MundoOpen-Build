/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.content.pm.ComponentInfo;
import android.content.pm.ProviderInfo;
import java.lang.reflect.Method;
import top.bienvenido.date_24323.d2;
import top.bienvenido.date_24323.e5;
import top.bienvenido.date_24323.p0;
import top.bienvenido.date_24323.ym17_;

public final class c8
extends d2 {
    public static final ProviderInfo ym0_(Object[] objectArray, p0 p02) {
        return p02.ym20_(String.valueOf(objectArray[0]));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public final Object ym0_(Object object, Method method, Object[] objectArray) {
        c8 c82;
        block5: {
            Object object2;
            Method method2;
            c8 c83;
            try {
                c83 = (ProviderInfo)e5.ym8_ziweiym9_piyanym10_.ym0_(arg_0 -> c8.ym0_(objectArray, arg_0));
                if (c83 != null) break block5;
            }
            catch (Exception exception) {
                return null;
            }
            {
                method2 = method;
                object2 = object;
                d2.ym0_(objectArray, 1);
            }
            {
                c83 = (ProviderInfo)method2.invoke(object2, objectArray);
            }
        }
        if (c83 == null) return null;
        {
            c8 c84 = c83;
            c82 = c84;
            ym17_.ym0_(((ComponentInfo)c84).applicationInfo);
        }
        return c82;
    }
}

