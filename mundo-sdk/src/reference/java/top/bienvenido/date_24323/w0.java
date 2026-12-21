/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.view.inputmethod.EditorInfo;
import top.bienvenido.date_24323.b3;
import top.bienvenido.date_24323.b9;
import top.bienvenido.date_24323.d1;
import top.bienvenido.date_24323.d2;
import top.bienvenido.date_24323.p2;
import top.bienvenido.date_24323.t2;
import top.bienvenido.date_24323.u0;
import top.bienvenido.date_24323.v0;
import top.bienvenido.date_24323.z4;
import top.bienvenido.date_24323.ym3_;
import top.bienvenido.date_24323.ym4_;

public final class w0
extends ym3_ {
    public static final w0 ym2_ = new w0();

    @Override
    public final void ym0_() {
        z4 z42;
        w0 w02 = object;
        Object object = z42;
        w02.ym0_ = new z4(EditorInfo.class, new u0((Object)v0.ym0_));
        if ((object = b9.ym0_("input_method", (d2)object, null)) == null) {
            return;
        }
        if (ym4_.ym7_) {
            t2.ym0_("android.view.inputmethod.IInputMethodManagerGlobalInvoker", "sServiceCache").ym0_((Object)null, ((d1)object).ym12_);
            return;
        }
        Object object2 = object;
        object = b3.ym0_.getSystemService("input_method");
        Object object3 = ((d1)object2).ym12_;
        new p2((String)"mService").ym2_.ym0_(object, object3);
    }
}

