/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.view.inputmethod.EditorInfo;
import kotlin.jvm.internal.MutablePropertyReference1Impl;

public final class v0
extends MutablePropertyReference1Impl {
    public static final v0 ym0_ = new v0();

    public v0() {
        super(EditorInfo.class, "packageName", "getPackageName()Ljava/lang/String;", 0);
    }

    public final Object get(Object object) {
        return ((EditorInfo)object).packageName;
    }

    public final void set(Object object, Object object2) {
        ((EditorInfo)object).packageName = (String)object2;
    }
}

