/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.content.Intent;
import com.android.internal.content.ReferrerIntent;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import top.bienvenido.date_24323.u2;
import top.bienvenido.date_24323.xxxym51_;
import top.bienvenido.date_24323.ym4_;

public final class r3
implements Function1 {
    public final /* synthetic */ u2 ym0_;

    public r3(u2 u22) {
        this.ym0_ = u22;
    }

    /*
     * Unable to fully structure code
     */
    public final Object invoke(Object var1_1) {
        this = (List)this.ym0_.ym0_(var1_1);
        var2_3 = this.size();
        for (var1_2 = 0; var1_2 < var2_3; ++var1_2) {
            block14: {
                block13: {
                    var3_4 = (Intent)this.get(var1_2);
                    var4_5 = xxxym51_.ym0_(var3_4);
                    if (var4_5 == null) continue;
                    if (!ym4_.ym0_) ** GOTO lbl28
                    v0 = var4_5;
                    v1 = v0;
                    v2 = v0;
                    var5_6 = (Intent)v1.getFirst();
                    var6_7 = (String)v2.getThird();
                    if (var6_7 != null) break block13;
                    var6_7 = ((ReferrerIntent)var3_4).mReferrer;
                }
                var4_5 = new ReferrerIntent(var5_6, var6_7);
                break block14;
lbl28:
                // 1 sources

                var4_5 = (Intent)var4_5.getFirst();
            }
            try {
                this.set(var1_2, var4_5);
            }
            catch (Throwable v3) {
                break;
            }
            continue;
        }
        return Unit.INSTANCE;
    }
}

