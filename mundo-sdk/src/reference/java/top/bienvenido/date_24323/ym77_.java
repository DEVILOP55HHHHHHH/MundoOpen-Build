/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.app.servertransaction.LaunchActivityItem;
import android.os.IBinder;
import java.lang.reflect.Field;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import top.bienvenido.date_24323.ca;
import top.bienvenido.date_24323.d1;
import top.bienvenido.date_24323.r2;
import top.bienvenido.date_24323.s2;
import top.bienvenido.date_24323.s3;
import top.bienvenido.date_24323.u2;
import top.bienvenido.date_24323.u4;
import top.bienvenido.date_24323.z6;
import top.bienvenido.date_24323.ym74_;
import top.bienvenido.date_24323.ym90_;
import top.bienvenido.date_24323.ym95_;
import top.bienvenido.date_24323.ym103_;
import top.bienvenido.date_24323.ym97_bym98_;

public final class ym77_
implements Function2 {
    public final u2 ym0_;
    public final /* synthetic */ Ref.ObjectRef ym2_;
    public final /* synthetic */ s3 ym5_;

    /*
     * Unable to fully structure code
     */
    public ym77_(Ref.ObjectRef var1_1, s3 var2_3) {
        block9: {
            block8: {
                this.ym2_ = var1_1;
                this.ym5_ = var2_3;
                super();
                var1_1 = LaunchActivityItem.class.getDeclaredField("mActivityClientController");
                var1_1.setAccessible(true);
                if ((var1_1.getModifiers() & 8) != 0) break block8;
                if (!var1_1.getType().isPrimitive()) ** GOTO lbl16
            }
            var2_3 = v0;
            v0 = new r2((Field)var1_1);
            break block9;
lbl16:
            // 1 sources

            var1_2 = ca.ym0_.objectFieldOffset((Field)var1_1);
            var3_4 = v1;
            try {
                v1 = new s2(var1_2);
                var2_3 = var3_4;
            }
            catch (Exception v2) {
                var2_3 = u2.ym0_;
            }
        }
        this.ym0_ = var2_3;
    }

    public final Object invoke(Object object, Object object2) {
        ym103_ ym103_2;
        ym97_bym98_ ym97_bym98_2;
        ym74_ ym74_2;
        ym95_ ym95_2;
        ym77_ ym77_2 = object3;
        Object object3 = (IBinder)object2;
        object2 = ym77_2.ym2_;
        ((Ref.ObjectRef)object2).element = ym77_2.ym5_;
        ((s3)((Ref.ObjectRef)object2).element).ym0_(object, (IBinder)object3);
        object3 = Unit.INSTANCE;
        object2 = ym77_2.ym0_;
        Object object4 = ((u2)object2).ym0_(object);
        if (object4 == null) {
            return object3;
        }
        ym77_ ym77_3 = object3;
        d1 d12 = new d1(object4, u4.ym2_);
        object3 = ym95_2;
        ym95_2 = new ym95_();
        d12.ym0_.ym0_(463520714, object3);
        object3 = ym74_2;
        ym74_2 = new ym74_();
        d12.ym0_.ym0_(1293072352, object3);
        object3 = ym90_.ym0_;
        d12.ym0_.ym0_(-1666360360, object3);
        object3 = ym90_.ym2_;
        d12.ym0_.ym0_(1770569149, object3);
        object3 = ym97_bym98_2;
        ym97_bym98_2 = new ym97_bym98_();
        d12.ym0_.ym0_(1349683719, object3);
        object3 = ym103_2;
        ym103_2 = new ym103_();
        d12.ym0_.ym0_(1985825802, object3);
        object3 = z6.ym0_;
        d12.ym0_.ym0_(-1111243300, object3);
        ((u2)object2).ym0_(object, d12.ym12_);
        return ym77_3;
    }
}

