/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.net.LinkProperties;
import android.net.ProxyInfo;
import java.lang.reflect.Method;
import java.net.URI;
import java.util.List;
import kotlin.collections.CollectionsKt;
import top.bienvenido.date_24323.ca;
import top.bienvenido.date_24323.f4;
import top.bienvenido.date_24323.r2;
import top.bienvenido.date_24323.s2;
import top.bienvenido.date_24323.u2;
import top.bienvenido.mundo.blockade.sm.ym0_;

public final class ym106_
extends ym0_ {
    public final u2 ym2_;

    /*
     * Unable to fully structure code
     */
    public ym106_() {
        block9: {
            block8: {
                super();
                var1_1 = LinkProperties.class.getDeclaredField("mHttpProxy");
                var1_1.setAccessible(true);
                if ((var1_1.getModifiers() & 8) != 0) break block8;
                if (!var1_1.getType().isPrimitive()) ** GOTO lbl14
            }
            var2_3 = v0;
            v0 = new r2(var1_1);
            break block9;
lbl14:
            // 1 sources

            var1_2 = ca.ym0_.objectFieldOffset(var1_1);
            var3_4 = v1;
            try {
                v1 = new s2(var1_2);
                var2_3 = var3_4;
            }
            catch (Exception v2) {
                var2_3 = u2.ym0_;
            }
        }
        this.ym2_ = var2_3;
    }

    public final Object ym0_(Object object, Method object2, Object[] objectArray) {
        if ((object = super.ym0_(object, (Method)object2, objectArray)) != null) {
            object2 = f4.ym20_;
            if (((String)object2).length() > 0 && object instanceof LinkProperties) {
                Object object3;
                u2 u22;
                Object object4;
                try {
                    object4 = object;
                    u22 = ((ym106_)((Object)uRI)).ym2_;
                    object3 = object;
                    URI uRI = URI.create((String)object2);
                }
                catch (Exception exception) {}
                u22.ym0_(object3, (Object)ProxyInfo.buildDirectProxy((String)uRI.getHost(), (int)uRI.getPort(), (List)CollectionsKt.listOf((Object[])new String[]{"*.cn", "localhost", "127.*", "[::1]", "0.0.0.0", "[::0]"})));
                return object4;
            }
            return object;
        }
        return null;
    }
}
