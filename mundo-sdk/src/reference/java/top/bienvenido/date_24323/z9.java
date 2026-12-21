/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.util.LruCache;
import android.util.Pair;
import top.bienvenido.date_24323.aa;
import top.bienvenido.date_24323.x9;
import top.bienvenido.date_24323.y9;
import top.bienvenido.date_24323.ym22_;

public final class z9
extends LruCache {
    public final ym22_ ym0_;
    public final ym22_ ym2_;

    public z9() {
        super(64000);
        ym22_ ym22_2;
        ym22_ ym22_3;
        Object object = ym22_3;
        ym22_3 = new ym22_(0);
        v1.ym0_ = object;
        object = ym22_2;
        ym22_2 = new ym22_(0);
        v1.ym2_ = object;
    }

    public final void ym0_(x9 x92, aa aa2) {
        Pair pair;
        Object object = pair;
        Object object2 = x92.ym0_.type;
        pair = new Pair(object2, (Object)aa2.ym0_);
        object2 = (y9)this.ym0_.get(object);
        if (object2 == null) {
            y9 y92;
            object2 = y92;
            y92 = new y9(this);
        }
        z9 z92 = this;
        ((y9)object2).ym0_.add(x92);
        z92.ym0_.put(object, object2);
        object = (y9)z92.ym2_.get(x92.ym0_);
        if (object == null) {
            y9 y93;
            object = y93;
            y93 = new y9(this);
        }
        object.ym0_.add(x92);
        this.ym2_.put(x92.ym0_, object);
        this.put(x92, aa2);
    }

    public final void ym0_(String string, String string2) {
        y9 y92 = (y9)((z9)((Object)y92)).ym0_.get(new Pair((Object)string, (Object)string2));
        if (y92 != null) {
            y92.ym0_();
            return;
        }
    }

    public final int sizeOf(Object object, Object object2) {
        x9 cfr_ignored_0 = (x9)object;
        return ((aa)object2).ym0_.length();
    }

    public final void entryRemoved(boolean bl, Object object, Object object2, Object object3) {
        x9 x92 = (x9)object;
        object = (aa)object2;
        object2 = (aa)object3;
        if (object != null && object2 == null) {
            Object object4 = x92.ym0_.type;
            if ((object4 = (y9)((z9)((Object)object4)).ym0_.remove(new Pair(object4, (Object)((aa)object).ym0_))) != null) {
                ((y9)object4).ym0_();
                return;
            }
        }
    }
}

