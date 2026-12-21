/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.os.IBinder;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import top.bienvenido.date_24323.g0;
import top.bienvenido.date_24323.h0;
import top.bienvenido.date_24323.i0;

public final class o4
extends FunctionReferenceImpl
implements Function1 {
    public static final o4 ym0_ = new o4();

    public o4() {
        super(1, h0.class, "asInterface", "asInterface(Landroid/os/IBinder;)Ltop/bienvenido/mundo/IMundoContentService;", 0);
    }

    public final Object invoke(Object object) {
        o4 o42 = (IBinder)object;
        if (o42 == null) {
            return null;
        }
        object = o42.queryLocalInterface("MundoContentService");
        if (object != null && object instanceof i0) {
            return (i0)object;
        }
        return new g0((IBinder)o42);
    }
}

