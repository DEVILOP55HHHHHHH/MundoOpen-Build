/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.content.Intent;
import com.android.internal.infra.AndroidFuture;
import java.lang.reflect.Method;
import top.bienvenido.date_24323.d2;

public final class i9
extends d2 {
    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public final Object ym0_(Object object, Method method, Object[] objectArray) {
        try {
            i9 i92 = (AndroidFuture)d2.ym0_(objectArray, AndroidFuture.class);
            if (i92 == null) return null;
        }
        catch (Throwable throwable) {}
        i92.complete(new Intent("android.intent.action.MAIN"));
        return null;
    }
}

