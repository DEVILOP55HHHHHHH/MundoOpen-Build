/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.app.ActivityThread;
import android.app.Application;
import android.app.IActivityManager;
import android.app.Instrumentation;
import android.app.LoadedApk;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.ConditionVariable;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Process;
import android.security.net.config.NetworkSecurityConfigProvider;
import java.io.File;
import java.io.Serializable;
import java.lang.invoke.LambdaMetafactory;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import top.bienvenido.date_24323.a3;
import top.bienvenido.date_24323.a5;
import top.bienvenido.date_24323.b3;
import top.bienvenido.date_24323.b5;
import top.bienvenido.date_24323.b9;
import top.bienvenido.date_24323.c5;
import top.bienvenido.date_24323.c6;
import top.bienvenido.date_24323.ca;
import top.bienvenido.date_24323.da;
import top.bienvenido.date_24323.e;
import top.bienvenido.date_24323.e4;
import top.bienvenido.date_24323.e9;
import top.bienvenido.date_24323.f0;
import top.bienvenido.date_24323.f4;
import top.bienvenido.date_24323.h;
import top.bienvenido.date_24323.i;
import top.bienvenido.date_24323.i1;
import top.bienvenido.date_24323.ia;
import top.bienvenido.date_24323.j9;
import top.bienvenido.date_24323.k;
import top.bienvenido.date_24323.l;
import top.bienvenido.date_24323.la;
import top.bienvenido.date_24323.o6;
import top.bienvenido.date_24323.o8;
import top.bienvenido.date_24323.p0;
import top.bienvenido.date_24323.p2;
import top.bienvenido.date_24323.p8;
import top.bienvenido.date_24323.q1;
import top.bienvenido.date_24323.q8;
import top.bienvenido.date_24323.r;
import top.bienvenido.date_24323.r2;
import top.bienvenido.date_24323.s2;
import top.bienvenido.date_24323.s9;
import top.bienvenido.date_24323.t;
import top.bienvenido.date_24323.t0;
import top.bienvenido.date_24323.t2;
import top.bienvenido.date_24323.t6;
import top.bienvenido.date_24323.t9;
import top.bienvenido.date_24323.u2;
import top.bienvenido.date_24323.u3;
import top.bienvenido.date_24323.w0;
import top.bienvenido.date_24323.ym28_;
import top.bienvenido.date_24323.ym29_;
import top.bienvenido.date_24323.ym30_;
import top.bienvenido.date_24323.ym11_;
import top.bienvenido.date_24323.ym31_;
import top.bienvenido.date_24323.ym32_;
import top.bienvenido.date_24323.ym33_;
import top.bienvenido.date_24323.ym34_;
import top.bienvenido.date_24323.ym3_;
import top.bienvenido.date_24323.ym35_;
import top.bienvenido.date_24323.ym4_;
import top.bienvenido.date_24323.ym36_;
import top.bienvenido.mundo.common.initialize.MNative;

public final class h6
extends t {
    public static final h6 ym2_;
    public static final ActivityThread ym5_;
    public static final Handler ym12_;
    public static final u2 ym8_ziweiym9_piyanym10_;
    public static final Object ym15_;
    public static final u2 ym1_;
    public static final u2 ym20_;
    public static final u2 ym18_5ym19_;
    public static final u2 ym6_;
    public static final u2 ym7_;
    public static final u2 ym13_djym14_;
    public static final u2 ym23_;
    public static final ConditionVariable ym27_;
    public static Function0 ym37_;
    public static final u2 ym21_;
    public static Function0 ym16_;
    public static final Map ym38_3ym39_;
    public static final u2 ym40_tmym41_;
    public static final Class ym42_;
    public static final u2 ym43_;
    public static final u2 ym44_;
    public static final u2 ym45_;
    public static final u2 ym46_;
    public static final Constructor ym47_;
    public static final Map ym48_;
    public static final p2 ym49_;

    /*
     * Exception decompiling
     */
    public final void ym40_tmym41_() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Back jump on a try block [egrp 7[TRYBLOCK] [7 : 73->77)] java.lang.Throwable
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.insertExceptionBlocks(Op02WithProcessedDataAndRefs.java:2283)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:415)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * Unable to fully structure code
     */
    public final void ym18_5ym19_() {
        block17: {
            v0 = this;
            v1 = ym11_.ym2_.submit((Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, ym40_tmym41_(), ()V)((h6)v0));
            this = (LoadedApk)h6.ym16_.invoke();
            v2 = h6.ym18_5ym19_;
            v3 = this;
            var1_2 = h6.ym15_;
            v2.ym0_(var1_2, (Object)v3.getApplicationInfo());
            h6.ym6_.ym0_(var1_2, (Object)this);
            v1.get();
            v4 = h6.ym13_djym14_;
            v5 = this;
            v6 = new Object[2];
            this = v6;
            v6[0] = Boolean.FALSE;
            v6[1] = null;
            this = (Application)v4.ym0_((Object)v5, (Object[])this);
            var1_2 = h6.ym23_;
            var2_3 = h6.ym5_;
            var1_2.ym0_((Object)var2_3, (Object)this);
            h6.ym0_(this);
            var1_2 = var2_3.getInstrumentation();
            try {
                var1_2.callApplicationOnCreate(this);
            }
            catch (Throwable var2_4) {
                var1_2.onException((Object)this, var2_4);
            }
            ** try [egrp 11[TRYBLOCK] [22, 21 : 128->131)] { 
lbl41:
            // 1 sources

            ym11_.ym2_.execute((Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, ym6_(), ()V)());
lbl44:
            // 2 sources

            while (true) {
                continue;
                break;
            }
lbl-1000:
            // 12 sources

            {
                catch (Throwable var0_1) {
                    break block17;
                }
lbl48:
                // 12 sources

                catch (Exception v7) {
                    ** continue;
                }
            }
        }
        h6.ym27_.open();
        throw var0_1;
        h6.ym27_.open();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public final void ym0_(String object, String string, String string2, boolean bl, String string3) {
        try {
            f4.ym2_ = object;
            f4.ym5_ = string;
            f4.ym12_ = string2;
            f4.ym15_ = bl;
            object = q1.ym0_(c6.ym0_, new String[]{object, string2});
        }
        catch (Exception exception) {
            return;
        }
        {
            if (((File)object).mkdirs()) {
                k.ym0_((File)object);
            }
            f4.ym8_ziweiym9_piyanym10_ = ((File)object).getAbsolutePath();
            f4.ym0_ = true;
            f4.ym20_ = string3;
            ym12_.post(this::ym18_5ym19_);
        }
    }

    @Override
    public final void ym0_(IBinder iBinder, Intent intent) {
        ym12_.post(() -> h6.ym5_(iBinder, intent));
    }

    @Override
    public final void ym2_(IBinder iBinder, Intent intent) {
        ym12_.post(() -> h6.ym12_(iBinder, intent));
    }

    @Override
    public final void ym1_(IBinder iBinder) {
        ym12_.post(() -> h6.ym18_5ym19_(iBinder));
    }

    @Override
    public final void ym15_() {
        Process.killProcess((int)Process.myPid());
    }

    @Override
    public final IBinder ym13_djym14_(String string) {
        block8: {
            Object object;
            block7: {
                try {
                    ym27_.block(10000L);
                }
                catch (Exception exception) {
                    return null;
                }
                object = ym49_;
                Map map = ym48_;
                Constructor constructor = ym47_;
                Integer n10 = b3.ym12_;
                string = map.get(constructor.newInstance(string, n10));
                if (string != null) break block7;
                return null;
            }
            object = (IInterface)((p2)object).ym2_.ym0_(string);
            if (object != null) break block8;
            return null;
        }
        return object.asBinder();
    }

    @Override
    public final void ym6_(String string) {
        f4.ym20_ = string;
        ym11_.ym2_.execute(() -> h6.ym38_3ym39_(f4.ym20_));
    }

    public static final Unit ym13_djym14_() {
        return Unit.INSTANCE;
    }

    public static final void ym23_() {
        try {
            ym29_.ym2_.ym0_();
            return;
        }
        catch (Throwable throwable) {
            return;
        }
    }

    public static final void ym27_() {
        try {
            ym34_.ym2_.ym0_();
            return;
        }
        catch (Throwable throwable) {
            return;
        }
    }

    public static final void ym37_() {
        int n10 = 20;
        ym3_[] ym3_Array = new ym3_[20];
        ym3_ ym3_2 = ym35_.ym2_;
        ym3_Array[0] = ym3_2;
        ym3_2 = o8.ym2_;
        ym3_Array[1] = ym3_2;
        ym3_2 = s9.ym2_;
        ym3_Array[2] = ym3_2;
        ym3_2 = e9.ym2_;
        ym3_Array[3] = ym3_2;
        ym3_2 = t6.ym2_;
        ym3_Array[4] = ym3_2;
        ym3_2 = la.ym2_;
        ym3_Array[5] = ym3_2;
        ym3_2 = i1.ym2_;
        ym3_Array[6] = ym3_2;
        ym3_2 = ym31_.ym2_;
        ym3_Array[7] = ym3_2;
        ym3_2 = ym32_.ym2_;
        ym3_Array[8] = ym3_2;
        ym3_2 = ym33_.ym2_;
        ym3_Array[9] = ym3_2;
        ym3_2 = ym36_.ym2_;
        ym3_Array[10] = ym3_2;
        ym3_2 = e.ym2_;
        ym3_Array[11] = ym3_2;
        ym3_2 = h.ym2_;
        ym3_Array[12] = ym3_2;
        ym3_2 = w0.ym2_;
        ym3_Array[13] = ym3_2;
        ym3_2 = a3.ym2_;
        ym3_Array[14] = ym3_2;
        ym3_2 = o6.ym2_;
        ym3_Array[15] = ym3_2;
        ym3_2 = q8.ym2_;
        ym3_Array[16] = ym3_2;
        ym3_2 = p8.ym2_;
        ym3_Array[17] = ym3_2;
        ym3_2 = da.ym2_;
        ym3_Array[18] = ym3_2;
        ym3_2 = ia.ym2_;
        ym3_Array[19] = ym3_2;
        for (int i10 = 0; i10 < n10; ++i10) {
            try {
                ym3_Array[i10].ym0_();
                continue;
            }
            catch (Throwable throwable) {}
        }
    }

    public static final void ym21_() {
        if (ym4_.ym12_) {
            try {
                j9.ym2_.ym0_();
            }
            catch (Throwable throwable) {}
            if (ym4_.ym15_) {
                try {
                    ym28_.ym2_.ym0_();
                }
                catch (Throwable throwable) {}
                if (ym4_.ym1_) {
                    try {
                        ym30_.ym2_.ym0_();
                    }
                    catch (Throwable throwable) {}
                    if (ym4_.ym37_ && ym4_.ym18_5ym19_) {
                        try {
                            r.ym2_.ym0_();
                        }
                        catch (Throwable throwable) {}
                    }
                }
            }
        }
        t9.ym0_();
    }

    public static final void ym0_(Thread.UncaughtExceptionHandler uncaughtExceptionHandler, Thread thread, Throwable throwable) {
        if (Intrinsics.areEqual((Object)thread.getName(), (Object)"application-accelerate-Thread") && thread instanceof HandlerThread) {
            ((HandlerThread)thread).getLooper().quit();
            return;
        }
        if (uncaughtExceptionHandler != null) {
            uncaughtExceptionHandler.uncaughtException(thread, throwable);
            return;
        }
        throw throwable;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static final void ym16_() {
        try {
            // empty try
        }
        catch (Throwable v0) {
            return;
        }
        var0 = 1003;
        {
            if (!ym4_.ym18_5ym19_) ** GOTO lbl-1000
            var1_2 /* !! */  = b3.ym0_.getAttributionSource();
            ** GOTO lbl15
        }
lbl-1000:
        // 1 sources

        {
            if (ym4_.ym15_) ** GOTO lbl14
        }
        var1_2 /* !! */  = v1;
        {
            block7: {
                v1 = new b5();
                break block7;
lbl14:
                // 1 sources

                var1_2 /* !! */  = null;
            }
            v2 = var0;
        }
        var0_1 = v3;
        {
            v3 = new c5();
            MNative.ym0_(v2, (Serializable)new Object[]{b3.ym2_, var1_2 /* !! */ , var0_1});
        }
        {
            if (ym4_.ym16_ == false) return;
            Thread.setDefaultUncaughtExceptionHandler((Thread.UncaughtExceptionHandler)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Thread;Ljava/lang/Throwable;)V, ym0_(java.lang.Thread$UncaughtExceptionHandler java.lang.Thread java.lang.Throwable ), (Ljava/lang/Thread;Ljava/lang/Throwable;)V)((Thread.UncaughtExceptionHandler)Thread.getDefaultUncaughtExceptionHandler()));
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static final void ym0_(Future[] object) {
        block6: {
            try {
                int n10 = ((Future[])object).length;
                for (int i10 = 0; i10 < n10; ++i10) {
                    object[i10].get();
                }
            }
            catch (Exception exception) {
                return;
            }
            {
                continue;
            }
            object = t0.ym0_;
            if (object == null) break block6;
            object.ym0_.onInitialized();
        }
        b9.ym0_();
    }

    public static final Unit ym7_() {
        ym37_ = h6::ym13_djym14_;
        try {}
        catch (Exception exception) {}
        Object object = h6::ym23_;
        ExecutorService executorService = ym11_.ym2_;
        ExecutorService executorService2 = executorService;
        ExecutorService executorService3 = executorService;
        ExecutorService executorService4 = executorService;
        ExecutorService executorService5 = executorService;
        object = executorService.submit((Runnable)object);
        Future<?> future = executorService3.submit(h6::ym27_);
        Future<?> future2 = executorService4.submit(h6::ym37_);
        Future<?> future3 = executorService5.submit(h6::ym21_);
        Future<?> future4 = executorService2.submit(h6::ym16_);
        Future[] futureArray = new Future[5];
        Future[] futureArray2 = futureArray;
        futureArray[0] = object;
        futureArray[1] = future;
        futureArray[2] = future2;
        futureArray[3] = future3;
        futureArray[4] = future4;
        ym12_.post(() -> h6.ym0_(futureArray2));
        return Unit.INSTANCE;
    }

    public static final PackageInfo ym0_(String string, p0 p02) {
        return p02.ym5_(string, 8);
    }

    public static final PackageInfo ym0_(String string, PackageManager packageManager) {
        return packageManager.getPackageInfo(string, 520);
    }

    public static final String ym2_(String string, p0 p02) {
        return p02.ym27_(string);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static final void ym6_() {
        try {
            var0 = t0.ym0_;
            var0_1 = var0 != null ? var0.ym0_.shouldInterpretFacebookBrowser() : false;
            if (!var0_1 || !ArraysKt.contains((Object[])l.ym0_, (Object)f4.ym2_) || (var0_2 = ActivityThread.currentApplication()) == null) ** GOTO lbl37
        }
        catch (Throwable v0) {
            return;
        }
        var0_2 = var0_2.getClassLoader();
        if (var0_2 == null) ** GOTO lbl37
        v1 = var0_2.loadClass("com.facebook.login.LoginBehavior");
        v2 = v1;
        v3 = v1;
        v4 = v1;
        v5 = v1.getDeclaredField("NATIVE_WITH_FALLBACK");
        v5.setAccessible(true);
        var0_2 = v5.get(null);
        v6 = v1.getDeclaredField("allowsGetTokenAuth");
        v7 = var0_2;
        v6.setAccessible(true);
        var1_4 = Boolean.FALSE;
        v6.set(v7, var1_4);
        v8 = v3.getDeclaredField("allowsKatanaAuth");
        v8.setAccessible(true);
        v8.set(var0_2, var1_4);
        v9 = v4.getDeclaredField("allowsFacebookLiteAuth");
        v9.setAccessible(true);
        v9.set(var0_2, var1_4);
        v10 = v2.getDeclaredField("allowsInstagramAppAuth");
        v10.setAccessible(true);
        v10.set(var0_2, var1_4);
lbl37:
        // 3 sources

        if ((var0_3 = t0.ym0_) == null) return;
        v11 = var0_3;
        var0_3 = f4.ym2_;
        var1_4 = f4.ym5_;
        var2_5 = f4.ym12_;
        v11.ym0_.onCreate((String)var0_3, (String)var1_4, var2_5);
    }

    public static final LoadedApk ym0_(LoadedApk loadedApk) {
        return loadedApk;
    }

    public static final LoadedApk ym38_3ym39_() {
        Context context = b3.ym0_.createPackageContext(f4.ym2_, 3);
        LoadedApk loadedApk = (LoadedApk)new p2((String)"mPackageInfo").ym2_.ym0_(context);
        ym16_ = () -> h6.ym0_(loadedApk);
        if (ym4_.ym15_) {
            try {
                NetworkSecurityConfigProvider.install((Context)context);
                return loadedApk;
            }
            catch (Throwable throwable) {
                return loadedApk;
            }
        }
        return loadedApk;
    }

    public static final boolean ym0_(IBinder iBinder, Intent intent, IBinder iBinder2, f0 f02) {
        return f02.ym0_(iBinder, intent, iBinder2);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static final void ym5_(IBinder iBinder, Intent intent) {
        Service service;
        try {
            service = (Service)ym38_3ym39_.get(iBinder);
            if (service == null) return;
        }
        catch (Exception exception) {}
        Intent intent2 = intent;
        intent2.setExtrasClassLoader(service.getClassLoader());
        service = service.onBind(intent2);
        e4.ym8_ziweiym9_piyanym10_.ym0_(arg_0 -> h6.ym0_(iBinder, intent, (IBinder)service, arg_0));
        return;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static final void ym12_(IBinder iBinder, Intent intent) {
        try {
            iBinder = (Service)ym38_3ym39_.get(iBinder);
            if (iBinder == null) {
                return;
            }
            if (intent != null) {
                intent.setExtrasClassLoader(iBinder.getClassLoader());
            } else {
                intent = null;
            }
            iBinder.onUnbind(intent);
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static final void ym2_(IBinder iBinder, Intent intent, int n10) {
        try {
            iBinder = (Service)ym38_3ym39_.get(iBinder);
            if (iBinder == null) return;
        }
        catch (Exception exception) {
            return;
        }
        Intent intent2 = intent;
        intent2.setExtrasClassLoader(iBinder.getClassLoader());
        iBinder.onStartCommand(intent2, 0, n10);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static final void ym2_(String var0, Intent var1_1, IBinder var2_2, int var3_3) {
        try {
            var4_4 /* !! */  = (LoadedApk)h6.ym16_.invoke();
        }
        catch (Throwable v0) {
            return;
        }
        {
            v1 = h6.ym13_djym14_;
            v2 = var4_4 /* !! */ ;
            var5_5 = h6.ym5_;
        }
        {
            var6_6 /* !! */  = var5_5.getInstrumentation();
            v3 = new Object[2];
        }
        var7_7 = v3;
        {
            v3[0] = Boolean.FALSE;
            v3[1] = var6_6 /* !! */ ;
            var6_6 /* !! */  = v1.ym0_((Object)v2, (Object[])var7_7);
            var7_7 = var4_4 /* !! */ .getClassLoader();
            if (!ym4_.ym15_) ** GOTO lbl-1000
            v4 = var4_4 /* !! */ .getAppFactory().instantiateService((ClassLoader)var7_7, var0, var1_1);
        }
lbl18:
        // 2 sources

        while (true) {
            var7_7 = v4;
            ** GOTO lbl25
            break;
        }
lbl-1000:
        // 1 sources

        {
            v5 = var7_7.loadClass(var0).getDeclaredConstructor(i.ym2_);
            v5.setAccessible(true);
            v4 = (Service)v5.newInstance(i.ym5_);
            ** continue;
lbl25:
            // 1 sources

            v6 = var3_3;
            v7 = var7_7;
            var4_4 /* !! */  = h6.ym43_.ym0_((Object)null, new Object[]{var5_5, var4_4 /* !! */ });
            h6.ym44_.ym0_((Object)var4_4 /* !! */ , new Object[]{var7_7});
        }
        {
            var8_8 = (IActivityManager)u3.ym0_.get();
            h6.ym40_tmym41_.ym0_(var7_7, new Object[]{var4_4 /* !! */ , var5_5, var0, var2_2, var6_6 /* !! */ , var8_8});
        }
        {
            v7.onCreate();
            h6.ym38_3ym39_.put(var2_2, var7_7);
        }
        if (v6 <= 0) return;
        if (var1_1 == null) return;
        {
            v8 = var2_2;
            v9 = var1_1;
            h6.ym2_.getClass();
        }
        {
            h6.ym0_(v8, v9, var3_3);
            return;
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static final void ym18_5ym19_(IBinder object) {
        Service service;
        try {
            service = (Service)ym38_3ym39_.remove(object);
            if (service == null) return;
        }
        catch (Exception exception) {}
        Service service2 = service;
        service2.onDestroy();
        ym46_.ym0_((Object)service, (Object)null);
        Object[] objectArray = service2.getBaseContext();
        if (!ym42_.isInstance(objectArray)) return;
        u2 u22 = ym45_;
        Object[] objectArray2 = objectArray;
        String string = service.getClass().getName();
        Object[] objectArray3 = new Object[2];
        objectArray = objectArray3;
        objectArray3[0] = string;
        objectArray3[1] = "Service";
        u22.ym0_((Object)objectArray2, objectArray);
        return;
    }

    public static final void ym38_3ym39_(String string) {
        ym2_.getClass();
        h6.ym16_(string);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    static {
        block24: {
            block22: {
                block23: {
                    block21: {
                        h6.ym2_ = new h6();
                        var0 = ActivityThread.currentActivityThread();
                        h6.ym5_ = var0;
                        if (ym4_.ym18_5ym19_) {
                            v0 = var0.getHandler();
                            break block21;
                        }
                        var1_2 = ActivityThread.class.getDeclaredField("mH");
                        var1_2.setAccessible(true);
                        if ((var1_2.getModifiers() & 8) == 0 && !var1_2.getType().isPrimitive()) ** GOTO lbl16
                        var2_4 = v1;
                        v1 = new r2((Field)var1_2);
                        ** GOTO lbl30
lbl16:
                        // 1 sources

                        var1_3 = ca.ym0_.objectFieldOffset((Field)var1_2);
                        var3_5 = v2;
                        v2 = new s2(var1_3);
                        var2_4 = var3_5;
                        ** GOTO lbl30
                    }
lbl23:
                    // 2 sources

                    while (true) {
                        var0 = v0;
                        break block22;
                        break;
                    }
                    {
                        catch (Throwable v3) {
                            break block23;
                        }
                        catch (Exception v4) {}
                        {
                            var2_4 = u2.ym0_;
lbl30:
                            // 3 sources

                            v0 = (Handler)var2_4.ym0_(var0);
                            ** continue;
                        }
                    }
                }
                var0 = v5;
                v5 = new Handler(Looper.getMainLooper());
            }
            h6.ym12_ = var0;
            v6 = new Class[2];
            var0 = v6;
            v6[0] = Context.class;
            v6[1] = List.class;
            h6.ym8_ziweiym9_piyanym10_ = t2.ym0_(ActivityThread.class, "installContentProviders", (Class[])var0);
            var0 = h6.ym5_;
            h6.ym15_ = new p2((String)"mBoundApplication").ym2_.ym0_(var0);
            v7 = h6.ym15_.getClass();
            h6.ym1_ = t2.ym0_(v7, "providers");
            h6.ym20_ = t2.ym0_(v7, "restrictedBackupMode");
            h6.ym18_5ym19_ = t2.ym0_(v7, "appInfo");
            h6.ym6_ = t2.ym0_(v7, "info");
            h6.ym7_ = t2.ym0_(v7, "processName");
            var1_2 = LoadedApk.class;
            var2_4 = ym4_.ym6_ != false ? "makeApplicationInner" : "makeApplication";
            v8 = var1_2;
            v9 = new Class[2];
            var1_2 = v9;
            v9[0] = Boolean.TYPE;
            v9[1] = Instrumentation.class;
            h6.ym13_djym14_ = t2.ym0_((Class)v8, (String)var2_4, (Class[])var1_2);
            h6.ym23_ = t2.ym0_(ActivityThread.class, "mInitialApplication");
            h6.ym27_ = new ConditionVariable();
            h6.ym37_ = (Function0)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, ym7_(), ()Lkotlin/Unit;)();
            v10 = new Class[1];
            var1_2 = v10;
            v10[0] = String.class;
            h6.ym21_ = t2.ym0_(Process.class, "setArgV0", (Class[])var1_2);
            h6.ym16_ = (Function0)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, ym38_3ym39_(), ()Landroid/app/LoadedApk;)();
            h6.ym38_3ym39_ = (Map)t2.ym0_(ActivityThread.class, "mServices").ym0_(var0);
            v11 = new Class[6];
            var0 = v11;
            v11[0] = Context.class;
            v11[1] = ActivityThread.class;
            v11[2] = String.class;
            v11[3] = IBinder.class;
            v11[4] = Application.class;
            v11[5] = Object.class;
            h6.ym40_tmym41_ = t2.ym0_(Service.class, "attach", (Class[])var0);
            try {
                var0 = Class.forName("android.app.ContextImpl");
            }
            catch (Exception v12) {
                var0 = Context.class;
            }
            v13 = h6.ym42_ = var0;
            v14 = new Class[2];
            var0 = v14;
            v14[0] = ActivityThread.class;
            v14[1] = LoadedApk.class;
            h6.ym43_ = t2.ym0_((Class)v13, "createAppContext", (Class[])var0);
            v15 = new Class[1];
            var0 = v15;
            v15[0] = Context.class;
            h6.ym44_ = t2.ym0_((Class)h6.ym42_, "setOuterContext", (Class[])var0);
            v16 = new Class[2];
            var0 = v16;
            v16[0] = String.class;
            v16[1] = String.class;
            h6.ym45_ = t2.ym0_((Class)v13, "scheduleFinalCleanup", (Class[])var0);
            h6.ym46_ = t2.ym0_(Service.class, "mToken");
            try {
                var0 = Class.forName(ActivityThread.class.getName() + "$ProviderKey").getDeclaredConstructor(new Class[]{String.class, Integer.TYPE});
                var0.setAccessible(true);
            }
            catch (Exception v17) {
                var0 = null;
            }
            h6.ym47_ = var0;
            var0 = ActivityThread.class.getDeclaredField("mProviderMap");
            var0.setAccessible(true);
            if ((var0.getModifiers() & 8) == 0 && !var0.getType().isPrimitive()) ** GOTO lbl112
            var1_2 = v18;
            v18 = new r2((Field)var0);
            break block24;
lbl112:
            // 1 sources

            var0_1 = ca.ym0_.objectFieldOffset((Field)var0);
            var2_4 = v19;
            try {
                v19 = new s2(var0_1);
                var1_2 = var2_4;
            }
            catch (Exception v20) {
                var1_2 = u2.ym0_;
            }
        }
        h6.ym48_ = (Map)var1_2.ym0_(h6.ym5_);
        h6.ym49_ = new p2("mProvider");
    }

    public static void ym0_(Application application) {
        Object object = ym15_;
        if (!Intrinsics.areEqual((Object)ym20_.ym0_(object), (Object)Boolean.TRUE) && (object = (List)ym1_.ym0_(object)) != null && !object.isEmpty()) {
            ym8_ziweiym9_piyanym10_.ym0_((Object)ym5_, application, object);
            return;
        }
    }

    public static void ym0_(IBinder iBinder, Intent intent, int n10) {
        ym12_.post(() -> h6.ym2_(iBinder, intent, n10));
    }

    /*
     * Exception decompiling
     */
    public static void ym16_(String var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Back jump on a try block [egrp 5[TRYBLOCK] [5 : 54->70)] java.lang.Exception
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.insertExceptionBlocks(Op02WithProcessedDataAndRefs.java:2283)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:415)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    @Override
    public final void ym0_(String string, Intent intent, IBinder iBinder, int n10) {
        block5: {
            block4: {
                try {
                    if (!f4.ym0_) break block4;
                }
                catch (Exception exception) {}
                if (!ym38_3ym39_.containsKey(iBinder)) break block5;
                if (n10 <= 0 || intent == null) break block4;
                h6.ym0_(iBinder, intent, n10);
                return;
                break block5;
            }
            return;
        }
        ym12_.post(() -> h6.ym2_(string, intent, iBinder, n10));
    }

    @Override
    public final void ym0_(Intent intent, IBinder iBinder, String string) {
        if (string != null) {
            a5.ym0_(intent, string);
            return;
        }
        a5.ym0_(iBinder, intent);
    }
}

