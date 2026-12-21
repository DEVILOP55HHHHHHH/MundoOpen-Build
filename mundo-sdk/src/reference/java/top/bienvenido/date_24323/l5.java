/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.reflect.KMutableProperty1;

public final class l5
extends FunctionReferenceImpl
implements Function2 {
    public l5(Object object) {
        super(2, object, KMutableProperty1.class, "set", "set(Ljava/lang/Object;Ljava/lang/Object;)V", 0);
    }

    public final Object invoke(Object object, Object object2) {
        l5 l52 = l53;
        l5 l53 = (ResolveInfo)object;
        object = (ActivityInfo)object2;
        ((KMutableProperty1)l52.receiver).set((Object)l53, object);
        return Unit.INSTANCE;
    }
}

