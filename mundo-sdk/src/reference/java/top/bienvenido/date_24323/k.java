/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.system.Os;
import java.io.File;
import java.nio.file.Files;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import top.bienvenido.date_24323.ym4_;

public final class k {
    public static final Function1 ym0_ = ym4_.ym8_ziweiym9_piyanym10_ ? k::ym12_ : k::ym8_ziweiym9_piyanym10_;

    public static boolean ym0_(String string, String string2) {
        try {
            Os.symlink((String)string, (String)string2);
            return true;
        }
        catch (Exception exception) {
            return false;
        }
    }

    public static final boolean ym12_(File file) {
        if (Files.isSymbolicLink(file.toPath())) {
            return file.delete();
        }
        return k.ym5_(file);
    }

    public static final boolean ym8_ziweiym9_piyanym10_(File file) {
        if (Intrinsics.areEqual((Object)file.getCanonicalPath(), (Object)file.getAbsolutePath())) {
            return k.ym5_(file);
        }
        return file.delete() || k.ym5_(file.getCanonicalFile());
        {
        }
    }

    public static void ym0_(File file) {
        try {
            Os.chmod((String)file.getAbsolutePath(), (int)493);
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    /*
     * Exception decompiling
     */
    public static void ym2_(File var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Back jump on a try block [egrp 7[TRYBLOCK] [7 : 59->66)] java.lang.Exception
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
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    public static boolean ym5_(File var0) {
        try {
            if (!var0.exists()) {
                return true;
            }
            if (!var0.isDirectory()) {
                return var0.delete();
            }
            var1_1 = var0.listFiles();
            if (var1_1 == null) return var0.delete();
            if (var1_1.length == 0) return var0.delete();
            var2_2 = 0;
            var3_3 = var1_1.length;
        }
        catch (Exception v0) {
            return false;
        }
        while (var2_2 < var3_3) {
            block12: {
                var4_4 = var1_1[var2_2];
                {
                    if (!var4_4.isFile()) ** GOTO lbl-1000
                    if (var4_4.delete()) break block12;
                    "Delete file " + var4_4 + " failed.";
                }
                return false;
lbl-1000:
                // 1 sources

                {
                    if (!var4_4.isDirectory()) ** GOTO lbl-1000
                    if (((Boolean)k.ym0_.invoke((Object)var4_4)).booleanValue()) break block12;
                    "Delete directory " + var4_4 + " failed.";
                }
                return false;
lbl-1000:
                // 1 sources

                {
                    v1 = var4_4;
                    v2 = v1;
                    "File " + v1 + " is not file, wtf?";
                }
                {
                    v2.delete();
                }
            }
            ++var2_2;
        }
        return var0.delete();
    }
}

