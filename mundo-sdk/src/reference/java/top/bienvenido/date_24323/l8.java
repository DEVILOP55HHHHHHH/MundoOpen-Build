/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.content.pm.ApplicationInfo;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import top.bienvenido.date_24323.ym17_;

public final class l8
extends FunctionReferenceImpl
implements Function1 {
    public l8() {
        super(1, (Object)ym17_.ym0_, ym17_.class, "modifyApplicationInfo", "modifyApplicationInfo(Landroid/content/pm/ApplicationInfo;)Z", 0);
    }

    public final Object invoke(Object object) {
        ApplicationInfo applicationInfo = (ApplicationInfo)object;
        ((ym17_)this.receiver).getClass();
        return ym17_.ym0_(applicationInfo);
    }
}

