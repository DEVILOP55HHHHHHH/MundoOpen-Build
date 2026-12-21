/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import top.bienvenido.date_24323.p0;

public final class i8
extends FunctionReferenceImpl
implements Function3 {
    public static final i8 ym0_ = new i8();

    public i8() {
        super(3, p0.class, "getPackageInfo", "getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;", 0);
    }

    public final Object invoke(Object object, Object object2, Object object3) {
        return ((p0)object).ym5_((String)object2, ((Number)object3).intValue());
    }
}

