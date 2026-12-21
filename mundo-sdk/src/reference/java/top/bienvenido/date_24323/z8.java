/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.os.IBinder;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;
import top.bienvenido.date_24323.d2;
import top.bienvenido.date_24323.n4;

public final class z8
extends d2 {
    public final /* synthetic */ n4 ym0_;
    public final /* synthetic */ d2 ym2_;

    public z8(n4 n42, d2 d22) {
        this.ym0_ = n42;
        this.ym2_ = d22;
    }

    @Override
    public final Object ym0_(Object object, Method method, Object[] objectArray) {
        block4: {
            try {
                if (!Intrinsics.areEqual(method.getReturnType(), IBinder.class)) break block4;
            }
            catch (Exception exception) {}
            if (objectArray.length != 0) break block4;
            return this.ym0_;
        }
        return this.ym2_.ym0_(object, method, objectArray);
    }
}

