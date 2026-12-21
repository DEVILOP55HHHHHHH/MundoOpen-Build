/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.ComponentInfo;
import android.content.pm.PackageParser;
import java.util.ArrayList;
import top.bienvenido.date_24323.b2;
import top.bienvenido.date_24323.s1;
import top.bienvenido.date_24323.t1;
import top.bienvenido.date_24323.y0;

public final class u1
extends y0 {
    public final /* synthetic */ b2 ym1_;

    public u1(b2 object, ArrayList object2) {
        this.ym1_ = object;
        object = object2.iterator();
        while (object.hasNext()) {
            object2 = (PackageParser.Activity)object.next();
            if (((PackageParser.Activity)object2).info == null || (object2 = ((PackageParser.Activity)object2).intents) == null) continue;
            object2 = object2.iterator();
            while (object2.hasNext()) {
                this.ym0_((IntentFilter)((PackageParser.ActivityIntentInfo)object2.next()));
            }
        }
    }

    @Override
    public final Object ym0_(IntentFilter intentFilter, int n10, int n11) {
        u1 u12 = u13;
        u1 u13 = (PackageParser.ActivityIntentInfo)intentFilter;
        return b2.ym0_(u12.ym1_, (ComponentInfo)((PackageParser.ActivityIntentInfo)u13).activity.info, new s1((Object)t1.ym0_), (PackageParser.IntentInfo)u13, n11, n10);
    }

    @Override
    public final int ym2_(IntentFilter object) {
        u1 u12 = ((PackageParser.ActivityIntentInfo)object).activity.info;
        object = ((ActivityInfo)u12).targetActivity;
        if (object == null) {
            object = ((ActivityInfo)u12).name;
        }
        return ((String)object).hashCode();
    }
}

