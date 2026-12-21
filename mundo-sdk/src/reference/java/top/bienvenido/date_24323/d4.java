/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.os.IBinder;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import top.bienvenido.date_24323.c0;
import top.bienvenido.date_24323.d0;
import top.bienvenido.date_24323.f0;

public final class d4
extends FunctionReferenceImpl
implements Function1 {
    public static final d4 ym0_ = new d4();

    public d4() {
        super(1, d0.class, "asInterface", "asInterface(Landroid/os/IBinder;)Ltop/bienvenido/mundo/IMundoActivityManagerService;", 0);
    }

    public final Object invoke(Object object) {
        d4 d42 = (IBinder)object;
        if (d42 == null) {
            return null;
        }
        object = d42.queryLocalInterface("MundoActivityManagerService");
        if (object != null && object instanceof f0) {
            return (f0)object;
        }
        return new c0((IBinder)d42);
    }
}

