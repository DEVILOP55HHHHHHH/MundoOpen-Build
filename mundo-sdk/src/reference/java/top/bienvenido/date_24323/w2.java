/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import java.util.Iterator;
import java.util.Map;
import top.bienvenido.date_24323.x2;
import top.bienvenido.date_24323.ym65_;

public final class w2
implements Iterator,
Map.Entry {
    public final int ym0_;
    public int ym2_;
    public final /* synthetic */ x2 ym5_;

    public w2(x2 x22) {
        w2 w22 = this;
        this.ym5_ = x22;
        w22.ym0_ = ((ym65_)x22).ym2_.ym5_ - 1;
        w22.ym2_ = -1;
    }

    @Override
    public final boolean hasNext() {
        return this.ym2_ < this.ym0_;
    }

    public final Object getKey() {
        w2 w22 = x22;
        x2 x22 = w22.ym5_;
        return ((ym65_)x22).ym2_.ym2_[w22.ym2_ << 1];
    }

    public final Object getValue() {
        w2 w22 = x22;
        x2 x22 = w22.ym5_;
        return ((ym65_)x22).ym2_.ym2_[(w22.ym2_ << 1) + 1];
    }

    public final Object setValue(Object object) {
        w2 w22 = x22;
        x2 x22 = w22.ym5_;
        int n10 = w22.ym2_ << 1 | 1;
        Object[] objectArray = ((ym65_)x22).ym2_.ym2_;
        objectArray[n10] = object;
        return ((ym65_)x22).ym2_.ym2_[n10];
    }

    public final Object next() {
        w2 w22 = this;
        ++w22.ym2_;
        return w22;
    }
}

