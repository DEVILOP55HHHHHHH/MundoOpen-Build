/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.content.pm.ApplicationInfo;
import android.content.pm.ComponentInfo;
import android.content.pm.PackageInfo;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import top.bienvenido.date_24323.ym17_;

public final class h8
extends FunctionReferenceImpl
implements Function1 {
    public h8() {
        super(1, (Object)ym17_.ym0_, ym17_.class, "modifyPackageInfo", "modifyPackageInfo(Landroid/content/pm/PackageInfo;)V", 0);
    }

    public final Object invoke(Object object) {
        object = (PackageInfo)object;
        ((ym17_)h82.receiver).getClass();
        h8 h82 = ((PackageInfo)object).applicationInfo;
        if (h82 != null && ym17_.ym0_((ApplicationInfo)h82)) {
            Object object2 = object;
            ym17_.ym0_((ComponentInfo[])((PackageInfo)object2).activities, (ApplicationInfo)h82);
            ym17_.ym0_((ComponentInfo[])((PackageInfo)object2).receivers, (ApplicationInfo)h82);
            ym17_.ym0_((ComponentInfo[])((PackageInfo)object2).services, (ApplicationInfo)h82);
            ym17_.ym0_((ComponentInfo[])((PackageInfo)object2).providers, (ApplicationInfo)h82);
        }
        return Unit.INSTANCE;
    }
}

