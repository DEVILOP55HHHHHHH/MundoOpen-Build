/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.app.UiModeManager;
import android.app.WallpaperManager;
import android.content.ComponentName;
import android.media.AudioManager;
import com.android.internal.net.VpnConfig;
import java.lang.reflect.Field;
import top.bienvenido.date_24323.b3;
import top.bienvenido.date_24323.b9;
import top.bienvenido.date_24323.ca;
import top.bienvenido.date_24323.d2;
import top.bienvenido.date_24323.ga;
import top.bienvenido.date_24323.ha;
import top.bienvenido.date_24323.p2;
import top.bienvenido.date_24323.r2;
import top.bienvenido.date_24323.s2;
import top.bienvenido.date_24323.t2;
import top.bienvenido.date_24323.t4;
import top.bienvenido.date_24323.u2;
import top.bienvenido.date_24323.u4;
import top.bienvenido.date_24323.y4;
import top.bienvenido.date_24323.z4;
import top.bienvenido.date_24323.ym105_;
import top.bienvenido.date_24323.ym106_;
import top.bienvenido.date_24323.ym3_;
import top.bienvenido.date_24323.ym4_;
import top.bienvenido.date_24323.ym107_;

public final class ym29_
extends ym3_ {
    public static final ym29_ ym2_ = new ym29_();

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public final void ym0_() {
        block38: {
            block35: {
                block37: {
                    block36: {
                        block34: {
                            v0 = this;
                            var1_1 = u4.ym18_5ym19_;
                            v0.ym0_ = var1_1;
                            b9.ym0_("appwidget", (d2)var1_1, null);
                            v0.ym0_ = u4.ym5_;
                            v0.ym0_(new String[]{"usb", "consumer_ir", "telecom", "lock_settings", "backup", "print", "launcherapps", "imms", "restrictions", "isms", "search", "media_router", "statusbar", "accessibility"});
                            var2_5 = b9.ym0_("alarm", v0.ym0_, null);
                            if (var2_5 != null) {
                                v1 = var2_5;
                                var2_5 = u4.ym6_;
                                v1.ym0_.ym0_(113762, var2_5);
                            }
                            if ((var2_5 = b9.ym0_("audio", this.ym0_, null)) == null) break block36;
                            v2 = var2_5;
                            var2_5 = "sService";
                            var3_8 = v2.ym12_;
                            try {
                                var2_5 = AudioManager.class.getDeclaredField((String)var2_5);
                            }
                            catch (Exception v3) {
                                var4_13 = u2.ym0_;
                                break block34;
                            }
                            {
                                var2_5.setAccessible(true);
                                if ((var2_5.getModifiers() & 8) == 0 && !var2_5.getType().isPrimitive()) ** GOTO lbl28
                            }
                            var4_13 = v4;
                            {
                                v4 = new r2((Field)var2_5);
                                break block34;
lbl28:
                                // 1 sources

                                var4_14 = ca.ym0_.objectFieldOffset((Field)var2_5);
                            }
                            var2_5 = v5;
                            {
                                v5 = new s2(var4_14);
                                var4_13 = var2_5;
                            }
                        }
                        var4_13.ym0_((Object)null, var3_8);
                    }
                    if ((var2_5 = b9.ym0_("autofill", this.ym0_, null)) != null) {
                        v6 = var2_5;
                        v7 = new int[3];
                        var2_5 = v7;
                        v7[0] = 1850541012;
                        v7[1] = -860784333;
                        v7[2] = -464872500;
                        v6.ym0_((int[])var2_5, (d2)var1_1);
                    }
                    if ((var1_1 = b9.ym0_("media.camera", this.ym0_, null)) != null) {
                        v8 = var1_1;
                        var1_1 = v9;
                        v9 = new ym105_();
                        v8.ym0_.ym0_(-1581470752, var1_1);
                    }
                    if ((var1_1 = b9.ym0_("connectivity", this.ym0_, null)) != null) {
                        if (!ym4_.ym20_) {
                            try {
                                v10 = var1_1;
                            }
                            catch (Throwable v11) {}
                            var2_5 = v12;
                            v13 = VpnConfig.class;
                            v14 = new ga((Object)ha.ym0_);
                            v12 = new z4(v13, v14, "top.bienvenido.mundo.manifest.MundoService$Companion$STUB");
                            var3_9 = -1710356229;
                            v10.ym0_.ym0_(var3_9, var2_5);
                        }
                        var2_5 = v15;
                        v15 = new ym106_();
                        var1_1.ym0_.ym0_(-713968189, var2_5);
                        if (ym4_.ym2_) {
                            v16 = var1_1;
                            var1_1 = v17;
                            v17 = new ym107_();
                            v16.ym0_.ym0_(1483925501, var1_1);
                        }
                    }
                    if ((var1_1 = b9.ym0_("device_policy", this.ym0_, null)) != null) {
                        v18 = var1_1;
                        var1_1 = v19;
                        v19 = new ComponentName(b3.ym2_, "main");
                        var2_5 = v20;
                        v20 = new t4(var1_1);
                        v18.ym0_.ym0_(952007670, var2_5);
                        v18.ym0_(new int[]{-1597971470, 613161899}, u4.ym20_);
                    }
                    if ((var1_1 = b9.ym0_("location", this.ym0_, null)) == null) break block37;
                    try {
                        if (ym4_.ym13_djym14_) {
                            v21 = var1_1;
                            v22 = v21;
                            v23 = v21;
                            var1_1 = "android.location.provider.ReverseGeocodeRequest";
                            var2_5 = "mCallingPackage";
                        }
                        ** GOTO lbl-1000
                    }
                    catch (Exception v24) {
                    }
                    var3_10 = v25;
                    {
                        v25 = new z4(Class.forName((String)var1_1), new y4(new p2((String)var2_5)));
                        var1_2 = -1235628164;
                        v22.ym0_.ym0_(var1_2, var3_10);
                        var1_1 = "android.location.provider.ForwardGeocodeRequest";
                        var2_5 = "mCallingPackage";
                    }
                    var3_10 = v26;
                    {
                        v26 = new z4(Class.forName((String)var1_1), new y4(new p2((String)var2_5)));
                        var1_3 = -1789232583;
                        v23.ym0_.ym0_(var1_3, var3_10);
                    }
                    break block37;
lbl-1000:
                    // 1 sources

                    {
                        v27 = var1_1;
                        v28 = new int[2];
                    }
                    var1_1 = v28;
                    {
                        v28[0] = 1102537717;
                        v28[1] = 250564640;
                        var2_5 = "android.location.GeocoderParams";
                        var3_11 = "mPackageName";
                    }
                    var4_13 = v29;
                    {
                        var2_5 = Class.forName((String)var2_5);
                    }
                    var5_15 = v30;
                    var6_16 = v31;
                    {
                        v31 = new p2(var3_11);
                        v30 = new y4(var6_16);
                        v29 = new z4((Class)var2_5, var5_15);
                        v27.ym0_((int[])var1_1, (d2)var4_13);
                    }
                }
                if ((var1_4 = b9.ym0_("wallpaper", this.ym0_, null)) == null) break block38;
                try {
                    var2_5 = WallpaperManager.class.getDeclaredField("sGlobals");
                }
                catch (Exception v32) {
                    var3_12 = u2.ym0_;
                    break block35;
                }
                {
                    var2_5.setAccessible(true);
                    if ((var2_5.getModifiers() & 8) == 0 && !var2_5.getType().isPrimitive()) ** GOTO lbl133
                }
                var3_12 = v33;
                {
                    v33 = new r2((Field)var2_5);
                    break block35;
lbl133:
                    // 1 sources

                    var2_6 = ca.ym0_.objectFieldOffset((Field)var2_5);
                }
                var4_13 = v34;
                {
                    v34 = new s2(var2_6);
                    var3_12 = var4_13;
                }
            }
            var2_7 = var3_12.ym0_(null);
            if (var2_7 != null) {
                var1_4 = var1_4.ym12_;
                new p2((String)"mService").ym2_.ym0_(var2_7, var1_4);
            }
        }
        if ((this = b9.ym0_("uimode", this.ym0_, null)) != null) {
            if (ym4_.ym7_ && (var1_4 = t2.ym0_(UiModeManager.class, "sGlobals").ym0_(null)) != null) {
                t2.ym0_(var1_4.getClass(), "mService").ym0_(var1_4, this.ym12_);
            }
            v35 = this;
            this = u4.ym20_;
            v35.ym0_.ym0_(-1390053479, this);
            v35.ym0_.ym0_(1392133613, this);
        }
    }
}

