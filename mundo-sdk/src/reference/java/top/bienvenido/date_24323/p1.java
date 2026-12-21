/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.content.pm.ComponentInfo;
import android.os.Parcel;
import java.io.File;
import java.util.Arrays;
import kotlin.io.FilesKt;
import top.bienvenido.date_24323.a;
import top.bienvenido.date_24323.c2;
import top.bienvenido.date_24323.e2;
import top.bienvenido.date_24323.i;
import top.bienvenido.date_24323.q1;
import top.bienvenido.date_24323.ym60_sksym61_;

public final class p1 {
    public final e2 ym0_;
    public final ym60_sksym61_ ym2_;

    public p1(e2 e22) {
        ym60_sksym61_ ym60_sksym61_2;
        ((p1)((Object)ym60_sksym61_3)).ym0_ = e22;
        ym60_sksym61_ ym60_sksym61_3 = ym60_sksym61_2;
        ym60_sksym61_2 = new ym60_sksym61_();
        v1.ym2_ = ym60_sksym61_3;
    }

    /*
     * Exception decompiling
     */
    public final void ym0_() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Back jump on a try block [egrp 16[TRYBLOCK] [16 : 177->187)] java.lang.Exception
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

    public final void ym2_() {
        int n10;
        ym60_sksym61_ ym60_sksym61_2;
        p1 p12;
        p1 p13;
        try {
            p1 p14 = this;
            p13 = p14;
            p12 = p14;
            ym60_sksym61_ ym60_sksym61_3 = p14.ym2_;
            ym60_sksym61_2 = ym60_sksym61_3;
            n10 = ym60_sksym61_3.ym5_;
        }
        catch (Exception exception) {
            return;
        }
        Object object = Arrays.copyOf(ym60_sksym61_2.ym0_, n10);
        int[] nArray = Arrays.copyOf(p12.ym2_.ym2_, n10);
        Parcel parcel = Parcel.obtain();
        parcel.writeInt(n10);
        parcel.writeIntArray(object);
        parcel.writeIntArray(nArray);
        byte[] byArray = parcel.marshall();
        parcel.recycle();
        object = p13.ym0_.ym0_;
        FilesKt.writeBytes((File)q1.ym0_(c2.ym2_, new String[]{object, "components.bin"}), (byte[])byArray);
    }

    public final int ym0_(String string) {
        int n10;
        block5: {
            String string2;
            try {
                string2 = string;
                ym60_sksym61_ ym60_sksym61_2 = ((p1)((Object)ym60_sksym61_2)).ym2_;
            }
            catch (Exception exception) {
                return 0;
            }
            n10 = string2.hashCode();
            int n11 = 0;
            n10 = a.ym0_(ym60_sksym61_2.ym0_, ym60_sksym61_2.ym5_, n10);
            if (n10 >= 0) break block5;
            return n11;
        }
        return ym60_sksym61_2.ym2_[n10];
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void ym0_(String var1_2, int var2_4) {
        block13: {
            block12: {
                try {
                    var3_5 = (ComponentInfo)this.ym0_.ym15_.ym0_.ym0_(var1_2.hashCode());
                    if (var3_5 == null) {
                        return;
                    }
                    this = this.ym2_;
                    if (var2_4 != 0) break block12;
                    var1_3 = var1_2.hashCode();
                    if ((var1_3 = a.ym0_(this.ym0_, this.ym5_, var1_3)) < 0) ** GOTO lbl30
                    v0 = this;
                    v1 = v0;
                    v2 = v0;
                    v3 = v0;
                    var4_6 = v0.ym0_;
                    var5_7 = var1_3 + 1;
                }
                catch (Exception v4) {
                    return;
                }
                var6_8 = this.ym5_ - var5_7;
                System.arraycopy(v0.ym0_, var5_7, var4_6, var1_3, var6_8);
                var4_6 = v1.ym2_;
                v5 = var5_7;
                var5_7 = this.ym5_ - var5_7;
                System.arraycopy(v1.ym2_, v5, var4_6, var1_3, var5_7);
                v6 = v2.ym5_;
                v3.ym5_ = v6 - 1;
lbl30:
                // 2 sources

                if (this.ym5_ != 0) break block13;
                v7 = this;
                v8 = v7;
                v9 = v7;
                v7.ym5_ = 0;
                this = i.ym0_;
                v9.ym0_ = i.ym0_;
                v8.ym2_ = (int[])this;
            }
            this.ym0_(var1_2.hashCode(), var2_4);
        }
        var0_1 = var2_4 != 2 && var2_4 != 3;
        var3_5.enabled = var0_1;
    }
}

