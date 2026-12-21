/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import java.lang.reflect.Method;
import top.bienvenido.date_24323.d2;
import top.bienvenido.date_24323.ym22_;

public final class ym99_
extends d2 {
    public final /* synthetic */ ym22_ ym0_;
    public final /* synthetic */ d2 ym2_;

    public ym99_(ym22_ ym22_2, d2 d22) {
        this.ym0_ = ym22_2;
        this.ym2_ = d22;
    }

    @Override
    public final Object ym0_(Object object, Method method, Object[] objectArray) {
        block4: {
            Object object2;
            ym99_ ym99_2;
            try {
                ym99_2 = this;
                object2 = objectArray[0];
            }
            catch (Exception exception) {}
            object2 = ym99_2.ym0_.remove(object2);
            if (object2 == null) break block4;
            objectArray[0] = object2;
        }
        return this.ym2_.ym0_(object, method, objectArray);
    }
}

