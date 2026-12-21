/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.content.pm.ParceledListSlice;
import java.util.List;
import kotlin.jvm.functions.Function1;
import top.bienvenido.date_24323.p2;

public final class f1
implements Function1 {
    public final p2 ym0_;

    public f1() {
        p2 p22;
        p2 p23 = p22;
        p22 = new p2("mList");
        v1.ym0_ = p23;
    }

    public final Object invoke(Object object) {
        f1 f12 = f13;
        f1 f13 = (ParceledListSlice)object;
        return (List)f12.ym0_.ym2_.ym0_(f13);
    }
}

