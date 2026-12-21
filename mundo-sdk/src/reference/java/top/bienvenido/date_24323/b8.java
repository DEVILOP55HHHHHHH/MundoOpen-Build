/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.content.ComponentName;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import top.bienvenido.date_24323.p0;

public final class b8
extends FunctionReferenceImpl
implements Function2 {
    public static final b8 ym0_ = new b8();

    public b8() {
        super(2, p0.class, "getProviderInfo", "getProviderInfo(Landroid/content/ComponentName;)Landroid/content/pm/ProviderInfo;", 0);
    }

    public final Object invoke(Object object, Object object2) {
        return ((p0)object).ym5_((ComponentName)object2);
    }
}

