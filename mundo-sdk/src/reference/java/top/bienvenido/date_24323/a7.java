/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import java.lang.reflect.Method;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import top.bienvenido.date_24323.b3;
import top.bienvenido.date_24323.d2;
import top.bienvenido.date_24323.e5;
import top.bienvenido.date_24323.f4;
import top.bienvenido.date_24323.p0;

public abstract class a7
extends d2 {
    public static final Object ym0_(a7 a72, Object object, Object[] object2, p0 p02) {
        a72 = a72.ym2_();
        object2 = (object2 = object2[1]) instanceof Number ? ((Number)object2).intValue() : 0;
        return a72.invoke(p02, object, object2);
    }

    public abstract Function3 ym2_();

    public abstract Function1 ym0_();

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public Object ym0_(Object object, Method method, Object[] objectArray) {
        Object object2;
        block6: {
            Object object3;
            try {
                object2 = objectArray[0];
                if (!(object2 instanceof String)) return method.invoke(object, objectArray);
                if (Intrinsics.areEqual((Object)object2, (Object)b3.ym2_)) return method.invoke(object, objectArray);
                if (f4.ym15_ || !Intrinsics.areEqual((Object)object2, (Object)f4.ym2_)) break block6;
                d2.ym0_(objectArray, 1);
                object2 = method.invoke(object, objectArray);
                if (object2 == null) return null;
                object3 = object2;
                this.ym0_().invoke(object2);
            }
            catch (Exception exception) {
                return method.invoke(object, objectArray);
            }
            return object3;
        }
        object2 = e5.ym8_ziweiym9_piyanym10_.ym0_(arg_0 -> a7.ym0_(this, object2, objectArray, arg_0));
        if (object2 == null) return method.invoke(object, objectArray);
        Object object4 = object2;
        this.ym0_().invoke(object2);
        return object4;
    }
}

