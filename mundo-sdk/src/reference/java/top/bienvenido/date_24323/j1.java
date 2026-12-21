/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.content.pm.ParceledListSlice;
import java.lang.reflect.Method;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import top.bienvenido.date_24323.d2;
import top.bienvenido.date_24323.e5;
import top.bienvenido.date_24323.g1;
import top.bienvenido.date_24323.j;
import top.bienvenido.date_24323.p0;

public final class j1
extends d2 {
    public final Function2 ym0_;

    public j1(Function2 function2) {
        this.ym0_ = function2;
    }

    public static final List ym0_(j1 j12, Object[] object, p0 p02) {
        j12 = j12.ym0_;
        object = (object = object[0]) instanceof Number ? ((Number)object).intValue() : 0;
        return (List)j12.invoke(p02, object);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public final Object ym0_(Object object, Method method, Object[] objectArray) {
        Object object2;
        block9: {
            Object object3;
            block8: {
                block7: {
                    Object object4;
                    Method method2;
                    try {
                        method2 = method;
                        object4 = object;
                    }
                    catch (Exception exception) {}
                    object = g1.ym0_(method2.invoke(object4, objectArray));
                    if (object != null) break block7;
                    object = Collections.EMPTY_LIST;
                }
                object3 = (List)e5.ym8_ziweiym9_piyanym10_.ym0_(arg_0 -> j1.ym0_((j1)object3, objectArray, arg_0));
                if (object3 != null) break block8;
                object3 = Collections.EMPTY_LIST;
                break block9;
            }
            object3 = CollectionsKt.plus((Collection)object, (Iterable)object3);
            if (!ParceledListSlice.class.isAssignableFrom(method.getReturnType())) return object3;
            return g1.ym0_((List)object3);
        }
        if (ParceledListSlice.class.isAssignableFrom(method.getReturnType())) {
            object2 = j.ym0_;
            return object2;
        }
        object2 = Collections.EMPTY_LIST;
        return object2;
    }
}

