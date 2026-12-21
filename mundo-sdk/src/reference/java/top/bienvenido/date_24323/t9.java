/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.app.AppCompatCallbacks;
import android.graphics.Compatibility;
import android.graphics.RecordingCanvas;
import android.os.StrictMode;
import dalvik.system.ZipPathValidator;
import java.security.Security;
import kotlin.collections.ArraysKt;
import top.bienvenido.date_24323.h6;
import top.bienvenido.date_24323.i;
import top.bienvenido.date_24323.p2;
import top.bienvenido.date_24323.t2;
import top.bienvenido.date_24323.u2;
import top.bienvenido.date_24323.ym4_;

public abstract class t9 {
    public static void ym0_() {
        block11: {
            try {
                if (!ym4_.ym5_) break block11;
            }
            catch (Throwable throwable) {}
            u2 u22 = t2.ym0_(StrictMode.class, "disableDeathOnFileUriExposure", i.ym2_);
            u22.ym0_((Object)null, new Object[0]);
            if (!ym4_.ym15_) break block11;
            Security.removeProvider("AndroidNSSP");
            if (!ym4_.ym1_) break block11;
            Class<RecordingCanvas> clazz = RecordingCanvas.class;
            String string = "MAX_BITMAP_SIZE";
            Integer n10 = Integer.MAX_VALUE;
            t2.ym0_(clazz, string).ym0_((Object)null, (Object)n10);
            if (!ym4_.ym20_) break block11;
            t9.ym2_();
            if (!ym4_.ym18_5ym19_) break block11;
            Compatibility.setTargetSdkVersion((int)3);
            if (!ym4_.ym7_) break block11;
            ZipPathValidator.clearCallback();
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void ym2_() {
        Object object;
        block8: {
            long[] lArray;
            Object object2;
            block7: {
                p2 p22;
                try {
                    object2 = "disabledCompatChanges";
                }
                catch (Throwable throwable) {
                    return;
                }
                object = p22;
                p22 = new p2((String)object2);
                h6.ym2_.getClass();
                object2 = h6.ym15_;
                lArray = (long[])p22.ym2_.ym0_(object2);
                if (lArray != null) break block7;
                return;
            }
            p2 p23 = object;
            long[] lArray2 = ArraysKt.plus((long[])lArray, (long[])new long[]{218865702L, 154726397L, 241104082L, 255371817L, 160794467L, 148963590L, 171317480L, 144027538L, 148964793L, 169887240L, 147798919L, 309578419L, 270674727L});
            object = lArray2;
            ArraysKt.sort((long[])lArray2);
            p23.ym2_.ym0_(object2, object);
            if (!ym4_.ym13_djym14_) break block8;
            Object object3 = object;
            object = "mLoggableCompatChanges";
            AppCompatCallbacks.install((long[])object3, (long[])((long[])new p2((String)object).ym2_.ym0_(object2)));
            return;
        }
        AppCompatCallbacks.install((long[])object);
    }
}

