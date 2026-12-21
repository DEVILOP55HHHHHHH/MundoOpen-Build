/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.content.Context;
import android.nfc.NfcAdapter;
import top.bienvenido.date_24323.b3;
import top.bienvenido.date_24323.ca;
import top.bienvenido.date_24323.r2;
import top.bienvenido.date_24323.s2;
import top.bienvenido.date_24323.u2;
import top.bienvenido.date_24323.u4;
import top.bienvenido.date_24323.ym3_;

public final class o6
extends ym3_ {
    public static final o6 ym2_ = new o6();

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Override
    public final void ym0_() {
        block14: {
            block13: {
                block12: {
                    block11: {
                        var1_1 /* !! */  = NfcAdapter.getDefaultAdapter((Context)b3.ym0_);
                        if (var1_1 /* !! */  == null) break block13;
                        var2_2 = NfcAdapter.class.getDeclaredField("sService");
                        var2_2.setAccessible(true);
                        if ((var2_2.getModifiers() & 8) != 0) break block11;
                        if (!var2_2.getType().isPrimitive()) ** GOTO lbl15
                    }
                    var3_4 = v0;
                    v0 = new r2(var2_2);
                    break block12;
lbl15:
                    // 1 sources

                    var2_3 = ca.ym0_.objectFieldOffset(var2_2);
                    var4_5 = v1;
                    try {
                        v1 = new s2(var2_3);
                        var3_4 = var4_5;
                    }
                    catch (Exception v2) {
                        var3_4 = u2.ym0_;
                    }
                }
                var1_1 /* !! */  = var3_4.ym0_(var1_1 /* !! */ );
                if (var1_1 /* !! */  == null) break block13;
                this.ym0_ = u4.ym5_;
                if ((this = this.ym0_("nfc", var1_1 /* !! */ )) != null) break block14;
            }
            return;
        }
        var3_4.ym0_((Object)null, this.ym12_);
    }
}

