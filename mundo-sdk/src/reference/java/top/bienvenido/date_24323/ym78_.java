/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.app.servertransaction.ClientTransaction;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

public final class ym78_
extends FunctionReferenceImpl
implements Function1 {
    public static final ym78_ ym0_ = new ym78_();

    public ym78_() {
        super(1, ClientTransaction.class, "getCallbacks", "getCallbacks()Ljava/util/List;", 0);
    }

    public final Object invoke(Object object) {
        return ((ClientTransaction)object).getCallbacks();
    }
}
