/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import java.util.AbstractSet;
import java.util.Iterator;
import top.bienvenido.date_24323.w2;
import top.bienvenido.date_24323.x2;
import top.bienvenido.date_24323.ym65_;

public final class v2
extends AbstractSet {
    public final /* synthetic */ x2 ym0_;

    public v2(x2 x22) {
        this.ym0_ = x22;
    }

    @Override
    public final Iterator iterator() {
        return new w2(this.ym0_);
    }

    @Override
    public final int size() {
        return ((ym65_)this.ym0_).ym2_.ym5_;
    }
}

