/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.AbstractCollection;
import java.util.Collection;
import kotlin.collections.CollectionsKt;
import top.bienvenido.date_24323.d2;
import top.bienvenido.date_24323.i;
import top.bienvenido.date_24323.o9;

public final class c1 {
    public static final Object ym0_(d2 d22, Object object, Object object2, Method method, Object[] objectArray) {
        if (objectArray == null) {
            objectArray = i.ym5_;
        }
        return d22.ym0_(object, method, objectArray);
    }

    public static Object ym0_(Object clazz, d2 object) {
        object = (arg_0, arg_1, arg_2) -> c1.ym0_((d2)object, clazz, arg_0, arg_1, arg_2);
        ClassLoader classLoader = clazz.getClass().getClassLoader();
        clazz = clazz.getClass();
        o9 o92 = new o9(2);
        c1.ym0_(clazz, o92);
        return Proxy.newProxyInstance(classLoader, ((AbstractCollection)o92).toArray(i.ym2_), (InvocationHandler)object);
    }

    public static void ym0_(Class clazz, o9 o92) {
        CollectionsKt.addAll((Collection)o92, (Object[])clazz.getInterfaces());
        clazz = clazz.getSuperclass();
        if (Object.class.equals(clazz)) {
            clazz = null;
        }
        if (clazz != null) {
            c1.ym0_(clazz, o92);
            return;
        }
    }
}

