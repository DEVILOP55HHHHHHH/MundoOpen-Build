/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.app.TaskInfo;
import android.window.IWindowContainerToken;
import android.window.WindowContainerToken;
import java.lang.invoke.LambdaMetafactory;
import kotlin.jvm.functions.Function0;
import top.bienvenido.date_24323.ca;
import top.bienvenido.date_24323.r2;
import top.bienvenido.date_24323.s2;
import top.bienvenido.date_24323.u2;
import top.bienvenido.date_24323.u9;
import top.bienvenido.date_24323.ym4_;

public abstract class v9 {
    public static Function0 ym0_;
    public static final u2 ym2_;
    public static final u2 ym5_;

    public static final WindowContainerToken ym0_(WindowContainerToken windowContainerToken) {
        return windowContainerToken;
    }

    public static final WindowContainerToken ym0_() {
        try {
            WindowContainerToken windowContainerToken = new WindowContainerToken((IWindowContainerToken)new u9());
            ym0_ = () -> v9.ym0_(windowContainerToken);
            return windowContainerToken;
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    /*
     * Unable to fully structure code
     */
    static {
        block19: {
            block21: {
                block18: {
                    block17: {
                        block20: {
                            block16: {
                                v9.ym0_ = (Function0)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, ym0_(), ()Landroid/window/WindowContainerToken;)();
                                if (!ym4_.ym20_) break block20;
                                var0 = TaskInfo.class.getDeclaredField("token");
                                var0.setAccessible(true);
                                if ((var0.getModifiers() & 8) != 0) break block16;
                                if (!var0.getType().isPrimitive()) ** GOTO lbl15
                            }
                            var1_3 = v0;
                            v0 = new r2(var0);
                            break block17;
lbl15:
                            // 1 sources

                            var0_1 = ca.ym0_.objectFieldOffset(var0);
                            var2_4 = v1;
                            try {
                                v1 = new s2(var0_1);
                                var1_3 = var2_4;
                            }
                            catch (Exception v2) {
                                var1_3 = u2.ym0_;
                            }
                            break block17;
                        }
                        var1_3 = u2.ym0_;
                    }
                    v9.ym2_ = var1_3;
                    if (!ym4_.ym18_5ym19_) break block21;
                    var0 = TaskInfo.class.getDeclaredField("isVisible");
                    var0.setAccessible(true);
                    if ((var0.getModifiers() & 8) != 0) break block18;
                    if (!var0.getType().isPrimitive()) ** GOTO lbl41
                }
                var1_3 = v3;
                v3 = new r2(var0);
                break block19;
lbl41:
                // 1 sources

                var0_2 = ca.ym0_.objectFieldOffset(var0);
                var2_4 = v4;
                try {
                    v4 = new s2(var0_2);
                    var1_3 = var2_4;
                }
                catch (Exception v5) {
                    var1_3 = u2.ym0_;
                }
                break block19;
            }
            var1_3 = u2.ym0_;
        }
        v9.ym5_ = var1_3;
    }
}

