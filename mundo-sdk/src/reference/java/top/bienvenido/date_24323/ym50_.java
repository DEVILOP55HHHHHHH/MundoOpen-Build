/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.content.res.Resources;
import android.util.AttributeSet;
import com.android.internal.R;
import java.util.ArrayList;
import java.util.List;
import top.bienvenido.date_24323.b3;
import top.bienvenido.date_24323.m1;
import top.bienvenido.date_24323.r5;

public abstract class ym50_ {
    public static final List ym0_(Intent intent, String string, int n10, PackageManager packageManager) {
        return packageManager.queryIntentServices(intent.setPackage(string), n10);
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static m1 ym0_(Resources resources, String string, AttributeSet object, ServiceInfo serviceInfo) {
        Throwable throwable3;
        block9: {
            block8: {
                try {
                    resources = resources.obtainAttributes((AttributeSet)object, R.styleable.AccountAuthenticator);
                }
                catch (Throwable throwable2) {
                    return null;
                }
                object = resources.getString(R.styleable.AccountAuthenticator_accountType);
                if (object == null || ((String)object).length() == 0) break block8;
                Resources resources2 = resources;
                int n10 = resources2.getResourceId(R.styleable.AccountAuthenticator_label, 0);
                int n11 = resources2.getResourceId(R.styleable.AccountAuthenticator_icon, 0);
                int n12 = resources2.getResourceId(R.styleable.AccountAuthenticator_smallIcon, 0);
                int n13 = resources2.getResourceId(R.styleable.AccountAuthenticator_accountPreferences, 0);
                boolean bl = resources2.getBoolean(R.styleable.AccountAuthenticator_customTokens, false);
                Resources resources3 = resources;
                m1 m12 = new m1((String)object, string, n10, n11, n12, n13, bl, serviceInfo);
                resources3.recycle();
                return m12;
                catch (Throwable throwable3) {
                    break block9;
                }
            }
            resources.recycle();
            return null;
        }
        resources.recycle();
        throw throwable3;
    }

    /*
     * Exception decompiling
     */
    public static m1 ym0_(ResolveInfo var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Back jump on a try block [egrp 8[TRYBLOCK] [8 : 113->119)] java.lang.Exception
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

    public static ArrayList ym0_() {
        Intent intent;
        ArrayList arrayList;
        int n10 = 128;
        ArrayList arrayList2 = arrayList;
        arrayList = new ArrayList();
        Intent intent2 = intent;
        intent = new Intent("android.accounts.AccountAuthenticator");
        for (Object object : r5.ym2_.ym2_()) {
            r5 r52 = r5.ym2_;
            r52.getClass();
            if (r5.ym5_.containsKey(object)) {
                arrayList2.addAll(r52.ym2_(intent2.setPackage((String)object), null, n10));
                continue;
            }
            if ((object = (List)b3.ym0_(arg_0 -> ym50_.ym0_(intent2, (String)object, n10, arg_0))) == null) continue;
            arrayList2.addAll(object);
        }
        return arrayList2;
    }
}

