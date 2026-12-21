/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.Binder;
import android.os.IInterface;
import java.lang.reflect.Proxy;
import kotlin.jvm.internal.Intrinsics;
import top.bienvenido.date_24323.p2;

public abstract class k9 {
    public static final p2 ym0_ = new p2("mPM");

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static Object ym0_(Context object) {
        Object object2;
        PackageManager packageManager;
        block18: {
            block17: {
                block16: {
                    block15: {
                        if (Intrinsics.areEqual((Object)PackageInfo.CREATOR.getClass().getClassLoader(), (Object)PackageInfo.class.getClassLoader())) break block15;
                        return null;
                    }
                    if (Intrinsics.areEqual((Object)Signature.CREATOR.getClass().getClassLoader(), (Object)Signature.class.getClassLoader())) break block16;
                    return null;
                }
                Object object3 = object;
                p2 p22 = ym0_;
                try {
                    packageManager = object3.getApplicationContext().getPackageManager();
                }
                catch (Exception exception) {
                    return null;
                }
                if (!Intrinsics.areEqual((Object)packageManager.getClass().getClassLoader(), (Object)PackageManager.class.getClassLoader())) {
                    return null;
                }
                if (packageManager == null) {
                    return null;
                }
                try {
                    object2 = p22.ym2_.ym0_(packageManager);
                    if (object2 != null) break block17;
                    return null;
                }
                catch (Exception exception) {
                    return null;
                }
            }
            if (!(object2 instanceof IInterface)) return object2;
            packageManager = ((IInterface)object2).asBinder();
            if (Intrinsics.areEqual((Object)packageManager.getClass().getClassLoader(), (Object)Binder.class.getClassLoader())) break block18;
            return null;
        }
        if (!Proxy.isProxyClass(packageManager.getClass())) return object2;
        return null;
    }
}

