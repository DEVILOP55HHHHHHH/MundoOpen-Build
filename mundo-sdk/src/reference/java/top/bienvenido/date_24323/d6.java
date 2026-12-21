/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import java.lang.reflect.Method;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import top.bienvenido.date_24323.i;
import top.bienvenido.date_24323.q2;
import top.bienvenido.date_24323.u2;

public final class d6
implements Function1 {
    public final u2 ym0_;

    public d6() {
        q2 q22;
        Object object = "clear";
        Object object2 = i.ym2_;
        Class<?> clazz = Class.forName("android.app.PropertyInvalidatedCache$CacheMap");
        object = clazz.getDeclaredMethod((String)object, (Class<?>)object2);
        ((Method)object).setAccessible(true);
        object2 = q22;
        try {
            q22 = new q2((Method)object);
        }
        catch (Exception exception) {
            try {
                object2 = u2.ym0_;
            }
            catch (Exception exception2) {
                object2 = u2.ym0_;
            }
        }
        this.ym0_ = object2;
    }

    public final Object invoke(Object object) {
        this.ym0_.ym0_(object, new Object[0]);
        return Unit.INSTANCE;
    }
}

