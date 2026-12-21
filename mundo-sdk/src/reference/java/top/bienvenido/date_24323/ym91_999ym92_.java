/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;
import top.bienvenido.mundo.blockade.sm.ym0_;

public final class ym91_999ym92_
extends ym0_ {
    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public final Object ym0_(Object object, Method method, Object[] objectArray) {
        Object object2;
        try {
            object2 = objectArray[0];
        }
        catch (Exception exception) {
            return super.ym0_(object, method, objectArray);
        }
        {
            if (Intrinsics.areEqual((Object)object2, (Object)59) || Intrinsics.areEqual((Object)object2, (Object)60)) return 0;
            if (!Intrinsics.areEqual((Object)object2, (Object)92)) return super.ym0_(object, method, objectArray);
            return 0;
        }
    }
}

