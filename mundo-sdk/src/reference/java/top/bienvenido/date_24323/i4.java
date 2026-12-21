/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;
import top.bienvenido.date_24323.b3;
import top.bienvenido.date_24323.h4;
import top.bienvenido.date_24323.j4;
import top.bienvenido.mundo.common.initialize.MNative;

public abstract class i4 {
    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    public static void ym0_(Bundle object) {
        Object[] objectArray;
        String string;
        IBinder iBinder;
        block12: {
            try {
                iBinder = j4.ym12_.iterator();
            }
            catch (Exception exception) {}
            break block12;
            while (iBinder.hasNext()) {
                ((Function1)iBinder.next()).invoke(object);
            }
        }
        try {
            iBinder = object.getBinder("https://www.62v.net/jnative/binder");
            if (iBinder == null) return;
            iBinder.linkToDeath((IBinder.DeathRecipient)new h4(iBinder), 0);
            string = String.valueOf(object.getInt(Integer.TYPE.getName(), 0));
            objectArray = new Object[2];
        }
        catch (Throwable throwable) {}
        Object[] objectArray2 = objectArray;
        objectArray[0] = iBinder;
        objectArray[1] = string;
        ArrayList arrayList = j4.ym12_;
        MNative.ym0_(1001, (Serializable)objectArray2);
        {
            catch (Throwable throwable) {
                // MONITOREXIT : arrayList
                throw throwable;
            }
        }
        // MONITOREXIT : arrayList
        return;
    }

    public static void ym0_() {
        block3: {
            Bundle bundle;
            try {
                bundle = b3.ym0_.getContentResolver().call(Uri.parse((String)("content://" + b3.ym2_ + ".service.provider")), "method", null, null);
                if (bundle == null) break block3;
            }
            catch (Exception exception) {}
            i4.ym0_(bundle);
            return;
        }
    }
}

