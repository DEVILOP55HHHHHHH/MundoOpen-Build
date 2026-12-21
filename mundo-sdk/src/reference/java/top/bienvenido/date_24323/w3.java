/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.content.ComponentName;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ComponentInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Binder;
import android.os.IBinder;
import android.os.Process;
import java.lang.invoke.LambdaMetafactory;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import top.bienvenido.date_24323.b3;
import top.bienvenido.date_24323.d0;
import top.bienvenido.date_24323.n6;
import top.bienvenido.date_24323.n9;
import top.bienvenido.date_24323.q1;
import top.bienvenido.date_24323.r5;
import top.bienvenido.date_24323.s5;
import top.bienvenido.date_24323.t8;
import top.bienvenido.date_24323.u;
import top.bienvenido.date_24323.u5;
import top.bienvenido.date_24323.u8;
import top.bienvenido.date_24323.v3;
import top.bienvenido.date_24323.w5;
import top.bienvenido.date_24323.z5;
import top.bienvenido.date_24323.ym11_;
import top.bienvenido.date_24323.ym24_SMym25_;
import top.bienvenido.date_24323.ym66_;
import top.bienvenido.date_24323.ym4_;

public final class w3
extends d0 {
    public static final w3 ym2_ = new w3();
    public static final ConcurrentHashMap ym5_ = new ConcurrentHashMap();
    public static final boolean ym12_;
    public static final v3 ym8_ziweiym9_piyanym10_;
    public static final ConcurrentHashMap ym15_;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void ym0_(s5 s52) {
        IBinder[] iBinderArray;
        try {
            iBinderArray = ((AbstractCollection)s52.ym7_).iterator();
            while (iBinderArray.hasNext()) {
                ym5_.remove((IBinder)iBinderArray.next());
            }
        }
        catch (Exception exception) {
            return;
        }
        {
            iBinderArray = s52.ym23_.toArray(new IBinder[0]);
        }
        {
            ((AbstractCollection)s52.ym23_).clear();
            int n10 = 0;
            int n11 = iBinderArray.length;
            while (n10 < n11) {
                this.ym2_(iBinderArray[n10]);
                ++n10;
            }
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
    public final IBinder ym0_(String var1_2, String var2_3, ProviderInfo[] var3_4, String[] var4_5, int var5_6) {
        block18: {
            block17: {
                try {
                    this = r5.ym2_.ym20_(var1_2);
                    if (this != null) break block17;
                    v0 = var1_2;
                }
                catch (Exception v1) {
                    return null;
                }
                this = (ProviderInfo)b3.ym0_((Function1)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, ym0_(java.lang.String android.content.pm.PackageManager ), (Landroid/content/pm/PackageManager;)Landroid/content/pm/ProviderInfo;)((String)v0));
                if (this == null) return null;
                if (r5.ym12_.containsKey(this.packageName) == false) return null;
                if (this == null) {
                    return null;
                }
            }
            var6_8 = u5.ym2_;
            ** synchronized (var6_8)
lbl-1000:
            // 1 sources

            {
                v2 = var6_8.ym0_.ym0_(var5_6);
            }
            var5_7 = (s5)v2;
            if (var5_7 == null) ** GOTO lbl29
            if (Intrinsics.areEqual((Object)var5_7.ym0_, (Object)this.packageName) && (Intrinsics.areEqual((Object)var5_7.ym2_, (Object)this.processName) || this.multiprocess)) {
                var3_4[0] = this;
                return null;
            }
lbl29:
            // 3 sources

            if ((this = u5.ym2_(this.packageName, this.processName, (String)var2_3)) != null) break block18;
            return null;
        }
        var2_3 = this.ym20_;
        if (var2_3 == null) return null;
        var1_2 = var2_3.ym13_djym14_(var1_2);
        if (var1_2 == null) return null;
        var4_5[0] = b3.ym2_ + ".provider.stub" + this.ym8_ziweiym9_piyanym10_;
        return var1_2;
        {
            catch (Throwable var0_1) {
                throw var0_1;
            }
        }
    }

    @Override
    public final ComponentName ym8_ziweiym9_piyanym10_(Intent intent, String object) {
        ComponentName componentName;
        Object object2;
        block8: {
            block7: {
                try {
                    object2 = w3.ym0_(intent);
                    if (object2 != null) break block7;
                    return null;
                }
                catch (Exception exception) {
                    return null;
                }
            }
            w3 w32 = object2;
            object = u5.ym2_(((ServiceInfo)w32).packageName, ((ServiceInfo)object2).processName, (String)object);
            if (object != null) break block8;
            return null;
        }
        Object object3 = object;
        w3 w33 = object2;
        ym11_.ym2_.execute(() -> w3.ym0_((s5)object3, (ServiceInfo)w33, intent));
        ComponentName componentName2 = componentName;
        ComponentName componentName3 = componentName;
        w3 w34 = object2;
        w3 w35 = w34;
        object2 = ((ComponentInfo)w34).packageName;
        componentName2((String)object2, ((ComponentInfo)w35).name);
        return componentName3;
    }

    @Override
    public final int ym5_(Intent object, String object2) {
        block11: {
            block10: {
                block9: {
                    block8: {
                        try {
                            w3 w32 = w3.ym0_(object);
                            if (w32 != null) break block8;
                            return -1;
                        }
                        catch (Exception exception) {
                            return -1;
                        }
                    }
                    w3 w33 = w32;
                    object = u5.ym0_(((ServiceInfo)w33).processName, object2);
                    if (object != null) break block9;
                    return 0;
                }
                object2 = (z5)((Object)object.ym13_djym14_.ym0_(((ServiceInfo)w32).name.hashCode()));
                if (object2 != null) break block10;
                return 0;
            }
            ((z5)((Object)object2)).ym12_ = 0;
            if (((z5)((Object)object2)).ym15_.isEmpty()) break block11;
            return 0;
        }
        Object object3 = object;
        Object object4 = object2;
        ym11_.ym2_.execute(() -> w3.ym0_((s5)object3, (z5)((Object)object4), (ServiceInfo)w32));
        return 1;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public final boolean ym0_(ComponentName componentName, IBinder iBinder, int n10) {
        IBinder iBinder2;
        try {
            if (!(iBinder instanceof z5)) {
                return false;
            }
            if (componentName != null && !Intrinsics.areEqual((Object)componentName.getClassName(), (Object)((z5)iBinder).ym2_.name)) {
                return true;
            }
        }
        catch (Exception exception) {
            return false;
        }
        {
            if (n10 >= 0 && ((z5)iBinder).ym12_ != n10) {
                return true;
            }
            if (!((z5)iBinder).ym15_.isEmpty()) {
                return true;
            }
            iBinder2 = iBinder;
        }
        {
            ym11_.ym2_.execute(() -> w3.ym18_5ym19_(iBinder2));
            return true;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public final int ym2_(Intent var1_1, IBinder var2_2, String var3_3) {
        try {
            this = w3.ym0_(var1_1);
            if (this == null) {
                return -1;
            }
        }
        catch (Exception v0) {
            return -1;
        }
        {
            v1 = this;
        }
        {
            var3_3 = u5.ym2_(v1.packageName, this.processName, (String)var3_3);
            if (var3_3 != null) ** GOTO lbl-1000
            return 0;
        }
lbl-1000:
        // 1 sources

        {
            var4_4 = (z5)var3_3.ym13_djym14_.ym0_(this.name.hashCode());
            if (var4_4 != null) ** GOTO lbl-1000
        }
        {
            v2 = var3_3;
            v3 = v2;
            v4 = v2;
        }
        var4_4 = v5;
        {
            v5 = new z5((s5)var3_3, (ServiceInfo)this);
            v3.ym13_djym14_.ym0_(this.name.hashCode(), (Object)var4_4);
            var5_5 = v4.ym20_;
            if (var5_5 == null) ** GOTO lbl-1000
        }
        {
            var5_5.ym0_(this.name, null, (IBinder)var4_4, 0);
        }
lbl-1000:
        // 3 sources

        {
            if ((this = w3.ym5_).containsKey(var2_2)) ** GOTO lbl-1000
            var5_6 = var4_4.ym15_.size();
            if (var5_6 <= 3000) ** GOTO lbl-1000
            return 0;
        }
lbl-1000:
        // 1 sources

        {
            v6 = var5_6;
            v7 = this;
            v8 = var2_2;
            v9 = var4_4;
            var3_3.ym7_.add(var2_2);
        }
        {
            v9.ym15_.add(var2_2);
        }
        {
            v7.put(v8, var4_4);
        }
        if (v6 <= 500) ** GOTO lbl-1000
        {
            v10 = var4_4;
            v11 = var3_3;
        }
        {
            ym11_.ym2_.execute((Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, ym0_(top.bienvenido.date_24323.z5 top.bienvenido.date_24323.s5 android.os.IBinder ), ()V)((z5)v10, (s5)v11, (IBinder)var2_2));
        }
lbl-1000:
        // 3 sources

        {
            if ((this = var4_4.ym5_) == null || !((Intent)this.getFirst()).filterEquals(var1_1)) ** GOTO lbl49
            v12 = var2_2;
            v13 = var4_4;
        }
        {
            ym11_.ym2_.execute((Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, ym0_(android.os.IBinder top.bienvenido.date_24323.z5 kotlin.Pair ), ()V)((IBinder)v12, (z5)v13, (Pair)this));
            return 1;
lbl49:
            // 1 sources

            v14 = var4_4;
            v15 = var1_1;
        }
        {
            ym11_.ym2_.execute((Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, ym0_(top.bienvenido.date_24323.z5 android.content.Intent android.os.IBinder top.bienvenido.date_24323.s5 ), ()V)((z5)v14, (Intent)v15, (IBinder)var2_2, (s5)var3_3));
            return 1;
        }
    }

    @Override
    public final boolean ym5_(IBinder iBinder) {
        block4: {
            try {
                Binder binder = (z5)((Object)ym5_.remove(iBinder));
                if (binder != null) break block4;
                return false;
            }
            catch (Exception exception) {
                return false;
            }
        }
        Binder binder = binder;
        IBinder iBinder2 = iBinder;
        ym11_.ym2_.execute(() -> w3.ym0_((z5)binder, iBinder2));
        return true;
    }

    @Override
    public final boolean ym0_(IBinder iBinder, Intent intent, IBinder iBinder2) {
        block6: {
            block5: {
                try {
                    if (iBinder instanceof z5) break block5;
                    return false;
                }
                catch (Throwable throwable) {
                    return false;
                }
            }
            w3 w32 = (IBinder)((z5)iBinder).ym8_ziweiym9_piyanym10_.remove(new Intent.FilterComparison(intent));
            if (w32 != null) break block6;
            return false;
        }
        IBinder iBinder3 = iBinder;
        Intent intent2 = intent;
        ym11_.ym2_.execute(() -> w3.ym0_(iBinder3, intent2, iBinder2, (IBinder)w32));
        return true;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public final IBinder ym0_(ComponentName object, String string) {
        block9: {
            block8: {
                Object object2;
                try {
                    object2 = object;
                    r5.ym2_.getClass();
                }
                catch (Exception exception) {
                    return null;
                }
                w3 w32 = (ServiceInfo)r5.ym15_(object2);
                if (w32 != null) break block8;
                Object object3 = object;
                w32 = (ServiceInfo)b3.ym0_(arg_0 -> w3.ym0_((ComponentName)object3, arg_0));
                if (w32 != null) break block8;
                return null;
            }
            w3 w33 = w32;
            object = u5.ym0_(((ServiceInfo)w33).processName, string);
            if (object != null) break block9;
            return null;
        }
        return (IBinder)object.ym13_djym14_.ym0_(((ServiceInfo)w32).name.hashCode());
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    @Override
    public final String[] ym12_(int n10) {
        String[] stringArray = new String[3];
        for (int i10 = 0; i10 < 3; ++i10) {
            stringArray[i10] = "";
        }
        Object object = u5.ym5_;
        {
            catch (Exception exception) {
                return stringArray;
            }
        }
        Object object2 = ((u8)object).ym0_.ym0_(n10);
        // MONITOREXIT : object
        object = (s5)object2;
        if (object == null) return stringArray;
        int n11 = 0;
        stringArray[n11] = ((s5)object).ym0_;
        n11 = 1;
        stringArray[n11] = ((s5)object).ym2_;
        n11 = 2;
        stringArray[n11] = ((s5)object).ym5_;
        return stringArray;
        catch (Throwable throwable) {
            // MONITOREXIT : object
            throw throwable;
        }
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    @Override
    public final void ym0_(int n10, IBinder iBinder, IntentFilter intentFilter) {
        ym66_ ym66_2;
        t8 t82;
        Object object;
        block18: {
            t8 t83;
            block17: {
                Object object2;
                try {
                    object2 = u5.ym2_;
                }
                catch (Exception exception) {
                    return;
                }
                Object object3 = ((u8)object2).ym0_.ym0_(n10);
                // MONITOREXIT : object2
                object2 = (s5)object3;
                if (object2 != null) break block17;
                return;
            }
            if (((AbstractCollection)((s5)object2).ym23_).size() >= 100) {
                return;
            }
            object = ym15_;
            t82 = (t8)object.get(iBinder);
            if (t82 != null) break block18;
            Object object4 = object2;
            ConcurrentHashMap concurrentHashMap = object;
            IBinder iBinder2 = iBinder;
            t82 = t83;
            t83 = new t8(iBinder, (s5)object2);
            concurrentHashMap.put(iBinder2, t82);
            ((s5)object4).ym23_.add(iBinder);
        }
        if (t82.ym0_(intentFilter)) {
            return;
        }
        t8 t84 = t82;
        object = ym66_2;
        t84.add(new ym66_(intentFilter, t82, ((s5)object2).ym0_));
        ym8_ziweiym9_piyanym10_.ym0_((IntentFilter)object);
        return;
        catch (Throwable throwable) {
            // MONITOREXIT : object2
            throw throwable;
        }
    }

    @Override
    public final void ym2_(IBinder iBinder) {
        block7: {
            Iterator iterator = (t8)ym15_.remove(iBinder);
            if (iterator == null) break block7;
            Iterator iterator2 = iterator;
            Iterator iterator3 = iterator2;
            ((t8)((Object)iterator2)).ym2_.ym23_.remove(iBinder);
            try {
                iterator = ((AbstractCollection)((Object)iterator3)).iterator();
            }
            catch (Exception exception) {}
            while (true) {
                if (!iterator.hasNext()) break block7;
                break;
            }
            {
                ym8_ziweiym9_piyanym10_.ym0_((ym66_)((Object)iterator.next()));
                continue;
            }
        }
    }

    /*
     * Exception decompiling
     */
    @Override
    public final int ym2_(Intent var1_4, String var2_5) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Back jump on a try block [egrp 24[TRYBLOCK] [24 : 272->276)] java.lang.Exception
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
    @Override
    public final void ym12_(String object, String string) {
        int n10;
        Object[] objectArray;
        Object object2;
        ArrayList arrayList;
        Iterator<s5> iterator = arrayList;
        try {
            arrayList = new ArrayList();
            n9 n92 = u5.ym2_.ym0_;
            int n11 = 0;
            while (n11 < n92.ym5_) {
                object2 = object;
                objectArray = n92.ym2_;
                n10 = n11++;
            }
        }
        catch (Exception exception) {
            return;
        }
        {
            s5 s52 = (s5)objectArray[n10];
            if (object2 != null && ((String)object).length() != 0 && !Intrinsics.areEqual((Object)s52.ym0_, (Object)object) || string != null && string.length() != 0 && !Intrinsics.areEqual((Object)s52.ym5_, (Object)string)) continue;
            ((ArrayList)((Object)iterator)).add(s52);
            continue;
        }
        iterator = ((ArrayList)((Object)iterator)).iterator();
        while (iterator.hasNext()) {
            object = (s5)iterator.next();
            try {
                int n12 = ((s5)object).ym18_5ym19_;
                if (n12 > 0) {
                    Process.killProcess((int)n12);
                }
                object = ((s5)object).ym20_;
                if (object == null) continue;
            }
            catch (Exception exception) {}
            object.ym15_();
        }
    }

    @Override
    public final boolean ym15_(String string, String string2) {
        return n6.ym2_.ym15_(string, string2);
    }

    @Override
    public final void ym12_() {
        u5.ym0_();
    }

    @Override
    public final IBinder ym12_(Intent intent, String object) {
        block8: {
            block7: {
                Binder binder;
                block6: {
                    try {
                        binder = w3.ym0_(intent);
                        if (binder != null) break block6;
                        return null;
                    }
                    catch (Exception exception) {}
                }
                w3 w32 = binder;
                object = u5.ym0_(((ServiceInfo)w32).processName, (String)object);
                if (object == null) break block7;
                binder = (z5)((Object)((s5)object).ym13_djym14_.ym0_(binder.name.hashCode()));
                if (binder == null) break block7;
                return (IBinder)binder.ym8_ziweiym9_piyanym10_.get(new Intent.FilterComparison(intent));
                break block8;
            }
            return null;
        }
        return null;
    }

    @Override
    public final void ym18_5ym19_(String string) {
        ym11_.ym2_.execute(() -> w3.ym16_(string));
    }

    @Override
    public final void ym0_(String string, String string2, String string3) {
        ym11_.ym2_.execute(() -> w3.ym5_(string, string2, string3));
    }

    /*
     * Exception decompiling
     */
    @Override
    public final ArrayList ym15_(int var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Back jump on a try block [egrp 11[TRYBLOCK] [11 : 98->102)] java.lang.Exception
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

    public static final ProviderInfo ym0_(String string, PackageManager packageManager) {
        return packageManager.resolveContentProvider(string, 512);
    }

    public static final ResolveInfo ym2_(Intent intent, PackageManager packageManager) {
        return packageManager.resolveService(intent, 512);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static final void ym0_(s5 s52, ServiceInfo serviceInfo, Intent intent) {
        z5 z52;
        block7: {
            z5 z53;
            s5 s53;
            try {
                z52 = (z5)((Object)s52.ym13_djym14_.ym0_(serviceInfo.name.hashCode()));
                if (z52 != null) break block7;
                s53 = s52;
            }
            catch (Exception exception) {
                return;
            }
            z52 = z53;
            z53 = new z5(s52, serviceInfo);
            s53.ym13_djym14_.ym0_(serviceInfo.name.hashCode(), (Object)z52);
        }
        s5 s54 = s52;
        z5 z54 = z52;
        z5 z55 = z54;
        int n10 = z54.ym12_ + 1;
        z55.ym12_ = n10;
        u u10 = s54.ym20_;
        if (u10 == null) return;
        u10.ym0_(serviceInfo.name, intent, (IBinder)z52, n10);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static final void ym0_(s5 s52, z5 z52, ServiceInfo serviceInfo) {
        try {
            u u10 = s52.ym20_;
            if (u10 != null) {
                u10.ym1_((IBinder)z52);
            }
            s52.ym13_djym14_.ym2_(serviceInfo.name.hashCode());
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static final void ym18_5ym19_(IBinder iBinder) {
        try {
            u u10 = ((z5)iBinder).ym0_.ym20_;
            if (u10 != null) {
                u10.ym1_(iBinder);
            }
            ((z5)iBinder).ym0_.ym13_djym14_.ym2_(((z5)iBinder).ym2_.name.hashCode());
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    public static final void ym0_(z5 z52, s5 s52, IBinder iBinder) {
        block8: {
            IBinder[] iBinderArray = z52.ym15_.toArray(new IBinder[0]);
            int n10 = iBinderArray.length;
            for (int i10 = 0; i10 < n10; ++i10) {
                try {
                    if (iBinderArray[i10].isBinderAlive()) continue;
                }
                catch (Exception exception) {
                    break block8;
                }
                z5 z53 = z52;
                s52.ym7_.remove(iBinder);
                z53.ym15_.remove(iBinder);
                ym5_.remove(iBinder);
            }
            return;
        }
    }

    /*
     * Exception decompiling
     */
    public static final void ym0_(IBinder var0, z5 var1_1, Pair var2_2) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Back jump on a try block [egrp 6[TRYBLOCK] [6 : 56->59)] java.lang.Throwable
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

    public static final void ym0_(z5 z52, Intent intent, IBinder object, s5 s52) {
        block4: {
            s5 s53;
            try {
                s53 = s52;
                z52.ym8_ziweiym9_piyanym10_.put(new Intent.FilterComparison(intent), object);
            }
            catch (Exception exception) {}
            object = s53.ym20_;
            if (object == null) break block4;
            object.ym0_((IBinder)z52, intent);
            return;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static final void ym0_(z5 var0, IBinder var1_1) {
        try {
            v0 = var0;
            v1 = v0;
            v2 = v0;
            v0.ym15_.remove(var1_1);
        }
        catch (Exception v3) {
            return;
        }
        {
            v2.ym0_.ym7_.remove(var1_1);
        }
        {
            if (v1.ym15_.isEmpty() == false) return;
            var1_1 = var0.ym0_.ym20_;
            if (var1_1 == null) return;
        }
        {
            if (var1_1.asBinder().isBinderAlive() == false) return;
        }
        {
            var2_2 /* !! */  = var0.ym5_;
            if (var2_2 /* !! */  != null && (var2_2 /* !! */  = (Intent)var2_2 /* !! */ .getFirst()) != null) ** GOTO lbl24
        }
        {
            v4 = new Intent();
            var2_2 /* !! */  = var0.ym2_;
        }
        var3_3 = v5;
        {
            v6 = var2_2 /* !! */ ;
            var2_2 /* !! */  = v6.packageName;
            v5 = new ComponentName((String)var2_2 /* !! */ , v6.name);
            var2_2 /* !! */  = v4.setComponent(var3_3);
lbl24:
            // 2 sources

            var1_1.ym2_((IBinder)var0, (Intent)var2_2 /* !! */ );
            if (var0.ym12_ > 0) return;
            v7 = var1_1;
            v8 = var0;
            v9 = v8;
            v8.ym0_.ym13_djym14_.ym2_(var0.ym2_.name.hashCode());
        }
        {
            v7.ym1_((IBinder)v9);
            return;
        }
    }

    /*
     * Exception decompiling
     */
    public static final void ym0_(IBinder var0, Intent var1_1, IBinder var2_2, IBinder var3_3) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Back jump on a try block [egrp 5[TRYBLOCK] [5 : 67->70)] java.lang.Throwable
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

    public static final ServiceInfo ym0_(ComponentName componentName, PackageManager packageManager) {
        return packageManager.getServiceInfo(componentName, 512);
    }

    public static final List ym0_(Intent intent, PackageManager packageManager) {
        return packageManager.queryBroadcastReceivers(intent, 0);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static final void ym16_(String object) {
        block5: {
            Object object2;
            w3 w32 = ym2_;
            try {
                // empty try
            }
            catch (Throwable throwable) {
                object = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)throwable));
                break block5;
            }
            {
                if (Intrinsics.areEqual((Object)u5.ym8_ziweiym9_piyanym10_, (Object)object)) {
                    return;
                }
                object2 = object;
                w3 w33 = w32;
                u5.ym8_ziweiym9_piyanym10_ = object;
                object = null;
                w32 = null;
                w33.getClass();
            }
            {
                w3.ym2_((String)object2, (String)object, (String)((Object)w32));
                object = Result.constructor-impl((Object)Unit.INSTANCE);
            }
        }
        Result.exceptionOrNull-impl((Object)object);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static final void ym5_(String object, String string, String string2) {
        block7: {
            Throwable throwable2;
            block6: {
                w3 w32 = ym2_;
                try {
                    // empty try
                }
                catch (Throwable throwable2) {
                    break block6;
                }
                if (string == null || string.length() == 0) {
                    string = null;
                }
                if (string2 == null || string2.length() == 0) {
                    string2 = null;
                }
                w32.getClass();
                {
                    w3.ym2_((String)object, string, string2);
                    object = Result.constructor-impl((Object)Unit.INSTANCE);
                    break block7;
                }
            }
            object = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)throwable2));
        }
        Result.exceptionOrNull-impl((Object)object);
    }

    static {
        boolean bl = false;
        if (ym4_.ym23_) {
            ym24_SMym25_.ym0_();
            String string = "android.app.IBinderSession";
            try {
                bl = Class.forName(string, false, IBinder.class.getClassLoader()).isInterface();
            }
            catch (Throwable throwable) {
                bl = false;
            }
        }
        ym12_ = bl;
        ym8_ziweiym9_piyanym10_ = new v3();
        ym15_ = new ConcurrentHashMap();
    }

    public static ServiceInfo ym0_(Intent intent) {
        ResolveInfo resolveInfo = (ResolveInfo)CollectionsKt.firstOrNull((List)q1.ym0_(r5.ym2_.ym2_(intent, null, 0)));
        if (resolveInfo != null) {
            return resolveInfo.serviceInfo;
        }
        if ((intent = (ResolveInfo)b3.ym0_(arg_0 -> w3.ym2_(intent, arg_0))) != null) {
            intent = intent.serviceInfo;
            if (r5.ym12_.containsKey(intent.packageName)) {
                return intent;
            }
        }
        return null;
    }

    public static void ym2_(String string, String string2, String string3) {
        Object[] objectArray = u5.ym2_.ym0_.ym0_();
        int n10 = objectArray.length;
        for (int i10 = 0; i10 < n10; ++i10) {
            Object object = (s5)objectArray[i10];
            if (string2 != null && !Intrinsics.areEqual((Object)((s5)object).ym0_, (Object)string2) || string3 != null && !Intrinsics.areEqual((Object)((s5)object).ym5_, (Object)string3) || (object = ((s5)object).ym20_) == null) continue;
            object.ym6_(string);
        }
        w5.ym0_(string, string2, string3);
    }
}

