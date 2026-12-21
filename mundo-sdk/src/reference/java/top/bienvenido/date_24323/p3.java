/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.content.ComponentName;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import java.io.Serializable;
import java.lang.reflect.Proxy;
import kotlin.Unit;
import top.bienvenido.date_24323.b3;
import top.bienvenido.date_24323.k9;
import top.bienvenido.mundo.common.initialize.MNative;

public abstract class p3 {
    public static final ApplicationInfo ym5_(PackageManager packageManager) {
        return packageManager.getApplicationInfo(b3.ym2_, 128);
    }

    public static final int ym0_(PackageManager packageManager) {
        return packageManager.getComponentEnabledSetting(new ComponentName(b3.ym2_, "top.bienvenido.mundo.FBLoginAbility"));
    }

    public static final Unit ym2_(PackageManager packageManager) {
        packageManager.setComponentEnabledSetting(new ComponentName(b3.ym2_, "top.bienvenido.mundo.FBLoginAbility"), 1, 1);
        return Unit.INSTANCE;
    }

    public static final void ym5_() {
        p3.ym8_ziweiym9_piyanym10_();
        p3.ym12_();
    }

    public static final void ym5_(String string) {
        p3.ym0_(string, 0);
    }

    public static void ym2_() {
        new Thread(p3::ym5_).start();
    }

    public static void ym2_(String string) {
        new Thread(() -> p3.ym5_(string)).start();
    }

    public static String ym0_(String object) {
        block4: {
            block3: {
                try {
                    object = MNative.ym0_(62429, (Serializable)object);
                    if (object == null) break block3;
                }
                catch (Throwable throwable) {
                    break block4;
                }
                return object.toString();
            }
            return null;
        }
        return null;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void ym8_ziweiym9_piyanym10_() {
        Object object;
        block8: {
            block7: {
                try {
                    // empty try
                }
                catch (Throwable throwable) {
                    return;
                }
                object = (ApplicationInfo)b3.ym0_(p3::ym5_);
                if (object != null) break block7;
                return;
            }
            object = object.metaData;
            if (object == null) break block8;
            object = object.getString("MUNDO_APP_KEY", "");
        }
        object = null;
        if (object == null) return;
        if (object.length() == 0) {
            return;
        }
        p3.ym0_((String)object, 0);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void ym12_() {
        try {
            // empty try
        }
        catch (Throwable throwable) {}
        Integer n10 = (Integer)b3.ym0_(p3::ym0_);
        if (n10 == null) return;
        int n11 = n10;
        if (n11 != 0 && n11 != 2 && n11 != 3 && n11 != 4) {
            return;
        }
        try {
            b3.ym0_(p3::ym2_);
        }
        finally {
            return;
        }
    }

    public static boolean ym0_() {
        Object object;
        block3: {
            try {
                object = MNative.ym0_(62427, null);
                if (object != null) break block3;
                return false;
            }
            catch (Throwable throwable) {
                return false;
            }
        }
        return Boolean.parseBoolean(object.toString());
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean ym0_(String string, int n10) {
        Object object;
        int n11;
        block10: {
            block9: {
                if (n10 > 2) return false;
                try {
                    if (string.length() != 0) break block9;
                    return false;
                }
                catch (Throwable throwable) {
                    return false;
                }
            }
            n11 = 62426;
            // empty try
            object = k9.ym0_(b3.ym0_);
            if (object instanceof Proxy) {
                object = "";
                break block10;
            }
            if (object == null) {
                return true;
            }
            object = string;
        }
        MNative.ym0_(n11, (Serializable)object);
        if (p3.ym0_()) return true;
        return p3.ym0_(string, n10 + 1);
    }

    public static Object ym12_(String string) {
        try {
            return MNative.ym0_(62434, (Serializable)((Object)string));
        }
        catch (Throwable throwable) {
            return null;
        }
    }
}

