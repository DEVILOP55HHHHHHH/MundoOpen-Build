/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.content.IntentFilter;
import kotlin.jvm.internal.Intrinsics;
import top.bienvenido.date_24323.y0;
import top.bienvenido.date_24323.ym66_;

public final class v3
extends y0 {
    @Override
    public final void ym0_(IntentFilter intentFilter) {
        v3 v32 = this;
        intentFilter = (ym66_)intentFilter;
        synchronized (v32) {
            super.ym0_(intentFilter);
            return;
        }
    }

    @Override
    public final void ym0_(ym66_ ym66_2) {
        v3 v32 = this;
        synchronized (v32) {
            super.ym0_(ym66_2);
            return;
        }
    }

    @Override
    public final Object ym0_(IntentFilter intentFilter, int n10, int n11) {
        return (ym66_)intentFilter;
    }

    @Override
    public final boolean ym0_(String string, IntentFilter intentFilter) {
        Object object = (ym66_)intentFilter;
        return string == null || Intrinsics.areEqual((Object)string, (Object)((ym66_)((Object)object)).ym2_);
        {
        }
    }

    @Override
    public final int ym2_(IntentFilter intentFilter) {
        return ((ym66_)intentFilter).ym0_.ym0_.hashCode();
    }
}

