/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.os.IBinder;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import top.bienvenido.date_24323.q0;
import top.bienvenido.date_24323.r0;
import top.bienvenido.date_24323.s0;

public final class k6
extends FunctionReferenceImpl
implements Function1 {
    public static final k6 ym0_ = new k6();

    public k6() {
        super(1, r0.class, "asInterface", "asInterface(Landroid/os/IBinder;)Ltop/bienvenido/mundo/IMundoWindowManagerService;", 0);
    }

    public final Object invoke(Object object) {
        k6 k62 = (IBinder)object;
        if (k62 == null) {
            return null;
        }
        object = k62.queryLocalInterface("MundoWindowManagerService");
        if (object != null && object instanceof s0) {
            return (s0)object;
        }
        return new q0((IBinder)k62);
    }
}

