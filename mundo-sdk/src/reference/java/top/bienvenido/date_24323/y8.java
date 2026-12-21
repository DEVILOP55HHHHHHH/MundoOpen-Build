/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import java.lang.reflect.Method;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import top.bienvenido.date_24323.b9;
import top.bienvenido.date_24323.d2;
import top.bienvenido.date_24323.n9;

public final class y8
extends d2 {
    public final Function1 ym0_;

    public y8(Function1 function1) {
        this.ym0_ = function1;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public final Object ym0_(Object object, Method method, Object[] objectArray) {
        n9 n92;
        try {
            n92 = b9.ym0_;
            Object object2 = objectArray[0];
            int n10 = object2 != null ? object2.hashCode() : 0;
            n92 = (Pair)n92.ym0_(n10);
            if (n92 == null) return method.invoke(object, objectArray);
        }
        catch (Throwable throwable) {
            return method.invoke(object, objectArray);
        }
        return this.ym0_.invoke(n92.getFirst());
    }
}

