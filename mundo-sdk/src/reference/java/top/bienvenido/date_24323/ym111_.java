/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.app.SyncNotedAppOp;
import java.lang.reflect.Method;
import top.bienvenido.date_24323.f4;
import top.bienvenido.date_24323.p2;
import top.bienvenido.mundo.blockade.sm.ym0_;

public final class ym111_
extends ym0_ {
    public final p2 ym2_;

    public ym111_() {
        p2 p22;
        ym111_ ym111_2 = p22;
        p22 = new p2("mOpMode");
        v1.ym2_ = ym111_2;
    }

    public final Object ym0_(Object object, Method method, Object[] objectArray) {
        block5: {
            object = super.ym0_(object, method, objectArray);
            try {
                if (!f4.ym0_) break block5;
            }
            catch (Exception exception) {}
            if (!(object instanceof SyncNotedAppOp)) break block5;
            Object object2 = object;
            p2 p22 = object3.ym2_;
            Object object3 = 0;
            p22.ym2_.ym0_(object, object3);
            return object2;
        }
        return object;
    }
}
