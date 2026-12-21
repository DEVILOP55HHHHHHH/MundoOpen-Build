/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.content.ComponentName;
import java.lang.reflect.Method;
import top.bienvenido.date_24323.e5;
import top.bienvenido.date_24323.p0;
import top.bienvenido.mundo.blockade.sm.ym0_;

public final class b7
extends ym0_ {
    public static final int ym0_(ComponentName componentName, p0 p02) {
        return p02.ym0_(componentName);
    }

    @Override
    public final Object ym0_(Object object, Method method, Object[] objectArray) {
        block5: {
            Object object2;
            try {
                object2 = (ComponentName)objectArray[0];
                if (object2 == null) break block5;
            }
            catch (Exception exception) {}
            object2 = (Integer)e5.ym8_ziweiym9_piyanym10_.ym0_(arg_0 -> b7.ym0_((ComponentName)object2, arg_0));
            if (object2 == null) break block5;
            int n10 = ((Number)object2).intValue();
            if (n10 < 0) break block5;
            return n10;
        }
        return super.ym0_(object, method, objectArray);
    }
}

