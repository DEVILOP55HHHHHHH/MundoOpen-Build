/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import java.util.concurrent.Callable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import top.bienvenido.date_24323.fa;

public final class c5
implements Callable,
Comparable {
    public Object ym0_;

    public final Object call() {
        return this.ym0_;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final int compareTo(Object var1_1) {
        try {
            if (var1_1 instanceof Class) {
                this.ym0_ = var1_1;
                return 1;
            }
            if (var1_1 instanceof String == false) return 0;
            if (StringsKt.startsWith$default((String)((String)var1_1), (String)"deps:", (boolean)false, (int)2, null)) {
                this.ym0_ = "30687";
                return 1;
            }
            if (!StringsKt.startsWith$default((String)((String)var1_1), (String)"marco:", (boolean)false, (int)2, null)) ** GOTO lbl21
            v0 = this;
            v1 = var1_1;
            v2 = v1;
            v3 = v1;
        }
        catch (Exception v4) {
            return 0;
        }
        fa.ym0_(((String)v2).substring(6));
        v0.ym0_ = v3;
        return 1;
lbl21:
        // 1 sources

        var2_2 = ((Class)this.ym0_).getDeclaredMethods();
        var3_3 = 0;
        var4_4 = var2_2.length;
        while (var3_3 < var4_4) {
            var5_5 = var2_2[var3_3];
            {
                if (Intrinsics.areEqual((Object)var5_5.getName(), (Object)var1_1) && (var5_5.getModifiers() & 256) != 0) {
                    this.ym0_ = var5_5;
                    return 1;
                }
                ++var3_3;
            }
        }
        return 0;
    }
}

