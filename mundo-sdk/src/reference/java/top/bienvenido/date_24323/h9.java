/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import com.android.internal.infra.AndroidFuture;
import java.lang.reflect.Method;
import top.bienvenido.date_24323.d2;

public final class h9
extends d2 {
    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public final Object ym0_(Object object, Method method, Object[] objectArray) {
        try {
            h9 h92 = (AndroidFuture)d2.ym0_(objectArray, AndroidFuture.class);
            if (h92 == null) return null;
        }
        catch (Throwable throwable) {}
        h92.complete("true");
        return null;
    }
}

