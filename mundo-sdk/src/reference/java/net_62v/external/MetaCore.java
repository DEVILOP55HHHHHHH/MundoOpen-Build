/*
 * Decompiled with CFR 0.152.
 */
package net_62v.external;

import android.content.Context;
import java.io.File;
import java.lang.reflect.InvocationHandler;
import java.util.Objects;
import kotlin.Pair;
import net_62v.external.IMundoProcessCallback;
import net_62v.external.MetaActivityManager;
import net_62v.external.MetaPackageManager;
import net_62v.external.ym0_;
import net_62v.external.ym2_;
import top.bienvenido.date_24323.b3;
import top.bienvenido.date_24323.b9;
import top.bienvenido.date_24323.d1;
import top.bienvenido.date_24323.d2;
import top.bienvenido.date_24323.q1;
import top.bienvenido.date_24323.r4;
import top.bienvenido.date_24323.t0;

public final class MetaCore {
    public static Context getHostContext() {
        return b3.ym0_;
    }

    public static void attachMetaBase(Context context) {
        MetaActivityManager.initialize(context);
    }

    public static void registerCoreCallback(Runnable runnable) {
        new Thread(() -> {
            try {
                MetaPackageManager.waitForBackgroundScanner();
                runnable.run();
                return;
            }
            catch (Exception exception) {
                return;
            }
        }).start();
    }

    public static void setProcessLifecycleCallback(IMundoProcessCallback object) {
        if (object == null) {
            object = null;
        } else {
            ym0_ ym0_2;
            ym0_ ym0_3 = ym0_2;
            ym0_2 = new ym0_((IMundoProcessCallback)object);
            object = ym0_3;
        }
        t0.ym0_ = object;
    }

    public static InvocationHandler addServiceInterpreter(String object, String string, InvocationHandler invocationHandler) {
        ym2_ ym2_2;
        if ((object = (object = (Pair)b9.ym0_.ym0_(((String)object).hashCode())) != null ? (d1)object.getSecond() : null) == null) {
            return null;
        }
        d2 d22 = (d2)((d1)object).ym0_.ym0_(string.hashCode());
        if (d22 == null) {
            d22 = ((d1)object).ym5_;
        }
        d2 d23 = d22;
        Object object2 = object;
        object = ym2_2;
        ym2_2 = new ym2_(invocationHandler);
        int n10 = string.hashCode();
        ((d1)object2).ym0_.ym0_(n10, object);
        Objects.requireNonNull(d23);
        return d23::ym0_;
    }

    public static void enableCrashReport() {
        r4.ym0_();
    }

    public static File[] obtainAllCrashLogs() {
        File file = q1.ym0_(b3.ym0_.getCacheDir(), "mundo_crash");
        file.mkdirs();
        File[] fileArray = file.listFiles();
        if (fileArray == null) {
            return new File[0];
        }
        return fileArray;
    }

    public static void clearAllCrashLogFiles() {
        File file = q1.ym0_(b3.ym0_.getCacheDir(), "mundo_crash");
        file.mkdirs();
        File[] fileArray = file.listFiles();
        if (fileArray != null) {
            int n10 = fileArray.length;
            for (int i10 = 0; i10 < n10; ++i10) {
                fileArray[i10].delete();
            }
        }
    }
}

