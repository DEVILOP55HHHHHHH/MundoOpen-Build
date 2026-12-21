/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.content.Intent;
import android.content.pm.ComponentInfo;
import android.content.pm.PackageParser;
import android.content.pm.ResolveInfo;
import java.util.List;
import kotlin.jvm.functions.Function2;
import top.bienvenido.date_24323.a2;
import top.bienvenido.date_24323.l0;
import top.bienvenido.date_24323.u1;
import top.bienvenido.date_24323.x1;
import top.bienvenido.date_24323.y0;

public final class b2
implements l0 {
    public final u1 ym0_;
    public final u1 ym2_;
    public final a2 ym5_;
    public final x1 ym12_;

    public b2(PackageParser.Package package_) {
        x1 x12;
        a2 a22;
        u1 u12;
        u1 u13;
        y0 y02 = u13;
        u13 = new u1(this, package_.activities);
        this.ym0_ = y02;
        y02 = u12;
        u12 = new u1(this, package_.receivers);
        this.ym2_ = y02;
        y02 = a22;
        a22 = new a2(this, package_.services);
        this.ym5_ = y02;
        y02 = x12;
        x12 = new x1(this, package_.providers);
        this.ym12_ = y02;
    }

    public static final ResolveInfo ym0_(b2 b22, ComponentInfo componentInfo, Function2 function2, PackageParser.IntentInfo intentInfo, int n10, int n11) {
        ResolveInfo resolveInfo;
        if (!componentInfo.enabled && (n10 & 0x200) == 0) {
            return null;
        }
        b22 = resolveInfo;
        resolveInfo = new ResolveInfo();
        if ((n10 & 0x40) != 0) {
            ((ResolveInfo)b22).filter = intentInfo;
        }
        ((ResolveInfo)b22).match = n11;
        ((ResolveInfo)b22).nonLocalizedLabel = intentInfo.nonLocalizedLabel;
        ((ResolveInfo)b22).priority = intentInfo.getPriority();
        ((ResolveInfo)b22).icon = intentInfo.icon;
        ((ResolveInfo)b22).labelRes = intentInfo.labelRes;
        ((ResolveInfo)b22).isDefault = intentInfo.hasDefault;
        function2.invoke((Object)b22, (Object)componentInfo);
        return b22;
    }

    @Override
    public final List ym5_(Intent intent, String string, int n10) {
        u1 u12 = ((b2)((Object)u12)).ym0_;
        u12.getClass();
        boolean bl = (n10 & 0x10000) != 0;
        return u12.ym0_(intent, string, bl, n10);
    }

    @Override
    public final List ym0_(Intent intent, String string, int n10) {
        u1 u12 = ((b2)((Object)u12)).ym2_;
        u12.getClass();
        boolean bl = (n10 & 0x10000) != 0;
        return u12.ym0_(intent, string, bl, n10);
    }

    @Override
    public final List ym2_(Intent intent, String string, int n10) {
        a2 a22 = ((b2)((Object)a22)).ym5_;
        a22.getClass();
        boolean bl = (n10 & 0x10000) != 0;
        return a22.ym0_(intent, string, bl, n10);
    }

    @Override
    public final List ym12_(Intent intent, String string, int n10) {
        x1 x12 = ((b2)((Object)x12)).ym12_;
        x12.getClass();
        boolean bl = (n10 & 0x10000) != 0;
        return x12.ym0_(intent, string, bl, n10);
    }
}

