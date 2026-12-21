/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import top.bienvenido.date_24323.p0;

public final class m8
extends FunctionReferenceImpl
implements Function3 {
    public static final m8 ym0_ = new m8();

    public m8() {
        super(3, p0.class, "getApplicationInfo", "getApplicationInfo(Ljava/lang/String;I)Landroid/content/pm/ApplicationInfo;", 0);
    }

    public final Object invoke(Object object, Object object2, Object object3) {
        return ((p0)object).ym2_((String)object2, ((Number)object3).intValue());
    }
}

