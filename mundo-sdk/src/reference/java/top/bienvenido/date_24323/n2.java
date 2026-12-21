/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.content.pm.ApplicationInfo;
import android.content.pm.ComponentInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageParser;
import android.content.pm.SharedLibraryInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;
import top.bienvenido.date_24323.ca;
import top.bienvenido.date_24323.e2;
import top.bienvenido.date_24323.f9;
import top.bienvenido.date_24323.o1;
import top.bienvenido.date_24323.p2;
import top.bienvenido.date_24323.ym4_;

public final class n2 {
    public static final n2 ym0_ = new n2();

    /*
     * Exception decompiling
     */
    public static void ym0_(e2 var0, int var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Back jump on a try block [egrp 39[TRYBLOCK] [39 : 606->611)] java.lang.Throwable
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

    public static void ym0_(ApplicationInfo applicationInfo) {
        if (ym4_.ym1_) {
            String[] stringArray;
            if (ym4_.ym20_) {
                String[] stringArray2 = new String[2];
                stringArray = stringArray2;
                stringArray2[0] = "/system/framework/org.apache.http.legacy.jar";
                stringArray2[1] = "/system/framework/android.test.base.jar";
            } else {
                String[] stringArray3 = new String[1];
                stringArray = stringArray3;
                stringArray3[0] = "/system/framework/org.apache.http.legacy.jar";
            }
            p2 p22 = f9.ym0_;
            List list = (List)p22.ym2_.ym0_(applicationInfo);
            if (list == null) {
                ArrayList arrayList;
                list = arrayList;
                arrayList = new ArrayList(stringArray.length);
                p22.ym2_.ym0_((Object)applicationInfo, (Object)list);
            }
            for (String string : stringArray) {
                SharedLibraryInfo sharedLibraryInfo = (SharedLibraryInfo)ca.ym0_.allocateInstance(SharedLibraryInfo.class);
                f9.ym1_.ym2_.ym0_((Object)sharedLibraryInfo, (Object)string);
                list.add(sharedLibraryInfo);
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void ym0_(ApplicationInfo applicationInfo, ApplicationInfo object) {
        String string;
        Object object2;
        block10: {
            block8: {
                block9: {
                    try {
                        object2 = object.dataDir;
                        applicationInfo.dataDir = object2;
                        if (ym4_.ym5_) {
                            applicationInfo.deviceProtectedDataDir = object2;
                            f9.ym20_.ym0_((Object)applicationInfo, object2);
                        }
                        if (ym4_.ym8_ziweiym9_piyanym10_) {
                            applicationInfo.splitNames = object.splitNames;
                        }
                        if (ym4_.ym15_ && (applicationInfo.flags & 0x8000000) != 0) {
                            object2 = 0;
                            f9.ym15_.ym2_.ym0_((Object)applicationInfo, object2);
                        }
                        applicationInfo.sharedLibraryFiles = object.sharedLibraryFiles;
                        n2.ym0_(applicationInfo);
                        object2 = object.processName;
                        if (object2 == null) break block8;
                    }
                    catch (Exception exception) {
                        return;
                    }
                    if (((String)object2).length() != 0) break block9;
                    break block8;
                }
                string = object.processName;
                break block10;
            }
            string = applicationInfo.packageName;
        }
        object2 = string;
        Object object3 = object;
        Object object4 = object;
        applicationInfo.processName = object2;
        applicationInfo.nativeLibraryDir = object.nativeLibraryDir;
        applicationInfo.sourceDir = object.sourceDir;
        applicationInfo.publicSourceDir = object.publicSourceDir;
        p2 p22 = f9.ym2_;
        object2 = p22.ym2_.ym0_(object);
        p22.ym2_.ym0_((Object)applicationInfo, object2);
        p2 p23 = f9.ym5_;
        object2 = p23.ym2_.ym0_(object);
        p23.ym2_.ym0_((Object)applicationInfo, object2);
        p2 p24 = f9.ym12_;
        object = p24.ym2_.ym0_(object);
        p24.ym2_.ym0_((Object)applicationInfo, object);
        applicationInfo.splitSourceDirs = object4.splitSourceDirs;
        applicationInfo.splitPublicSourceDirs = object3.splitPublicSourceDirs;
    }

    public static int ym0_(String string) {
        int n10 = string.length();
        int n11 = 0;
        int n12 = 0;
        while (n12 < n10) {
            int n13 = n12++;
            n11 *= 31;
            n11 = n13 * 31 + n11;
            n11 = string.charAt(n13) * 31 + n11;
        }
        return Math.abs(n11);
    }

    public static void ym0_(ComponentInfo componentInfo, ApplicationInfo applicationInfo) {
        String string;
        if (componentInfo.packageName == null) {
            componentInfo.packageName = applicationInfo.packageName;
        }
        if ((string = componentInfo.processName) == null || string.length() == 0) {
            string = applicationInfo.processName;
            if (string == null || string.length() == 0) {
                string = applicationInfo.packageName;
            }
            componentInfo.processName = string;
        }
        componentInfo.applicationInfo = applicationInfo;
        string = componentInfo.name;
        if (string != null && StringsKt.startsWith$default((CharSequence)string, (char)'.', (boolean)false, (int)2, null)) {
            componentInfo.name = applicationInfo.packageName + componentInfo.name;
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static ComponentInfo[] ym0_(ArrayList iterator, o1 o12, ApplicationInfo applicationInfo, Function1 function1, Function1 function12) {
        ArrayList<ComponentInfo> arrayList;
        if (iterator.isEmpty()) {
            return null;
        }
        ArrayList<ComponentInfo> arrayList2 = arrayList;
        arrayList = new ArrayList<ComponentInfo>(iterator.size());
        try {
            iterator = iterator.iterator();
            while (iterator.hasNext()) {
                Object object = (PackageParser.Component)iterator.next();
                ComponentInfo componentInfo = (ComponentInfo)function1.invoke(object);
                n2.ym0_(componentInfo, applicationInfo);
                componentInfo.metaData = ((PackageParser.Component)object).metaData;
                object = componentInfo.name;
                o12.ym0_.ym0_(((String)object).hashCode(), componentInfo);
                arrayList2.add(componentInfo);
            }
        }
        catch (Exception exception) {}
        {
            continue;
            return (ComponentInfo[])function12.invoke(arrayList2);
        }
        return (ComponentInfo[])function12.invoke(arrayList2);
    }

    public final PackageInfo ym0_(PackageInfo packageInfo, int n10) {
        long l10;
        PackageInfo packageInfo2;
        n2 n22 = packageInfo2;
        packageInfo2 = new PackageInfo();
        ((PackageInfo)n22).lastUpdateTime = l10 = packageInfo.lastUpdateTime;
        ((PackageInfo)n22).firstInstallTime = l10 = packageInfo.firstInstallTime;
        ((PackageInfo)n22).reqFeatures = packageInfo.reqFeatures;
        ((PackageInfo)n22).featureGroups = packageInfo.featureGroups;
        ((PackageInfo)n22).packageName = packageInfo.packageName;
        ((PackageInfo)n22).splitNames = packageInfo.splitNames;
        ((PackageInfo)n22).versionName = packageInfo.versionName;
        ((PackageInfo)n22).sharedUserId = packageInfo.sharedUserId;
        ((PackageInfo)n22).applicationInfo = packageInfo.applicationInfo;
        ((PackageInfo)n22).sharedUserLabel = packageInfo.sharedUserLabel;
        ((PackageInfo)n22).installLocation = packageInfo.installLocation;
        if (ym4_.ym0_) {
            ((PackageInfo)n22).baseRevisionCode = packageInfo.baseRevisionCode;
            ((PackageInfo)n22).splitRevisionCodes = packageInfo.splitRevisionCodes;
        }
        if (ym4_.ym15_) {
            l10 = packageInfo.getLongVersionCode();
            n22.setLongVersionCode(l10);
            if ((n10 & 0x8000000) != 0) {
                ((PackageInfo)n22).signingInfo = packageInfo.signingInfo;
            }
        } else {
            ((PackageInfo)n22).versionCode = packageInfo.versionCode;
        }
        if (ym4_.ym18_5ym19_) {
            ((PackageInfo)n22).attributions = packageInfo.attributions;
        }
        if ((n10 & 1) != 0) {
            ((PackageInfo)n22).activities = packageInfo.activities;
        }
        if ((n10 & 2) != 0) {
            ((PackageInfo)n22).receivers = packageInfo.receivers;
        }
        if ((n10 & 8) != 0) {
            ((PackageInfo)n22).providers = packageInfo.providers;
        }
        if ((n10 & 4) != 0) {
            ((PackageInfo)n22).services = packageInfo.services;
        }
        if ((n10 & 0x1000) != 0) {
            ((PackageInfo)n22).permissions = packageInfo.permissions;
            ((PackageInfo)n22).requestedPermissions = packageInfo.requestedPermissions;
            ((PackageInfo)n22).requestedPermissionsFlags = packageInfo.requestedPermissionsFlags;
        }
        if ((n10 & 0x4000) != 0) {
            ((PackageInfo)n22).configPreferences = packageInfo.configPreferences;
        }
        if ((n10 & 0x10) != 0) {
            ((PackageInfo)n22).instrumentation = packageInfo.instrumentation;
        }
        if ((n10 & 0x100) != 0) {
            ((PackageInfo)n22).gids = packageInfo.gids;
        }
        if ((n10 & 0x40) != 0) {
            ((PackageInfo)n22).signatures = packageInfo.signatures;
            return n22;
        }
        return n22;
    }
}

