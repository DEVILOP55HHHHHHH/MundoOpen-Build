/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothManager;
import top.bienvenido.date_24323.b3;
import top.bienvenido.date_24323.ca;
import top.bienvenido.date_24323.n1;
import top.bienvenido.date_24323.p2;
import top.bienvenido.date_24323.r2;
import top.bienvenido.date_24323.s2;
import top.bienvenido.date_24323.t4;
import top.bienvenido.date_24323.u2;
import top.bienvenido.date_24323.u4;
import top.bienvenido.date_24323.ym99_;
import top.bienvenido.date_24323.ym22_;
import top.bienvenido.date_24323.ym96_;
import top.bienvenido.date_24323.ym100_;
import top.bienvenido.date_24323.ym3_;
import top.bienvenido.date_24323.ym4_;

public final class ym33_
extends ym3_ {
    public static final ym33_ ym2_ = new ym33_();

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public final void ym0_() {
        block13: {
            block15: {
                block14: {
                    block12: {
                        block11: {
                            this.ym0_ = var1_1 = u4.ym0_((n1)u4.ym5_);
                            var2_2 = ym4_.ym23_;
                            var3_7 /* !! */  = var2_2 ? ((var3_7 /* !! */  = (BluetoothManager)b3.ym0_.getSystemService(BluetoothManager.class)) != null ? var3_7 /* !! */ .getAdapter() : null) : BluetoothAdapter.getDefaultAdapter();
                            if (var3_7 /* !! */  == null) break block13;
                            var4_8 = v0;
                            var5_9 = new p2((String)"mManagerService").ym2_.ym0_((Object)var3_7 /* !! */ );
                            if (var5_9 == null || (this = this.ym0_("bluetooth_manager", var5_9)) == null) break block13;
                            if (!var2_2) break block14;
                            var2_3 = BluetoothAdapter.class.getDeclaredField("sAdapter");
                            var2_3.setAccessible(true);
                            if ((var2_3.getModifiers() & 8) != 0) break block11;
                            if (!var2_3.getType().isPrimitive()) ** GOTO lbl21
                        }
                        var3_7 /* !! */  = v1;
                        v1 = new r2(var2_3);
                        break block12;
lbl21:
                        // 1 sources

                        var2_4 = ca.ym0_.objectFieldOffset(var2_3);
                        var4_8 = v2;
                        try {
                            v2 = new s2(var2_4);
                            var3_7 /* !! */  = var4_8;
                        }
                        catch (Exception v3) {
                            var3_7 /* !! */  = u2.ym0_;
                        }
                    }
                    var3_7 /* !! */ .ym0_(null, null);
                    break block15;
                }
                var2_5 = this.ym12_;
                var4_8.ym2_.ym0_((Object)var3_7 /* !! */ , var2_5);
            }
            v4 = this;
            this = v5;
            v5 = new ym22_(0);
            var2_6 = v6;
            v6 = new ym100_((ym22_)this, var1_1);
            v4.ym0_.ym0_(-1296507092, (Object)var2_6);
            var2_6 = v7;
            v7 = new ym99_((ym22_)this, var1_1);
            v4.ym0_.ym0_(2097720179, (Object)var2_6);
            this = v8;
            v8 = new t4((Object)"02:00:00:00:00:00");
            v4.ym0_.ym0_(-110831682, (Object)this);
            if (ym4_.ym7_) {
                try {
                    ym96_.ym2_.ym0_();
                    return;
                }
                catch (Throwable v9) {}
            }
        }
    }
}
