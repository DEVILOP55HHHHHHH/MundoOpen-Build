/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import top.bienvenido.date_24323.b9;
import top.bienvenido.date_24323.c4;
import top.bienvenido.date_24323.d1;
import top.bienvenido.date_24323.i;
import top.bienvenido.date_24323.j6;
import top.bienvenido.date_24323.l9;
import top.bienvenido.date_24323.t2;
import top.bienvenido.date_24323.u2;
import top.bienvenido.date_24323.u4;
import top.bienvenido.date_24323.z6;
import top.bienvenido.date_24323.ym74_;
import top.bienvenido.date_24323.ym90_;
import top.bienvenido.date_24323.ym95_;
import top.bienvenido.date_24323.ym102_;
import top.bienvenido.date_24323.ym103_;
import top.bienvenido.date_24323.ym97_bym98_;
import top.bienvenido.date_24323.ym3_;
import top.bienvenido.date_24323.ym4_;
import top.bienvenido.date_24323.ym104_;

public final class ym30_
extends ym3_ {
    public static final ym30_ ym2_ = new ym30_();

    @Override
    public final void ym0_() {
        j6 j62;
        Object object;
        Object object2;
        block9: {
            block8: {
                ((ym3_)object).ym0_ = u4.ym5_;
                object2 = t2.ym0_("android.app.ActivityTaskManager", "IActivityTaskManagerSingleton").ym0_(null);
                if (object2 == null) break block8;
                object = b9.ym0_("activity_task", ((ym3_)object).ym0_, null);
                if (object != null) break block9;
            }
            return;
        }
        Object object3 = ((d1)object).ym12_;
        l9.ym0_.ym0_(object2, object3);
        if (ym4_.ym21_) {
            object2 = i.ym2_;
            object3 = "getService";
            try {
                object2 = t2.ym0_(Class.forName(ym4_.ym37_ && ym4_.ym18_5ym19_ ? "com.hihonor.android.app.HwActivityTaskManager" : "com.huawei.android.app.HwActivityTaskManager"), (String)object3, object2);
            }
            catch (Exception exception) {
                object2 = u2.ym0_;
            }
            object2.ym0_((Object)null, new Object[0]);
        }
        c4.ym2_.ym0_((d1)object);
        if (!ym4_.ym18_5ym19_) {
            ym103_ ym103_2;
            ym97_bym98_ ym97_bym98_2;
            ym74_ ym74_2;
            ym95_ ym95_2;
            Object object4 = object;
            object2 = ym95_2;
            ym95_2 = new ym95_();
            ((d1)object4).ym0_.ym0_(463520714, object2);
            object2 = ym74_2;
            ym74_2 = new ym74_();
            ((d1)object4).ym0_.ym0_(1293072352, object2);
            object2 = ym90_.ym0_;
            ((d1)object4).ym0_.ym0_(-1666360360, object2);
            object2 = ym90_.ym2_;
            ((d1)object4).ym0_.ym0_(1770569149, object2);
            object2 = ym97_bym98_2;
            ym97_bym98_2 = new ym97_bym98_();
            ((d1)object4).ym0_.ym0_(1349683719, object2);
            object2 = ym103_2;
            ym103_2 = new ym103_();
            ((d1)object4).ym0_.ym0_(1985825802, object2);
            object2 = z6.ym0_;
            ((d1)object4).ym0_.ym0_(-1111243300, object2);
        }
        Object object5 = object;
        object = j62;
        j62 = new j6(new ym102_());
        ((d1)object5).ym0_.ym0_(-516686740, object);
        object = ym104_.ym0_;
        ((d1)object5).ym0_.ym0_(-1059947677, object);
    }
}

