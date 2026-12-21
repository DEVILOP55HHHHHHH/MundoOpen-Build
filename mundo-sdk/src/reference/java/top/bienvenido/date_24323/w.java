/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.net.Uri;
import android.os.Bundle;
import java.lang.reflect.Method;
import top.bienvenido.date_24323.d2;
import top.bienvenido.date_24323.f;
import top.bienvenido.date_24323.x;

public final class w
extends d2 {
    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public final Object ym0_(Object object, Method method, Object[] objectArray) {
        block5: {
            try {
                w w10 = (Bundle)d2.ym0_(objectArray, Bundle.class);
                if (w10 == null) return x.ym18_5ym19_.ym0_(object, method, objectArray);
                f.ym2_((Bundle)w10);
                Uri uri = (Uri)d2.ym0_(objectArray, Uri.class);
                if (uri == null) break block5;
                f.ym0_(uri, (Bundle)w10);
            }
            catch (Exception exception) {
                return x.ym18_5ym19_.ym0_(object, method, objectArray);
            }
        }
        f.ym0_((Bundle)w10);
        return x.ym18_5ym19_.ym0_(object, method, objectArray);
    }
}

