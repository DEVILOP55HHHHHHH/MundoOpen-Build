/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.content.ComponentName;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import top.bienvenido.date_24323.p0;

public final class d8
extends FunctionReferenceImpl
implements Function2 {
    public static final d8 ym0_ = new d8();

    public d8() {
        super(2, p0.class, "getActivityInfo", "getActivityInfo(Landroid/content/ComponentName;)Landroid/content/pm/ActivityInfo;", 0);
    }

    public final Object invoke(Object object, Object object2) {
        return ((p0)object).ym2_((ComponentName)object2);
    }
}

