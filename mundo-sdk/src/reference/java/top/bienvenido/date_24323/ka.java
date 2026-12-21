/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.view.WindowManager;
import kotlin.jvm.internal.MutablePropertyReference1Impl;

public final class ka
extends MutablePropertyReference1Impl {
    public static final ka ym0_ = new ka();

    public ka() {
        super(WindowManager.LayoutParams.class, "packageName", "getPackageName()Ljava/lang/String;", 0);
    }

    public final Object get(Object object) {
        return ((WindowManager.LayoutParams)object).packageName;
    }

    public final void set(Object object, Object object2) {
        ((WindowManager.LayoutParams)object).packageName = (String)object2;
    }
}

