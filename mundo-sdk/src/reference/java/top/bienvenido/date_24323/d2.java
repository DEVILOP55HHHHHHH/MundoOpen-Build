/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import java.lang.reflect.Method;

public class d2 {
    public static Object ym0_(Object[] objectArray, Class clazz) {
        for (Object object : objectArray) {
            if (!clazz.isInstance(object)) continue;
            return object;
        }
        return null;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void ym0_(Object[] objectArray, int n10) {
        long l10;
        try {
            Object object = objectArray[n10];
            if (object instanceof Integer) {
                objectArray[n10] = ((Number)object).intValue() | 0x200;
                return;
            }
            if (!(object instanceof Long)) return;
            Object[] objectArray2 = objectArray;
            int n11 = n10;
            l10 = ((Number)object).longValue();
        }
        catch (Exception exception) {
            return;
        }
        objectArray2[n11] = l10 | 0x200L;
    }

    public Object ym0_(Object object, Method method, Object[] objectArray) {
        return method.invoke(object, objectArray);
    }
}

