/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.content.AttributionSource;
import android.content.ComponentName;
import android.os.Parcelable;
import android.os.WorkSource;
import java.lang.constant.Constable;
import top.bienvenido.date_24323.b3;
import top.bienvenido.date_24323.d2;
import top.bienvenido.date_24323.n1;
import top.bienvenido.date_24323.s4;
import top.bienvenido.date_24323.t4;
import top.bienvenido.date_24323.ym4_;
import top.bienvenido.mundo.blockade.sm.ym0_;

public abstract class u4 {
    public static final d2 ym0_;
    public static final n1 ym2_;
    public static final ym0_ ym5_;
    public static final t4 ym12_;
    public static final t4 ym8_ziweiym9_piyanym10_;
    public static final t4 ym15_;
    public static final t4 ym1_;
    public static final t4 ym20_;
    public static final s4 ym18_5ym19_;
    public static final s4 ym6_;

    static {
        ComponentName componentName;
        ym0_ ym0_2;
        ym0_ = new d2();
        ym2_ = new n1();
        ym0_ ym0_3 = ym0_2;
        ym5_ = new ym0_();
        Constable constable = 0;
        ym12_ = new t4(constable);
        constable = 1;
        ym8_ziweiym9_piyanym10_ = new t4(constable);
        constable = Boolean.TRUE;
        ym15_ = new t4(constable);
        constable = Boolean.FALSE;
        ym1_ = new t4(constable);
        ym20_ = new t4(null);
        constable = componentName;
        String string = b3.ym2_;
        componentName = new ComponentName(string, string);
        ym18_5ym19_ = new s4(ym0_3, ComponentName.class, (Parcelable)constable);
        ym6_ = new s4(ym0_3, WorkSource.class, null);
    }

    public static d2 ym0_(n1 n12) {
        if (ym4_.ym18_5ym19_) {
            return new s4(n12, AttributionSource.class, (Parcelable)b3.ym0_.getAttributionSource());
        }
        return n12;
    }
}

