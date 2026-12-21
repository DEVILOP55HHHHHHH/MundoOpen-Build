/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import com.android.internal.net.VpnConfig;
import kotlin.jvm.internal.MutablePropertyReference1Impl;

public final class ha
extends MutablePropertyReference1Impl {
    public static final ha ym0_ = new ha();

    public ha() {
        super(VpnConfig.class, "user", "getUser()Ljava/lang/String;", 0);
    }

    public final Object get(Object object) {
        return ((VpnConfig)object).user;
    }

    public final void set(Object object, Object object2) {
        ((VpnConfig)object).user = (String)object2;
    }
}

