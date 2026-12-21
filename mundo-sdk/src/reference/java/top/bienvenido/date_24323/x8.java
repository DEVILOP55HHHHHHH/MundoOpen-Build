/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.content.Intent;
import android.content.pm.ComponentInfo;
import android.content.pm.ResolveInfo;
import java.lang.reflect.Method;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import top.bienvenido.date_24323.d2;
import top.bienvenido.date_24323.e5;
import top.bienvenido.date_24323.p0;
import top.bienvenido.date_24323.ym17_;

public abstract class x8
extends d2 {
    public static final ResolveInfo ym0_(x8 x82, Object object, Object[] object2, p0 p02) {
        x82 = x82.ym2_();
        Object object3 = object2[1];
        object3 = object3 != null ? object3.toString() : null;
        object2 = object2[2];
        object2 = object2 instanceof Number ? ((Number)object2).intValue() : 0;
        return (ResolveInfo)x82.invoke(p02, object, object3, object2);
    }

    public abstract Function4 ym2_();

    public abstract Function1 ym0_();

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public final Object ym0_(Object object, Method method, Object[] objectArray) {
        Object object2;
        block5: {
            Object object3;
            Method method2;
            try {
                object2 = objectArray[0];
                object2 = object2 instanceof Intent ? (ResolveInfo)e5.ym8_ziweiym9_piyanym10_.ym0_(arg_0 -> x8.ym0_(this, object2, objectArray, arg_0)) : null;
                if (object2 != null) break block5;
                method2 = method;
                object3 = object;
                d2.ym0_(objectArray, 2);
            }
            catch (Exception exception) {
                return null;
            }
            object2 = (ResolveInfo)method2.invoke(object3, objectArray);
        }
        if (object2 == null) return null;
        ym17_.ym0_(((ComponentInfo)this.ym0_().invoke((Object)object2)).applicationInfo);
        return object2;
    }
}

