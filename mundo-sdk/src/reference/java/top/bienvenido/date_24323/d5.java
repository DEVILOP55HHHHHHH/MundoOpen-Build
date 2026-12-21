/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.os.IBinder;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import top.bienvenido.date_24323.m0;
import top.bienvenido.date_24323.n0;
import top.bienvenido.date_24323.p0;

public final class d5
extends FunctionReferenceImpl
implements Function1 {
    public static final d5 ym0_ = new d5();

    public d5() {
        super(1, n0.class, "asInterface", "asInterface(Landroid/os/IBinder;)Ltop/bienvenido/mundo/IMundoPackageManagerService;", 0);
    }

    public final Object invoke(Object object) {
        d5 d52 = (IBinder)object;
        if (d52 == null) {
            return null;
        }
        object = d52.queryLocalInterface("MundoPackageManagerService");
        if (object != null && object instanceof p0) {
            return (p0)object;
        }
        return new m0((IBinder)d52);
    }
}

