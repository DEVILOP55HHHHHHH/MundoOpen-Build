/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.os.IBinder;
import top.bienvenido.date_24323.j4;

public final class g4
implements IBinder.DeathRecipient {
    public final /* synthetic */ IBinder ym0_;
    public final /* synthetic */ j4 ym2_;

    public g4(IBinder iBinder, j4 j42) {
        this.ym0_ = iBinder;
        this.ym2_ = j42;
    }

    public final void binderDied() {
        try {
            g4 g42 = this;
            g4 g43 = g42;
            g42.ym0_.unlinkToDeath((IBinder.DeathRecipient)this, 0);
        }
        catch (Exception exception) {
            return;
        }
        g43.ym2_.ym5_ = null;
    }
}

