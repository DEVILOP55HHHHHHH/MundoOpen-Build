/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.MessageQueue;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.Intrinsics;
import top.bienvenido.date_24323.f9;
import top.bienvenido.date_24323.h6;
import top.bienvenido.date_24323.p2;
import top.bienvenido.date_24323.r3;
import top.bienvenido.date_24323.s3;
import top.bienvenido.date_24323.t2;
import top.bienvenido.date_24323.u2;
import top.bienvenido.date_24323.ym4_;

public final class b5
implements Callable {
    public final u2 ym0_ = t2.ym0_(MessageQueue.class, "mMessages");
    public final Object ym2_;
    public final p2 ym5_;
    public final r3 ym12_;
    public final s3 ym8_ziweiym9_piyanym10_;

    public b5() {
        s3 s32;
        u2 u22;
        p2 p22;
        p2 p23;
        u2 u23 = t2.ym0_(Handler.class, "mQueue");
        h6.ym2_.getClass();
        ((b5)((Object)s33)).ym2_ = u23.ym0_(h6.ym12_);
        ((b5)((Object)s33)).ym5_ = new p2("token");
        p2 p24 = p23;
        p23 = new p2("intents");
        ((b5)((Object)s33)).ym12_ = new r3(p24);
        p24 = f9.ym8_ziweiym9_piyanym10_;
        p2 p25 = p22;
        p22 = new p2("activityInfo");
        if (ym4_.ym0_) {
            p2 p26;
            u22 = p26;
            p26 = new p2("referrer");
        } else {
            u22 = u2.ym0_;
        }
        b5 b52 = s33;
        s3 s33 = s32;
        s32 = new s3(p24, p25, u22);
        b52.ym8_ziweiym9_piyanym10_ = s33;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final Object call() {
        Object object;
        block16: {
            Message message;
            block15: {
                block14: {
                    block13: {
                        block12: {
                            try {
                                if (Intrinsics.areEqual((Object)Looper.myLooper(), (Object)Looper.getMainLooper())) break block12;
                                return null;
                            }
                            catch (Exception exception) {}
                        }
                        message = (Message)this.ym0_.ym0_(this.ym2_);
                        if (message != null) break block13;
                        return null;
                    }
                    h6.ym2_.getClass();
                    if (Intrinsics.areEqual((Object)h6.ym12_, (Object)message.getTarget())) break block14;
                    return null;
                }
                int n10 = message.what;
                if (n10 == 100) break block15;
                if (n10 != 112) return null;
                Object object2 = message.obj;
                if (object2 == null) return null;
                this.ym12_.invoke(object2);
                return null;
            }
            object = message.obj;
            if (object != null) break block16;
            return null;
        }
        s3 s32 = this.ym8_ziweiym9_piyanym10_;
        Object object4 = object;
        object4 = this.ym5_.ym2_.ym0_(object);
        s32.getClass();
        s32.ym0_(object3, (IBinder)object4);
        return null;
    }
}

