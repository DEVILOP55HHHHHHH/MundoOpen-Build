/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.content.AttributionSourceState;
import java.lang.reflect.Method;
import top.bienvenido.date_24323.b3;
import top.bienvenido.date_24323.d2;
import top.bienvenido.date_24323.ym4_;
import top.bienvenido.mundo.blockade.sm.ym0_;

public final class ym105_
extends ym0_ {
    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object ym0_(Object object, Method method, Object[] objectArray) {
        try {
            AttributionSourceState attributionSourceState;
            if (ym4_.ym13_djym14_ && (attributionSourceState = (AttributionSourceState)d2.ym0_((Object[])objectArray, AttributionSourceState.class)) != null) {
                attributionSourceState.packageName = b3.ym2_;
                return super.ym0_(object, method, objectArray);
            }
            if (!(objectArray[2] instanceof String)) return super.ym0_(object, method, objectArray);
            objectArray[2] = b3.ym2_;
        }
        finally {
            return super.ym0_(object, method, objectArray);
        }
    }
}
