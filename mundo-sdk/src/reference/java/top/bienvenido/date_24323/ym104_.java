/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import java.lang.reflect.Method;
import java.util.Collections;
import kotlin.jvm.internal.Intrinsics;
import top.bienvenido.date_24323.d2;
import top.bienvenido.date_24323.f4;

public final class ym104_
extends d2 {
    public static final ym104_ ym0_ = new ym104_();

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object ym0_(Object object, Method method, Object[] objectArray) {
        try {
            Object object2 = objectArray[0];
            object2 = object2 != null ? object2.toString() : null;
            if (!Intrinsics.areEqual((Object)f4.ym2_, (Object)object2)) return method.invoke(object, objectArray);
            return Collections.EMPTY_LIST;
        }
        catch (Exception exception) {
            return method.invoke(object, objectArray);
        }
    }
}
