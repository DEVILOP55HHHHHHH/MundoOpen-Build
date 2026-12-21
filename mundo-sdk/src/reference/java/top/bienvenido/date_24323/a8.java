/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.content.pm.ComponentInfo;
import android.content.pm.ParceledListSlice;
import java.lang.invoke.LambdaMetafactory;
import java.lang.reflect.Method;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import top.bienvenido.date_24323.d2;
import top.bienvenido.date_24323.e5;
import top.bienvenido.date_24323.g1;
import top.bienvenido.date_24323.j;
import top.bienvenido.date_24323.p0;
import top.bienvenido.date_24323.ym17_;

public final class a8
extends d2 {
    public static final List ym0_(Object[] object, p0 p02) {
        Object object2 = object[0];
        object2 = object2 != null ? object2.toString() : null;
        object = object[3];
        object = object != null ? object.toString() : null;
        return p02.ym18_5ym19_((String)object2, (String)object);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public final Object ym0_(Object var1_1, Method var2_2, Object[] var3_3) {
        block10: {
            try {
                this = (List)e5.ym8_ziweiym9_piyanym10_.ym0_((Function1)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, ym0_(java.lang.Object[] top.bienvenido.date_24323.p0 ), (Ltop/bienvenido/date_24323/p0;)Ljava/util/List;)((Object[])var3_3));
                if (this == null) {
                    this = Collections.EMPTY_LIST;
                }
                if ((var1_1 = g1.ym0_(var2_2.invoke(var1_1, var3_3))) != null) ** GOTO lbl9
            }
            catch (Exception v0) {}
            var1_1 = Collections.EMPTY_LIST;
lbl9:
            // 2 sources

            this = CollectionsKt.plus((Collection)this, (Iterable)var1_1);
            var1_1 = this.iterator();
            break block10;
            if (ParceledListSlice.class.isAssignableFrom(var2_2.getReturnType())) {
                v1 /* !! */  = j.ym0_;
                return v1 /* !! */ ;
            }
            v1 /* !! */  = Collections.EMPTY_LIST;
            return v1 /* !! */ ;
        }
        while (var1_1.hasNext()) {
            ym17_.ym0_(((ComponentInfo)var1_1.next()).applicationInfo);
        }
        {
            if (ParceledListSlice.class.isAssignableFrom(var2_2.getReturnType()) == false) return this;
            return g1.ym0_((List)this);
        }
    }
}

