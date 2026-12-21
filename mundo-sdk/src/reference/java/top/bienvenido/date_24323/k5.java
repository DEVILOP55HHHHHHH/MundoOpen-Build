/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.content.Intent;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.FunctionReferenceImpl;
import top.bienvenido.date_24323.l0;

public final class k5
extends FunctionReferenceImpl
implements Function4 {
    public static final k5 ym0_ = new k5();

    public k5() {
        super(4, l0.class, "queryIntentProviders", "queryIntentProviders(Landroid/content/Intent;Ljava/lang/String;I)Ljava/util/List;", 0);
    }

    public final Object invoke(Object object, Object object2, Object object3, Object object4) {
        l0 l02 = (l0)object;
        k5 k52 = (Intent)object2;
        object = (String)object3;
        return l02.ym12_((Intent)k52, (String)object, ((Number)object4).intValue());
    }
}

