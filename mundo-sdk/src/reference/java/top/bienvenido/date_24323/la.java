/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.view.WindowManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import top.bienvenido.date_24323.a;
import top.bienvenido.date_24323.d1;
import top.bienvenido.date_24323.d2;
import top.bienvenido.date_24323.i;
import top.bienvenido.date_24323.ja;
import top.bienvenido.date_24323.ka;
import top.bienvenido.date_24323.p9;
import top.bienvenido.date_24323.t2;
import top.bienvenido.date_24323.t4;
import top.bienvenido.date_24323.u4;
import top.bienvenido.date_24323.z4;
import top.bienvenido.date_24323.ym3_;
import top.bienvenido.date_24323.ym4_;

public final class la
extends ym3_ {
    public static final la ym2_ = new la();

    public static final Unit ym0_(p9 p92, WindowManager.LayoutParams layoutParams, String string) {
        layoutParams.packageName = string;
        int n10 = layoutParams.type;
        if (a.ym0_(p92.ym0_, p92.ym2_, n10) >= 0) {
            layoutParams.type = 2038;
        }
        return Unit.INSTANCE;
    }

    @Override
    public final void ym0_() {
        Object object;
        Object object2 = u4.ym5_;
        ((ym3_)object6).ym0_ = object2;
        Class<?> clazz = Class.forName("android.view.WindowManagerGlobal");
        Class<WindowManager.LayoutParams> clazz2 = t2.ym0_(clazz, "getWindowSession", object = i.ym2_).ym0_((Object)null, new Object[0]);
        if (clazz2 != null) {
            z4 z42;
            Object object3;
            d1 d12;
            Object object4 = d12;
            object2 = new d1((Object)clazz2, (d2)object2).ym12_;
            t2.ym0_(clazz, "sWindowSession").ym0_((Object)null, object2);
            int[] nArray = new int[7];
            object2 = nArray;
            nArray[0] = 96417;
            nArray[1] = -52475205;
            nArray[2] = -920924064;
            nArray[3] = -554281187;
            nArray[4] = -1246845601;
            nArray[5] = -129352154;
            nArray[6] = 716732643;
            clazz2 = WindowManager.LayoutParams.class;
            if (ym4_.ym8_ziweiym9_piyanym10_) {
                new p9(0).ym2_ = 5;
                int[] nArray2 = new int[5];
                object3 = nArray2;
                nArray2[0] = 2002;
                nArray2[1] = 2003;
                nArray2[2] = 2006;
                nArray2[3] = 2007;
                nArray2[4] = 2010;
                new p9(0).ym0_ = (int[])object3;
                object3 = (arg_0, arg_1) -> la.ym0_(new p9(0), arg_0, arg_1);
            } else {
                ja ja2;
                object3 = ja2;
                ja2 = new ja((Object)ka.ym0_);
            }
            d1 d13 = object4;
            object4 = z42;
            z42 = new z4(clazz2, (Function2)object3);
            d13.ym0_((int[])object2, (d2)object4);
            object2 = d13.ym12_;
        } else {
            object2 = null;
        }
        clazz2 = "window";
        object = t2.ym0_(clazz, "getWindowManagerService", object).ym0_((Object)null, new Object[0]);
        if (object != null && (object6 = ((ym3_)object6).ym0_((String)((Object)clazz2), object)) != null) {
            Class<?> clazz3 = clazz;
            clazz = ((d1)object6).ym12_;
            t2.ym0_(clazz3, "sWindowManagerService").ym0_((Object)null, (Object)clazz);
            clazz = "com.android.internal.policy.";
            if (!ym4_.ym2_) {
                clazz = (String)((Object)clazz) + "impl.";
            }
            t2.ym0_(clazz + "PhoneWindow$WindowManagerHolder", "sWindowManager").ym0_((Object)null, ((d1)object6).ym12_);
            if (object2 != null) {
                t4 t42;
                Object object5 = object6;
                Object object6 = t42;
                t42 = new t4(object2);
                ((d1)object5).ym0_.ym0_(1788161260, object6);
                return;
            }
        }
    }
}

