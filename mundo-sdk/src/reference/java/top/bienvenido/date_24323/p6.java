/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.app.NotificationChannel;
import java.lang.reflect.Method;
import top.bienvenido.date_24323.f4;
import top.bienvenido.date_24323.ym62_;
import top.bienvenido.date_24323.ym63_;
import top.bienvenido.date_24323.ym4_;
import top.bienvenido.mundo.blockade.sm.ym0_;

public final class p6
extends ym0_ {
    public final int ym2_;

    public p6() {
        int n10 = ym4_.ym1_ ? 3 : 1;
        this.ym2_ = n10;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public final Object ym0_(Object object, Method method, Object[] objectArray) {
        block6: {
            int n10;
            try {
                if (!f4.ym0_) {
                    return super.ym0_(object, method, objectArray);
                }
            }
            catch (Exception exception) {
                break block6;
            }
            {
                n10 = ((p6)object2).ym2_;
                if (objectArray.length <= n10) break block6;
            }
            {
                objectArray[n10] = ym62_.ym0_(f4.ym2_, String.valueOf(objectArray[n10]));
            }
        }
        Object object2 = super.ym0_(object, method, objectArray);
        if (object2 instanceof NotificationChannel) {
            ym63_.ym0_((NotificationChannel)object2, f4.ym2_);
        }
        return object2;
    }
}

