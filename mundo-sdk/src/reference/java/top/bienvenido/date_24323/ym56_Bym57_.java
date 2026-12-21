/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.content.pm.PackageInstaller;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;
import top.bienvenido.date_24323.b3;
import top.bienvenido.date_24323.c1;
import top.bienvenido.date_24323.d1;
import top.bienvenido.date_24323.d2;
import top.bienvenido.date_24323.e5;
import top.bienvenido.date_24323.f4;
import top.bienvenido.date_24323.j6;
import top.bienvenido.date_24323.p0;
import top.bienvenido.date_24323.u4;
import top.bienvenido.date_24323.z4;
import top.bienvenido.date_24323.ym81_13ym82_;
import top.bienvenido.date_24323.ym83_;
import top.bienvenido.date_24323.ym84_;
import top.bienvenido.date_24323.ym85_bbllym86_;
import top.bienvenido.date_24323.ym4_;
import top.bienvenido.date_24323.ym87_;
import top.bienvenido.mundo.blockade.sm.ym0_;

public final class ym56_Bym57_
extends d2 {
    public static final ym56_Bym57_ ym0_ = new ym56_Bym57_();
    public static final ym83_ ym2_ = new ym83_();
    public static final ym85_bbllym86_ ym5_ = new ym85_bbllym86_();
    public static final ym84_ ym12_ = new ym84_();
    public static final ym81_13ym82_ ym8_ziweiym9_piyanym10_ = new ym81_13ym82_();

    public static final Object ym0_(Object object) {
        ym0_ ym0_2;
        if (ym4_.ym7_) {
            z4 z42;
            ym0_2 = z42;
            z42 = new z4(PackageInstaller.SessionParams.class, ym87_.ym0_, null);
        } else {
            ym0_2 = u4.ym5_;
        }
        return c1.ym0_(object, ym0_2);
    }

    public static final int ym0_(String string, p0 p02) {
        return p02.ym37_(string);
    }

    public final void ym0_(d1 d12) {
        j6 j62;
        d1 d13 = d12;
        d13.ym0_.ym0_(-268426720, d22);
        d2 d22 = ym2_;
        d13.ym0_.ym0_(-923564278, d22);
        d22 = ym5_;
        d13.ym0_.ym0_(-1422431960, d22);
        d22 = ym12_;
        d13.ym0_.ym0_(-1118934913, d22);
        d22 = j62;
        j62 = new j6(ym56_Bym57_::ym0_);
        d13.ym0_.ym0_(433060184, d22);
        d22 = u4.ym2_;
        d13.ym0_.ym0_(268289313, d22);
        d22 = ym8_ziweiym9_piyanym10_;
        d13.ym0_.ym0_(-2128065382, d22);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public final Object ym0_(Object object, Method method, Object[] objectArray) {
        try {
            Object object2 = objectArray[0];
            object2 = object2 != null ? object2.toString() : null;
            if (!f4.ym0_) return method.invoke(object, objectArray);
            if (object2 == null) return method.invoke(object, objectArray);
            if (Intrinsics.areEqual((Object)object2, (Object)f4.ym2_)) {
                return b3.ym5_;
            }
            if ((object2 = (Integer)e5.ym8_ziweiym9_piyanym10_.ym0_(arg_0 -> ym56_Bym57_.ym0_((String)object2, arg_0))) == null) return method.invoke(object, objectArray);
        }
        catch (Exception exception) {
            return method.invoke(object, objectArray);
        }
        int n10 = ((Number)object2).intValue();
        if (n10 < 0) return method.invoke(object, objectArray);
        return n10;
    }
}

