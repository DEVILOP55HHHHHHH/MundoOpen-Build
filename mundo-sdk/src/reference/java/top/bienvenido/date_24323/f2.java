/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.content.pm.ActivityInfo;
import android.content.pm.PackageParser;
import kotlin.jvm.internal.MutablePropertyReference1Impl;

public final class f2
extends MutablePropertyReference1Impl {
    public static final f2 ym0_ = new f2();

    public f2() {
        super(PackageParser.Activity.class, "info", "getInfo()Landroid/content/pm/ActivityInfo;", 0);
    }

    public final Object get(Object object) {
        return ((PackageParser.Activity)object).info;
    }

    public final void set(Object object, Object object2) {
        ((PackageParser.Activity)object).info = (ActivityInfo)object2;
    }
}

