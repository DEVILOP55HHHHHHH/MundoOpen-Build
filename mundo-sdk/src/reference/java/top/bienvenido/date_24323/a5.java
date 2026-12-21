/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.app.ActivityThread;
import android.app.Application;
import android.app.LoadedApk;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.IIntentReceiver;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import top.bienvenido.date_24323.b3;
import top.bienvenido.date_24323.ca;
import top.bienvenido.date_24323.f4;
import top.bienvenido.date_24323.h6;
import top.bienvenido.date_24323.i;
import top.bienvenido.date_24323.p2;
import top.bienvenido.date_24323.r2;
import top.bienvenido.date_24323.s2;
import top.bienvenido.date_24323.u2;
import top.bienvenido.date_24323.ym11_;
import top.bienvenido.date_24323.ym4_;

public abstract class a5 {
    public static final u2 ym0_;
    public static final Object ym2_;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static final void ym2_(IBinder iBinder, Intent intent) {
        block7: {
            try {
                // empty try
            }
            catch (Throwable throwable) {
                return;
            }
            if (!ym4_.ym7_) break block7;
            h6.ym2_.getClass();
            ActivityThread.ApplicationThread applicationThread = h6.ym5_.getApplicationThread();
            IIntentReceiver iIntentReceiver = IIntentReceiver.Stub.asInterface((IBinder)iBinder);
            Intent intent2 = intent;
            int n10 = -1;
            String string = null;
            intent = Bundle.EMPTY;
            boolean bl = false;
            boolean bl2 = false;
            boolean bl3 = true;
            int n11 = b3.ym12_;
            applicationThread.scheduleRegisteredReceiver(iIntentReceiver, intent2, n10, string, (Bundle)intent, bl, bl2, bl3, n11, 20, -1, null);
            return;
        }
        IIntentReceiver iIntentReceiver = IIntentReceiver.Stub.asInterface((IBinder)iBinder);
        Intent intent3 = intent;
        int n12 = -1;
        String string = null;
        intent = Bundle.EMPTY;
        boolean bl = false;
        boolean bl4 = false;
        int n13 = b3.ym5_;
        iIntentReceiver.performReceive(intent3, n12, string, (Bundle)intent, bl, bl4, n13);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static final void ym0_(LoadedApk loadedApk, Intent intent, String string) {
        BroadcastReceiver broadcastReceiver;
        Context context;
        Object object;
        block6: {
            try {
                h6.ym2_.getClass();
            }
            catch (Throwable throwable) {
                return;
            }
            u2 u22 = h6.ym13_djym14_;
            LoadedApk loadedApk2 = loadedApk;
            object = h6.ym5_.getInstrumentation();
            Context context2 = new Object[2];
            context = context2;
            context2[0] = Boolean.FALSE;
            context2[1] = object;
            Application application = (Application)u22.ym0_((Object)loadedApk2, (Object[])context);
            Intent intent2 = intent;
            object = loadedApk.getClassLoader();
            intent2.setExtrasClassLoader((ClassLoader)object);
            context = application.getBaseContext();
            if (!ym4_.ym15_) break block6;
            broadcastReceiver = loadedApk.getAppFactory().instantiateReceiver((ClassLoader)object, string, intent);
        }
        Constructor<?> constructor = ((ClassLoader)object).loadClass(string).getDeclaredConstructor(i.ym2_);
        constructor.setAccessible(true);
        broadcastReceiver = (BroadcastReceiver)constructor.newInstance(i.ym5_);
        loadedApk = broadcastReceiver;
        ym0_.ym0_((Object)loadedApk, ym2_);
        loadedApk.onReceive(context, intent);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static final void ym2_(Intent intent, String string) {
        try {
            if (!f4.ym0_) {
                return;
            }
            if (intent.getComponent() == null) {
                intent.setComponent(new ComponentName(f4.ym2_, string));
            }
        }
        catch (Exception exception) {
            return;
        }
        {
            h6.ym2_.getClass();
        }
        {
            h6.ym12_.post(() -> a5.ym0_((LoadedApk)h6.ym16_.invoke(), intent, string));
        }
    }

    /*
     * Unable to fully structure code
     */
    static {
        block14: {
            block13: {
                var0 = BroadcastReceiver.class.getDeclaredField("mPendingResult");
                var0.setAccessible(true);
                if ((var0.getModifiers() & 8) != 0) break block13;
                if (!var0.getType().isPrimitive()) ** GOTO lbl13
            }
            var1_2 = v0;
            v0 = new r2((Field)var0);
            break block14;
lbl13:
            // 1 sources

            var0_1 = ca.ym0_.objectFieldOffset((Field)var0);
            var2_3 = v1;
            try {
                v1 = new s2(var0_1);
                var1_2 = var2_3;
            }
            catch (Exception v2) {
                var1_2 = u2.ym0_;
            }
        }
        a5.ym0_ = var1_2;
        var0 = ca.ym0_.allocateInstance(BroadcastReceiver.PendingResult.class);
        var1_2 = "mInitialStickyHint";
        var2_3 = Boolean.TRUE;
        try {
            new p2((String)var1_2).ym2_.ym0_(var0, var2_3);
        }
        catch (Exception v3) {
            var0 = null;
        }
        a5.ym2_ = var0;
    }

    public static void ym0_(IBinder iBinder, Intent intent) {
        ym11_.ym2_.execute(() -> a5.ym2_(iBinder, intent));
    }

    public static void ym0_(Intent intent, String string) {
        ym11_.ym2_.execute(() -> a5.ym2_(intent, string));
    }
}

