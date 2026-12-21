/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.content.pm.PackageParser;
import android.content.pm.ServiceInfo;
import kotlin.jvm.internal.MutablePropertyReference1Impl;

public final class j2
extends MutablePropertyReference1Impl {
    public static final j2 ym0_ = new j2();

    public j2() {
        super(PackageParser.Service.class, "info", "getInfo()Landroid/content/pm/ServiceInfo;", 0);
    }

    public final Object get(Object object) {
        return ((PackageParser.Service)object).info;
    }

    public final void set(Object object, Object object2) {
        ((PackageParser.Service)object).info = (ServiceInfo)object2;
    }
}

