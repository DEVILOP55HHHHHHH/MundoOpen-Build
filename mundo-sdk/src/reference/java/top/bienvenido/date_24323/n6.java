/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.app.ActivityClient;
import android.app.ActivityManager;
import android.app.ActivityTaskManager;
import android.app.IActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ComponentInfo;
import android.content.pm.PackageManager;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.widget.Toast;
import java.io.Serializable;
import java.lang.invoke.LambdaMetafactory;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.GenericDeclaration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import top.bienvenido.date_24323.a;
import top.bienvenido.date_24323.b3;
import top.bienvenido.date_24323.m6;
import top.bienvenido.date_24323.m9;
import top.bienvenido.date_24323.n9;
import top.bienvenido.date_24323.p3;
import top.bienvenido.date_24323.r0;
import top.bienvenido.date_24323.r5;
import top.bienvenido.date_24323.s;
import top.bienvenido.date_24323.s5;
import top.bienvenido.date_24323.t5;
import top.bienvenido.date_24323.u;
import top.bienvenido.date_24323.u3;
import top.bienvenido.date_24323.u5;
import top.bienvenido.date_24323.u8;
import top.bienvenido.date_24323.v9;
import top.bienvenido.date_24323.x3;
import top.bienvenido.date_24323.x4;
import top.bienvenido.date_24323.xxxym51_;
import top.bienvenido.date_24323.ym11_;
import top.bienvenido.date_24323.ym4_;
import top.bienvenido.mundo.common.initialize.MNative;
import top.bienvenido.mundo.manifest.MundoIntermediary;
import top.bienvenido.mundo.manifest.MundoService;

public final class n6
extends r0 {
    public static final n6 ym2_ = new n6();
    public static final ConcurrentHashMap ym5_ = new ConcurrentHashMap();
    public static final u8 ym12_ = new u8();
    public static final ActivityManager ym8_ziweiym9_piyanym10_ = (ActivityManager)b3.ym0_.getSystemService("activity");
    public static final Function1 ym15_;
    public static Function0 ym1_;
    public static Function0 ym20_;
    public static Function0 ym18_5ym19_;
    public static final Function1 ym6_;

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public final Intent ym0_(IBinder iBinder, Intent intent, int n10, boolean bl) {
        Object object = u5.ym2_;
        synchronized (object) {
            // MONITOREXIT @DISABLED, blocks:[0, 1] lbl4 : MonitorExitStatement: MONITOREXIT : object
            object = (s5)((u8)object).ym0_.ym0_(n10);
            if (object != null) return n6.ym0_(iBinder, intent, (s5)object, bl);
            return null;
        }
    }

    /*
     * Exception decompiling
     */
    @Override
    public final Intent[] ym0_(IBinder var1_1, Intent[] var2_3, int var3_4) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Back jump on a try block [egrp 9[TRYBLOCK] [9 : 92->104)] java.lang.Exception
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
    public final void ym0_(Intent intent, String string) {
        ym11_.ym0_.execute(() -> n6.ym15_(intent, string));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public final Intent ym0_(long var1_5, Intent var3_7) {
        v0 = var1_5;
        var0_1 = (int)((v0 & -4294967296L) >>> 32);
        var1_6 = u5.ym2_;
        ** synchronized (var1_6)
        {
            catch (Exception v1) {
                return null;
            }
        }
lbl-1000:
        // 1 sources

        {
            ** try [egrp 2[TRYBLOCK] [2 : 23->32)] { 
lbl-1000:
            // 1 sources

            {
                catch (Throwable var0_4) {
                    throw var0_4;
                }
            }
lbl-1000:
            // 1 sources

            {
                // MONITOREXIT @DISABLED, blocks:[7, 8] lbl13 : MonitorExitStatement: MONITOREXIT : var1_6
                {
                    var1_6 = (s5)var1_6.ym0_.ym0_((int)(v0 & 0xFFFFFFFFL));
                    var1_6 = var1_6 != null ? var1_6.ym5_ : null;
                }
                {
                    if (var0_1 == 1) return xxxym51_.ym0_(var3_7, (String)var1_6);
                    if (var0_1 == 2) ** GOTO lbl-1000
                    if (var0_1 != 4 && var0_1 != 5) {
                        return null;
                    }
                    var0_2 = new Intent().setComponent(new ComponentName(b3.ym2_, MundoService.Companion.STUB.class.getName())).putExtra("android.intent.extra.INTENT", (Parcelable)var3_7);
                    if (var1_6 == null) return var0_2;
                    v2 = var0_2;
                    v3 = v2;
                    v2.putExtra("user", (String)var1_6);
                }
                return v3;
lbl-1000:
                // 1 sources

                {
                    v4 = var1_6;
                }
                var0_3 = v5;
                {
                    v5 = new Intent(b3.ym0_, MundoIntermediary.class);
                }
                var2_8 = v6;
                new Bundle().putParcelable("android.intent.extra.INTENT", (Parcelable)var3_7);
                if (v4 == null) return var0_3.putExtras(var2_8);
                var2_8.putString(String.class.getName(), (String)var1_6);
                return var0_3.putExtras(var2_8);
            }
        }
    }

    @Override
    public final void ym0_(IBinder iBinder, IBinder iBinder2) {
        if (!(iBinder2 instanceof x3)) {
            return;
        }
        ym11_.ym0_.execute(() -> n6.ym2_(iBinder2, iBinder));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final boolean ym15_(String object, String string) {
        int n10;
        n6 n62;
        Object object2;
        try {
            object2 = x4.ym0_((String)object);
            if (object2 == null) {
                return false;
            }
        }
        catch (Exception exception) {
            return false;
        }
        {
            n62 = object2;
        }
        {
            object2 = ((ActivityInfo)n62).processName;
        }
        try {
            n10 = ((String)object2).hashCode();
            n10 = string.hashCode() + n10;
            object = u5.ym12_.ym0_;
        }
        catch (Exception exception) {
            return false;
        }
        {
            if (a.ym0_(((n9)object).ym0_, ((n9)object).ym5_, n10) < 0) return false;
            return true;
        }
    }

    @Override
    public final void ym1_(String string, String string2) {
        n6.ym0_(null, string, string2);
    }

    @Override
    public final void ym15_(IBinder iBinder) {
        ym11_.ym0_.execute(() -> n6.ym18_5ym19_(iBinder));
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public final List ym0_(long l10) {
        ArrayList<ActivityManager.RunningTaskInfo> arrayList;
        Object object;
        long l11 = l10;
        int n10 = (int)((l11 & 0xFFFFFFFF00000000L) >>> 32);
        try {
            object = n6.ym0_((int)(l11 & 0xFFFFFFFFL), true, n10);
        }
        catch (Exception exception) {
            return Collections.EMPTY_LIST;
        }
        ArrayList<ActivityManager.RunningTaskInfo> arrayList2 = arrayList;
        arrayList = new ArrayList<ActivityManager.RunningTaskInfo>(((ArrayList)object).size());
        object = ((ArrayList)object).iterator();
        while (object.hasNext()) {
            arrayList2.add(n6.ym2_((Deque)object.next()));
        }
        return arrayList2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public final List ym0_(long l10, int n10) {
        ArrayList<ActivityManager.RecentTaskInfo> arrayList;
        Object object;
        long l11 = l10;
        int n11 = (int)((l11 & 0xFFFFFFFF00000000L) >>> 32);
        boolean bl = ((int)(l11 & 0xFFFFFFFFL) & 0x800000) != 0;
        try {
            object = n6.ym0_(n10, bl, n11);
        }
        catch (Exception exception) {
            return Collections.EMPTY_LIST;
        }
        ArrayList<ActivityManager.RecentTaskInfo> arrayList2 = arrayList;
        arrayList = new ArrayList<ActivityManager.RecentTaskInfo>(((ArrayList)object).size());
        object = ((ArrayList)object).iterator();
        while (object.hasNext()) {
            arrayList2.add(n6.ym0_((Deque)object.next()));
        }
        return arrayList2;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    @Override
    public final void ym0_(IBinder var1_3, String var2_5, String var3_6, String var4_7, int var5_8) {
        block13: {
            this = u5.ym2_;
            {
                catch (Exception v0) {
                    return;
                }
            }
            // MONITOREXIT : this
            if (this.ym0_.ym0_(var5_8) != null) return;
            v1 = var1_3;
            v2 = var2_5;
            var6_9 = Binder.getCallingPid();
            r5.ym2_.getClass();
            var7_10 = r5.ym5_.containsKey(var2_5);
            var8_11 = x4.ym0_(v2, var7_10);
            var9_12 = v3;
            var9_12(var2_5, var3_6, var4_7, var7_10, var5_8, var8_11);
            var1_3.linkToDeath((IBinder.DeathRecipient)new t5(var1_3, var9_12), 0);
            this.ym0_(var5_8, var9_12);
            v3.ym18_5ym19_ = var6_9;
            u5.ym5_.ym0_(var6_9, var9_12);
            var0_1 = var3_6.hashCode();
            u5.ym12_.ym0_(var4_7.hashCode() + var0_1, var9_12);
            v3.ym6_.open();
            var0_2 = v1.queryLocalInterface("MundoAppThread");
            if (var0_2 == null) break block13;
            if (!(var0_2 instanceof u)) break block13;
            var0_2 = (u)var0_2;
            ** GOTO lbl38
        }
        var0_2 = v4;
        v4 = new s(var1_3);
lbl38:
        // 2 sources

        var9_12.ym20_ = var0_2;
        if (u5.ym15_ != var5_8) return;
        u5.ym15_ = 0;
        return;
        catch (Throwable var1_4) {
            // MONITOREXIT : this
            throw var1_4;
        }
    }

    @Override
    public final ComponentName ym0_(IBinder iBinder) {
        block9: {
            block8: {
                ComponentName componentName;
                Object object;
                block7: {
                    try {
                        object = (x3)((Object)ym5_.get(iBinder));
                        if (object != null) break block7;
                        return null;
                    }
                    catch (Exception exception) {}
                }
                object = object.ym2_;
                if (object == null) break block8;
                object = (x3)((Object)object.get());
                if (object == null) break block8;
                object = object.ym0_;
                ComponentName componentName2 = componentName;
                ComponentName componentName3 = componentName;
                Object object2 = object;
                Object object3 = object2;
                object = object2.packageName;
                componentName2((String)object, object3.name);
                return componentName3;
                break block9;
            }
            return null;
        }
        return null;
    }

    @Override
    public final String ym20_(IBinder iBinder) {
        block6: {
            block5: {
                Object object;
                try {
                    object = (x3)((Object)ym5_.get(iBinder));
                    if (object == null) break block5;
                }
                catch (Exception exception) {
                    break block6;
                }
                object = object.ym2_;
                if (object == null) break block5;
                object = (x3)((Object)object.get());
                if (object == null) break block5;
                return object.ym5_.ym0_;
            }
            return null;
        }
        return null;
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public final boolean ym2_(String var1_1, String var2_2) {
        block15: {
            block14: {
                this = x4.ym0_(var1_1);
                if (this != null) break block14;
                return false;
            }
            v0 = this;
            var3_3 = v0.processName;
            try {
                v1 = u5.ym12_;
                v2 = var2_2;
                var3_4 = var3_3.hashCode();
            }
            catch (Exception v3) {
                ** continue;
            }
            var3_4 = v2.hashCode() + var3_4;
            var4_5 = v1.ym0_;
            if (a.ym0_(var4_5.ym0_, var4_5.ym5_, var3_4) < 0) break block15;
            v4 = true;
        }
lbl26:
        // 2 sources

        while (true) {
            v4 = false;
            break;
        }
        if (v4) {
            n6.ym0_((ActivityInfo)this, var1_1, var2_2);
            return true;
        }
        try {
            v5 = var1_1;
            v6 = this;
        }
        catch (Exception v7) {}
        ym11_.ym0_.execute((Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, ym0_(java.lang.String android.content.pm.ActivityInfo java.lang.String ), ()V)((String)v5, (ActivityInfo)v6, (String)var2_2));
        return false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public final void ym8_ziweiym9_piyanym10_(String var1_1, String var2_2) {
        this = v0;
        try {
            v0 = new ArrayList<E>();
            var3_3 = CollectionsKt.iterator(n6.ym5_.elements());
lbl5:
            // 4 sources

            while (var3_3.hasNext()) {
                var4_4 = (x3)var3_3.next();
                if (var1_1 != null && !Intrinsics.areEqual((Object)var4_4.ym5_.ym0_, (Object)var1_1)) continue;
                ** GOTO lbl-1000
            }
            ** GOTO lbl-1000
        }
        catch (Exception v1) {
            return;
        }
lbl-1000:
        // 1 sources

        {
            if (var2_2 != null && var2_2.length() != 0 && !Intrinsics.areEqual((Object)var2_2, (Object)var4_4.ym0_.name)) ** GOTO lbl5
            this.add(var4_4);
        }
        ** GOTO lbl5
lbl-1000:
        // 1 sources

        {
            n6.ym0_(this);
            return;
        }
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public final boolean ym12_(IBinder var1_1) {
        block10: {
            if (var1_1 == null) return false;
            this = (x3)n6.ym5_.get(var1_1);
            if (this == null) {
                return false;
            }
            v0 = this;
            var1_1 = v1;
            v1 = new ArrayList<E>();
            var2_2 = v0.ym20_;
            if (var2_2 != null) break block10;
            return false;
        }
        try {
            var2_2 = var2_2.descendingIterator();
            while (var2_2.hasNext()) {
                var3_3 = (x3)var2_2.next();
                if (!var1_1.isEmpty()) ** break block11
                if (!Intrinsics.areEqual((Object)var3_3, (Object)this)) {
                    continue;
                }
                ** GOTO lbl27
            }
        }
        catch (Exception v2) {
            return true;
        }
        {
            if (!Intrinsics.areEqual((Object)n6.ym2_(var3_3.ym0_), (Object)n6.ym2_(this.ym0_))) break;
lbl27:
            // 2 sources

            var1_1.add(var3_3);
            continue;
        }
        n6.ym0_((ArrayList)var1_1);
        return true;
    }

    @Override
    public final void ym5_(String string) {
        if (string != null && string.length() != 0) {
            p3.ym2_(string);
            return;
        }
    }

    @Override
    public final String ym0_() {
        try {
            return String.valueOf(MNative.ym0_(62432, null));
        }
        catch (Throwable throwable) {
            return "";
        }
    }

    @Override
    public final boolean ym5_() {
        block3: {
            try {
                Object object = MNative.ym0_(62427, null);
                if (object != null) break block3;
                return false;
            }
            catch (Throwable throwable) {
                return false;
            }
        }
        return Boolean.parseBoolean(object.toString());
    }

    @Override
    public final void ym0_(String string) {
    }

    public static final ActivityInfo ym0_(ComponentName componentName, PackageManager packageManager) {
        return packageManager.getActivityInfo(componentName, 512);
    }

    public static final List ym0_(Intent intent, PackageManager packageManager) {
        return packageManager.queryIntentActivities(intent, 65536);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static final void ym2_(s5 var0) {
        try {
            var0 = var0.ym27_.iterator();
lbl3:
            // 2 sources

            while (true) {
                if (var0.hasNext() == false) return;
                var1_1 = (x3)var0.next();
                break;
            }
        }
        catch (Exception v0) {
            return;
        }
        {
            var2_2 = var1_1.ym15_;
            if (var2_2 == null) ** GOTO lbl-1000
        }
        {
            (x3)n6.ym5_.remove(var2_2);
        }
lbl-1000:
        // 2 sources

        {
            v1 = var1_1;
            n6.ym2_.getClass();
        }
        {
            n6.ym0_(v1);
            ** continue;
        }
    }

    public static final Unit ym23_(IBinder iBinder) {
        ActivityClient.getInstance().finishActivity(iBinder, 0, null, 0);
        return Unit.INSTANCE;
    }

    public static final Unit ym6_(IBinder iBinder) {
        ActivityTaskManager.getService().finishActivity(iBinder, 0, null, 0);
        return Unit.INSTANCE;
    }

    public static final Unit ym7_(IBinder iBinder) {
        ((IActivityManager)u3.ym0_.get()).finishActivity(iBinder, 0, null, 0);
        return Unit.INSTANCE;
    }

    public static final Unit ym13_djym14_(IBinder iBinder) {
        ((IActivityManager)u3.ym0_.get()).finishActivity(iBinder, 0, null, false);
        return Unit.INSTANCE;
    }

    public static final Serializable ym0_(Serializable serializable) {
        return serializable;
    }

    public static final Object ym18_5ym19_() {
        Object object;
        try {
            object = MNative.ym0_(62434, (Serializable)((Object)"b80f5549d3fb49cbb5ced644e77f218f6d0b5f1c2ea9534923e4d3dff02aad443131aea202790a307b4cc4f26563a722"));
        }
        catch (Throwable throwable) {
            object = null;
        }
        object = (Serializable)object;
        if (object != null) {
            Object object2 = object;
            ym1_ = () -> n6.ym0_((Serializable)object2);
            return object2;
        }
        return new WeakReference<Object>(null);
    }

    public static final Serializable ym2_(Serializable serializable) {
        return serializable;
    }

    public static final Object ym13_djym14_() {
        Object object;
        try {
            object = MNative.ym0_(62434, (Serializable)((Object)"b80f5549d3fb49cbb5ced644e77f218fdb73df2526105f90deb5295bc9da52c4e0d82a382c4cbcc393c400008638ea7786be7d9dd0e4383cec1329bf07188c0080fc583c9b9606d90003e7f97ef971e767835806c3441d66322e947d1d77b60b"));
        }
        catch (Throwable throwable) {
            object = null;
        }
        object = (Serializable)object;
        if (object != null) {
            Object object2 = object;
            ym20_ = () -> n6.ym2_((Serializable)object2);
            return object2;
        }
        return new WeakReference<Object>(null);
    }

    public static final Class ym0_(Class clazz) {
        return clazz;
    }

    public static final Class ym6_() {
        Object object;
        try {
            object = MNative.ym0_(62434, (Serializable)((Object)"5cc986ddbe0bc13f88e24c504b96d1110c503676f005773c2651c932582ec87d757531a0a2b970616faf54e0c9d95991"));
        }
        catch (Throwable throwable) {
            object = null;
        }
        object = (Class)object;
        if (object != null) {
            Object object2 = object;
            ym18_5ym19_ = () -> n6.ym0_((Class)object2);
            return object2;
        }
        return IBinder.class;
    }

    public static final int ym27_(IBinder iBinder) {
        return ActivityClient.getInstance().getTaskForActivity(iBinder, false);
    }

    public static final int ym37_(IBinder iBinder) {
        return ActivityTaskManager.getService().getTaskForActivity(iBinder, false);
    }

    public static final int ym21_(IBinder iBinder) {
        return ((IActivityManager)u3.ym0_.get()).getTaskForActivity(iBinder, false);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static final void ym15_(Intent intent, String object) {
        Context context;
        block15: {
            Object object2;
            block14: {
                Bundle bundle;
                Intent intent2;
                block13: {
                    Intent intent3;
                    try {
                        intent3 = intent;
                        ym2_.getClass();
                    }
                    catch (Exception exception) {
                        return;
                    }
                    object2 = n6.ym0_(intent3);
                    if (object2 != null) break block13;
                    return;
                }
                context = b3.ym0_;
                if (!((Boolean)object2.getSecond()).booleanValue()) break block14;
                Object object3 = object;
                object2 = (Class)ym18_5ym19_.invoke();
                intent = (Intent)((Class)ym18_5ym19_.invoke()).getConstructor(new Class[]{object2}).newInstance(intent);
                object2 = intent2;
                intent2 = new Intent(context, MundoIntermediary.class);
                Bundle bundle2 = bundle;
                new Bundle().putParcelable("android.intent.extra.INTENT", (Parcelable)intent);
                if (object3 != null) {
                    bundle2.putString(String.class.getName(), (String)object);
                }
                intent = object2.putExtras(bundle2);
            }
            Intent intent4 = intent;
            intent = null;
            intent = n6.ym0_(intent4, (String)object, (IBinder)intent, (ActivityInfo)object2.getFirst());
            if (intent != null) break block15;
            return;
        }
        String string = "b80f5549d3fb49cbb5ced644e77f218fdb73df2526105f90deb5295bc9da52c4e0d82a382c4cbcc393c400008638ea7786be7d9dd0e4383cec1329bf07188c005b9514b07755c8993b66363890079bd567835806c3441d66322e947d1d77b60b";
        try {
            object = MNative.ym0_(62434, (Serializable)((Object)string));
        }
        catch (Throwable throwable) {
            object = null;
        }
        object = (Serializable)object;
        int n10 = object instanceof Number ? ((Number)object).intValue() : 0;
        context.startActivity(intent.addFlags(n10));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static final void ym2_(IBinder var0, IBinder var1_2) {
        try {
            v0 = var1_2 /* !! */ ;
            ((x3)var0).ym5_.ym27_.add(var0);
        }
        catch (Throwable v1) {
            return;
        }
        if (Intrinsics.areEqual((Object)(v0 != null), (Object)n6.ym1_.invoke()) == false) return;
        ((x3)var0).ym15_ = var1_2 /* !! */ ;
        var2_3 = n6.ym5_;
        if (var1_2 /* !! */  == null) {
            return;
        }
        v2 = var0;
        var2_3.put(var1_2 /* !! */ , var0);
        var2_4 = ((x3)v2).ym1_;
        if (var2_4 != -1) ** GOTO lbl-1000
        var2_5 = (x3)var0;
        var1_2 /* !! */  = n6.ym6_.invoke((Object)var1_2 /* !! */ );
        var3_7 = ((Number)var1_2 /* !! */ ).intValue();
        var2_5.ym1_ = ((Number)var1_2 /* !! */ ).intValue();
        if (var3_7 == -1) {
            return;
        }
        var2_4 = var3_7;
lbl-1000:
        // 2 sources

        {
            var1_2 /* !! */  = n6.ym12_;
        }
        {
            var3_8 = m6.ym0_;
            ** synchronized (var1_2 /* !! */ )
        }
lbl-1000:
        // 1 sources

        {
            var4_10 = var1_2 /* !! */ .ym0_;
            {
                block25: {
                    catch (Throwable var0_1) {
                        throw var0_1;
                    }
                    {
                        var5_11 = var4_10.ym0_;
                    }
                    {
                        var6_13 = var4_10.ym5_;
                    }
                    {
                        var7_15 = a.ym0_(var4_10.ym0_, var6_13, var2_4);
                        if (var7_15 < 0) break block25;
                    }
                    {
                        var2_6 = var4_10.ym2_[var7_15];
                        ** GOTO lbl70
                    }
                }
                var5_12 = ~var7_15;
                {
                    var4_10.ym0_ = m9.ym0_(var5_11, var6_13, var5_12, var2_4);
                    var2_4 = var6_13 + 1;
                }
                {
                    var4_10.ym5_ = var2_4;
                    var2_6 = var3_8.invoke();
                    var3_8 = var4_10.ym2_;
                }
                {
                    if (var2_4 > var4_10.ym2_.length) ** GOTO lbl58
                    v3 = var6_13;
                    var6_13 = var5_12 + 1;
                }
                var7_15 = v3 - var5_12;
                {
                    System.arraycopy(var3_8, var5_12, var3_8, var6_13, var7_15);
                    var3_8[var5_12] = var2_6;
                    ** GOTO lbl69
lbl58:
                    // 1 sources

                    v4 = var3_8;
                    v5 = var5_12;
                    v6 = var3_8;
                    v7 = new Object[(var6_13 | 1) << 1];
                }
                var6_14 = v7;
                {
                    System.arraycopy(var3_8, 0, var6_14, 0, var5_12);
                    v7[var5_12] = var2_6;
                    var3_9 = var5_12 + 1;
                    var5_12 = v6.length - var5_12;
                }
                {
                    System.arraycopy(v4, v5, var6_14, var3_9, var5_12);
                    var3_8 = var6_14;
lbl69:
                    // 2 sources

                    var4_10.ym2_ = var3_8;
lbl70:
                    // 2 sources

                    // MONITOREXIT @DISABLED, blocks:[18, 19, 20] lbl70 : MonitorExitStatement: MONITOREXIT : var1_2 /* !! */ 
                    var1_2 /* !! */  = (Deque)var2_6;
                    ((x3)var0).ym20_ = var1_2 /* !! */ ;
                    ((Deque)var2_6).addLast(var0);
                }
                return;
            }
        }
    }

    public static final void ym7_() {
        try {}
        catch (Exception exception) {
            return;
        }
        Toast.makeText((Context)b3.ym0_, (CharSequence)"SDK aym52_n no estym53_ bien preparado, por favor espere hasta que estym54_ bien preparado. Puede ponerse en contacto con nuestro servicio de atenciym55_n al cliente para obtener mym53_s informaciym55_n. Correo electrym55_nico: help@62v.net", (int)1).show();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static final void ym2_(ActivityInfo activityInfo, String object, String object2) {
        GenericDeclaration genericDeclaration;
        block12: {
            ActivityInfo activityInfo2;
            try {
                if (!p3.ym0_()) {
                    if (!ym4_.ym15_) return;
                    b3.ym0_.getMainExecutor().execute(n6::ym7_);
                    return;
                }
                activityInfo2 = activityInfo;
                ym2_.getClass();
            }
            catch (Exception exception) {
                return;
            }
            genericDeclaration = (Class)ym18_5ym19_.invoke();
            if (activityInfo2 != null || (activityInfo = x4.ym0_((String)object)) != null) break block12;
            return;
        }
        Object object3 = object;
        ActivityInfo activityInfo3 = activityInfo;
        object = u5.ym2_((String)object3, activityInfo3.processName, (String)object2);
        if (object == null) {
            return;
        }
        Class clazz = genericDeclaration;
        object2 = null;
        genericDeclaration = clazz.getConstructor(new Class[]{genericDeclaration});
        Serializable serializable = (Serializable)p3.ym12_("0276a1615185e03ac1af12b79a0d34ed572f5ae2f997205e08683daf2dc45b54570d4b0a8c17ebd26fd2ea20b9819401");
        serializable = ((Intent)clazz.getConstructor(String.class).newInstance(serializable)).addCategory(String.valueOf(p3.ym0_("86042823c6197eb33d7d6a65a627469dbc3e90f2e24632ce62e945fd50b021f349739fa7459ed5d10d2846c028afe34d")));
        Serializable serializable2 = (Serializable)p3.ym12_("b80f5549d3fb49cbb5ced644e77f218fdb73df2526105f90deb5295bc9da52c4e0d82a382c4cbcc393c400008638ea7786be7d9dd0e4383cec1329bf07188c009d4ed1f8ad2b0d8541431e54471f051367835806c3441d66322e947d1d77b60b");
        int n10 = serializable2 instanceof Number ? ((Number)serializable2).intValue() : 0;
        Object object4 = object2;
        object2 = serializable.addFlags(n10);
        activityInfo = n6.ym0_((IBinder)object4, (Intent)((Constructor)genericDeclaration).newInstance(object2), (s5)object, activityInfo, false);
        if (activityInfo == null) return;
        if (!((s5)object).ym1_) return;
        object = b3.ym0_;
        object2 = (Serializable)p3.ym12_("b80f5549d3fb49cbb5ced644e77f218fdb73df2526105f90deb5295bc9da52c4e0d82a382c4cbcc393c400008638ea7786be7d9dd0e4383cec1329bf07188c005b9514b07755c8993b66363890079bd567835806c3441d66322e947d1d77b60b");
        int n11 = object2 instanceof Number ? ((Number)object2).intValue() : 0;
        object.startActivity(activityInfo.addFlags(n11));
    }

    public static final void ym18_5ym19_(IBinder object) {
        block5: {
            try {
                object = (x3)((Object)ym5_.remove(object));
                if (object == null) break block5;
            }
            catch (Exception exception) {}
            Object object2 = object;
            Object object3 = object2;
            object2.ym5_.ym27_.remove(object);
            ym2_.getClass();
            n6.ym0_((x3)((Object)object3));
            return;
        }
    }

    public static final void ym0_(String string, ActivityInfo activityInfo, String string2) {
        ActivityInfo activityInfo2;
        String string3;
        try {
            string3 = string;
            activityInfo2 = activityInfo;
        }
        catch (Exception exception) {
            return;
        }
        u5.ym0_(string3, activityInfo2.processName, string2);
    }

    static {
        boolean bl = ym4_.ym18_5ym19_;
        ym15_ = bl ? n6::ym23_ : (ym4_.ym1_ ? n6::ym6_ : (ym4_.ym5_ ? n6::ym7_ : n6::ym13_djym14_));
        ym1_ = n6::ym18_5ym19_;
        ym20_ = n6::ym13_djym14_;
        ym18_5ym19_ = n6::ym6_;
        ym6_ = bl ? n6::ym27_ : (ym4_.ym1_ ? n6::ym37_ : n6::ym21_);
    }

    /*
     * Exception decompiling
     */
    public static Pair ym0_(Intent var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Back jump on a try block [egrp 8[TRYBLOCK] [8 : 98->106)] java.lang.Exception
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

    public static void ym0_(x3 x32) {
        Object object = x32.ym20_;
        if (object != null && object.removeLastOccurrence((Object)x32) && object.isEmpty()) {
            object = ym12_;
            int n10 = x32.ym1_;
            synchronized (object) {
                ((u8)object).ym0_.ym2_(n10);
                return;
            }
        }
    }

    public static String ym2_(ActivityInfo activityInfo) {
        int n10 = activityInfo.launchMode;
        if (n10 != 3 && n10 != 4) {
            String string = activityInfo.taskAffinity;
            if (string == null) {
                string = activityInfo.applicationInfo.taskAffinity;
                if (string == null) {
                    return activityInfo.packageName;
                }
                return string;
            }
            return string;
        }
        return activityInfo.name;
    }

    public static boolean ym0_(ActivityInfo activityInfo) {
        int n10 = activityInfo.launchMode;
        return Intrinsics.areEqual((Object)(2 <= n10 && n10 < 5 ? 1 : 0), (Object)ym1_.invoke());
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void ym0_(ArrayList iterator) {
        try {
            iterator = ((ArrayList)((Object)iterator)).iterator();
        }
        catch (Throwable throwable) {}
        return;
        while (iterator.hasNext()) {
            ym15_.invoke((Object)((x3)((Object)iterator.next())).ym15_);
        }
    }

    /*
     * Exception decompiling
     */
    public static Intent ym0_(IBinder var0, Intent var1_4, s5 var2_6, ActivityInfo var3_12, boolean var4_14) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Back jump on a try block [egrp 1[TRYBLOCK] [1 : 24->27)] java.lang.Exception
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
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static Intent ym0_(IBinder object, Intent intent, s5 s52, boolean bl) {
        Pair pair;
        block8: {
            Bundle bundle;
            Intent intent2;
            try {
                pair = n6.ym0_(intent);
                if (pair == null) {
                    return null;
                }
                if (!((Boolean)pair.getSecond()).booleanValue()) break block8;
                object = s52.ym5_;
            }
            catch (Exception exception) {
                return null;
            }
            s52 = intent2;
            intent2 = new Intent(b3.ym0_, MundoIntermediary.class);
            Bundle bundle2 = bundle;
            new Bundle().putParcelable("android.intent.extra.INTENT", (Parcelable)intent);
            if (object == null) return s52.putExtras(bundle2);
            bundle2.putString(String.class.getName(), (String)object);
            return s52.putExtras(bundle2);
        }
        return n6.ym0_(object, intent, s52, (ActivityInfo)pair.getFirst(), bl);
    }

    /*
     * Exception decompiling
     */
    public static ArrayList ym0_(int var0, boolean var1_3, int var2_4) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Back jump on a try block [egrp 13[TRYBLOCK] [13 : 164->171)] java.lang.Exception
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

    public static ActivityManager.RunningTaskInfo ym2_(Deque object) {
        Object object2;
        ActivityManager.RunningTaskInfo runningTaskInfo;
        ActivityManager.RunningTaskInfo runningTaskInfo2 = runningTaskInfo;
        Deque deque = object;
        runningTaskInfo2();
        object = (x3)((Object)object.peekFirst());
        runningTaskInfo2.id = ((x3)((Object)object)).ym1_;
        ActivityInfo activityInfo = object2 = ((x3)((Object)object)).ym0_;
        object2 = activityInfo.packageName;
        runningTaskInfo2.baseActivity = new ComponentName((String)object2, activityInfo.name);
        Object object3 = object2 = ((x3)((Object)deque.peekLast())).ym0_;
        object2 = object3.packageName;
        runningTaskInfo.topActivity = new ComponentName((String)object2, object3.name);
        runningTaskInfo.numActivities = 1;
        if (ym4_.ym1_) {
            ActivityManager.RunningTaskInfo runningTaskInfo3 = runningTaskInfo2;
            runningTaskInfo2.taskId = ((x3)((Object)object)).ym1_;
            runningTaskInfo3.baseIntent = ((x3)((Object)object)).ym12_;
            runningTaskInfo3.isRunning = true;
            if (ym4_.ym20_) {
                v9.ym2_.ym0_((Object)runningTaskInfo2, v9.ym0_.invoke());
                if (ym4_.ym18_5ym19_) {
                    v9.ym5_.ym0_((Object)runningTaskInfo2, (Object)Boolean.TRUE);
                    return runningTaskInfo2;
                }
            }
        }
        return runningTaskInfo2;
    }

    public static ActivityManager.RecentTaskInfo ym0_(Deque object) {
        int n10;
        ActivityManager.RecentTaskInfo recentTaskInfo;
        ActivityManager.RecentTaskInfo recentTaskInfo2 = recentTaskInfo;
        recentTaskInfo2();
        x3 x32 = (x3)((Object)object.peekFirst());
        recentTaskInfo.id = n10 = x32.ym1_;
        recentTaskInfo.persistentId = n10;
        recentTaskInfo.affiliatedTaskId = n10;
        recentTaskInfo.baseIntent = x32.ym12_;
        if (ym4_.ym2_) {
            Deque deque = object;
            recentTaskInfo2.numActivities = 1;
            object = x32.ym0_;
            Deque deque2 = object;
            object = ((ComponentInfo)deque2).packageName;
            recentTaskInfo2.baseActivity = new ComponentName((String)object, ((ComponentInfo)deque2).name);
            Object object2 = object = ((x3)((Object)deque.peekLast())).ym0_;
            object = ((ComponentInfo)object2).packageName;
            recentTaskInfo2.topActivity = new ComponentName((String)object, ((ComponentInfo)object2).name);
            if (ym4_.ym1_) {
                recentTaskInfo2.isRunning = true;
                if (ym4_.ym20_) {
                    v9.ym2_.ym0_((Object)recentTaskInfo2, v9.ym0_.invoke());
                    if (ym4_.ym18_5ym19_) {
                        v9.ym5_.ym0_((Object)recentTaskInfo2, (Object)Boolean.TRUE);
                        return recentTaskInfo2;
                    }
                }
            }
        }
        return recentTaskInfo2;
    }

    public static void ym0_(s5 s52) {
        ym11_.ym0_.execute(() -> n6.ym2_(s52));
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static Intent ym0_(Intent intent, String object, IBinder iBinder, ActivityInfo activityInfo) {
        Object object2;
        block17: {
            String string;
            Object object3;
            block16: {
                try {
                    object3 = MNative.ym0_(62427, null);
                    if (object3 != null) break block16;
                    return null;
                }
                catch (Throwable throwable) {
                    return null;
                }
            }
            boolean bl = Boolean.parseBoolean(object3.toString());
            if (!bl) {
                return null;
            }
            try {
                string = "9250221494edbb8ddfe1dbf7cfaadd434a4998ebe11d84b8fcf5af24b0b335eb4f9c545fa077c370ded70f3ff9b6d60681a71ac9e4c8be08955f57aaa83f011e";
            }
            catch (Exception exception) {
                return null;
            }
            try {
                object2 = MNative.ym0_(62434, (Serializable)((Object)string));
            }
            catch (Throwable throwable) {
                object2 = null;
            }
            object2 = (Class)object2;
            if (object2 == null) return null;
            activityInfo = (ActivityInfo)((Class)object2).getConstructor(new Class[]{object2}).newInstance(activityInfo);
            if (activityInfo == null) return null;
            ActivityInfo activityInfo2 = activityInfo;
            object = u5.ym2_(activityInfo2.packageName, activityInfo.processName, (String)object);
            if (object != null) break block17;
            return null;
        }
        object2 = (Class)ym18_5ym19_.invoke();
        Constructor constructor = ((Class)object2).getConstructor(new Class[]{object2});
        intent = n6.ym0_(iBinder, intent, (s5)object, activityInfo, false);
        return (Intent)constructor.newInstance(intent);
    }

    public static void ym0_(ActivityInfo activityInfo, String string, String string2) {
        ym11_.ym0_.execute(() -> n6.ym2_(activityInfo, string, string2));
    }
}

