/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.database.IContentObserver;
import java.lang.reflect.Method;
import kotlin.Unit;
import top.bienvenido.date_24323.i0;
import top.bienvenido.date_24323.p4;
import top.bienvenido.mundo.blockade.sm.ym0_;

public final class c
extends ym0_ {
    public static final Unit ym0_(IContentObserver iContentObserver, i0 i02) {
        i02.ym8_ziweiym9_piyanym10_(iContentObserver.asBinder());
        return Unit.INSTANCE;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public final Object ym0_(Object object, Method method, Object[] objectArray) {
        IContentObserver iContentObserver;
        try {
            iContentObserver = (IContentObserver)objectArray[0];
            if (iContentObserver == null) return super.ym0_(object, method, objectArray);
        }
        catch (Throwable throwable) {}
        p4.ym8_ziweiym9_piyanym10_.ym0_(arg_0 -> c.ym0_(iContentObserver, arg_0));
        return super.ym0_(object, method, objectArray);
    }
}

