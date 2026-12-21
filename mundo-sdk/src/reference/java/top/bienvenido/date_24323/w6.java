/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.os.IBinder;
import top.bienvenido.date_24323.x6;

public final class w6
implements IBinder.DeathRecipient {
    public final IBinder ym0_;
    public final boolean ym2_;
    public final /* synthetic */ x6 ym5_;

    public w6(x6 x62, IBinder iBinder, boolean bl) {
        this.ym5_ = x62;
        this.ym0_ = iBinder;
        this.ym2_ = bl;
        try {
            iBinder.linkToDeath((IBinder.DeathRecipient)this, 0);
            return;
        }
        catch (Exception exception) {
            this.binderDied();
            return;
        }
    }

    public final void binderDied() {
        try {
            this.ym5_.ym0_(this.ym0_);
        }
        catch (Exception exception) {
            return;
        }
    }
}

