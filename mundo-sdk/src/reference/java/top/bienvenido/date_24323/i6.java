/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import java.lang.reflect.Method;
import kotlin.jvm.functions.Function1;
import top.bienvenido.date_24323.d2;
import top.bienvenido.date_24323.j6;
import top.bienvenido.date_24323.t4;

public final class i6
extends d2 {
    public final /* synthetic */ Function1 ym0_;
    public final /* synthetic */ j6 ym2_;

    public i6(Function1 function1, j6 j62) {
        this.ym0_ = function1;
        this.ym2_ = j62;
    }

    @Override
    public final Object ym0_(Object object, Method method, Object[] objectArray) {
        block7: {
            block6: {
                try {
                    object = method.invoke(object, objectArray);
                    if (object == null) break block6;
                }
                catch (Exception exception) {}
                Function1 function1 = d22.ym0_;
                Object object2 = object;
                d2 d22 = d22.ym2_;
                object = function1.invoke(object2);
                d2 d23 = d22;
                ((j6)d23).ym0_ = new t4(object);
                return object;
                break block7;
            }
            return null;
        }
        return null;
    }
}

