/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.os.IBinder;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import top.bienvenido.date_24323.l6;
import top.bienvenido.date_24323.s0;
import top.bienvenido.date_24323.u2;

public final class s3
implements Function2 {
    public final /* synthetic */ u2 ym0_;
    public final /* synthetic */ u2 ym2_;
    public final /* synthetic */ u2 ym5_;

    public s3(u2 u22, u2 u23, u2 u24) {
        this.ym0_ = u22;
        this.ym2_ = u23;
        this.ym5_ = u24;
    }

    public static final Unit ym0_(IBinder iBinder, IBinder iBinder2, s0 s02) {
        s02.ym0_(iBinder, iBinder2);
        return Unit.INSTANCE;
    }

    public static final void ym0_(IBinder iBinder, IBinder iBinder2) {
        l6.ym8_ziweiym9_piyanym10_.ym0_(arg_0 -> s3.ym0_(iBinder, iBinder2, arg_0));
    }

    /*
     * Exception decompiling
     */
    public final void ym0_(Object var1_1, IBinder var2_2) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Back jump on a try block [egrp 7[TRYBLOCK] [7 : 102->141)] java.lang.Exception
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

