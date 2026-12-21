/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.telephony.TelephonyManager;
import java.lang.reflect.Field;
import top.bienvenido.date_24323.b9;
import top.bienvenido.date_24323.ca;
import top.bienvenido.date_24323.d2;
import top.bienvenido.date_24323.g;
import top.bienvenido.date_24323.r2;
import top.bienvenido.date_24323.s2;
import top.bienvenido.date_24323.t2;
import top.bienvenido.date_24323.t4;
import top.bienvenido.date_24323.u2;
import top.bienvenido.date_24323.u4;
import top.bienvenido.date_24323.ym3_;
import top.bienvenido.date_24323.ym4_;

public final class p8
extends ym3_ {
    public static final p8 ym2_ = new p8();

    /*
     * Unable to fully structure code
     */
    @Override
    public final void ym0_() {
        block25: {
            block22: {
                block21: {
                    block23: {
                        block24: {
                            block20: {
                                block19: {
                                    var1_1 = u4.ym5_;
                                    this.ym0_ = var1_1;
                                    if ((var1_1 = b9.ym0_("phone", (d2)var1_1, null)) == null) break block23;
                                    if (!ym4_.ym18_5ym19_ && !ym4_.ym16_) break block24;
                                    var2_3 = null;
                                    var3_4 = TelephonyManager.class.getDeclaredField("sITelephony");
                                    var3_4.setAccessible(true);
                                    if ((var3_4.getModifiers() & 8) != 0) break block19;
                                    if (!var3_4.getType().isPrimitive()) ** GOTO lbl18
                                }
                                var4_6 = v0;
                                v0 = new r2((Field)var3_4);
                                break block20;
lbl18:
                                // 1 sources

                                var3_5 = ca.ym0_.objectFieldOffset((Field)var3_4);
                                var5_7 = v1;
                                try {
                                    v1 = new s2(var3_5);
                                    var4_6 = var5_7;
                                }
                                catch (Exception v2) {
                                    var4_6 = u2.ym0_;
                                }
                            }
                            var4_6.ym0_((Object)null, var2_3);
                        }
                        v3 = var1_1;
                        v4 = new int[4];
                        var1_1 = v4;
                        v4[0] = -1107875961;
                        v4[1] = 1141893961;
                        v4[2] = 666398025;
                        v4[3] = 1057163518;
                        var2_3 = g.ym2_;
                        var3_4 = v5;
                        v5 = new t4(var2_3);
                        v3.ym0_((int[])var1_1, (d2)var3_4);
                    }
                    if (ym4_.ym1_) {
                        b9.ym0_("ions", this.ym0_, null);
                    }
                    if ((var1_1 = b9.ym0_("isub", this.ym0_, null)) != null && ym4_.ym2_ && (var2_3 = g.ym5_) != null) {
                        v6 = var1_1;
                        var1_1 = v7;
                        v7 = new t4(var2_3);
                        v6.ym0_.ym0_(-652029243, var1_1);
                    }
                    if (b9.ym0_("telephony.registry", this.ym0_, null) != null && ym4_.ym20_) {
                        t2.ym0_("android.telephony.TelephonyRegistryManager", "sRegistry").ym0_((Object)null, (Object)null);
                    }
                    if (b9.ym0_("iphonesubinfo", this.ym0_, null) == null || !ym4_.ym20_ && !ym4_.ym16_) break block25;
                    this = null;
                    var1_1 = TelephonyManager.class.getDeclaredField("sIPhoneSubInfo");
                    var1_1.setAccessible(true);
                    if ((var1_1.getModifiers() & 8) != 0) break block21;
                    if (!var1_1.getType().isPrimitive()) ** GOTO lbl67
                }
                var2_3 = v8;
                v8 = new r2((Field)var1_1);
                break block22;
lbl67:
                // 1 sources

                var1_2 = ca.ym0_.objectFieldOffset((Field)var1_1);
                var3_4 = v9;
                try {
                    v9 = new s2(var1_2);
                    var2_3 = var3_4;
                }
                catch (Exception v10) {
                    var2_3 = u2.ym0_;
                }
            }
            var2_3.ym0_((Object)null, (Object)this);
            return;
        }
    }
}

