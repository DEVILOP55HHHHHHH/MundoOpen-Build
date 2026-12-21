/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import com.android.internal.net.VpnConfig;
import kotlin.jvm.functions.Function2;
import top.bienvenido.date_24323.b9;
import top.bienvenido.date_24323.d1;
import top.bienvenido.date_24323.d2;
import top.bienvenido.date_24323.g;
import top.bienvenido.date_24323.ga;
import top.bienvenido.date_24323.ha;
import top.bienvenido.date_24323.t4;
import top.bienvenido.date_24323.u4;
import top.bienvenido.date_24323.z4;
import top.bienvenido.date_24323.ym69_partyym70_;
import top.bienvenido.date_24323.ym59_;
import top.bienvenido.date_24323.ym3_;
import top.bienvenido.date_24323.ym113_;
import top.bienvenido.date_24323.ym4_;

public final class ym34_
extends ym3_ {
    public static final ym34_ ym2_ = new ym34_();

    public final void ym0_() {
        t4 t42;
        String[] stringArray = u4.ym5_;
        this.ym0_ = stringArray;
        boolean bl = ym4_.ym18_5ym19_;
        if (bl) {
            d1 d12 = new String[3];
            stringArray = d12;
            d12[0] = "people";
            d12[1] = "vibrator_manager";
            d12[2] = "game";
            this.ym0_(stringArray);
            stringArray = b9.ym0_((String)"domain_verification", (d2)this.ym0_, null);
            if (stringArray != null) {
                t4 t43 = stringArray;
                stringArray = u4.ym20_;
                t43.ym0_.ym0_(-692070383, (Object)stringArray);
            }
            if ((stringArray = b9.ym0_((String)"permission_checker", (d2)this.ym0_, null)) != null) {
                t4 t44 = stringArray;
                int[] nArray = new int[2];
                stringArray = (String[])nArray;
                nArray[0] = 686218487;
                nArray[1] = 742313225;
                t44.ym0_((int[])stringArray, (d2)u4.ym12_);
            }
        } else {
            b9.ym0_((String)"vibrator", (d2)stringArray, null);
        }
        if (ym4_.ym0_) {
            String[] stringArray2 = new String[2];
            stringArray = stringArray2;
            stringArray2[0] = "graphicsstats";
            stringArray2[1] = "usagestats";
            this.ym0_(stringArray);
            if (ym4_.ym2_) {
                t4 t45 = new String[2];
                stringArray = t45;
                t45[0] = "fingerprint";
                t45[1] = "netstats";
                this.ym0_(stringArray);
                if (ym4_.ym5_) {
                    b9.ym0_((String)"hardware_properties", (d2)this.ym0_, null);
                    if (ym4_.ym8_ziweiym9_piyanym10_) {
                        b9.ym0_((String)"companiondevice", (d2)this.ym0_, null);
                        stringArray = b9.ym0_((String)"device_identifiers", (d2)this.ym0_, null);
                        if (stringArray != null) {
                            t4 t46;
                            Object object = stringArray;
                            int[] nArray = new int[3];
                            stringArray = (String[])nArray;
                            nArray[0] = 509696967;
                            nArray[1] = 790175978;
                            nArray[2] = -75128768;
                            Object object2 = stringArray;
                            stringArray = g.ym0_;
                            t42 = t46;
                            t46 = new t4((Object)stringArray);
                            object.ym0_((int[])object2, (d2)t42);
                        }
                        if ((stringArray = b9.ym0_((String)"storagestats", (d2)this.ym0_, null)) != null) {
                            ym69_partyym70_ ym69_partyym70_2;
                            Object object = stringArray;
                            stringArray = ym69_partyym70_2;
                            ym69_partyym70_2 = new ym69_partyym70_();
                            object.ym0_.ym0_(421238612, (Object)stringArray);
                        }
                        if (ym4_.ym15_) {
                            String[] stringArray3 = new String[2];
                            stringArray = stringArray3;
                            stringArray3[0] = "slice";
                            stringArray3[1] = "crossprofileapps";
                            this.ym0_(stringArray);
                            if (ym4_.ym1_) {
                                String[] stringArray4 = new String[3];
                                stringArray = stringArray4;
                                stringArray4[0] = "role";
                                stringArray4[1] = "face";
                                stringArray4[2] = "uri_grants";
                                this.ym0_(stringArray);
                                if (ym4_.ym20_) {
                                    b9.ym0_((String)"auth", (d2)this.ym0_, null);
                                    stringArray = b9.ym0_((String)"permissionmgr", (d2)this.ym0_, null);
                                    if (stringArray != null) {
                                        if (ym4_.ym23_) {
                                            ym113_ ym113_2;
                                            t42 = ym113_2;
                                            ym113_2 = new ym113_();
                                            stringArray.ym0_.ym0_(-1036552793, (Object)t42);
                                        }
                                        String[] stringArray5 = stringArray;
                                        stringArray = ym59_.ym0_;
                                        stringArray5.ym0_.ym0_(686218487, (Object)stringArray);
                                    }
                                    if ((stringArray = b9.ym0_((String)"vpn_management", (d2)this.ym0_, null)) != null) {
                                        z4 z42;
                                        String[] stringArray6;
                                        try {
                                            stringArray6 = stringArray;
                                        }
                                        catch (Throwable throwable) {}
                                        stringArray = z42;
                                        Class<VpnConfig> clazz = VpnConfig.class;
                                        ga ga2 = new ga((Object)ha.ym0_);
                                        z42 = new z4(clazz, (Function2)ga2, "top.bienvenido.mundo.manifest.MundoService$Companion$STUB");
                                        int n = -1710356229;
                                        stringArray6.ym0_.ym0_(n, (Object)stringArray);
                                    }
                                    if (bl) {
                                        b9.ym0_((String)"legacy_permission", (d2)this.ym0_, null);
                                        if (ym4_.ym6_) {
                                            b9.ym0_((String)"locale", (d2)this.ym0_, null);
                                            stringArray = b9.ym0_((String)"safety_center", (d2)this.ym0_, null);
                                            if (stringArray != null) {
                                                String[] stringArray7 = stringArray;
                                                stringArray = u4.ym1_;
                                                stringArray7.ym0_.ym0_(-487933456, (Object)stringArray);
                                            }
                                            if (ym4_.ym7_) {
                                                String[] stringArray8 = new String[2];
                                                stringArray = stringArray8;
                                                stringArray8[0] = "grammatical_inflection";
                                                stringArray8[1] = "credential";
                                                this.ym0_(stringArray);
                                                if (ym4_.ym23_) {
                                                    b9.ym0_((String)"advanced_protection", (d2)this.ym0_, null);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        if (ym4_.ym21_) {
            stringArray = b9.ym0_((String)(ym4_.ym37_ && bl ? "phone_honor" : "phone_huawei"), (d2)this.ym0_, null);
            if (stringArray != null) {
                t4 t47;
                d1 d13 = stringArray;
                stringArray = g.ym2_;
                t42 = t47;
                t47 = new t4((Object)stringArray);
                d13.ym0_.ym0_(-258390536, (Object)t42);
            }
            if (bl) {
                b9.ym0_((String)"HwMagicWindowService", (d2)this.ym0_, null);
                return;
            }
        }
    }
}
