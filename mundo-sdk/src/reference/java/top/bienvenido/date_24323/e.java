/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.content.ContentResolver;
import java.lang.reflect.Field;
import top.bienvenido.date_24323.b;
import top.bienvenido.date_24323.b9;
import top.bienvenido.date_24323.c;
import top.bienvenido.date_24323.ca;
import top.bienvenido.date_24323.d;
import top.bienvenido.date_24323.d2;
import top.bienvenido.date_24323.r2;
import top.bienvenido.date_24323.s2;
import top.bienvenido.date_24323.u2;
import top.bienvenido.date_24323.u4;
import top.bienvenido.date_24323.ym3_;

public final class e
extends ym3_ {
    public static final e ym2_ = new e();

    /*
     * Unable to fully structure code
     */
    @Override
    public final void ym0_() {
        block10: {
            block9: {
                v0 = this;
                this = u4.ym5_;
                v0.ym0_ = this;
                if ((this = b9.ym0_("content", (d2)this, null)) == null) {
                    return;
                }
                var1_1 = "sContentService";
                var2_2 = this.ym12_;
                var1_1 = ContentResolver.class.getDeclaredField((String)var1_1);
                var1_1.setAccessible(true);
                if ((var1_1.getModifiers() & 8) != 0) break block9;
                if (!var1_1.getType().isPrimitive()) ** GOTO lbl20
            }
            var3_3 = v1;
            v1 = new r2((Field)var1_1);
            break block10;
lbl20:
            // 1 sources

            var3_4 = ca.ym0_.objectFieldOffset((Field)var1_1);
            var1_1 = v2;
            try {
                v2 = new s2(var3_4);
                var3_3 = var1_1;
            }
            catch (Exception v3) {
                var3_3 = u2.ym0_;
            }
        }
        v4 = this;
        var3_3.ym0_((Object)null, var2_2);
        this = v5;
        v5 = new b();
        v4.ym0_.ym0_(1429369164, this);
        this = v6;
        v6 = new c();
        v4.ym0_.ym0_(133236371, this);
        this = v7;
        v7 = new d();
        v4.ym0_.ym0_(1000160345, this);
    }
}

