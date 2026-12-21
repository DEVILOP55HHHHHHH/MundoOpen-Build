/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.app.servertransaction.ClientTransaction;
import java.lang.reflect.Method;
import java.util.List;
import kotlin.jvm.functions.Function1;
import top.bienvenido.date_24323.i;
import top.bienvenido.date_24323.q2;
import top.bienvenido.date_24323.u2;

public final class ym76_
implements Function1 {
    public final u2 ym0_;

    public ym76_() {
        q2 q22;
        Method method = ClientTransaction.class.getDeclaredMethod("getCallbacks", i.ym2_);
        method.setAccessible(true);
        u2 u22 = q22;
        try {
            q22 = new q2(method);
        }
        catch (Exception exception) {
            u22 = u2.ym0_;
        }
        this.ym0_ = u22;
    }

    public final Object invoke(Object object) {
        ym76_ ym76_2 = ym76_3;
        ym76_ ym76_3 = (ClientTransaction)object;
        return (List)ym76_2.ym0_.ym0_((Object)ym76_3, new Object[0]);
    }
}

