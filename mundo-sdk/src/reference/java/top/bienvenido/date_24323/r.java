/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.util.Singleton;
import top.bienvenido.date_24323.c1;
import top.bienvenido.date_24323.l9;
import top.bienvenido.date_24323.t2;
import top.bienvenido.date_24323.u4;
import top.bienvenido.date_24323.ym3_;

public final class r
extends ym3_ {
    public static final r ym2_ = new r();

    @Override
    public final void ym0_() {
        Object object;
        r r10 = (Singleton)t2.ym0_("com.hihonor.android.content.pm.HwPackageManager", "PACKAGE_MANAGER_SINGLETON").ym0_(null);
        if (r10 == null || (object = r10.get()) == null) {
            return;
        }
        object = c1.ym0_(object, u4.ym5_);
        l9.ym0_.ym0_((Object)r10, object);
    }
}

