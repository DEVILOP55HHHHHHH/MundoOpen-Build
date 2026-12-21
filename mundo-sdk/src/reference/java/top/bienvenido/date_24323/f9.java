/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.content.pm.ApplicationInfo;
import top.bienvenido.date_24323.ca;
import top.bienvenido.date_24323.p2;
import top.bienvenido.date_24323.r2;
import top.bienvenido.date_24323.s2;
import top.bienvenido.date_24323.u2;
import top.bienvenido.date_24323.ym4_;

public abstract class f9 {
    public static final p2 ym0_;
    public static final p2 ym2_;
    public static final p2 ym5_;
    public static final p2 ym12_;
    public static final p2 ym8_ziweiym9_piyanym10_;
    public static final p2 ym15_;
    public static final p2 ym1_;
    public static final u2 ym20_;

    /*
     * Unable to fully structure code
     */
    static {
        block9: {
            block10: {
                block8: {
                    f9.ym0_ = new p2("sharedLibraryInfos");
                    f9.ym2_ = new p2("primaryCpuAbi");
                    f9.ym5_ = new p2("scanSourceDir");
                    f9.ym12_ = new p2("scanPublicSourceDir");
                    f9.ym8_ziweiym9_piyanym10_ = new p2("intent");
                    f9.ym15_ = new p2("networkSecurityConfigRes");
                    f9.ym1_ = new p2("mPath");
                    if (!ym4_.ym5_) break block10;
                    var0 = ApplicationInfo.class.getDeclaredField("credentialProtectedDataDir");
                    var0.setAccessible(true);
                    if ((var0.getModifiers() & 8) != 0) break block8;
                    if (!var0.getType().isPrimitive()) ** GOTO lbl21
                }
                var1_2 = v0;
                v0 = new r2(var0);
                break block9;
lbl21:
                // 1 sources

                var0_1 = ca.ym0_.objectFieldOffset(var0);
                var2_3 = v1;
                try {
                    v1 = new s2(var0_1);
                    var1_2 = var2_3;
                }
                catch (Exception v2) {
                    var1_2 = u2.ym0_;
                }
                break block9;
            }
            var1_2 = u2.ym0_;
        }
        f9.ym20_ = var1_2;
    }
}

