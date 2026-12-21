/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.content.AttributionSourceState;
import android.content.pm.ProviderInfo;
import android.os.Binder;
import android.os.IBinder;
import java.lang.reflect.Method;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import top.bienvenido.date_24323.b3;
import top.bienvenido.date_24323.ca;
import top.bienvenido.date_24323.d1;
import top.bienvenido.date_24323.d2;
import top.bienvenido.date_24323.f4;
import top.bienvenido.date_24323.l4;
import top.bienvenido.date_24323.p2;
import top.bienvenido.date_24323.q2;
import top.bienvenido.date_24323.u2;
import top.bienvenido.date_24323.u4;
import top.bienvenido.date_24323.v;
import top.bienvenido.date_24323.w;
import top.bienvenido.date_24323.ym24_SMym25_;
import top.bienvenido.date_24323.ym17_;
import top.bienvenido.date_24323.ym4_;
import top.bienvenido.mundo.blockade.sm.ym0_;

public final class x
extends ym0_ {
    public static final x ym2_;
    public static final int ym5_;
    public static final String ym12_;
    public static final u2 ym8_ziweiym9_piyanym10_;
    public static final p2 ym15_;
    public static final p2 ym1_;
    public static final p2 ym20_;
    public static final d2 ym18_5ym19_;

    public static final Unit ym0_(AttributionSourceState attributionSourceState) {
        block4: {
            try {
                attributionSourceState.uid = Binder.getCallingUid();
            }
            catch (Throwable throwable) {}
            if (!ym4_.ym6_) break block4;
            attributionSourceState.pid = -1;
        }
        return Unit.INSTANCE;
    }

    static {
        block10: {
            q2 q22;
            ym2_ = new x();
            ym5_ = ym4_.ym1_ ? 2 : 1;
            ym12_ = b3.ym2_ + ".service.provider";
            Object object = "asInterface";
            Class[] classArray = new Class[1];
            Object object2 = classArray;
            classArray[0] = IBinder.class;
            Class<?> clazz = Class.forName("android.content.ContentProviderNative");
            object = clazz.getDeclaredMethod((String)object, (Class<?>)object2);
            ((Method)object).setAccessible(true);
            object2 = q22;
            try {
                q22 = new q2((Method)object);
            }
            catch (Exception exception) {
                try {
                    object2 = u2.ym0_;
                }
                catch (Exception exception2) {
                    object2 = u2.ym0_;
                }
            }
            ym8_ziweiym9_piyanym10_ = object2;
            try {
                if (!ym4_.ym18_5ym19_) break block10;
            }
            catch (Throwable throwable) {}
            l4.ym0_(AttributionSourceState.class, x::ym0_);
        }
        ym15_ = new p2("provider");
        ym1_ = new p2("info");
        ym20_ = new p2("mLocal");
        ym18_5ym19_ = u4.ym0_(new v());
    }

    public static Object ym0_(Object object) {
        d1 d12;
        block5: {
            w w10;
            d1 d13;
            d12 = d13;
            d13 = new d1(object, ym18_5ym19_);
            try {
                if (!ym4_.ym20_) break block5;
            }
            catch (Exception exception) {}
            d1 d14 = d12;
            object = w10;
            w10 = new w();
            int n10 = 107944136;
            d14.ym0_.ym0_(n10, object);
        }
        return d12.ym12_;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public final Object ym0_(Object object, Method object2, Object[] objectArray) {
        block25: {
            Object object3;
            Object object4;
            block24: {
                block23: {
                    try {
                        if (!f4.ym0_) {
                            return super.ym0_(object, (Method)object2, objectArray);
                        }
                        int n10 = ym5_;
                        object4 = objectArray[n10];
                        if (object4 == null) return super.ym0_(object, (Method)object2, objectArray);
                        object4 = object4.toString();
                        if (object4 != null) break block23;
                        return super.ym0_(object, (Method)object2, objectArray);
                    }
                    catch (Exception exception) {}
                }
                if (Intrinsics.areEqual((Object)object4, (Object)ym12_)) {
                    return super.ym0_(object, (Method)object2, objectArray);
                }
                object3 = ym24_SMym25_.ym0_((String)object4);
                Object object5 = (IBinder)object3.getFirst();
                if (object5 == null) break block24;
                object3 = (String)object3.getSecond();
                if (object3 == null) break block25;
                object5 = ym8_ziweiym9_piyanym10_.ym0_((Object)null, new Object[]{object5});
                if (object5 == null) break block25;
                x x10 = ym2_;
                Object object6 = object;
                objectArray[n10] = object3;
                Object object7 = super.ym0_(object6, (Method)object2, objectArray);
                x.ym15_.ym2_.ym0_(object7, object5);
                object3 = (ProviderInfo)x.ym1_.ym2_.ym0_(object7);
                if (object3 == null) return object7;
                object3.authority = object4;
                return object7;
            }
            Object object8 = (ProviderInfo)object3.getThird();
            if (object8 == null) break block25;
            object4 = ca.ym0_.allocateInstance(((Method)object2).getReturnType());
            p2 p22 = ym1_;
            ym17_.ym0_(object8.applicationInfo);
            // empty try
            p22.ym2_.ym0_(object4, object8);
            if (!ym4_.ym18_5ym19_) return object4;
            object8 = Boolean.TRUE;
            x.ym20_.ym2_.ym0_(object4, object8);
            return object4;
        }
        if ((this = super.ym0_(object, (Method)object2, objectArray)) == null) {
            return null;
        }
        try {
            object = ym15_;
            object2 = ((p2)object).ym2_.ym0_(this);
            if (object2 == null) {
                return this;
            }
            Object object9 = object;
            object = x.ym0_(object2);
            ((p2)object9).ym2_.ym0_(this, object);
            return this;
        }
        catch (Exception exception) {
            return this;
        }
    }
}

