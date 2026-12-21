/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import java.lang.reflect.Method;
import kotlin.text.StringsKt;
import top.bienvenido.date_24323.a;
import top.bienvenido.date_24323.d2;
import top.bienvenido.date_24323.f4;
import top.bienvenido.date_24323.n1;
import top.bienvenido.date_24323.p9;

public final class ym59_
extends n1 {
    public static final ym59_ ym0_;
    public static final p9 ym2_;

    static {
        p9 p92;
        ym0_ = new ym59_();
        int n = 20;
        int[] nArray = new int[20];
        int[] nArray2 = nArray;
        nArray[0] = 52602690;
        nArray2[1] = -2062386608;
        nArray2[2] = -895673731;
        nArray2[3] = -139251669;
        nArray2[4] = -244555749;
        nArray2[5] = -1726932149;
        nArray2[6] = 1903902114;
        nArray2[7] = 542441041;
        nArray2[8] = -223469635;
        nArray2[9] = 434482434;
        nArray2[10] = -406040016;
        nArray2[11] = 1365911975;
        nArray2[12] = 36778333;
        nArray2[13] = -5573545;
        nArray2[14] = -751646898;
        nArray2[15] = 691260818;
        nArray2[16] = 710297143;
        nArray2[17] = 175802396;
        nArray2[18] = 1344438003;
        nArray2[19] = 1011607;
        p9 p93 = p92;
        p92 = new p9(n);
        for (int i = 0; i < n; ++i) {
            try {
                p93.ym0_(nArray2[i]);
            }
            catch (Exception exception) {
                p9 p94;
                p93 = p94;
                p94 = new p9(0);
                break;
            }
            continue;
        }
        ym2_ = p93;
    }

    public final Object ym0_(Object object, Method method, Object[] objectArray) {
        block10: {
            boolean bl;
            String string;
            block13: {
                block12: {
                    block11: {
                        try {
                            string = (String)d2.ym0_((Object[])objectArray, String.class);
                            if (string == null) break block10;
                        }
                        catch (Exception exception) {}
                        String string2 = string;
                        p9 p92 = ym2_;
                        int n = string2.hashCode();
                        if (a.ym0_((int[])p92.ym0_, (int)p92.ym2_, (int)n) >= 0) break block11;
                        if (!StringsKt.startsWith$default((String)string, (String)"com.google.android.", (boolean)false, (int)2, null)) break block12;
                    }
                    bl = true;
                    break block13;
                }
                bl = false;
            }
            if (!bl) {
                if (!StringsKt.startsWith$default((String)string, (String)f4.ym2_, (boolean)false, (int)2, null)) break block10;
            }
            String cfr_ignored_0 = "Assume application obtained permission -> " + string;
            return 0;
        }
        return super.ym0_(object, method, objectArray);
    }
}
