/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import top.bienvenido.date_24323.p0;

public final class g8
extends FunctionReferenceImpl
implements Function2 {
    public static final g8 ym0_ = new g8();

    public g8() {
        super(2, p0.class, "getInstalledPackages", "getInstalledPackages(I)Ljava/util/List;", 0);
    }

    public final Object invoke(Object object, Object object2) {
        return ((p0)object).ym5_(((Number)object2).intValue());
    }
}

