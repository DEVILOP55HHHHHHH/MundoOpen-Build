/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import top.bienvenido.date_24323.k0;
import top.bienvenido.date_24323.k4;
import top.bienvenido.date_24323.l0;
import top.bienvenido.date_24323.o1;
import top.bienvenido.date_24323.o9;
import top.bienvenido.date_24323.p1;

public final class e2
extends k4 {
    public final PackageInfo ym5_;
    public ApplicationInfo ym12_;
    public l0 ym8_ziweiym9_piyanym10_ = k0.ym0_;
    public o1 ym15_ = o1.ym2_;
    public final p1 ym1_ = new p1(this);

    public e2(PackageInfo packageInfo, ApplicationInfo applicationInfo) {
        super(packageInfo.packageName, new o9());
        this.ym5_ = packageInfo;
        this.ym12_ = applicationInfo;
    }

    public e2(PackageInfo packageInfo, ApplicationInfo applicationInfo, o9 o92) {
        super(packageInfo.packageName, o92);
        this.ym5_ = packageInfo;
        this.ym12_ = applicationInfo;
    }
}

