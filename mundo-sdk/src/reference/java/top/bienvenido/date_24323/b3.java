/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.app.ActivityThread;
import android.content.Context;
import android.os.Process;
import kotlin.jvm.functions.Function1;
import top.bienvenido.date_24323.r1;
import top.bienvenido.date_24323.x5;

public abstract class b3 {
    public static final Context ym0_;
    public static final String ym2_;
    public static final int ym5_;
    public static final int ym12_;

    static {
        Context context = r1.ym0_;
        if (context == null) {
            x5.ym0_();
            context = ActivityThread.currentApplication().getBaseContext();
        }
        ym0_ = context;
        ym2_ = ym0_.getPackageName();
        ym5_ = Process.myUid();
        ym12_ = ym5_ / 100000;
    }

    public static Object ym0_(Function1 function1) {
        try {
            return function1.invoke((Object)ym0_.getPackageManager());
        }
        catch (Exception exception) {
            return null;
        }
    }
}

