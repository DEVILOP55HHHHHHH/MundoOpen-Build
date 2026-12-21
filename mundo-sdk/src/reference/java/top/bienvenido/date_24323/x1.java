/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.content.IntentFilter;
import android.content.pm.ComponentInfo;
import android.content.pm.PackageParser;
import java.util.ArrayList;
import top.bienvenido.date_24323.b2;
import top.bienvenido.date_24323.v1;
import top.bienvenido.date_24323.w1;
import top.bienvenido.date_24323.y0;

public final class x1
extends y0 {
    public final /* synthetic */ b2 ym1_;

    public x1(b2 object, ArrayList object2) {
        this.ym1_ = object;
        object = object2.iterator();
        while (object.hasNext()) {
            object2 = (PackageParser.Provider)object.next();
            if (((PackageParser.Provider)object2).info == null || (object2 = ((PackageParser.Provider)object2).intents) == null) continue;
            object2 = object2.iterator();
            while (object2.hasNext()) {
                this.ym0_((IntentFilter)((PackageParser.ProviderIntentInfo)object2.next()));
            }
        }
    }

    @Override
    public final Object ym0_(IntentFilter intentFilter, int n10, int n11) {
        x1 x12 = x13;
        x1 x13 = (PackageParser.ProviderIntentInfo)intentFilter;
        return b2.ym0_(x12.ym1_, (ComponentInfo)((PackageParser.ProviderIntentInfo)x13).provider.info, new v1((Object)w1.ym0_), (PackageParser.IntentInfo)x13, n11, n10);
    }

    @Override
    public final int ym2_(IntentFilter intentFilter) {
        return ((PackageParser.ProviderIntentInfo)intentFilter).provider.info.name.hashCode();
    }
}

