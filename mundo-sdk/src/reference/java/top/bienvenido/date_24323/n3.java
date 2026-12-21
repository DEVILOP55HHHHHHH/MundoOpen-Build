/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.os.IBinder;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import top.bienvenido.date_24323.b0;
import top.bienvenido.date_24323.y;
import top.bienvenido.date_24323.z;

public final class n3
extends FunctionReferenceImpl
implements Function1 {
    public static final n3 ym0_ = new n3();

    public n3() {
        super(1, z.class, "asInterface", "asInterface(Landroid/os/IBinder;)Ltop/bienvenido/mundo/IMundoAccountManagerService;", 0);
    }

    public final Object invoke(Object object) {
        n3 n32 = (IBinder)object;
        if (n32 == null) {
            return null;
        }
        object = n32.queryLocalInterface("MundoAccountManagerService");
        if (object != null && object instanceof b0) {
            return (b0)object;
        }
        return new y((IBinder)n32);
    }
}

