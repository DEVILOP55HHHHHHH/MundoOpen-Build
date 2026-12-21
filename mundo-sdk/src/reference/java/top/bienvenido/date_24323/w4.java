/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import java.lang.invoke.MethodHandles;
import java.lang.reflect.Method;
import top.bienvenido.date_24323.ca;
import top.bienvenido.date_24323.i;
import top.bienvenido.mundo.common.reflection.MundoReflectionStub;

public final class w4 {
    public final long ym0_;
    public final long ym2_;
    public final int ym5_;
    public final Method ym12_;
    public final long ym8_ziweiym9_piyanym10_;

    public w4(Class clazz) {
        long l10;
        Class[] classArray = ca.ym0_;
        this.ym0_ = classArray.objectFieldOffset(MundoReflectionStub.Executable.class.getDeclaredField("artMethod"));
        long l11 = classArray.objectFieldOffset(MundoReflectionStub.MethodHandle.class.getDeclaredField("artFieldOrMethod"));
        MethodHandles.Lookup lookup = MethodHandles.lookup();
        Class[] classArray2 = i.ym2_;
        Method method = MundoReflectionStub.NeverCall.class.getDeclaredMethod("a", classArray2);
        method.setAccessible(true);
        long l12 = ca.ym0_.getLong(lookup.unreflect(method), l11);
        Class[] classArray3 = classArray;
        Class[] classArray4 = classArray;
        w4 w42 = this;
        MethodHandles.Lookup lookup2 = MethodHandles.lookup();
        Method method2 = MundoReflectionStub.NeverCall.class.getDeclaredMethod("b", classArray2);
        method2.setAccessible(true);
        w42.ym2_ = l10 = classArray.getLong(lookup2.unreflect(method2), l11) - l12;
        Class[] classArray5 = new Class[1];
        classArray = classArray5;
        classArray5[0] = Object[].class;
        Method method3 = MundoReflectionStub.InvokeStub.class.getDeclaredMethod("invoke", classArray);
        method3.setAccessible(true);
        w42.ym12_ = method3;
        long l13 = classArray4.objectFieldOffset(MundoReflectionStub.Class.class.getDeclaredField("methods"));
        long l14 = classArray.getLong(clazz, l13);
        this.ym5_ = classArray.getInt(l14);
        this.ym8_ziweiym9_piyanym10_ = l12 - classArray3.getLong(MundoReflectionStub.NeverCall.class, l13) - l10 + l14;
    }
}

