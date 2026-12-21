/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.AbstractCollection;
import top.bienvenido.date_24323.c1;
import top.bienvenido.date_24323.d2;
import top.bienvenido.date_24323.i;
import top.bienvenido.date_24323.n9;
import top.bienvenido.date_24323.o9;

public final class d1
implements InvocationHandler {
    public static final c1 ym8_ziweiym9_piyanym10_ = new c1();
    public final n9 ym0_ = new n9(0);
    public final Object ym2_;
    public final d2 ym5_;
    public final Object ym12_;

    public d1(Object clazz, d2 d22) {
        this.ym5_ = d22;
        this.ym2_ = clazz;
        ClassLoader classLoader = clazz.getClass().getClassLoader();
        clazz = clazz.getClass();
        o9 o92 = new o9(2);
        c1.ym0_(clazz, o92);
        this.ym12_ = Proxy.newProxyInstance(classLoader, ((AbstractCollection)o92).toArray(i.ym2_), (InvocationHandler)this);
    }

    public final void ym0_(int[] nArray, d2 d22) {
        for (int n10 : nArray) {
            this.ym0_.ym0_(n10, d22);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public final Object invoke(Object object, Method method, Object[] objectArray) {
        Object object2;
        InvocationTargetException invocationTargetException2;
        block5: {
            block4: {
                try {
                    object = method.getName();
                    object = (d2)((d1)object3).ym0_.ym0_(((String)object).hashCode());
                    if (object != null) break block4;
                }
                catch (InvocationTargetException invocationTargetException2) {
                    break block5;
                }
                object = ((d1)object3).ym5_;
            }
            Object object3 = ((d1)object3).ym2_;
            if (objectArray != null) return ((d2)object).ym0_(object3, method, objectArray);
            objectArray = i.ym5_;
            return ((d2)object).ym0_(object3, method, objectArray);
        }
        object = invocationTargetException2.getCause();
        if (object == null) {
            throw object2;
        }
        object2 = object;
        throw object2;
    }
}

