/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.content.pm.PackageParser;
import android.content.pm.ProviderInfo;
import kotlin.jvm.internal.MutablePropertyReference1Impl;

public final class l2
extends MutablePropertyReference1Impl {
    public static final l2 ym0_ = new l2();

    public l2() {
        super(PackageParser.Provider.class, "info", "getInfo()Landroid/content/pm/ProviderInfo;", 0);
    }

    public final Object get(Object object) {
        return ((PackageParser.Provider)object).info;
    }

    public final void set(Object object, Object object2) {
        ((PackageParser.Provider)object).info = (ProviderInfo)object2;
    }
}

