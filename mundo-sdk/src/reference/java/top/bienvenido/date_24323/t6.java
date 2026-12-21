/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.app.NotificationManager;
import android.widget.Toast;
import top.bienvenido.date_24323.b9;
import top.bienvenido.date_24323.d1;
import top.bienvenido.date_24323.d2;
import top.bienvenido.date_24323.o;
import top.bienvenido.date_24323.p6;
import top.bienvenido.date_24323.q6;
import top.bienvenido.date_24323.r6;
import top.bienvenido.date_24323.s6;
import top.bienvenido.date_24323.t2;
import top.bienvenido.date_24323.u4;
import top.bienvenido.date_24323.ym3_;
import top.bienvenido.date_24323.ym4_;

public final class t6
extends ym3_ {
    public static final t6 ym2_ = new t6();

    @Override
    public final void ym0_() {
        t6 t62 = object;
        Object object = o.ym2_;
        t62.ym0_ = object;
        if ((object = b9.ym0_("notification", (d2)object, null)) != null) {
            Object object2 = object;
            Object object3 = ((d1)object2).ym12_;
            t2.ym0_(NotificationManager.class, "sService").ym0_((Object)null, object3);
            object3 = ((d1)object2).ym12_;
            t2.ym0_(Toast.class, "sService").ym0_((Object)null, object3);
            ((d1)object2).ym0_(new int[]{396339264, 1115161719}, u4.ym18_5ym19_);
            if (ym4_.ym8_ziweiym9_piyanym10_) {
                s6 s62;
                r6 r62;
                q6 q62;
                p6 p62;
                Object object4 = object;
                object = p62;
                p62 = new p6();
                ((d1)object4).ym0_.ym0_(-1035691422, object);
                object = q62;
                q62 = new q6();
                ((d1)object4).ym0_.ym0_(-282102537, object);
                object = r62;
                r62 = new r6();
                ((d1)object4).ym0_.ym0_(-2041662895, object);
                object = s62;
                s62 = new s6();
                ((d1)object4).ym0_.ym0_(1008472557, object);
                return;
            }
        }
    }
}

