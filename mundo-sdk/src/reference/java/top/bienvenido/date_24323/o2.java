/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import kotlin.jvm.internal.Intrinsics;
import top.bienvenido.date_24323.ca;
import top.bienvenido.date_24323.p2;
import top.bienvenido.date_24323.r2;
import top.bienvenido.date_24323.s2;
import top.bienvenido.date_24323.u2;

public final class o2
extends u2 {
    public final /* synthetic */ String ym2_;
    public final /* synthetic */ p2 ym5_;

    public o2(String string, p2 p22) {
        this.ym2_ = string;
        this.ym5_ = p22;
    }

    @Override
    public final Object ym0_(Object object) {
        if ((this = ((o2)this).ym2_(object)) != null) {
            return this.ym0_(object);
        }
        return null;
    }

    @Override
    public final void ym0_(Object object, Object object2) {
        if ((this = ((o2)this).ym2_(object)) == null) {
            return;
        }
        this.ym0_(object, object2);
    }

    /*
     * Unable to fully structure code
     */
    public final u2 ym2_(Object var1_1) {
        block18: {
            block17: {
                if (var1_1 == null) {
                    return null;
                }
                v0 = var1_1;
                var1_1 = this.ym2_;
                var2_2 = v0.getClass();
                while (true) {
                    if (Intrinsics.areEqual(var2_2, Object.class)) break;
                    var3_4 = var2_2.getDeclaredField((String)var1_1);
                    try {
                        var3_4.setAccessible(true);
                        break block17;
                    }
                    catch (Exception v1) {
                        if ((var2_2 = var2_2.getSuperclass()) != null) continue;
                    }
                    break;
                }
                var3_4 = null;
            }
            if (var3_4 == null) {
                return null;
            }
            if ((var3_4.getModifiers() & 8) != 0) break block18;
            {
                catch (Throwable v2) {
                    return null;
                }
            }
            if (!var3_4.getType().isPrimitive()) ** GOTO lbl34
        }
        var1_1 = v3;
        v3 = new r2(var3_4);
        ** GOTO lbl38
lbl34:
        // 1 sources

        var2_3 = ca.ym0_.objectFieldOffset(var3_4);
        var1_1 = v4;
        v4 = new s2(var2_3);
lbl38:
        // 2 sources

        this.ym5_.ym2_ = var1_1;
        return var1_1;
    }
}

