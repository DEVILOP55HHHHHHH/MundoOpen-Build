/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import top.bienvenido.date_24323.i;
import top.bienvenido.date_24323.t2;
import top.bienvenido.date_24323.u2;
import top.bienvenido.date_24323.ym4_;

public abstract class ea {
    public static final Object ym0_;
    public static final u2 ym2_;
    public static final u2 ym5_;
    public static final u2 ym12_;
    public static final u2 ym8_ziweiym9_piyanym10_;

    static {
        u2 u22;
        u2 u23;
        Class[] classArray;
        Class<?> clazz = Class.forName("dalvik.system.VMRuntime");
        Class[] classArray2 = i.ym2_;
        ym0_ = t2.ym0_(clazz, "getRuntime", classArray2).ym0_((Object)null, new Object[0]);
        if (ym4_.ym15_) {
            Class[] classArray3 = new Class[1];
            classArray = classArray3;
            classArray3[0] = String.class;
            u23 = t2.ym0_(clazz, "setProcessPackageName", classArray);
        } else {
            u23 = u2.ym0_;
        }
        ym2_ = u23;
        Class[] classArray4 = new Class[1];
        classArray = classArray4;
        classArray4[0] = Integer.TYPE;
        ym5_ = t2.ym0_(clazz, "setTargetSdkVersion", classArray);
        if (ym4_.ym1_) {
            Class[] classArray5 = new Class[1];
            classArray = classArray5;
            classArray5[0] = String.class;
            u22 = t2.ym0_(clazz, "setProcessDataDirectory", classArray);
        } else {
            u22 = u2.ym0_;
        }
        ym12_ = u22;
        ym8_ziweiym9_piyanym10_ = !ym4_.ym2_ ? t2.ym0_(clazz, "is64Bit", classArray2) : u2.ym0_;
    }
}

