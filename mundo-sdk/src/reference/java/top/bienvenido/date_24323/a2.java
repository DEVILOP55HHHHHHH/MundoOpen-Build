/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.content.IntentFilter;
import android.content.pm.ComponentInfo;
import android.content.pm.PackageParser;
import java.util.ArrayList;
import top.bienvenido.date_24323.b2;
import top.bienvenido.date_24323.y0;
import top.bienvenido.date_24323.y1;
import top.bienvenido.date_24323.z1;

public final class a2
extends y0 {
    public final /* synthetic */ b2 ym1_;

    public a2(b2 object, ArrayList object2) {
        this.ym1_ = object;
        object = object2.iterator();
        while (object.hasNext()) {
            object2 = (PackageParser.Service)object.next();
            if (((PackageParser.Service)object2).info == null || (object2 = ((PackageParser.Service)object2).intents) == null) continue;
            object2 = object2.iterator();
            while (object2.hasNext()) {
                this.ym0_((IntentFilter)((PackageParser.ServiceIntentInfo)object2.next()));
            }
        }
    }

    @Override
    public final Object ym0_(IntentFilter intentFilter, int n10, int n11) {
        a2 a22 = a23;
        a2 a23 = (PackageParser.ServiceIntentInfo)intentFilter;
        return b2.ym0_(a22.ym1_, (ComponentInfo)((PackageParser.ServiceIntentInfo)a23).service.info, new y1((Object)z1.ym0_), (PackageParser.IntentInfo)a23, n11, n10);
    }

    @Override
    public final int ym2_(IntentFilter intentFilter) {
        return ((PackageParser.ServiceIntentInfo)intentFilter).service.info.name.hashCode();
    }
}

