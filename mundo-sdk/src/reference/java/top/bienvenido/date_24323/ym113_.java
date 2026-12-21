/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import java.lang.reflect.Method;
import kotlin.text.StringsKt;
import top.bienvenido.date_24323.a;
import top.bienvenido.date_24323.ym59_;
import top.bienvenido.mundo.blockade.sm.ym0_;

public final class ym113_
extends ym0_ {
    /*
     * Unable to fully structure code
     */
    public final Object ym0_(Object var1_1, Method var2_2, Object[] var3_3) {
        block12: {
            block11: {
                block10: {
                    block9: {
                        try {
                            var4_4 = String.valueOf(var3_3[1]);
                        }
lbl3:
                        // 8 sources

                        catch (Exception v0) {}
                        ** try [egrp 1[TRYBLOCK] [1 : 9->12)] { 
lbl5:
                        // 1 sources

                        var5_5 = ym59_.ym2_;
                        var6_6 = var4_4.hashCode();
                        if (a.ym0_((int[])var5_5.ym0_, (int)var5_5.ym2_, (int)var6_6) >= 0) break block9;
                        if (!StringsKt.startsWith$default((String)var4_4, (String)"com.google.android.", (boolean)false, (int)2, null)) break block10;
                    }
                    v1 = true;
                    break block11;
                }
                v1 = false;
            }
            if (!v1) break block12;
            "Assume application obtained permission state -> " + var4_4;
            return 0;
        }
        return super.ym0_(var1_1, var2_2, var3_3);
    }
}
