/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.bluetooth.IBluetoothManagerCallback;
import java.lang.reflect.Method;
import top.bienvenido.date_24323.c1;
import top.bienvenido.date_24323.d2;
import top.bienvenido.date_24323.ym22_;
import top.bienvenido.date_24323.ym112_;

public final class ym100_
extends d2 {
    public final /* synthetic */ ym22_ ym0_;
    public final /* synthetic */ d2 ym2_;

    public ym100_(ym22_ ym22_2, d2 d22) {
        this.ym0_ = ym22_2;
        this.ym2_ = d22;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object ym0_(Object object, Method method, Object[] objectArray) {
        block8: {
            Object object2;
            block9: {
                ym112_ ym112_2;
                ym100_ ym100_2;
                Object object3;
                try {
                    object3 = objectArray[0];
                    if (!(object3 instanceof IBluetoothManagerCallback)) break block8;
                    int n = 0;
                    object2 = this.ym0_.get(object3);
                    if (object2 != null) break block9;
                    ym100_2 = this;
                }
                catch (Throwable throwable) {}
                object2 = ym112_2;
                d2 d22 = this.ym2_;
                ym112_2 = new ym112_((IBluetoothManagerCallback)object3, d22);
                ym100_2.ym0_.put(object3, object2);
                // empty try
            }
            objectArray[n] = object2;
        }
        if ((object = method.invoke(object, objectArray)) == null) {
            return null;
        }
        return c1.ym0_((Object)object, (d2)this.ym2_);
    }
}
