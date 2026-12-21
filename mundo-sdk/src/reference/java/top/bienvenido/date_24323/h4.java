/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.os.IBinder;
import top.bienvenido.date_24323.f4;
import top.bienvenido.date_24323.h6;
import top.bienvenido.date_24323.l6;
import top.bienvenido.date_24323.s0;

public final class h4
implements IBinder.DeathRecipient {
    public final /* synthetic */ IBinder ym0_;

    public h4(IBinder iBinder) {
        this.ym0_ = iBinder;
    }

    public final void binderDied() {
        block4: {
            try {
                this.ym0_.unlinkToDeath((IBinder.DeathRecipient)this, 0);
            }
            catch (Exception exception) {}
            if (!f4.ym0_) break block4;
            ((s0)l6.ym8_ziweiym9_piyanym10_.ym0_()).ym0_((IBinder)h6.ym2_, f4.ym2_, f4.ym5_, f4.ym12_, f4.ym1_);
            return;
        }
    }
}

