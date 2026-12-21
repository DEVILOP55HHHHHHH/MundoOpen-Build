/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import com.android.internal.infra.AndroidFuture;
import java.lang.reflect.Method;
import top.bienvenido.mundo.blockade.sm.ym0_;

public final class g9
extends ym0_ {
    public final AndroidFuture ym2_ = AndroidFuture.completedFuture(null);

    @Override
    public final Object ym0_(Object object, Method method, Object[] objectArray) {
        if (AndroidFuture.class.isAssignableFrom(method.getReturnType())) {
            return this.ym2_;
        }
        return super.ym0_(object, method, objectArray);
    }
}

