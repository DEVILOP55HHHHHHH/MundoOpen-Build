/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.app.job.JobInfo;
import android.content.ComponentName;
import android.content.Intent;
import android.os.IBinder;
import android.os.PersistableBundle;
import kotlin.jvm.internal.Intrinsics;
import top.bienvenido.date_24323.b3;
import top.bienvenido.date_24323.b9;
import top.bienvenido.date_24323.d1;
import top.bienvenido.date_24323.d2;
import top.bienvenido.date_24323.e4;
import top.bienvenido.date_24323.f0;
import top.bienvenido.date_24323.f4;
import top.bienvenido.date_24323.h1;
import top.bienvenido.date_24323.p2;
import top.bienvenido.date_24323.p9;
import top.bienvenido.date_24323.u4;
import top.bienvenido.date_24323.ym3_;
import top.bienvenido.mundo.common.ext.MundoServiceConnection;
import top.bienvenido.mundo.manifest.MundoService;

public final class i1
extends ym3_ {
    public static final i1 ym2_ = new i1();
    public static final p2 ym5_ = new p2("service");
    public static final p2 ym12_ = new p2("extras");
    public static final p9 ym8_ziweiym9_piyanym10_ = new p9(8);

    public static final int ym0_(ComponentName componentName, f0 f02) {
        return f02.ym2_(new Intent().setComponent(componentName), (IBinder)new MundoServiceConnection(null), f4.ym12_);
    }

    public static void ym0_(JobInfo jobInfo) {
        ComponentName componentName;
        PersistableBundle persistableBundle;
        ComponentName componentName2 = jobInfo.getService();
        String string = b3.ym2_;
        if (Intrinsics.areEqual((Object)componentName2.getPackageName(), (Object)string)) {
            return;
        }
        p9 p92 = ym8_ziweiym9_piyanym10_;
        if (p92.ym0_(componentName2.getClassName().hashCode())) {
            e4.ym8_ziweiym9_piyanym10_.ym0_(arg_0 -> i1.ym0_(componentName2, arg_0));
            if (p92.ym2_ > 128) {
                p92.ym2_ = 0;
            }
        }
        p92 = persistableBundle;
        p92();
        p92.putPersistableBundle("mundo_base_bundle", jobInfo.getExtras());
        persistableBundle.putString("mundo_base_string", componentName2.flattenToString());
        i1.ym12_.ym2_.ym0_((Object)jobInfo, (Object)p92);
        componentName2 = componentName;
        componentName = new ComponentName(string, MundoService.Companion.STUB.class.getName() + f4.ym1_);
        i1.ym5_.ym2_.ym0_((Object)jobInfo, (Object)componentName2);
    }

    @Override
    public final void ym0_() {
        h1 h12;
        i1 i12 = object;
        Object object = u4.ym5_;
        i12.ym0_ = object;
        if ((object = b9.ym0_("jobscheduler", (d2)object, null)) == null) {
            return;
        }
        Object object2 = object;
        int[] nArray = new int[3];
        object = nArray;
        nArray[0] = 2027195101;
        nArray[1] = -697920873;
        nArray[2] = -1594257912;
        h1 h13 = h12;
        h12 = new h1();
        ((d1)object2).ym0_((int[])object, h13);
    }
}

