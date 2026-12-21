/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import kotlin.jvm.internal.MutablePropertyReference1Impl;

public final class g5
extends MutablePropertyReference1Impl {
    public static final g5 ym0_ = new g5();

    public g5() {
        super(ResolveInfo.class, "activityInfo", "getActivityInfo()Landroid/content/pm/ActivityInfo;", 0);
    }

    public final Object get(Object object) {
        return ((ResolveInfo)object).activityInfo;
    }

    public final void set(Object object, Object object2) {
        ((ResolveInfo)object).activityInfo = (ActivityInfo)object2;
    }
}

