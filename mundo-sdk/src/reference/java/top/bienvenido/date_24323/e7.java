/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.content.pm.IOnChecksumsReadyListener;
import java.lang.reflect.Method;
import java.util.Collections;
import top.bienvenido.date_24323.d2;
import top.bienvenido.date_24323.e5;
import top.bienvenido.date_24323.p0;
import top.bienvenido.mundo.blockade.sm.ym0_;

public final class e7
extends ym0_ {
    public static final boolean ym0_(String string, p0 p02) {
        return p02.ym12_(string);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public final Object ym0_(Object object, Method method, Object[] objectArray) {
        IOnChecksumsReadyListener iOnChecksumsReadyListener;
        boolean bl;
        Object object2;
        block7: {
            block6: {
                try {
                    object2 = objectArray[0];
                    if (object2 == null) break block6;
                }
                catch (Throwable throwable) {
                    return super.ym0_(object, method, objectArray);
                }
                {
                    object2 = object2.toString();
                    break block7;
                }
            }
            object2 = null;
        }
        if (object2 == null) return super.ym0_(object, method, objectArray);
        {
            object2 = (Boolean)e5.ym8_ziweiym9_piyanym10_.ym0_(arg_0 -> e7.ym0_((String)object2, arg_0));
            bl = object2 != null ? (Boolean)object2 : false;
        }
        {
            if (!bl) return super.ym0_(object, method, objectArray);
            iOnChecksumsReadyListener = (IOnChecksumsReadyListener)d2.ym0_(objectArray, IOnChecksumsReadyListener.class);
            if (iOnChecksumsReadyListener == null) return null;
        }
        {
            iOnChecksumsReadyListener.onChecksumsReady(Collections.EMPTY_LIST);
        }
        return null;
    }
}

