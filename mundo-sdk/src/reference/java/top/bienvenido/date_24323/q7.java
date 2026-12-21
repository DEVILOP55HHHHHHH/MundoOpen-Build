/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.content.Intent;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.FunctionReferenceImpl;
import top.bienvenido.date_24323.p0;

public final class q7
extends FunctionReferenceImpl
implements Function4 {
    public static final q7 ym0_ = new q7();

    public q7() {
        super(4, p0.class, "resolveIntent", "resolveIntent(Landroid/content/Intent;Ljava/lang/String;I)Landroid/content/pm/ResolveInfo;", 0);
    }

    public final Object invoke(Object object, Object object2, Object object3, Object object4) {
        p0 p02 = (p0)object;
        q7 q72 = (Intent)object2;
        object = (String)object3;
        return p02.ym8_ziweiym9_piyanym10_((Intent)q72, (String)object, ((Number)object4).intValue());
    }
}

