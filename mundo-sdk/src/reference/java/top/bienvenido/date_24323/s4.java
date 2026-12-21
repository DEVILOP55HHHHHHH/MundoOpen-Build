/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.os.Parcelable;
import java.lang.reflect.Method;
import top.bienvenido.date_24323.d2;

public final class s4
extends d2 {
    public final d2 ym0_;
    public final Class ym2_;
    public final Object ym5_;

    public s4(d2 d22, Class clazz, Parcelable parcelable) {
        this.ym0_ = d22;
        this.ym2_ = clazz;
        this.ym5_ = parcelable;
    }

    @Override
    public final Object ym0_(Object object, Method method, Object[] objectArray) {
        Object[] objectArray2 = objectArray;
        s4 s42 = this;
        s4 s43 = s42;
        Class clazz = s42.ym2_;
        Object object2 = s43.ym5_;
        int n10 = objectArray2.length;
        for (int i10 = 0; i10 < n10; ++i10) {
            try {
                if (!clazz.isInstance(objectArray[i10])) continue;
            }
            catch (Exception exception) {}
            objectArray[i10] = object2;
            break;
        }
        return this.ym0_.ym0_(object, method, objectArray);
    }
}

