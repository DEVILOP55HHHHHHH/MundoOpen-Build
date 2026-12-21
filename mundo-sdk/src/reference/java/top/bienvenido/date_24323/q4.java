/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.net.Uri;
import android.os.IBinder;
import top.bienvenido.date_24323.h0;
import top.bienvenido.date_24323.x6;

public final class q4
extends h0 {
    public static final q4 ym2_ = new q4();
    public static final x6 ym5_ = new x6("");

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    @Override
    public final void ym2_(Uri uri, IBinder iBinder, boolean bl) {
        if (iBinder == null) return;
        if (uri == null) {
            return;
        }
        x6 x62 = ym5_;
        {
            catch (Exception exception) {
                return;
            }
        }
        x62.ym0_(uri, 0, iBinder, bl);
        // MONITOREXIT : x62
        return;
        catch (Throwable throwable) {
            // MONITOREXIT : x62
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
    public final void ym8_ziweiym9_piyanym10_(IBinder iBinder) {
        if (iBinder == null) {
            return;
        }
        x6 x62 = ym5_;
        {
            catch (Exception exception) {
                return;
            }
        }
        x62.ym0_(iBinder);
        // MONITOREXIT : x62
        return;
        catch (Throwable throwable) {
            // MONITOREXIT : x62
            throw throwable;
        }
    }

    /*
     * Exception decompiling
     */
    @Override
    public final void ym0_(Uri var1_1, IBinder var2_2, boolean var3_3) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Back jump on a try block [egrp 13[TRYBLOCK] [20 : 111->132)] java.lang.Throwable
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

