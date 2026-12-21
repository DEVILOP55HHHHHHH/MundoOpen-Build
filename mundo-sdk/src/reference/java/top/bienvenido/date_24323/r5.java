/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.ComponentInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.ConditionVariable;
import java.io.File;
import java.io.Serializable;
import java.lang.invoke.LambdaMetafactory;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import top.bienvenido.date_24323.a;
import top.bienvenido.date_24323.b3;
import top.bienvenido.date_24323.b6;
import top.bienvenido.date_24323.c2;
import top.bienvenido.date_24323.c6;
import top.bienvenido.date_24323.e2;
import top.bienvenido.date_24323.f5;
import top.bienvenido.date_24323.g5;
import top.bienvenido.date_24323.h5;
import top.bienvenido.date_24323.i;
import top.bienvenido.date_24323.i5;
import top.bienvenido.date_24323.j5;
import top.bienvenido.date_24323.k;
import top.bienvenido.date_24323.k4;
import top.bienvenido.date_24323.k5;
import top.bienvenido.date_24323.l0;
import top.bienvenido.date_24323.l1;
import top.bienvenido.date_24323.l5;
import top.bienvenido.date_24323.m3;
import top.bienvenido.date_24323.m5;
import top.bienvenido.date_24323.n0;
import top.bienvenido.date_24323.n2;
import top.bienvenido.date_24323.n5;
import top.bienvenido.date_24323.n9;
import top.bienvenido.date_24323.o5;
import top.bienvenido.date_24323.o9;
import top.bienvenido.date_24323.p5;
import top.bienvenido.date_24323.q1;
import top.bienvenido.date_24323.q5;
import top.bienvenido.date_24323.v4;
import top.bienvenido.date_24323.w3;
import top.bienvenido.date_24323.ym62_;
import top.bienvenido.date_24323.ym11_;
import top.bienvenido.date_24323.ym22_;
import top.bienvenido.date_24323.ym4_;
import top.bienvenido.mundo.common.initialize.MNative;

public final class r5
extends n0 {
    public static final r5 ym2_ = new r5();
    public static final ym22_ ym5_ = new ym22_(0);
    public static final ym22_ ym12_ = new ym22_(0);
    public static final ConditionVariable ym8_ziweiym9_piyanym10_ = new ConditionVariable();
    public static final n9 ym15_;

    @Override
    public final boolean ym23_(String string) {
        return ym5_.containsKey(string) || ym12_.containsKey(string);
        {
        }
    }

    @Override
    public final boolean ym12_(String string) {
        return ym5_.containsKey(string);
    }

    @Override
    public final PackageInfo ym5_(String string, int n10) {
        block5: {
            block4: {
                Object object;
                try {
                    object = (e2)ym5_.get(string);
                    if (object == null) break block4;
                }
                catch (Exception exception) {
                    break block5;
                }
                object = ((e2)object).ym5_;
                if (object == null) break block4;
                return n2.ym0_.ym0_((PackageInfo)object, n10);
            }
            return null;
        }
        return null;
    }

    @Override
    public final ApplicationInfo ym2_(String string, int n10) {
        block4: {
            block3: {
                try {
                    e2 e22 = (e2)ym5_.get(string);
                    if (e22 == null) break block3;
                }
                catch (Exception exception) {
                    break block4;
                }
                return e22.ym12_;
            }
            return null;
        }
        return null;
    }

    @Override
    public final ActivityInfo ym2_(ComponentName componentName) {
        return (ActivityInfo)r5.ym15_(componentName);
    }

    @Override
    public final ActivityInfo ym12_(ComponentName componentName) {
        return (ActivityInfo)r5.ym15_(componentName);
    }

    @Override
    public final ServiceInfo ym8_ziweiym9_piyanym10_(ComponentName componentName) {
        return (ServiceInfo)r5.ym15_(componentName);
    }

    @Override
    public final ProviderInfo ym5_(ComponentName componentName) {
        return (ProviderInfo)r5.ym15_(componentName);
    }

    @Override
    public final List ym5_(Intent object, String string, int n10) {
        f5 f52;
        Intent intent = object;
        Object object2 = f52;
        f52 = new f5((Object)g5.ym0_);
        object = h5.ym0_;
        return r5.ym0_(intent, string, n10, (Function2)object2, (Function4)object);
    }

    @Override
    public final List ym0_(Intent object, String string, int n10) {
        l5 l52;
        Intent intent = object;
        Object object2 = l52;
        l52 = new l5((Object)m5.ym0_);
        object = n5.ym0_;
        return r5.ym0_(intent, string, n10, (Function2)object2, (Function4)object);
    }

    @Override
    public final ResolveInfo ym12_(Intent intent, String string, int n10) {
        return (ResolveInfo)CollectionsKt.firstOrNull((List)q1.ym0_(this.ym2_(intent, string, n10)));
    }

    @Override
    public final ResolveInfo ym8_ziweiym9_piyanym10_(Intent intent, String string, int n10) {
        return (ResolveInfo)CollectionsKt.firstOrNull((List)q1.ym0_(this.ym5_(intent, string, n10)));
    }

    @Override
    public final List ym2_(Intent object, String string, int n10) {
        o5 o52;
        Intent intent = object;
        Object object2 = o52;
        o52 = new o5((Object)p5.ym0_);
        object = q5.ym0_;
        return r5.ym0_(intent, string, n10, (Function2)object2, (Function4)object);
    }

    @Override
    public final List ym15_(Intent object, String string, int n10) {
        i5 i52;
        Intent intent = object;
        Object object2 = i52;
        i52 = new i5((Object)j5.ym0_);
        object = k5.ym0_;
        return r5.ym0_(intent, string, n10, (Function2)object2, (Function4)object);
    }

    @Override
    public final ProviderInfo ym20_(String string) {
        try {
            return (ProviderInfo)ym15_.ym0_(string.hashCode());
        }
        catch (Exception exception) {
            return null;
        }
    }

    @Override
    public final String ym27_(String string) {
        return new File(v4.ym0_, string).getAbsolutePath();
    }

    @Override
    public final void ym7_(String string) {
        if (string != null) {
            File file;
            try {
                File file2 = new File(string);
                file = file2;
                file2.mkdirs();
            }
            catch (Exception exception) {}
            v4.ym0_ = file;
            return;
        }
    }

    @Override
    public final int ym37_(String string) {
        block3: {
            try {
                e2 e22 = (e2)ym5_.get(string);
                if (e22 == null) break block3;
            }
            catch (Exception exception) {}
            return e22.ym12_.uid;
        }
        return -1;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public final String[] ym1_(int n10) {
        ArrayList arrayList;
        ArrayList arrayList2 = arrayList;
        arrayList = new ArrayList();
        try {
            for (Map.Entry entry : ym5_.entrySet()) {
                if (((e2)entry.getValue()).ym12_.uid != n10) continue;
                arrayList2.add(entry.getKey());
            }
        }
        catch (Exception exception) {}
        {
            continue;
            return arrayList2.toArray(i.ym12_);
        }
        return arrayList2.toArray(i.ym12_);
    }

    @Override
    public final String ym0_(int n10) {
        block7: {
            Map.Entry entry;
            Iterator iterator = ym5_.entrySet().iterator();
            while (true) {
                if (!iterator.hasNext()) break block7;
                entry = (Map.Entry)iterator.next();
                if (((e2)entry.getValue()).ym12_.uid != n10) continue;
                break;
            }
            try {
                return (String)entry.getKey();
            }
            catch (Exception exception) {}
        }
        return null;
    }

    @Override
    public final String[] ym0_(int[] nArray) {
        if (nArray == null) {
            return null;
        }
        boolean bl = false;
        String[] stringArray = new String[nArray.length];
        int n10 = nArray.length;
        for (int i10 = 0; i10 < n10; ++i10) {
            String string;
            try {
                string = this.ym0_(nArray[i10]);
                if (string == null) continue;
            }
            catch (Exception exception) {}
            stringArray[i10] = string;
            bl = true;
            continue;
        }
        if (bl) {
            return stringArray;
        }
        return null;
    }

    @Override
    public final int ym15_(String string) {
        block8: {
            if (string != null) {
                e2 e22;
                Iterator iterator = ym5_.values().iterator();
                while (true) {
                    if (!iterator.hasNext()) break block8;
                    String string2 = string;
                    e22 = (e2)iterator.next();
                    if (!Intrinsics.areEqual((Object)string2, (Object)e22.ym5_.sharedUserId)) continue;
                    break;
                }
                try {
                    return e22.ym12_.uid;
                }
                catch (Exception exception) {}
            }
        }
        return -1;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public final int ym0_(String object, int n10) {
        Function0 function0;
        boolean bl;
        try {
            Object object2 = MNative.ym0_(62427, null);
            if (object2 == null) return -11;
            bl = Boolean.parseBoolean(object2.toString());
        }
        catch (Throwable throwable) {}
        return -11;
        if (!bl) {
            return -11;
        }
        try {
            Pair pair;
            function0 = () -> r5.ym43_((String)object);
            switch (n10) {
                default: {
                    return -10;
                }
                case 4: {
                    pair = l1.ym0_((File)function0.invoke(), true);
                    break;
                }
                case 3: {
                    pair = l1.ym5_((File)function0.invoke(), true);
                    break;
                }
                case 2: {
                    r5.ym42_((String)object);
                    return 1;
                }
                case 1: {
                    pair = l1.ym0_((File)function0.invoke(), false);
                    break;
                }
                case 0: {
                    pair = l1.ym5_((File)function0.invoke(), false);
                }
            }
            function0 = pair;
            object = (e2)function0.getSecond();
            if (object == null) return ((Number)function0.getFirst()).intValue();
        }
        catch (Exception exception) {
            return -1;
        }
        Object object3 = object;
        e2 e22 = (e2)ym5_.put(((k4)object).ym0_, object);
        ym11_.ym2_.execute(() -> r5.ym0_((e2)object3, e22));
        return ((Number)function0.getFirst()).intValue();
    }

    @Override
    public final void ym20_(String string, String string2) {
        ym11_.ym0_.execute(() -> r5.ym27_(string, string2));
    }

    @Override
    public final void ym5_(String string, String string2) {
        if (string2 != null && string2.length() != 0) {
            r5.ym7_(string, string2);
            return;
        }
        r5.ym16_(string);
    }

    @Override
    public final String[] ym1_(String string) {
        block6: {
            block5: {
                Object object;
                try {
                    object = (e2)ym5_.get(string);
                    if (object != null) break block5;
                }
                catch (Exception exception) {}
                object = (k4)ym12_.get(string);
            }
            if (object == null) break block6;
            if (((k4)object).ym2_.isEmpty()) break block6;
            return ((AbstractCollection)((k4)object).ym2_).toArray(i.ym12_);
        }
        return new String[]{"0"};
    }

    @Override
    public final void ym1_() {
        ym8_ziweiym9_piyanym10_.block(10000L);
    }

    @Override
    public final boolean ym2_(String string) {
        block9: {
            block10: {
                if (string == null) {
                    new Thread(r5::ym6_).start();
                    return true;
                }
                try {}
                catch (Exception exception) {}
                if (!new File(c2.ym2_, string).exists()) break block9;
                r5 r52 = file;
                File file = c2.ym0_(string);
                if (r52.ym0_(file.getAbsolutePath(), 4) >= 0) break block10;
                return false;
            }
            Object object = file;
            k.ym5_((File)object);
            return true;
        }
        return false;
    }

    @Override
    public final void ym2_(int n10) {
        if (n10 == 0) {
            b6.ym0_();
            return;
        }
        b6.ym0_ = new n9(0);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public final boolean ym8_ziweiym9_piyanym10_(String string) {
        int n10;
        try {
            n9 n92 = b6.ym0_;
            n10 = string != null ? string.hashCode() : 0;
        }
        catch (Exception exception) {
            return false;
        }
        {
            if (a.ym0_(n92.ym0_, n92.ym5_, n10) < 0) return false;
            return true;
        }
    }

    @Override
    public final void ym0_(List list) {
        block4: {
            try {
                if (list.isEmpty()) break block4;
            }
            catch (Throwable throwable) {}
            List list2 = list;
            ym11_.ym2_.execute(() -> r5.ym2_(list2));
            return;
        }
    }

    @Override
    public final void ym0_(ComponentName componentName, int n10) {
        block4: {
            try {
                e2 e22 = (e2)ym5_.get(componentName.getPackageName());
                if (e22 == null) break block4;
            }
            catch (Exception exception) {}
            e2 e23 = e22;
            ComponentName componentName2 = componentName;
            ym11_.ym2_.execute(() -> r5.ym0_(e23, componentName2, n10));
            return;
        }
    }

    @Override
    public final int ym0_(ComponentName componentName) {
        block3: {
            try {
                e2 e22 = (e2)ym5_.get(componentName.getPackageName());
                if (e22 != null) break block3;
                return -1;
            }
            catch (Exception exception) {
                return 0;
            }
        }
        return e22.ym1_.ym0_(componentName.getClassName());
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public final ArrayList ym5_(int n10) {
        ArrayList arrayList;
        ArrayList arrayList2 = arrayList;
        Object object = ym5_;
        arrayList = new ArrayList(((ym22_)object).ym5_);
        try {
            object = ((AbstractMap)object).values().iterator();
        }
        catch (Exception exception) {}
        return arrayList2;
        while (object.hasNext()) {
            arrayList2.add(n2.ym0_.ym0_(((e2)object.next()).ym5_, n10));
        }
        return arrayList2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public final ArrayList ym8_ziweiym9_piyanym10_(int n10) {
        ArrayList arrayList;
        ArrayList arrayList2 = arrayList;
        Object object = ym5_;
        arrayList = new ArrayList(((ym22_)object).ym5_);
        try {
            object = ((AbstractMap)object).values().iterator();
        }
        catch (Exception exception) {}
        return arrayList2;
        while (object.hasNext()) {
            arrayList2.add(((e2)object.next()).ym12_);
        }
        return arrayList2;
    }

    /*
     * Exception decompiling
     */
    @Override
    public final ArrayList ym18_5ym19_(String var1_1, String var2_2) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Back jump on a try block [egrp 8[TRYBLOCK] [8 : 109->113)] java.lang.Exception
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
    public final ArrayList ym2_() {
        ArrayList arrayList;
        ArrayList arrayList2 = arrayList;
        ym22_ ym22_2 = ym5_;
        ym22_ ym22_3 = ym12_;
        try {
            new ArrayList(ym22_2.ym5_ + ym22_3.ym5_).addAll(ym22_2.keySet());
        }
        catch (Exception exception) {
            return arrayList2;
        }
        arrayList2.addAll(ym22_3.keySet());
        return arrayList2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static final void ym0_(String object, e2 e22) {
        block6: {
            e2 e23;
            try {
                e23 = e22;
            }
            catch (Exception exception) {}
            // empty try
            k.ym5_(new File(c2.ym2_, (String)object));
            if (e23 == null) break block6;
            object = ym2_;
            PackageInfo packageInfo = e22.ym5_;
            object.getClass();
            r5.ym2_(packageInfo);
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static final void ym38_3ym39_(String string) {
        block6: {
            String string2;
            NotificationManager notificationManager;
            ym2_.getClass();
            try {
                if (!ym4_.ym8_ziweiym9_piyanym10_) break block6;
                notificationManager = (NotificationManager)b3.ym0_.getSystemService(NotificationManager.class);
                String string3 = ym62_.ym0_(string);
                Iterator iterator = notificationManager.getNotificationChannels().iterator();
                while (iterator.hasNext()) {
                    string2 = ((NotificationChannel)iterator.next()).getId();
                    if (!StringsKt.startsWith$default((String)string2, (String)string3, (boolean)false, (int)2, null)) continue;
                }
                break block6;
            }
            catch (Exception exception) {}
            {
                try {
                    notificationManager.deleteNotificationChannel(string2);
                }
                catch (Exception exception) {}
                continue;
                break;
            }
        }
        k.ym5_(new File(v4.ym0_, string));
    }

    public static final void ym40_tmym41_(String string) {
        try {
            c6.ym0_(string, null);
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    public static final void ym23_(String string, String string2) {
        try {
            w3.ym2_.ym12_(string, string2);
            c6.ym0_(string, string2);
            return;
        }
        catch (Exception exception) {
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
    public static final void ym13_djym14_(String var0, String var1_1) {
        try {
            r5.ym2_.getClass();
        }
        catch (Exception v0) {
            return;
        }
        {
            var2_2 /* !! */  = (e2)r5.ym5_.get(var0);
            if (var2_2 /* !! */  != null) ** GOTO lbl9
        }
        {
            var2_2 /* !! */  = (k4)r5.ym12_.get(var0);
lbl9:
            // 2 sources

            if (var2_2 /* !! */  == null) ** GOTO lbl-1000
            var2_2 /* !! */ .ym2_.remove(var1_1);
        }
lbl-1000:
        // 2 sources

        {
            v1 = var0;
            v2 = var1_1;
        }
        {
            ym11_.ym2_.execute((Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, ym23_(java.lang.String java.lang.String ), ()V)((String)v1, (String)v2));
            return;
        }
    }

    public static final void ym18_5ym19_() {
        try {
            v4.ym0_();
            ym2_.getClass();
        }
        catch (Throwable throwable) {
            ym8_ziweiym9_piyanym10_.open();
            return;
        }
        r5.ym7_();
        ym8_ziweiym9_piyanym10_.open();
    }

    public static final PackageInfo ym0_(String string, PackageManager packageManager) {
        return packageManager.getPackageInfo(string, 512);
    }

    public static final void ym44_(String string) {
        if (!ym2_.ym2_(string)) {
            r5.ym16_(string);
            return;
        }
    }

    public static final void ym0_(e2 object) {
        e2 e22 = object;
        try {
            n2.ym0_(e22, 0);
            object = ym2_;
        }
        catch (Throwable throwable) {
            return;
        }
        PackageInfo packageInfo = e22.ym5_;
        object.getClass();
        r5.ym0_(packageInfo);
        e22.ym1_.ym0_();
    }

    public static final File ym43_(String object) {
        Class<?> clazz;
        try {
            clazz = (Class<?>)MNative.ym0_(62431, (Serializable)((Object)"f221ad5694a99ff2cfd2518512661c60"));
        }
        catch (Throwable throwable) {
            clazz = null;
        }
        if (clazz != null) {
            Class<?> clazz2 = clazz;
            clazz = object.getClass();
            object = (File)clazz2.getConstructor(clazz).newInstance(object);
            if (object != null) {
                return object;
            }
        }
        throw new UnsupportedOperationException();
    }

    public static final void ym0_(e2 object, e2 e22) {
        e2 e23;
        int n10 = e22 != null ? 2 : 1;
        try {
            e2 e24 = object;
            e23 = e24;
            n2.ym0_(e24, n10);
            object = ym2_;
        }
        catch (Exception exception) {
            return;
        }
        PackageInfo packageInfo = e23.ym5_;
        object.getClass();
        r5.ym0_(packageInfo);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static final void ym27_(String var0, String var1_1) {
        try {
            r5.ym2_.getClass();
        }
        catch (Exception v0) {
            return;
        }
        {
            var2_2 /* !! */  = (e2)r5.ym5_.get(var0);
            if (var2_2 /* !! */  != null) ** GOTO lbl9
        }
        {
            var2_2 /* !! */  = (k4)r5.ym12_.get(var0);
lbl9:
            // 2 sources

            if (var2_2 /* !! */  == null) ** GOTO lbl-1000
            var2_2 /* !! */ .ym2_.add(var1_1);
        }
        ** GOTO lbl25
lbl-1000:
        // 1 sources

        {
            v1 = r5.ym12_;
            v2 = var0;
        }
        var2_2 /* !! */  = v3;
        {
            v4 = var0;
        }
        var3_3 = v5;
        {
            v5 = new o9(var1_1);
            v3 = new k4(v4, var3_3);
            v1.put(v2, var2_2 /* !! */ );
        }
        {
            m3.ym2_.getClass();
        }
        {
            m3.ym18_5ym19_();
lbl25:
            // 2 sources

            var0 = q1.ym0_(c6.ym0_, new String[]{var0, var1_1});
        }
        {
            if (var0.mkdirs() == false) return;
            k.ym0_((File)var0);
            return;
        }
    }

    public static final void ym6_() {
        ConditionVariable conditionVariable;
        try {
            ConditionVariable conditionVariable2 = ym8_ziweiym9_piyanym10_;
            conditionVariable = conditionVariable2;
            conditionVariable2.close();
            ym5_.clear();
            ym12_.clear();
            n9 n92 = ym15_;
            n92.ym5_ = 0;
            n92.ym0_ = i.ym0_;
            n92.ym2_ = i.ym5_;
            ym2_.getClass();
        }
        catch (Throwable throwable) {
            ym8_ziweiym9_piyanym10_.open();
            return;
        }
        r5.ym7_();
        conditionVariable.open();
    }

    public static final void ym2_(List object) {
        object = object.iterator();
        while (object.hasNext()) {
            e2 e22;
            PackageManager.ComponentEnabledSetting componentEnabledSetting = (PackageManager.ComponentEnabledSetting)object.next();
            ComponentName componentName = componentEnabledSetting.getComponentName();
            if (componentName == null || (e22 = (e2)ym5_.get(componentName.getPackageName())) == null) continue;
            e2 e23 = e22;
            int n10 = componentEnabledSetting.getEnabledState();
            e23.ym1_.ym0_(componentName.getClassName(), n10);
            e23.ym1_.ym2_();
        }
    }

    public static final void ym0_(e2 e22, ComponentName componentName, int n10) {
        e2 e23 = e22;
        e23.ym1_.ym0_(componentName.getClassName(), n10);
        e23.ym1_.ym2_();
    }

    static {
        new Thread(r5::ym18_5ym19_).start();
        ym15_ = new n9(0);
    }

    public static void ym42_(String string) {
        ym11_.ym2_.execute(() -> r5.ym0_(string, (e2)ym5_.remove(string)));
    }

    public static void ym16_(String string) {
        String string2;
        try {
            String string3 = string;
            string2 = string3;
            r5.ym42_(string3);
        }
        catch (Exception exception) {
            return;
        }
        Runnable runnable = () -> r5.ym38_3ym39_(string2);
        ExecutorService executorService = ym11_.ym2_;
        executorService.execute(runnable);
        executorService.execute(() -> r5.ym40_tmym41_(string));
        k4 cfr_ignored_0 = (k4)ym12_.remove(string);
        m3.ym2_.getClass();
        m3.ym18_5ym19_();
    }

    public static void ym7_(String string, String string2) {
        ym11_.ym0_.execute(() -> r5.ym13_djym14_(string, string2));
    }

    /*
     * Exception decompiling
     */
    public static void ym13_djym14_() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Back jump on a try block [egrp 16[TRYBLOCK] [16 : 147->151)] java.lang.Exception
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
     * Exception decompiling
     */
    public static void ym7_() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Back jump on a try block [egrp 7[TRYBLOCK] [7 : 83->88)] java.lang.Exception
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

    public static ComponentInfo ym15_(ComponentName object) {
        block5: {
            block4: {
                e2 e22;
                try {
                    e22 = (e2)ym5_.get(object.getPackageName());
                    if (e22 == null) break block4;
                }
                catch (Exception exception) {}
                ComponentName componentName = object;
                object = e22.ym15_;
                return (ComponentInfo)object.ym0_.ym0_(componentName.getClassName().hashCode());
                break block5;
            }
            return null;
        }
        return null;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static List ym0_(Intent intent, String string, int n10, Function2 object, Function4 function4) {
        Object object2;
        ArrayList<String> arrayList;
        block15: {
            block16: {
                block14: {
                    ArrayList<String> arrayList2;
                    arrayList = arrayList2;
                    arrayList2 = new ArrayList<String>();
                    try {
                        object2 = intent.getComponent();
                        if (object2 != null) break block14;
                        object2 = intent.getSelector();
                        object2 = object2 != null ? object2.getComponent() : null;
                    }
                    catch (Exception exception) {
                        return arrayList;
                    }
                }
                if (object2 != null) {
                    ResolveInfo resolveInfo;
                    ComponentName componentName = object2;
                    ym2_.getClass();
                    intent = r5.ym15_(componentName);
                    if (intent == null) return arrayList;
                    ArrayList<String> arrayList3 = arrayList;
                    ArrayList<String> arrayList4 = arrayList3;
                    ArrayList<String> arrayList5 = arrayList3;
                    Object object3 = object;
                    string = resolveInfo;
                    resolveInfo = new ResolveInfo();
                    object3.invoke((Object)string, (Object)intent);
                    arrayList4.add(string);
                    return arrayList5;
                }
                object = intent.getPackage();
                if (object == null) break block15;
                object = (e2)ym5_.get(object);
                if (object != null) break block16;
                return arrayList;
            }
            l0 l02 = ((e2)object).ym8_ziweiym9_piyanym10_;
            object = n10;
            return (List)function4.invoke((Object)l02, (Object)intent, (Object)string, object);
        }
        object = ym5_.values().iterator();
        while (object.hasNext()) {
            object2 = ((e2)object.next()).ym8_ziweiym9_piyanym10_;
            Integer n11 = n10;
            arrayList.addAll((Collection)function4.invoke(object2, (Object)intent, (Object)string, (Object)n11));
        }
        return arrayList;
    }

    /*
     * Exception decompiling
     */
    public static void ym0_(PackageInfo var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Back jump on a try block [egrp 13[TRYBLOCK] [13 : 126->130)] java.lang.Exception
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
     * Exception decompiling
     */
    public static void ym2_(PackageInfo var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Back jump on a try block [egrp 12[TRYBLOCK] [12 : 111->115)] java.lang.Exception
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
}

