/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.content.IntentFilter;
import android.os.IBinder;
import java.util.AbstractList;
import java.util.ArrayList;
import top.bienvenido.date_24323.s5;

public final class t8
extends ArrayList {
    public final IBinder ym0_;
    public final s5 ym2_;

    public t8(IBinder iBinder, s5 s52) {
        this.ym0_ = iBinder;
        this.ym2_ = s52;
    }

    @Override
    public final boolean equals(Object object) {
        return this == object;
    }

    @Override
    public final int hashCode() {
        return System.identityHashCode(this);
    }

    public final boolean ym0_(IntentFilter intentFilter) {
        int n10 = super.size();
        block0: for (int i10 = 0; i10 < n10; ++i10) {
            int n11;
            IntentFilter intentFilter2 = (IntentFilter)((AbstractList)this).get(i10);
            int n12 = intentFilter2.countActions();
            if (n12 != intentFilter.countActions()) continue;
            for (n11 = 0; n11 < n12; ++n11) {
                if (!intentFilter.hasAction(intentFilter2.getAction(n11))) continue block0;
            }
            n12 = intentFilter2.countCategories();
            if (n12 != intentFilter.countCategories()) continue;
            for (n11 = 0; n11 < n12; ++n11) {
                if (!intentFilter.hasCategory(intentFilter2.getCategory(n11))) continue block0;
            }
            if (intentFilter2.countDataTypes() != intentFilter.countDataTypes() || (n12 = intentFilter2.countDataSchemes()) != intentFilter.countDataSchemes()) continue;
            for (n11 = 0; n11 < n12; ++n11) {
                if (!intentFilter.hasDataScheme(intentFilter2.getDataScheme(n11))) continue block0;
            }
            if (intentFilter2.countDataAuthorities() != intentFilter.countDataAuthorities() || intentFilter2.countDataPaths() != intentFilter.countDataPaths() || intentFilter2.countDataSchemeSpecificParts() != intentFilter.countDataSchemeSpecificParts()) continue;
            return true;
        }
        return false;
    }
}

