/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.ProxyInfo;
import java.lang.reflect.Method;
import java.net.URI;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import top.bienvenido.date_24323.f4;
import top.bienvenido.mundo.blockade.sm.ym0_;

public final class ym107_
extends ym0_ {
    public final Object ym0_(Object object, Method method, Object[] objectArray) {
        block7: {
            Object object2;
            try {
                object2 = f4.ym20_;
            }
            catch (Exception exception) {}
            if (((String)object2).length() <= 0) break block7;
            Object[] objectArray2 = objectArray;
            Network network = ConnectivityManager.getProcessDefaultNetwork();
            if (!Intrinsics.areEqual((Object)objectArray2[0], (Object)network)) break block7;
            object2 = URI.create((String)object2);
            return ProxyInfo.buildDirectProxy((String)((URI)object2).getHost(), (int)((URI)object2).getPort(), (List)CollectionsKt.listOf((Object[])new String[]{"*.cn", "localhost", "127.*", "[::1]", "0.0.0.0", "[::0]"}));
        }
        return super.ym0_(object, method, objectArray);
    }
}
