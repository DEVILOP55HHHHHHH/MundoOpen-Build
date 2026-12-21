/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.content.pm.ApplicationInfo;
import android.content.pm.ComponentInfo;
import kotlin.jvm.internal.Intrinsics;
import top.bienvenido.date_24323.b3;
import top.bienvenido.date_24323.f4;
import top.bienvenido.date_24323.f9;
import top.bienvenido.date_24323.ym4_;

public final class ym17_ {
    public static final ym17_ ym0_ = new ym17_();

    public static boolean ym0_(ApplicationInfo applicationInfo) {
        block5: {
            block6: {
                try {
                    if (!Intrinsics.areEqual((Object)applicationInfo.packageName, (Object)f4.ym2_)) break block5;
                }
                catch (Throwable throwable) {}
                ApplicationInfo applicationInfo2 = applicationInfo;
                applicationInfo.packageName = f4.ym2_;
                applicationInfo.uid = b3.ym5_;
                applicationInfo.enabled = true;
                String string = f4.ym8_ziweiym9_piyanym10_;
                applicationInfo2.dataDir = string;
                if (!ym4_.ym5_) break block6;
                applicationInfo.deviceProtectedDataDir = string;
                f9.ym20_.ym0_((Object)applicationInfo, (Object)string);
                break block5;
            }
            return true;
        }
        return false;
    }

    public static void ym0_(ComponentInfo[] componentInfoArray, ApplicationInfo applicationInfo) {
        if (componentInfoArray != null) {
            int n = componentInfoArray.length;
            for (int i = 0; i < n; ++i) {
                componentInfoArray[i].applicationInfo = applicationInfo;
            }
        }
    }
}
