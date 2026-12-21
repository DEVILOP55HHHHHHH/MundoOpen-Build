/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import kotlin.jvm.internal.MutablePropertyReference1Impl;

public final class w7
extends MutablePropertyReference1Impl {
    public static final w7 ym0_ = new w7();

    public w7() {
        super(ResolveInfo.class, "providerInfo", "getProviderInfo()Landroid/content/pm/ProviderInfo;", 0);
    }

    public final Object get(Object object) {
        return ((ResolveInfo)object).providerInfo;
    }

    public final void set(Object object, Object object2) {
        ((ResolveInfo)object).providerInfo = (ProviderInfo)object2;
    }
}

