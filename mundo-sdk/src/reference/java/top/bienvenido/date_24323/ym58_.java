/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.content.ComponentName;
import android.content.pm.ApplicationInfo;
import android.content.pm.ComponentInfo;
import java.lang.reflect.Method;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import top.bienvenido.date_24323.b3;
import top.bienvenido.date_24323.d2;
import top.bienvenido.date_24323.e5;
import top.bienvenido.date_24323.f4;
import top.bienvenido.date_24323.p0;
import top.bienvenido.date_24323.ym17_;

public final class ym58_
extends d2 {
    public final Function2 ym0_;

    public ym58_(Function2 function2) {
        this.ym0_ = function2;
    }

    public static final ComponentInfo ym0_(ym58_ ym58_2, Object object, p0 p02) {
        return (ComponentInfo)ym58_2.ym0_.invoke((Object)p02, object);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object ym0_(Object object, Method method, Object[] objectArray) {
        Object object2;
        Object object3;
        block7: {
            try {
                object3 = objectArray[0];
                if (!(object3 instanceof ComponentName)) return method.invoke(object, objectArray);
                String string = ((ComponentName)object3).getPackageName();
                if (Intrinsics.areEqual((Object)string, (Object)b3.ym2_)) return method.invoke(object, objectArray);
                if (f4.ym15_ || !Intrinsics.areEqual((Object)string, (Object)f4.ym2_)) break block7;
                d2.ym0_((Object[])objectArray, (int)1);
                object2 = method.invoke(object, objectArray);
                if (object2 == null) return null;
            }
            catch (Exception exception) {
                return method.invoke(object, objectArray);
            }
            Object object4 = object2;
            Object object5 = object4;
            ym17_.ym0_((ApplicationInfo)((ComponentInfo)object4).applicationInfo);
            return object5;
        }
        object2 = (ComponentInfo)e5.ym8_ziweiym9_piyanym10_.ym0_(arg_0 -> ym58_.ym0_((ym58_)((Object)object2), object3, arg_0));
        if (object2 == null) return method.invoke(object, objectArray);
        ym58_ ym58_2 = object2;
        ym58_ ym58_3 = ym58_2;
        ym17_.ym0_((ApplicationInfo)((ComponentInfo)ym58_2).applicationInfo);
        return ym58_3;
    }
}
