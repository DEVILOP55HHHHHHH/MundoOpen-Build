/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import java.lang.reflect.Array;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;
import top.bienvenido.date_24323.n1;
import top.bienvenido.mundo.blockade.sm.ym0_;

public final class v
extends n1 {
    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public final Object ym0_(Object object, Method method, Object[] objectArray) {
        try {
            return super.ym0_(object, method, objectArray);
        }
        catch (Exception exception) {
            Class<?> clazz = method.getReturnType();
            if (!clazz.isPrimitive()) return null;
            if (Intrinsics.areEqual((Object)clazz, Void.TYPE)) return null;
            object = ym0_.ym0_.ym0_(clazz.hashCode());
            if (object != null) return object;
            if ((clazz = clazz.getComponentType()) == null) return null;
            return Array.newInstance(clazz, 0);
        }
    }
}

