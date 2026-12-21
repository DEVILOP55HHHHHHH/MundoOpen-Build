/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.database.IContentObserver;
import android.net.Uri;
import java.lang.reflect.Method;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import top.bienvenido.date_24323.b3;
import top.bienvenido.date_24323.i0;
import top.bienvenido.date_24323.p4;
import top.bienvenido.date_24323.ym4_;
import top.bienvenido.mundo.blockade.sm.ym0_;

public final class b
extends ym0_ {
    public static final Unit ym0_(Uri uri, Object[] objectArray, IContentObserver iContentObserver, i0 i02) {
        boolean bl = (Boolean)objectArray[1];
        i02.ym2_(uri, iContentObserver.asBinder(), bl);
        return Unit.INSTANCE;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public final Object ym0_(Object object, Method method, Object[] objectArray) {
        block7: {
            try {
                Uri uri = (Uri)objectArray[0];
                IContentObserver iContentObserver = (IContentObserver)objectArray[2];
                if (uri == null || iContentObserver == null) break block7;
                p4.ym8_ziweiym9_piyanym10_.ym0_(arg_0 -> b.ym0_(uri, objectArray, iContentObserver, arg_0));
            }
            catch (Throwable throwable) {}
        }
        try {
            if (!ym4_.ym8_ziweiym9_piyanym10_) return super.ym0_(object, method, objectArray);
            objectArray[4] = 22;
            if (!ym4_.ym13_djym14_) return super.ym0_(object, method, objectArray);
            if (!Intrinsics.areEqual((Object)objectArray[objectArray.length - 2], (Object)-2)) return super.ym0_(object, method, objectArray);
            objectArray[objectArray.length - 2] = b3.ym12_;
        }
        finally {
            return super.ym0_(object, method, objectArray);
        }
    }
}

