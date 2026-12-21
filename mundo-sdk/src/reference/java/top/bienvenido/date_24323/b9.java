/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Service;
import android.os.ServiceManager;
import android.os.ServiceWithMetadata;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Map;
import kotlin.TuplesKt;
import top.bienvenido.date_24323.ca;
import top.bienvenido.date_24323.d1;
import top.bienvenido.date_24323.d2;
import top.bienvenido.date_24323.n4;
import top.bienvenido.date_24323.n9;
import top.bienvenido.date_24323.q2;
import top.bienvenido.date_24323.r2;
import top.bienvenido.date_24323.s2;
import top.bienvenido.date_24323.u2;
import top.bienvenido.date_24323.z8;
import top.bienvenido.date_24323.ym22_;

public final class b9 {
    public static final n9 ym0_;
    public static final Map ym2_;

    public static final Service ym0_(n4 n42) {
        new ServiceWithMetadata().service = n42;
        return Service.serviceWithMetadata((ServiceWithMetadata)new ServiceWithMetadata());
    }

    public static final Service ym2_(n4 n42) {
        return Service.binder((IBinder)n42);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block13: {
            block12: {
                b9.ym0_ = new n9(0);
                v0 = ServiceManager.class;
                v1 = "sCache";
                var0 = v0.getDeclaredField(v1);
                var0.setAccessible(true);
                if ((var0.getModifiers() & 8) != 0) break block12;
                if (!var0.getType().isPrimitive()) ** GOTO lbl17
            }
            var1_2 = v2;
            v2 = new r2((Field)var0);
            break block13;
lbl17:
            // 1 sources

            var0_1 = ca.ym0_.objectFieldOffset((Field)var0);
            var2_3 = v3;
            try {
                v3 = new s2(var0_1);
                var1_2 = var2_3;
            }
            catch (Exception v4) {
                var1_2 = u2.ym0_;
            }
        }
        var0 = (Map)var1_2.ym0_(null);
        {
            catch (Exception v5) {
                var0 = v6;
                v6 = new ym22_(0);
            }
        }
        b9.ym2_ = var0;
    }

    /*
     * Exception decompiling
     */
    public static void ym0_() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Back jump on a try block [egrp 16[TRYBLOCK] [23 : 156->168)] java.lang.Throwable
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
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static d1 ym0_(String var0, d2 var1_1, String var2_2) {
        v0 = var0;
        var3_3 = b9.ym2_;
        ** synchronized (b9.ym2_)
lbl-1000:
        // 1 sources

        {
            block21: {
                var4_4 = ServiceManager.getService((String)v0);
                if (var4_4 != null) break block21;
                // ** MonitorExit[var3_3] (shouldn't be in output)
                return null;
            }
            // ** MonitorExit[var3_3] (shouldn't be in output)
            if (var2_2 != null) ** GOTO lbl21
            var2_2 = var4_4.getInterfaceDescriptor();
            if (var2_2 == null) return null;
            var2_2 = (String)var2_2 + "$Stub";
            if (var2_2 == null) {
                return null;
            }
lbl21:
            // 3 sources

            v1 = var2_2;
            var2_2 = "asInterface";
            v2 = new Class[1];
            var3_3 = v2;
            v2[0] = IBinder.class;
            v3 = Class.forName((String)v1);
            try {
                var2_2 = v3.getDeclaredMethod((String)var2_2, (Class<?>[])var3_3);
                var2_2.setAccessible(true);
            }
            catch (Exception v4) {
                try {
                    v5 = u2.ym0_;
                    ** GOTO lbl39
                }
                catch (Exception v6) {
                    block22: {
                        try {
                            v5 = u2.ym0_;
lbl39:
                            // 2 sources

                            var3_3 = v5;
lbl40:
                            // 2 sources

                            v7 = var3_3;
                            var2_2 = null;
                            v8 = new Object[1];
                        }
                        catch (Exception v9) {
                            return null;
                        }
                        var3_3 = v8;
                        v8[0] = var4_4;
                        var2_2 = v7.ym0_(var2_2, var3_3);
                        if (var2_2 != null) break block22;
                        return null;
                    }
                    return b9.ym0_(var0, var1_1, var4_4, var2_2);
                }
            }
            var3_3 = v10;
            v10 = new q2((Method)var2_2);
            ** GOTO lbl40
            catch (Throwable v11) {
                // ** MonitorExit[var3_3] (shouldn't be in output)
                throw v11;
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static d1 ym0_(String object, d2 d22, IBinder object2, Object object3) {
        z8 z82;
        n4 n42;
        d1 d12;
        String cfr_ignored_0 = "Working on " + (String)object + " with invocation handler...";
        d1 d13 = d12;
        d12 = new d1(object3, d22);
        object3 = n42;
        n42 = new n4((IBinder)object2, (IInterface)d13.ym12_);
        object2 = ym0_;
        synchronized (object2) {
            int n10 = ((String)object).hashCode();
            ((n9)object2).ym0_(n10, TuplesKt.to((Object)object3, (Object)d13));
        }
        object2 = ym2_;
        synchronized (object2) {
            object2.put(object, object3);
        }
        object = z82;
        z82 = new z8((n4)object3, d22);
        d12.ym0_.ym0_(-1772511108, object);
        return d12;
    }
}

