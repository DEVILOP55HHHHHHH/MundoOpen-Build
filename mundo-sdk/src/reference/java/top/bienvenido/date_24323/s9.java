/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.content.res.ObbInfo;
import android.os.storage.StorageManager;
import top.bienvenido.date_24323.b9;
import top.bienvenido.date_24323.ca;
import top.bienvenido.date_24323.d2;
import top.bienvenido.date_24323.fa;
import top.bienvenido.date_24323.q;
import top.bienvenido.date_24323.q9;
import top.bienvenido.date_24323.r2;
import top.bienvenido.date_24323.r9;
import top.bienvenido.date_24323.s2;
import top.bienvenido.date_24323.t4;
import top.bienvenido.date_24323.u2;
import top.bienvenido.date_24323.u4;
import top.bienvenido.date_24323.z4;
import top.bienvenido.date_24323.ym3_;
import top.bienvenido.date_24323.ym4_;

public final class s9
extends ym3_ {
    public static final s9 ym2_ = new s9();

    /*
     * Unable to fully structure code
     */
    @Override
    public final void ym0_() {
        block21: {
            block23: {
                block24: {
                    block20: {
                        block19: {
                            block22: {
                                block18: {
                                    block17: {
                                        v0 = this;
                                        this = u4.ym5_;
                                        v0.ym0_ = this;
                                        var1_1 = "mount";
                                        var2_2 = ym4_.ym8_ziweiym9_piyanym10_;
                                        var3_7 = var2_2 != false ? null : "android.os.storage.IMountService$Stub";
                                        if ((this = b9.ym0_((String)var1_1, (d2)this, (String)var3_7)) == null) break block21;
                                        if (!var2_2) break block22;
                                        var1_1 = null;
                                        var2_3 = StorageManager.class.getDeclaredField("sStorageManager");
                                        var2_3.setAccessible(true);
                                        if ((var2_3.getModifiers() & 8) != 0) break block17;
                                        if (!var2_3.getType().isPrimitive()) ** GOTO lbl23
                                    }
                                    var3_7 = v1;
                                    v1 = new r2(var2_3);
                                    break block18;
lbl23:
                                    // 1 sources

                                    var2_4 = ca.ym0_.objectFieldOffset(var2_3);
                                    var4_8 = v2;
                                    try {
                                        v2 = new s2(var2_4);
                                        var3_7 = var4_8;
                                    }
                                    catch (Exception v3) {
                                        var3_7 = u2.ym0_;
                                    }
                                }
                                var3_7.ym0_((Object)null, var1_1);
                                break block23;
                            }
                            if (!ym4_.ym5_) break block24;
                            var1_1 = null;
                            var2_5 = StorageManager.class.getDeclaredField("sMountService");
                            var2_5.setAccessible(true);
                            if ((var2_5.getModifiers() & 8) != 0) break block19;
                            if (!var2_5.getType().isPrimitive()) ** GOTO lbl49
                        }
                        var3_7 = v4;
                        v4 = new r2(var2_5);
                        break block20;
lbl49:
                        // 1 sources

                        var2_6 = ca.ym0_.objectFieldOffset(var2_5);
                        var4_9 = v5;
                        try {
                            v5 = new s2(var2_6);
                            var3_7 = var4_9;
                        }
                        catch (Exception v6) {
                            var3_7 = u2.ym0_;
                        }
                    }
                    var3_7.ym0_((Object)null, var1_1);
                }
                var1_1 = v7;
                v7 = new t4("mounted");
                this.ym0_.ym0_(-1526098847, var1_1);
            }
            v8 = this;
            this = v9;
            v9 = new z4(ObbInfo.class, new q9((Object)r9.ym0_));
            v8.ym0_.ym0_(-123808234, this);
            this = fa.ym2_;
            v8.ym0_.ym0_(-1850562866, this);
            if (ym4_.ym21_ && !q.ym0_(this = Class.forName("android.common.HwFrameworkFactory"), "sFactory")) {
                q.ym0_(this, "obj");
                return;
            }
        }
    }
}

