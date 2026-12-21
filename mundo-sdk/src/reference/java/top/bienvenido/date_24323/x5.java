/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.os.Build;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;
import sun.misc.Unsafe;
import top.bienvenido.date_24323.ca;
import top.bienvenido.date_24323.i;
import top.bienvenido.date_24323.w4;

public abstract class x5 {
    public static void ym0_() {
        if (Build.VERSION.SDK_INT >= 28) {
            int n10;
            Object[] objectArray;
            String string;
            Object object;
            w4 w42;
            String[] stringArray;
            block25: {
                w4 w43;
                String[] stringArray2 = new String[1];
                stringArray = stringArray2;
                stringArray2[0] = "L";
                w42 = w43;
                w43 = new w4(Class.forName("dalvik.system.VMRuntime"));
                object = null;
                string = "getRuntime";
                objectArray = i.ym5_;
                int n11 = w43.ym5_;
                for (n10 = 0; n10 < n11; ++n10) {
                    String string2 = string;
                    w4 w44 = w42;
                    long l10 = w42.ym8_ziweiym9_piyanym10_;
                    long l11 = n10;
                    l10 = l11 * w42.ym2_ + l10;
                    Unsafe unsafe = ca.ym0_;
                    w4 w45 = w42;
                    w4 w46 = w45;
                    Method method = w45.ym12_;
                    long l12 = w46.ym0_;
                    unsafe.putLong(method, l12, l10);
                    if (!Intrinsics.areEqual((Object)string2, (Object)w44.ym12_.getName())) continue;
                    object = w42.ym12_.invoke(object, objectArray);
                    break block25;
                }
                object = null;
            }
            w4 w47 = w42;
            string = "setHiddenApiExemptions";
            String[][] stringArrayArray = new String[1][];
            objectArray = stringArrayArray;
            stringArrayArray[0] = stringArray;
            try {
                n10 = w47.ym5_;
            }
            catch (Throwable throwable) {}
            for (int i10 = 0; i10 < n10; ++i10) {
                String string3 = string;
                w4 w48 = w42;
                long l13 = w42.ym8_ziweiym9_piyanym10_;
                long l14 = i10;
                l13 = l14 * w42.ym2_ + l13;
                Unsafe unsafe = ca.ym0_;
                w4 w49 = w42;
                w4 w410 = w49;
                Method method = w49.ym12_;
                long l15 = w410.ym0_;
                unsafe.putLong(method, l15, l13);
                if (!Intrinsics.areEqual((Object)string3, (Object)w48.ym12_.getName())) continue;
                w42.ym12_.invoke(object, objectArray);
                return;
            }
            return;
        }
    }
}

