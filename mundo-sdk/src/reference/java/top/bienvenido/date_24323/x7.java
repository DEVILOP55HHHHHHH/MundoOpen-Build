/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.content.Intent;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.FunctionReferenceImpl;
import top.bienvenido.date_24323.p0;

public final class x7
extends FunctionReferenceImpl
implements Function4 {
    public static final x7 ym0_ = new x7();

    public x7() {
        super(4, p0.class, "queryIntentContentProviders", "queryIntentContentProviders(Landroid/content/Intent;Ljava/lang/String;I)Ljava/util/List;", 0);
    }

    public final Object invoke(Object object, Object object2, Object object3, Object object4) {
        p0 p02 = (p0)object;
        x7 x72 = (Intent)object2;
        object = (String)object3;
        return p02.ym15_((Intent)x72, (String)object, ((Number)object4).intValue());
    }
}

