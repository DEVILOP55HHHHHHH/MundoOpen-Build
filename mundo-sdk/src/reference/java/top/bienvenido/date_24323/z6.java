/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.app.ActivityClient;
import android.app.ActivityTaskManager;
import android.app.ActivityThread;
import android.content.Intent;
import android.os.IBinder;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;
import top.bienvenido.date_24323.d2;
import top.bienvenido.date_24323.f4;
import top.bienvenido.date_24323.f9;
import top.bienvenido.date_24323.h6;
import top.bienvenido.date_24323.ym4_;

public final class z6
extends d2 {
    public static final z6 ym0_ = new z6();

    /*
     * WARNING - bad return control flow
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public final Object ym0_(Object object, Method method, Object[] objectArray) {
        boolean bl;
        block16: {
            try {
                Object object2 = objectArray[0];
            }
            catch (Throwable throwable) {}
            if (!f4.ym0_) return method.invoke(object, objectArray);
            if (!(object2 instanceof IBinder)) return method.invoke(object, objectArray);
            h6.ym2_.getClass();
            ActivityThread.ActivityClientRecord activityClientRecord = h6.ym5_.getActivityClient((IBinder)object2);
            if (activityClientRecord == null) return method.invoke(object, objectArray);
            activityClientRecord = (Intent)f9.ym8_ziweiym9_piyanym10_.ym2_.ym0_(activityClientRecord);
            if (activityClientRecord == null) return method.invoke(object, objectArray);
            if (!Intrinsics.areEqual((Object)"android.intent.action.MAIN", (Object)activityClientRecord.getAction())) return method.invoke(object, objectArray);
            if (!activityClientRecord.hasCategory("android.intent.category.LAUNCHER")) return method.invoke(object, objectArray);
            if (activityClientRecord.getCategories().size() != 1) return method.invoke(object, objectArray);
            if (activityClientRecord.getData() != null) return method.invoke(object, objectArray);
            if (activityClientRecord.getType() != null) return method.invoke(object, objectArray);
            if (!ym4_.ym18_5ym19_) break block16;
            bl = ActivityClient.getInstance().moveActivityTaskToBack((IBinder)object2, false);
            return null;
        }
        bl = ActivityTaskManager.getService().moveActivityTaskToBack((IBinder)object2, false);
        return null;
        return method.invoke(object, objectArray);
    }
}

