/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.app.ActivityManager;
import android.app.ActivityManagerNative;
import android.util.Singleton;
import top.bienvenido.date_24323.ca;
import top.bienvenido.date_24323.r2;
import top.bienvenido.date_24323.s2;
import top.bienvenido.date_24323.u2;
import top.bienvenido.date_24323.ym4_;

public abstract class u3 {
    public static final Singleton ym0_;

    /*
     * Unable to fully structure code
     */
    static {
        block21: {
            block19: {
                block18: {
                    block20: {
                        block17: {
                            block16: {
                                if (!ym4_.ym8_ziweiym9_piyanym10_) break block20;
                                var0 = ActivityManager.class.getDeclaredField("IActivityManagerSingleton");
                                var0.setAccessible(true);
                                if ((var0.getModifiers() & 8) != 0) break block16;
                                if (!var0.getType().isPrimitive()) ** GOTO lbl14
                            }
                            var1_4 = v0;
                            v0 = new r2(var0);
                            break block17;
lbl14:
                            // 1 sources

                            var0_1 = ca.ym0_.objectFieldOffset(var0);
                            var2_6 = v1;
                            try {
                                v1 = new s2(var0_1);
                                var1_4 = var2_6;
                            }
                            catch (Exception v2) {
                                var1_4 = u2.ym0_;
                            }
                        }
                        v3 = (Singleton)var1_4.ym0_(null);
                        break block21;
                    }
                    var0_2 = ActivityManagerNative.class.getDeclaredField("gDefault");
                    var0_2.setAccessible(true);
                    if ((var0_2.getModifiers() & 8) != 0) break block18;
                    if (!var0_2.getType().isPrimitive()) ** GOTO lbl38
                }
                var1_5 = v4;
                v4 = new r2(var0_2);
                break block19;
lbl38:
                // 1 sources

                var0_3 = ca.ym0_.objectFieldOffset(var0_2);
                var2_7 = v5;
                try {
                    v5 = new s2(var0_3);
                    var1_5 = var2_7;
                }
                catch (Exception v6) {
                    var1_5 = u2.ym0_;
                }
            }
            v3 = (Singleton)var1_5.ym0_(null);
        }
        u3.ym0_ = v3;
    }
}

