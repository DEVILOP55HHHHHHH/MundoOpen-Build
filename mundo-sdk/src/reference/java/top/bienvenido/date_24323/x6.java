/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.net.Uri;
import android.os.IBinder;
import java.util.ArrayList;
import top.bienvenido.date_24323.v6;
import top.bienvenido.date_24323.w6;

public final class x6 {
    public final String ym0_;
    public final ArrayList ym2_;
    public final ArrayList ym5_;

    public x6(String string) {
        ArrayList arrayList;
        ArrayList arrayList2;
        Object object = arrayList2;
        arrayList2 = new ArrayList();
        v1.ym2_ = object;
        object = arrayList;
        arrayList = new ArrayList();
        v1.ym5_ = object;
        v1.ym0_ = string;
    }

    public final boolean ym0_(IBinder iBinder) {
        int n10;
        int n11 = this.ym2_.size();
        for (n10 = 0; n10 < n11; ++n10) {
            if (!((x6)this.ym2_.get(n10)).ym0_(iBinder)) continue;
            this.ym2_.remove(n10);
            --n10;
            --n11;
        }
        n11 = this.ym5_.size();
        for (n10 = 0; n10 < n11; ++n10) {
            w6 w62 = (w6)this.ym5_.get(n10);
            if (w62.ym0_ != iBinder) continue;
            this.ym5_.remove(n10);
            iBinder.unlinkToDeath((IBinder.DeathRecipient)w62, 0);
            break;
        }
        return this.ym2_.isEmpty() && this.ym5_.isEmpty();
    }

    public final void ym0_(Uri uri, int n10, IBinder iBinder, boolean bl, ArrayList arrayList) {
        String string = null;
        int n11 = uri == null ? 0 : uri.getPathSegments().size() + 1;
        if (n10 >= n11) {
            this.ym0_(true, iBinder, bl, arrayList);
        } else {
            string = uri != null ? (n10 == 0 ? uri.getAuthority() : (String)uri.getPathSegments().get(n10 - 1)) : null;
            this.ym0_(false, iBinder, bl, arrayList);
        }
        n11 = this.ym2_.size();
        for (int i10 = 0; i10 < n11; ++i10) {
            x6 x62 = (x6)this.ym2_.get(i10);
            if (string != null && !x62.ym0_.equals(string)) continue;
            x62.ym0_(uri, n10 + 1, iBinder, bl, arrayList);
            if (string != null) break;
        }
    }

    public final void ym0_(Uri uri, int n10, IBinder iBinder, boolean bl) {
        x6 x62;
        int n11 = uri == null ? 0 : uri.getPathSegments().size() + 1;
        if (n10 == n11) {
            this.ym5_.add(new w6(this, iBinder, bl));
            return;
        }
        String string = uri != null ? (n10 == 0 ? uri.getAuthority() : (String)uri.getPathSegments().get(n10 - 1)) : null;
        int n12 = this.ym2_.size();
        for (int i10 = 0; i10 < n12; ++i10) {
            x6 x63 = (x6)this.ym2_.get(i10);
            if (!x63.ym0_.equals(string)) continue;
            x63.ym0_(uri, n10 + 1, iBinder, bl);
            return;
        }
        x6 x64 = x62;
        x64(string);
        this.ym2_.add(x64);
        x62.ym0_(uri, n10 + 1, iBinder, bl);
    }

    public final void ym0_(boolean bl, IBinder iBinder, boolean bl2, ArrayList arrayList) {
        int n10 = this.ym5_.size();
        for (int i10 = 0; i10 < n10; ++i10) {
            v6 v62;
            Object object = (w6)this.ym5_.get(i10);
            IBinder iBinder2 = ((w6)object).ym0_;
            if (iBinder2 == iBinder && !bl2 || !bl && !((w6)object).ym2_) continue;
            object = v62;
            v62 = new v6(this, iBinder2, bl2);
            arrayList.add(object);
        }
    }
}

