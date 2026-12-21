/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.content.pm.ParceledListSlice;
import java.util.List;
import kotlin.jvm.functions.Function1;
import top.bienvenido.date_24323.e1;
import top.bienvenido.date_24323.f1;
import top.bienvenido.date_24323.ym4_;

public abstract class g1 {
    public static final Function1 ym0_;

    static {
        Function1 function1;
        if (ym4_.ym15_) {
            function1 = e1.ym0_;
        } else {
            f1 f12;
            function1 = f12;
            f12 = new f1();
        }
        ym0_ = function1;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static List ym0_(Object object) {
        try {
            if (object instanceof ParceledListSlice) return (List)ym0_.invoke(object);
            return (List)object;
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    public static ParceledListSlice ym0_(List list) {
        try {
            return new ParceledListSlice(list);
        }
        catch (Throwable throwable) {
            return null;
        }
    }
}

