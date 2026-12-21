/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.hardware.display.DisplayManagerGlobal;
import top.bienvenido.date_24323.d1;
import top.bienvenido.date_24323.i;
import top.bienvenido.date_24323.t2;
import top.bienvenido.date_24323.u2;
import top.bienvenido.date_24323.u4;
import top.bienvenido.date_24323.ym3_;

public final class h
extends ym3_ {
    public static final h ym2_ = new h();

    @Override
    public final void ym0_() {
        u2 u22;
        Object object;
        ((ym3_)this).ym0_ = u4.ym5_;
        Object object2 = i.ym2_;
        if ((object2 = t2.ym0_(DisplayManagerGlobal.class, "getInstance", object2).ym0_((Object)null, new Object[0])) == null || (object = (u22 = t2.ym0_(DisplayManagerGlobal.class, "mDm")).ym0_(object2)) == null || (this = ((ym3_)this).ym0_("display", object)) == null) {
            return;
        }
        u22.ym0_(object2, ((d1)this).ym12_);
    }
}

