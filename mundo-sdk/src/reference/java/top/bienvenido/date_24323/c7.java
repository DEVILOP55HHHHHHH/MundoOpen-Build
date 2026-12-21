/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.content.ComponentName;
import java.lang.reflect.Method;
import kotlin.Unit;
import top.bienvenido.date_24323.e5;
import top.bienvenido.date_24323.f4;
import top.bienvenido.date_24323.p0;
import top.bienvenido.mundo.blockade.sm.ym0_;

public final class c7
extends ym0_ {
    public static final Unit ym0_(ComponentName componentName, Object[] object, p0 p02) {
        int n10 = (object = object[1]) instanceof Number ? ((Number)object).intValue() : 0;
        p02.ym0_(componentName, n10);
        return Unit.INSTANCE;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public final Object ym0_(Object object, Method method, Object[] objectArray) {
        block4: {
            if (f4.ym0_) {
                try {
                    ComponentName componentName = (ComponentName)objectArray[0];
                    if (componentName == null) break block4;
                    e5.ym8_ziweiym9_piyanym10_.ym0_(arg_0 -> c7.ym0_(componentName, objectArray, arg_0));
                }
                catch (Exception exception) {}
                return null;
            }
        }
        return super.ym0_(object, method, objectArray);
    }
}

