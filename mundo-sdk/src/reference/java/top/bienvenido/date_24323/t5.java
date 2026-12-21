/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.os.IBinder;
import top.bienvenido.date_24323.s5;
import top.bienvenido.date_24323.u5;
import top.bienvenido.date_24323.ym11_;

public final class t5
implements IBinder.DeathRecipient {
    public final /* synthetic */ IBinder ym0_;
    public final /* synthetic */ s5 ym2_;

    public t5(IBinder iBinder, s5 s52) {
        this.ym0_ = iBinder;
        this.ym2_ = s52;
    }

    public static final void ym0_(IBinder iBinder, t5 t52, s5 s52) {
        s5 s53;
        try {
            s53 = s52;
            iBinder.unlinkToDeath((IBinder.DeathRecipient)t52, 0);
        }
        catch (Exception exception) {
            return;
        }
        u5.ym2_(s53);
    }

    public final void binderDied() {
        t5 t52 = this;
        ym11_.ym2_.execute(() -> t5.ym0_(this.ym0_, t52, t52.ym2_));
    }
}

