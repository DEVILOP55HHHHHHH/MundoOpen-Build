/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.content.Intent;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.FunctionReferenceImpl;
import top.bienvenido.date_24323.l0;

public final class n5
extends FunctionReferenceImpl
implements Function4 {
    public static final n5 ym0_ = new n5();

    public n5() {
        super(4, l0.class, "queryIntentReceivers", "queryIntentReceivers(Landroid/content/Intent;Ljava/lang/String;I)Ljava/util/List;", 0);
    }

    public final Object invoke(Object object, Object object2, Object object3, Object object4) {
        l0 l02 = (l0)object;
        n5 n52 = (Intent)object2;
        object = (String)object3;
        return l02.ym0_((Intent)n52, (String)object, ((Number)object4).intValue());
    }
}

