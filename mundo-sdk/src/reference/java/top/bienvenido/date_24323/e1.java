/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.content.pm.ParceledListSlice;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

public final class e1
extends FunctionReferenceImpl
implements Function1 {
    public static final e1 ym0_ = new e1();

    public e1() {
        super(1, ParceledListSlice.class, "getList", "getList()Ljava/util/List;", 0);
    }

    public final Object invoke(Object object) {
        return ((ParceledListSlice)object).getList();
    }
}

