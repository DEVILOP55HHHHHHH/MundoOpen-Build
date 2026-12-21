/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.content.ContentProvider;
import android.content.Intent;
import android.net.Uri;
import android.os.Parcelable;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import top.bienvenido.date_24323.b3;
import top.bienvenido.date_24323.f4;
import top.bienvenido.date_24323.h6;
import top.bienvenido.date_24323.p2;
import top.bienvenido.date_24323.ym24_SMym25_;

public abstract class r8 {
    public static final String ym0_ = b3.ym2_ + ".provider.stub";
    public static final p2 ym2_ = new p2("mLocalProvider");

    public static Pair ym0_(Uri uri) {
        Object object;
        block14: {
            Object object2;
            block13: {
                block12: {
                    Uri uri2;
                    try {
                        uri2 = uri;
                        object = "content://" + (ym0_ + f4.ym1_) + "/";
                    }
                    catch (Exception exception) {
                        return null;
                    }
                    if (StringsKt.startsWith$default((String)uri2.toString(), (String)object, (boolean)false, (int)2, null)) break block12;
                    return null;
                }
                uri = Uri.parse((String)("content://" + uri.toString().substring(((String)object).length())));
                object = ym2_;
                object2 = h6.ym2_;
                String string = uri.getAuthority();
                Map map = h6.ym48_;
                object2.getClass();
                Constructor constructor = h6.ym47_;
                object2 = b3.ym12_;
                object2 = map.get(constructor.newInstance(string, object2));
                if (object2 != null) break block13;
                return null;
            }
            object = (ContentProvider)((p2)object).ym2_.ym0_(object2);
            if (object != null) break block14;
            return null;
        }
        return TuplesKt.to((Object)uri, (Object)object);
    }

    /*
     * Exception decompiling
     */
    public static Intent ym0_(Intent var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Back jump on a try block [egrp 3[TRYBLOCK] [3 : 35->41)] java.lang.Exception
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
    public static String ym0_(String string) {
        block7: {
            Map map;
            try {
                map = h6.ym48_;
                h6.ym2_.getClass();
            }
            catch (Exception exception) {
                return null;
            }
            Integer n10 = b3.ym12_;
            n10 = map.get(h6.ym47_.newInstance(string, n10));
            if (n10 == null) break block7;
            if (r8.ym2_.ym2_.ym0_(n10) == null) break block7;
            return ym0_ + f4.ym1_;
        }
        string = ym24_SMym25_.ym0_(string);
        if (string.getFirst() != null) {
            return (String)string.getSecond();
        }
        if (string.getThird() == null) return null;
        return ym0_ + f4.ym1_;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static Uri ym2_(Uri uri) {
        String string;
        block7: {
            try {
                if (!Intrinsics.areEqual((Object)uri.getScheme(), (Object)"content")) {
                    if (!Intrinsics.areEqual((Object)uri.getScheme(), (Object)"package")) return uri;
                    if (!Intrinsics.areEqual((Object)uri.getSchemeSpecificPart(), (Object)f4.ym2_)) return uri;
                    return Uri.fromParts((String)"package", (String)b3.ym2_, null);
                }
                string = uri.getAuthority();
                if (string == null) {
                    return uri;
                }
                string = r8.ym0_(string);
                if (string != null) break block7;
                return uri;
            }
            catch (Exception exception) {
                return uri;
            }
        }
        return Uri.parse((String)("content://" + string + "/" + uri.toString().substring(10)));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void ym0_(Intent intent, String string) {
        ArrayList<Uri> arrayList;
        Object object;
        block8: {
            try {
                object = intent.getExtras();
                if (object == null) return;
                object = object.get(string);
                if (!(object instanceof Uri)) break block8;
                intent.putExtra(string, (Parcelable)r8.ym2_((Uri)object));
            }
            catch (Exception exception) {
                return;
            }
            return;
        }
        if (!(object instanceof ArrayList)) return;
        Object object2 = object;
        ArrayList<Uri> arrayList2 = arrayList;
        arrayList = new ArrayList<Uri>(((ArrayList)object).size());
        object = ((ArrayList)object2).iterator();
        while (object.hasNext()) {
            arrayList2.add(r8.ym2_((Uri)object.next()));
        }
        {
            if (arrayList2.isEmpty()) return;
            intent.putExtra(string, arrayList2);
        }
    }
}

