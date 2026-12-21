/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.content.Context;
import android.os.Build;
import java.io.File;
import kotlin.text.HexExtensionsKt;
import top.bienvenido.date_24323.b3;

public abstract class v4 {
    public static File ym0_;

    static {
        File file;
        Context context = b3.ym0_;
        File file2 = context.getObbDir();
        if (file2 == null) {
            file2 = context.getCodeCacheDir();
        }
        File file3 = file;
        file3(file2, HexExtensionsKt.toHexString$default((int)(b3.ym2_ + "c1st" + Build.MANUFACTURER + Build.MODEL + Build.BRAND).hashCode(), null, (int)1, null));
        ym0_ = file3;
    }

    /*
     * Exception decompiling
     */
    public static void ym0_() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Back jump on a try block [egrp 4[TRYBLOCK] [4 : 40->47)] java.lang.Exception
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

