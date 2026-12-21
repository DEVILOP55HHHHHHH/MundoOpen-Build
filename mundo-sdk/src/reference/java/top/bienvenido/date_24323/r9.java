/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.content.res.ObbInfo;
import kotlin.jvm.internal.MutablePropertyReference1Impl;

public final class r9
extends MutablePropertyReference1Impl {
    public static final r9 ym0_ = new r9();

    public r9() {
        super(ObbInfo.class, "packageName", "getPackageName()Ljava/lang/String;", 0);
    }

    public final Object get(Object object) {
        return ((ObbInfo)object).packageName;
    }

    public final void set(Object object, Object object2) {
        ((ObbInfo)object).packageName = (String)object2;
    }
}

