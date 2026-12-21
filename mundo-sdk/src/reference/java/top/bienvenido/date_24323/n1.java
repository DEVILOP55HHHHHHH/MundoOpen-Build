/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;
import top.bienvenido.date_24323.b3;
import top.bienvenido.date_24323.d2;
import top.bienvenido.date_24323.f4;

public class n1
extends d2 {
    @Override
    public Object ym0_(Object object, Method method, Object[] objectArray) {
        if (f4.ym0_) {
            String string = f4.ym2_;
            int n10 = objectArray.length;
            for (int i10 = 0; i10 < n10; ++i10) {
                if (!Intrinsics.areEqual((Object)string, (Object)objectArray[i10])) continue;
                objectArray[i10] = b3.ym2_;
            }
        }
        return method.invoke(object, objectArray);
    }
}

