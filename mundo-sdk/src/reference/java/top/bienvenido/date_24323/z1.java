/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import kotlin.jvm.internal.MutablePropertyReference1Impl;

public final class z1
extends MutablePropertyReference1Impl {
    public static final z1 ym0_ = new z1();

    public z1() {
        super(ResolveInfo.class, "serviceInfo", "getServiceInfo()Landroid/content/pm/ServiceInfo;", 0);
    }

    public final Object get(Object object) {
        return ((ResolveInfo)object).serviceInfo;
    }

    public final void set(Object object, Object object2) {
        ((ResolveInfo)object).serviceInfo = (ServiceInfo)object2;
    }
}

