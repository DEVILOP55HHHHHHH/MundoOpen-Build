/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.database.IContentObserver;
import android.net.Uri;
import android.os.IBinder;
import java.lang.reflect.Method;
import kotlin.Unit;
import top.bienvenido.date_24323.i0;
import top.bienvenido.date_24323.p4;
import top.bienvenido.date_24323.ym4_;
import top.bienvenido.mundo.blockade.sm.ym0_;

public final class d
extends ym0_ {
    public static final Unit ym0_(Uri uri, IContentObserver object, boolean bl, i0 i02) {
        object = object != null ? object.asBinder() : null;
        i02.ym0_(uri, (IBinder)object, bl);
        return Unit.INSTANCE;
    }

    public static final Unit ym2_(Uri uri, IContentObserver object, boolean bl, i0 i02) {
        object = object != null ? object.asBinder() : null;
        i02.ym0_(uri, (IBinder)object, bl);
        return Unit.INSTANCE;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public final Object ym0_(Object object, Method method, Object[] objectArray) {
        int n10;
        int n11;
        Uri[] uriArray;
        boolean bl;
        IContentObserver iContentObserver;
        block10: {
            block9: {
                try {
                    if (objectArray.length >= 6) {
                        objectArray[5] = 22;
                    }
                    iContentObserver = (IContentObserver)objectArray[1];
                    bl = (Boolean)objectArray[2];
                    if (!ym4_.ym20_) break block9;
                    uriArray = (Uri[])objectArray[0];
                    if (uriArray == null) return super.ym0_(object, method, objectArray);
                    n11 = 0;
                    n10 = uriArray.length;
                    break block10;
                }
                catch (Throwable throwable) {}
            }
            try {
                Uri uri = (Uri)objectArray[0];
                if (uri == null) return super.ym0_(object, method, objectArray);
                p4.ym8_ziweiym9_piyanym10_.ym0_(arg_0 -> d.ym2_(uri, iContentObserver, bl, arg_0));
            }
            finally {
                return super.ym0_(object, method, objectArray);
            }
        }
        while (n11 < n10) {
            p4.ym8_ziweiym9_piyanym10_.ym0_(arg_0 -> d.ym0_(uriArray[n11], iContentObserver, bl, arg_0));
            ++n11;
        }
        return super.ym0_(object, method, objectArray);
    }
}

