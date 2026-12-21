/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.os.UserHandle;
import android.os.storage.StorageVolume;
import java.io.File;
import java.lang.reflect.Method;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import top.bienvenido.date_24323.ca;
import top.bienvenido.date_24323.f4;
import top.bienvenido.date_24323.p0;
import top.bienvenido.date_24323.t2;
import top.bienvenido.date_24323.u2;
import top.bienvenido.mundo.blockade.sm.ym0_;

public final class fa
extends ym0_ {
    public static final fa ym2_ = new fa();
    public static Function3 ym5_ = fa::ym2_;

    public static final StorageVolume[] ym0_(StorageVolume[] storageVolumeArray, Object object, Method method, Object[] objectArray) {
        return storageVolumeArray;
    }

    public static final StorageVolume[] ym2_(StorageVolume[] storageVolumeArray, Object object, Method method, Object[] objectArray) {
        return storageVolumeArray;
    }

    public static final Unit ym0_(u2 object, StorageVolume storageVolume, StorageVolume[] storageVolumeArray, p0 object2) {
        if ((object2 = object2.ym27_(f4.ym2_)) != null) {
            File file;
            u2 u22 = object;
            object = file;
            new File((String)object2).mkdirs();
            u22.ym0_((Object)storageVolume, object);
            ym5_ = (arg_0, arg_1, arg_2) -> fa.ym2_(storageVolumeArray, arg_0, arg_1, arg_2);
        }
        return Unit.INSTANCE;
    }

    /*
     * Exception decompiling
     */
    public static final Object ym2_(Object var0, Method var1_1, Object[] var2_2) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Started 2 blocks at once
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.getStartingBlocks(Op04StructuredStatement.java:412)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:487)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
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

    public static void ym0_(String string) {
        File file;
        Object object;
        try {
            object = ca.ym0_.allocateInstance(StorageVolume.class);
        }
        catch (Exception exception) {
            return;
        }
        File file2 = file;
        file = new File(string);
        t2.ym0_(StorageVolume.class, "mPath").ym0_(object, (Object)file2);
        t2.ym0_(StorageVolume.class, "mInternalPath").ym0_(object, (Object)file2);
        t2.ym0_(StorageVolume.class, "mDescription").ym0_(object, (Object)"external");
        t2.ym0_(StorageVolume.class, "mId").ym0_(object, (Object)"0");
        t2.ym0_(StorageVolume.class, "mState").ym0_(object, (Object)"mounted");
        t2.ym0_(StorageVolume.class, "mOwner").ym0_(object, (Object)UserHandle.getUserHandleForUid((int)0));
        ym5_ = (arg_0, arg_1, arg_2) -> fa.ym0_(new StorageVolume[]{object}, arg_0, arg_1, arg_2);
    }

    @Override
    public final Object ym0_(Object object, Method method, Object[] objectArray) {
        return ym5_.invoke(object, (Object)method, (Object)objectArray);
    }
}

