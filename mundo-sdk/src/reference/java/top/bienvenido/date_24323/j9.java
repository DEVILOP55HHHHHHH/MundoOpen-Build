/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import com.android.internal.infra.AndroidFuture;
import top.bienvenido.date_24323.b9;
import top.bienvenido.date_24323.d1;
import top.bienvenido.date_24323.g9;
import top.bienvenido.date_24323.h9;
import top.bienvenido.date_24323.i9;
import top.bienvenido.date_24323.j;
import top.bienvenido.date_24323.t4;
import top.bienvenido.date_24323.u4;
import top.bienvenido.date_24323.ym3_;
import top.bienvenido.date_24323.ym4_;
import top.bienvenido.mundo.blockade.sm.ym0_;

public final class j9
extends ym3_ {
    public static final j9 ym2_ = new j9();

    @Override
    public final void ym0_() {
        ym0_ ym0_2;
        boolean bl = ym4_.ym18_5ym19_;
        if (bl && !ym4_.ym6_) {
            g9 g92;
            ym0_2 = g92;
            g92 = new g9();
        } else {
            ym0_2 = u4.ym5_;
        }
        ((ym3_)object).ym0_ = ym0_2;
        Object object = b9.ym0_("shortcut", ym0_2, null);
        if (object != null) {
            if (ym4_.ym6_) {
                i9 i92;
                h9 h92;
                Object object2 = object;
                object = h92;
                h92 = new h9();
                ((d1)object2).ym0_.ym0_(451961580, object);
                object = i92;
                i92 = new i9();
                ((d1)object2).ym0_.ym0_(532289435, object);
                ((d1)object2).ym0_(new int[]{-822057436, 501628912, -658792913}, u4.ym1_);
                object = j.ym0_;
                ((d1)object2).ym0_(new int[]{-2037178825, -329985383}, new t4(object));
                return;
            }
            if (bl) {
                t4 t42;
                t4 t43;
                Object object3 = object;
                object = AndroidFuture.completedFuture((Object)j.ym0_);
                t4 t44 = t43;
                t43 = new t4(object);
                ((d1)object3).ym0_(new int[]{-329985383, -2037178825}, t44);
                object = AndroidFuture.completedFuture((Object)Boolean.FALSE);
                t44 = t42;
                t42 = new t4(object);
                ((d1)object3).ym0_(new int[]{-658792913, 501628912, 451961580, -822057436}, t44);
                return;
            }
        }
    }
}

