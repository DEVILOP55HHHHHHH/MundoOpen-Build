/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.os.Build;
import java.io.File;
import kotlin.io.FilesKt;
import kotlin.text.HexExtensionsKt;
import top.bienvenido.date_24323.b3;
import top.bienvenido.date_24323.k;
import top.bienvenido.date_24323.q1;

public abstract class c6 {
    public static final File ym0_ = b3.ym0_.getDir(HexExtensionsKt.toHexString$default((int)(b3.ym2_ + Build.MANUFACTURER + Build.MODEL + Build.BRAND).hashCode(), null, (int)1, null), 0);

    public static void ym0_(String object, String object2) {
        object = object2 != null && ((String)object2).length() != 0 ? q1.ym0_(ym0_, new String[]{object, object2}) : q1.ym0_(ym0_, new String[]{object});
        if (((File)object).exists()) {
            object2 = FilesKt.walkBottomUp((File)object).iterator();
            while (object2.hasNext()) {
                k.ym0_((File)object2.next());
            }
            k.ym5_((File)object);
            return;
        }
    }
}

