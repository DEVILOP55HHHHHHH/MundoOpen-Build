/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.os.IBinder;
import android.os.ServiceManager;
import java.util.Map;
import top.bienvenido.date_24323.b9;
import top.bienvenido.date_24323.d1;
import top.bienvenido.date_24323.d2;
import top.bienvenido.date_24323.u4;

public abstract class ym3_ {
    public d2 ym0_ = u4.ym0_;

    public abstract void ym0_();

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    public final d1 ym0_(String string, Object object) {
        IBinder iBinder;
        block8: {
            ym3_ ym3_2 = ym3_2.ym0_;
            try {
                Map map = b9.ym2_;
            }
            catch (Exception exception) {
                return null;
            }
            iBinder = ServiceManager.getService((String)string);
            if (iBinder != null) break block8;
            // MONITOREXIT : map
            return null;
        }
        // MONITOREXIT : map
        return b9.ym0_((String)string, (d2)ym3_2, (IBinder)iBinder, (Object)object);
        catch (Throwable throwable) {
            // MONITOREXIT : map
            throw throwable;
        }
    }

    public final void ym0_(String ... stringArray) {
        ym3_ ym3_2 = ym3_2.ym0_;
        String string = null;
        int n = stringArray.length;
        for (int i = 0; i < n; ++i) {
            try {
                b9.ym0_((String)stringArray[i], (d2)ym3_2, string);
            }
            catch (Exception exception) {}
            continue;
            break;
        }
    }
}
