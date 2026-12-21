/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.net.Uri;
import android.os.IBinder;
import android.os.Process;
import java.io.Serializable;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import top.bienvenido.date_24323.a;
import top.bienvenido.date_24323.b1;
import top.bienvenido.date_24323.b3;
import top.bienvenido.date_24323.k4;
import top.bienvenido.date_24323.m3;
import top.bienvenido.date_24323.n6;
import top.bienvenido.date_24323.n9;
import top.bienvenido.date_24323.o9;
import top.bienvenido.date_24323.r5;
import top.bienvenido.date_24323.s;
import top.bienvenido.date_24323.s5;
import top.bienvenido.date_24323.t5;
import top.bienvenido.date_24323.u;
import top.bienvenido.date_24323.u8;
import top.bienvenido.date_24323.w3;
import top.bienvenido.date_24323.x4;
import top.bienvenido.date_24323.ym11_;
import top.bienvenido.mundo.common.initialize.MNative;
import top.bienvenido.mundo.manifest.MundoService;

public abstract class u5 {
    public static Triple ym0_;
    public static final u8 ym2_;
    public static final u8 ym5_;
    public static final u8 ym12_;
    public static String ym8_ziweiym9_piyanym10_;
    public static int ym15_;

    public static final Unit ym0_(int n10, u u10, int n11) {
        if (u10 == null) {
            return Unit.INSTANCE;
        }
        String cfr_ignored_0 = "Cache stub success -> " + n11;
        Integer n12 = n10;
        Integer n13 = n11;
        ym0_ = new Triple((Object)n12, (Object)u10, (Object)n13);
        return Unit.INSTANCE;
    }

    public static final void ym2_(int n10) {
        int n11 = n10;
        n10 = 0;
        try {
            u5.ym0_(n11, n10 != 0, (arg_0, arg_1) -> u5.ym0_(n11, arg_0, arg_1));
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    public static final void ym2_(int n10, s5 object) {
        String cfr_ignored_0 = "Using cache stub -> " + n10;
        u5.ym0_((s5)object);
        if (ym15_ == 0) {
            for (n10 = 1; n10 < 25; ++n10) {
                try {
                    object = u5.ym2_.ym0_;
                }
                catch (Exception exception) {}
                if (a.ym0_(((n9)object).ym0_, ((n9)object).ym5_, n10) >= 0) {
                    continue;
                }
                break;
            }
            n10 = 0;
            int n11 = n10;
            u5.ym0_(n11);
            ym15_ = n11;
            return;
        }
    }

    public static final Unit ym0_(s5 s52, u object, int n10) {
        s52.ym20_ = object;
        s52.ym18_5ym19_ = n10;
        u5.ym0_(s52);
        if (ym15_ == 0) {
            int n11;
            for (n11 = 1; n11 < 25; ++n11) {
                try {
                    object = u5.ym2_.ym0_;
                }
                catch (Exception exception) {}
                if (a.ym0_(((n9)object).ym0_, ((n9)object).ym5_, n11) >= 0) {
                    continue;
                }
                break;
            }
            n11 = 0;
            int n12 = n11;
            u5.ym0_(n12);
            ym15_ = n12;
        }
        return Unit.INSTANCE;
    }

    public static final void ym5_(int n10, s5 s52) {
        u5.ym0_(n10, true, (arg_0, arg_1) -> u5.ym0_(s52, arg_0, arg_1));
    }

    public static final void ym5_(int n10) {
        block7: {
            boolean bl;
            block9: {
                block8: {
                    Triple triple;
                    try {
                        triple = ym0_;
                        if (triple == null) break block7;
                    }
                    catch (Exception exception) {}
                    if (((Number)triple.getFirst()).intValue() != n10) break block7;
                    triple = ((u)triple.getSecond()).asBinder();
                    if (!triple.isBinderAlive()) break block8;
                    if (!triple.pingBinder()) break block8;
                    bl = true;
                    break block9;
                }
                bl = false;
            }
            if (bl) break block7;
            ym0_ = null;
            u5.ym0_(n10);
            return;
        }
    }

    static {
        ym2_ = new u8();
        ym5_ = new u8();
        ym12_ = new u8();
        ym8_ziweiym9_piyanym10_ = "";
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void ym0_(int var0, boolean var1_3, Function2 var2_4) {
        block24: {
            block25: {
                block26: {
                    block22: {
                        block23: {
                            block21: {
                                try {
                                    var3_5 = b3.ym0_;
                                    v0 = var3_5.getContentResolver();
                                    var4_6 = b3.ym2_;
                                    var5_7 = Uri.parse((String)("content://" + (var4_6 + ".provider.stub" + var0)));
                                    v1 = String.valueOf(var0);
                                    var5_7 = null;
                                }
                                catch (Exception v2) {
                                    return;
                                }
                                b1.ym0_.getClass();
                                var6_9 /* !! */  = b1.ym2_;
                                var6_9 /* !! */ .putBoolean("mundo_base_bundle", r5.ym2_.ym23_("com.google.android.gms"));
                                var5_7 = v0.call(var5_7, v1, (String)var5_7, var6_9 /* !! */ );
                                if (var5_7 != null) break block21;
                                var2_4.invoke(null, (Object)0);
                                return;
                            }
                            var6_9 /* !! */  = var5_7.getBinder("user_handler");
                            v3 = var5_7;
                            var5_8 = v3.getInt("user_pid", 0);
                            var7_10 = v3.getBoolean("MundoAppThread", false);
                            if (var6_9 /* !! */  == null) break block22;
                            v4 = var6_9 /* !! */ ;
                            var8_11 = v4.queryLocalInterface("MundoAppThread");
                            if (var8_11 == null) break block23;
                            if (!(var8_11 instanceof u)) break block23;
                            var6_9 /* !! */  = (u)var8_11;
                        }
                        var8_11 = v5;
                        v5 = new s((IBinder)var6_9 /* !! */ );
                        var6_9 /* !! */  = var8_11;
                    }
                    var6_9 /* !! */  = null;
                    if (var6_9 /* !! */  == null) break block24;
                    if (!var7_10) break block25;
                    if (!var1_3) break block26;
                    if (var5_8 == 0) ** GOTO lbl57
                    try {
                        Process.killProcess((int)var5_8);
lbl57:
                        // 1 sources

                        var6_9 /* !! */ .ym15_();
                    }
                    catch (Exception v6) {}
                }
                var0_1 = null;
                var2_4.invoke(var0_1, (Object)var5_8);
                return;
            }
            v7 = var3_5;
            var2_4.invoke((Object)var6_9 /* !! */ , (Object)var5_8);
            v7.startService(new Intent().setComponent(new ComponentName(var4_6, MundoService.Companion.STUB.class.getName() + var0)));
            return;
        }
        var0_2 = null;
        var2_4.invoke(var0_2, (Object)var5_8);
    }

    public static void ym0_(int n10) {
        ym11_.ym2_.execute(() -> u5.ym2_(n10));
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void ym0_(int n10, s5 s52) {
        block7: {
            s5 s53;
            int n11;
            try {
                IBinder iBinder;
                Triple triple = ym0_;
                ym0_ = null;
                if (triple == null || ((Number)triple.getFirst()).intValue() != n10 || !((iBinder = ((u)triple.getSecond()).asBinder()).isBinderAlive() && iBinder.pingBinder())) break block7;
                n11 = n10;
                s53 = s52;
                s52.ym18_5ym19_ = ((Number)triple.getThird()).intValue();
                s52.ym20_ = (u)triple.getSecond();
            }
            catch (Exception exception) {
                return;
            }
            ym11_.ym2_.execute(() -> u5.ym2_(n11, s53));
            return;
        }
        int n12 = n10;
        s5 s54 = s52;
        ym11_.ym2_.execute(() -> u5.ym5_(n12, s54));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void ym0_(s5 var0) {
        var1_1 = var0.ym20_;
        if (var1_1 != null) ** GOTO lbl-1000
        {
            catch (Exception v0) {
                ** GOTO lbl-1000
            }
        }
        try {}
        catch (Exception v1) {
            return;
        }
        {
            v2 = var0;
            u5.ym2_(v2);
            v2.ym1_ = false;
            v2.ym6_.open();
            return;
lbl-1000:
            // 1 sources

            {
                var2_3 = var0.ym18_5ym19_;
                if (var2_3 == 0) ** GOTO lbl-1000
            }
            {
                var3_5 = u5.ym5_;
            }
            {
                ** synchronized (var3_5)
            }
lbl-1000:
            // 1 sources

            {
                try {
                    var3_5.ym0_.ym0_(var2_3, var0);
                }
                catch (Throwable var1_2) {}
                {
                    throw var1_2;
                }
            }
        }
lbl-1000:
        // 2 sources

        {
            v3 = var0;
            v4 = var1_1;
            v5 = var0;
            v6 = v5;
            v7 = v5;
            v8 = v5;
            v9 = v5;
            var1_1 = var1_1.asBinder();
        }
        {
            var1_1.linkToDeath((IBinder.DeathRecipient)new t5((IBinder)var1_1, var0), 0);
            var1_1 = v6.ym0_;
            var2_4 = v7.ym2_;
            var3_5 = v8.ym5_;
            var4_6 = v9.ym12_;
            v10 = var1_1;
            var1_1 = u5.ym8_ziweiym9_piyanym10_;
            v4.ym0_((String)v10, var2_4, (String)var3_5, var4_6, (String)var1_1);
            v3.ym6_.open();
            return;
        }
lbl-1000:
        // 1 sources

        {
            v11 = var0;
            u5.ym2_(v11);
            v11.ym1_ = false;
            v11.ym6_.open();
        }
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    public static void ym2_(s5 object) {
        Object object2 = object;
        w3.ym2_.ym0_((s5)object);
        u8 u82 = ym2_;
        int n10 = ((s5)object).ym8_ziweiym9_piyanym10_;
        // MONITORENTER : u82
        {
            catch (Exception exception) {
                return;
            }
        }
        u82.ym0_.ym2_(n10);
        ym5_.ym2_(((s5)object).ym18_5ym19_);
        u8 u83 = ym12_;
        object = ((s5)object).ym5_;
        int n11 = ((String)object).hashCode() + ((s5)object).ym2_.hashCode();
        u83.ym2_(n11);
        n6.ym2_.getClass();
        n6.ym0_((s5)object2);
        return;
        catch (Throwable throwable) {
            // MONITOREXIT : u82
            throw throwable;
        }
    }

    public static s5 ym2_(String object, String string, String string2) {
        s5 s52 = u5.ym0_(string, string2);
        if (s52 == null) {
            if ((object = u5.ym0_((String)object, string, string2)) != null) {
                Object object2 = object;
                ((s5)object2).ym6_.block(10000L);
                if (((s5)object2).ym1_) {
                    return object;
                }
                return null;
            }
            return null;
        }
        return s52;
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    public static s5 ym0_(String string, String string2) {
        u8 u82 = ym12_;
        int n10 = string.hashCode();
        n10 = string2.hashCode() + n10;
        // MONITORENTER : u82
        {
            catch (Exception exception) {
                return null;
            }
        }
        Object object = u82.ym0_.ym0_(n10);
        // MONITOREXIT : u82
        return (s5)object;
        catch (Throwable throwable) {
            // MONITOREXIT : u82
            throw throwable;
        }
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    public static s5 ym0_(String var0, String var1_4, String var2_6) {
        block38: {
            block37: {
                block36: {
                    block35: {
                        try {
                            var3_8 = MNative.ym0_(62427, null);
                            if (var3_8 == null) return null;
                            var3_9 = Boolean.parseBoolean(var3_8.toString());
                        }
                        catch (Throwable v0) {}
                        return null;
                        if (!var3_9) {
                            return null;
                        }
                        v1 = "2379a0fb1cc59a8a0d85cce27facd00f91f722b2ddbdc99a168879abe1c5741fe909c6edbd8e6ad846ed7307178ae4cdb6b169dfb32ea70f830cbc4fe86abe3a";
                        try {
                            var3_10 = MNative.ym0_(62434, (Serializable)v1);
                        }
                        catch (Throwable v2) {
                            var3_10 = null;
                        }
                        var3_10 = (Class)var3_10;
                        if (var3_10 != null) break block35;
                        return null;
                    }
                    var4_12 /* !! */  = (ApplicationInfo)var3_10.getConstructor(null).newInstance(null);
                    var4_12 /* !! */ .packageName = var0;
                    var4_12 /* !! */ .processName = var1_4;
                    v3.name = var2_6;
                    v4 = r5.ym2_;
                    v5 = var0;
                    v4.getClass();
                    try {
                        if (v4.ym23_(v5)) break block36;
                        v6 = r5.ym12_;
                        v7 = var0;
                    }
                    catch (Exception v8) {}
                    var1_4 = v9;
                    v10 = var0;
                    var5_13 = v11;
                    v11 = new o9(var2_6);
                    v9 = new k4(v10, (o9)var5_13);
                    v6.put(v7, var1_4);
                    m3.ym2_.getClass();
                    m3.ym18_5ym19_();
                }
                var1_4 = (ApplicationInfo)var3_10.getConstructor(new Class[]{var3_10}).newInstance(new Object[]{var4_12 /* !! */ });
                var2_7 = u5.ym15_;
                if (var2_7 == 0) break block37;
                u5.ym15_ = 0;
                break block38;
            }
            var2_7 = 1;
            while (var2_7 < 25) {
                var3_10 = u5.ym2_.ym0_;
                ** if (!(a.ym0_((int[])var3_10.ym0_, (int)var3_10.ym5_, (int)var2_7) >= 0)) goto lbl-1000
lbl-1000:
                // 1 sources

                {
                    ++var2_7;
                    continue;
                }
lbl-1000:
                // 1 sources

                {
                    break block38;
                }
            }
            return null;
            catch (Exception v12) {}
            return null;
        }
        if (var2_7 == 0) {
            return null;
        }
        v13 = var1_4;
        r5.ym2_.getClass();
        {
            catch (Exception v14) {
                return null;
            }
        }
        var0_1 = r5.ym5_.containsKey(var0);
        var3_11 = x4.ym0_(v13.packageName, var0_1);
        var4_12 /* !! */  = v15;
        v16 = var2_7;
        v17 /* !! */  = var4_12 /* !! */ ;
        v18 /* !! */  = v17 /* !! */ ;
        v19 = var1_4;
        var1_4 = v19.packageName;
        var5_13 = v19.processName;
        var6_14 = v19.name;
        v17 /* !! */ ((String)var1_4, (String)var5_13, var6_14, var0_1, var2_7, var3_11);
        var0_2 = u5.ym2_;
        var0_2.ym0_.ym0_(var2_7, var4_12 /* !! */ );
        // MONITOREXIT : var0_2
        var0_3 = var5_13.hashCode();
        u5.ym12_.ym0_(var6_14.hashCode() + var0_3, (s5)var4_12 /* !! */ );
        u5.ym0_(v16, (s5)v18 /* !! */ );
        return v15;
        catch (Throwable var1_5) {
            // MONITOREXIT : var0_2
            throw var1_5;
        }
    }

    public static void ym0_() {
        int n10 = ym15_;
        if (n10 != 0) {
            ym11_.ym2_.execute(() -> u5.ym5_(n10));
            return;
        }
    }
}

