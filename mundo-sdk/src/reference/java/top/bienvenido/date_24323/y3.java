/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.content.Intent;
import android.os.IBinder;
import java.lang.reflect.Method;
import kotlin.collections.ArraysKt;
import top.bienvenido.date_24323.a1;
import top.bienvenido.mundo.blockade.sm.ym0_;

public final class y3
extends ym0_ {
    @Override
    public final Object ym0_(Object object, Method method, Object[] objectArray) {
        block6: {
            Object[] objectArray2;
            try {
                objectArray2 = method.getParameterTypes();
            }
            catch (Exception exception) {}
            int n10 = ArraysKt.lastIndexOf((Object[])objectArray2, IBinder.class);
            if (n10 < 0) break block6;
            int n11 = ArraysKt.indexOf((Object[])objectArray2, Intent.class);
            if (n11 < 0) break block6;
            Object[] objectArray3 = objectArray;
            int n12 = n11;
            Object[] objectArray4 = objectArray;
            int n13 = n10;
            Intent intent = (Intent)objectArray[n11];
            objectArray3[n12] = a1.ym0_((IBinder)objectArray4[n13], intent);
        }
        return super.ym0_(object, method, objectArray);
    }
}

