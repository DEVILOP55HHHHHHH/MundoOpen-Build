/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.app.ActivityThread;
import android.content.pm.PackageManager;
import android.os.Handler;
import android.permission.PermissionManager;
import java.util.Collections;
import top.bienvenido.date_24323.a8;
import top.bienvenido.date_24323.b3;
import top.bienvenido.date_24323.b7;
import top.bienvenido.date_24323.b8;
import top.bienvenido.date_24323.c7;
import top.bienvenido.date_24323.c8;
import top.bienvenido.date_24323.ca;
import top.bienvenido.date_24323.d1;
import top.bienvenido.date_24323.d2;
import top.bienvenido.date_24323.d7;
import top.bienvenido.date_24323.d8;
import top.bienvenido.date_24323.e6;
import top.bienvenido.date_24323.e7;
import top.bienvenido.date_24323.e8;
import top.bienvenido.date_24323.f7;
import top.bienvenido.date_24323.f8;
import top.bienvenido.date_24323.g8;
import top.bienvenido.date_24323.h6;
import top.bienvenido.date_24323.i7;
import top.bienvenido.date_24323.j;
import top.bienvenido.date_24323.j1;
import top.bienvenido.date_24323.j8;
import top.bienvenido.date_24323.k8;
import top.bienvenido.date_24323.l7;
import top.bienvenido.date_24323.n8;
import top.bienvenido.date_24323.o7;
import top.bienvenido.date_24323.p;
import top.bienvenido.date_24323.p2;
import top.bienvenido.date_24323.r2;
import top.bienvenido.date_24323.r7;
import top.bienvenido.date_24323.s2;
import top.bienvenido.date_24323.t4;
import top.bienvenido.date_24323.u2;
import top.bienvenido.date_24323.u4;
import top.bienvenido.date_24323.u7;
import top.bienvenido.date_24323.v7;
import top.bienvenido.date_24323.y7;
import top.bienvenido.date_24323.z7;
import top.bienvenido.date_24323.ym56_Bym57_;
import top.bienvenido.date_24323.ym58_;
import top.bienvenido.date_24323.ym59_;
import top.bienvenido.date_24323.ym3_;
import top.bienvenido.date_24323.ym4_;

public final class o8
extends ym3_ {
    public static final o8 ym2_ = new o8();

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static final void ym0_(o8 object, Object[] objectArray) {
        block5: {
            object.getClass();
            try {
                object = objectArray[1];
                int n10 = object instanceof Number ? ((Number)object).intValue() : 0;
                if ((n10 & 0x400000) == 0) return;
                if (!(object instanceof Long)) break block5;
                objectArray[1] = ((Number)object).longValue() & 0xFFFFFFFFFFBFFFFFL;
                return;
            }
            catch (Exception exception) {
                return;
            }
        }
        if (!(object instanceof Integer)) return;
        objectArray[1] = ((Number)object).intValue() & 0xFFBFFFFF;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Override
    public final void ym0_() {
        block34: {
            block32: {
                block33: {
                    block31: {
                        block30: {
                            this.ym0_ = u4.ym2_;
                            var1_1 = ActivityThread.getPackageManager();
                            if (var1_1 == null || (this = this.ym0_("package", var1_1)) == null) {
                                return;
                            }
                            var1_1 = this.ym12_;
                            var2_2 = ActivityThread.class.getDeclaredField("sPackageManager");
                            var2_2.setAccessible(true);
                            if ((var2_2.getModifiers() & 8) != 0) break block30;
                            if (!var2_2.getType().isPrimitive()) ** GOTO lbl18
                        }
                        var3_6 = v0;
                        v0 = new r2(var2_2);
                        break block31;
lbl18:
                        // 1 sources

                        var2_3 = ca.ym0_.objectFieldOffset(var2_2);
                        var4_9 = v1;
                        try {
                            v1 = new s2(var2_3);
                            var3_6 = var4_9;
                        }
                        catch (Exception v2) {
                            var3_6 = u2.ym0_;
                        }
                    }
                    var3_6.ym0_((Object)null, var1_1);
                    var1_1 = ym59_.ym0_;
                    this.ym0_.ym0_(686218487, var1_1);
                    var1_1 = v3;
                    v3 = new ym58_(v7.ym0_);
                    this.ym0_.ym0_(871155123, var1_1);
                    var1_1 = v4;
                    v4 = new ym58_(b8.ym0_);
                    this.ym0_.ym0_(1207111861, var1_1);
                    var1_1 = v5;
                    v5 = new c8();
                    this.ym0_.ym0_(1326102014, var1_1);
                    var1_1 = v6;
                    v6 = new ym58_(d8.ym0_);
                    this.ym0_.ym0_(-1039974701, var1_1);
                    var1_1 = v7;
                    v7 = new ym58_(e8.ym0_);
                    this.ym0_.ym0_(1725989837, var1_1);
                    var1_1 = v8;
                    v8 = new j1(f8.ym0_);
                    this.ym0_.ym0_(1600494599, var1_1);
                    var1_1 = v9;
                    v9 = new j1(g8.ym0_);
                    this.ym0_.ym0_(-150905391, var1_1);
                    var1_1 = v10;
                    v10 = new j8();
                    this.ym0_.ym0_(268353758, var1_1);
                    var1_1 = v11;
                    v11 = new n8();
                    var2_4 = ym4_.ym21_;
                    if (var2_4 && ym4_.ym1_ && !ym4_.ym37_) {
                        var3_6 = v12;
                        v12 = new p((n8)var1_1);
                        var1_1 = var3_6;
                    }
                    this.ym0_.ym0_(-1710913560, var1_1);
                    var1_1 = v13;
                    v13 = new k8();
                    this.ym0_.ym0_(-1550050946, var1_1);
                    var1_1 = v14;
                    v14 = new b7();
                    this.ym0_.ym0_(-432049674, var1_1);
                    var1_1 = v15;
                    v15 = new c7();
                    this.ym0_.ym0_(-59811990, var1_1);
                    v16 = new int[13];
                    var1_1 = v16;
                    v16[0] = 263663077;
                    v16[1] = 653544665;
                    v16[2] = 1321112681;
                    v16[3] = -125888630;
                    v16[4] = -1017315255;
                    v16[5] = 1036223380;
                    v16[6] = -2055791732;
                    v16[7] = -2120318040;
                    v16[8] = 1647146784;
                    v16[9] = 1762051604;
                    v16[10] = 689134333;
                    v16[11] = 1556563560;
                    v16[12] = 1543304065;
                    var3_6 = u4.ym5_;
                    this.ym0_((int[])var1_1, (d2)var3_6);
                    v17 = new int[2];
                    var1_1 = v17;
                    v17[0] = 1051878911;
                    v17[1] = 1784040466;
                    var4_9 = u4.ym15_;
                    this.ym0_((int[])var1_1, (d2)var4_9);
                    v18 = new int[3];
                    var1_1 = v18;
                    v18[0] = 125212131;
                    v18[1] = -254077928;
                    v18[2] = -1463700733;
                    var4_9 = u4.ym12_;
                    this.ym0_((int[])var1_1, (d2)var4_9);
                    if (!ym4_.ym0_) break block34;
                    v19 = new int[2];
                    var1_1 = v19;
                    v19[0] = 964371846;
                    v19[1] = -1655019925;
                    var4_9 = ym4_.ym5_ ? j.ym0_ : Collections.EMPTY_LIST;
                    var5_10 = v20;
                    v20 = new t4(var4_9);
                    this.ym0_((int[])var1_1, var5_10);
                    if (!ym4_.ym15_) break block34;
                    this.ym0_.ym0_(-2055791732, var3_6);
                    if (var2_4) {
                        try {
                            h6.ym2_.getClass();
                        }
                        catch (Exception v21) {}
                        v22 = h6.ym5_;
                        var1_1 = "mPreloadHandler";
                        var1_1 = new p2((String)var1_1).ym2_.ym0_(v22);
                        ** if (!(var1_1 instanceof Handler)) goto lbl128
lbl-1000:
                        // 1 sources

                        {
                            ((Handler)var1_1).sendEmptyMessage(0);
                        }
                        {
                        }
                    }
lbl128:
                    // 5 sources

                    if (!ym4_.ym20_) break block34;
                    var1_1 = v23;
                    v23 = new d7();
                    this.ym0_.ym0_(-1354875218, var1_1);
                    var1_1 = v24;
                    v24 = new e6();
                    v25 = var2_5 /* !! */  = PackageManager.class;
                    v24.ym0_(v25, "sPackageInfoCache");
                    v24.ym0_(var2_5 /* !! */ , "sApplicationInfoCache");
                    var2_5 /* !! */  = PermissionManager.class;
                    v26 = var2_5 /* !! */ ;
                    v24.ym0_(v26, "sPackageNamePermissionCache");
                    v24.ym0_(var2_5 /* !! */ , "sPermissionCache");
                    if (!ym4_.ym18_5ym19_) break block32;
                    var3_7 = ym4_.ym23_;
                    if (!var3_7) ** GOTO lbl150
                    var1_1.ym0_(var2_5 /* !! */ , "sPermissionRequestStateCache");
lbl150:
                    // 2 sources

                    var2_5 /* !! */  = b3.ym0_.getPackageManager().getClass();
                    if (!var3_7) break block33;
                    v27 = "sGetPackagesForUidCache";
lbl154:
                    // 2 sources

                    while (true) {
                        var3_8 = v27;
                        ** GOTO lbl161
                        break;
                    }
                }
                try {
                    v27 = "mGetPackagesForUidCache";
                    ** continue;
lbl161:
                    // 1 sources

                    var1_1.ym0_(var2_5 /* !! */ , var3_8);
                }
                catch (Exception v28) {}
            }
            if (ym4_.ym18_5ym19_) {
                var1_1 = v29;
                v29 = new e7();
                this.ym0_.ym0_(-945173823, var1_1);
                var1_1 = u4.ym8_ziweiym9_piyanym10_;
                this.ym0_.ym0_(-132294875, var1_1);
                if (ym4_.ym6_) {
                    var1_1 = v30;
                    v30 = new f7();
                    this.ym0_.ym0_(-1854171575, var1_1);
                }
            }
        }
        var1_1 = u4.ym8_ziweiym9_piyanym10_;
        this.ym0_.ym0_(-548994423, var1_1);
        var1_1 = v31;
        v31 = new i7();
        this.ym0_.ym0_(-109758974, var1_1);
        var1_1 = v32;
        v32 = new l7();
        this.ym0_.ym0_(-297395415, var1_1);
        var1_1 = v33;
        v33 = new o7();
        this.ym0_.ym0_(1374193809, var1_1);
        var1_1 = v34;
        v34 = new r7();
        this.ym0_.ym0_(-564624472, var1_1);
        var1_1 = v35;
        v35 = new u7();
        this.ym0_.ym0_(1786110784, var1_1);
        var1_1 = v36;
        v36 = new y7();
        this.ym0_.ym0_(-1530208819, var1_1);
        var1_1 = v37;
        v37 = new z7();
        this.ym0_.ym0_(-1280559169, var1_1);
        var1_1 = v38;
        v38 = new a8();
        this.ym0_.ym0_(1700882705, var1_1);
        ym56_Bym57_.ym0_.ym0_((d1)this);
    }
}

