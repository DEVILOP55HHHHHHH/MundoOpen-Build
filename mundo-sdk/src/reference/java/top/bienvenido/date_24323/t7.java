/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.content.Intent;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.FunctionReferenceImpl;
import top.bienvenido.date_24323.p0;

public final class t7
extends FunctionReferenceImpl
implements Function4 {
    public static final t7 ym0_ = new t7();

    public t7() {
        super(4, p0.class, "queryIntentReceivers", "queryIntentReceivers(Landroid/content/Intent;Ljava/lang/String;I)Ljava/util/List;", 0);
    }

    public final Object invoke(Object object, Object object2, Object object3, Object object4) {
        p0 p02 = (p0)object;
        t7 t72 = (Intent)object2;
        object = (String)object3;
        return p02.ym0_((Intent)t72, (String)object, ((Number)object4).intValue());
    }
}

