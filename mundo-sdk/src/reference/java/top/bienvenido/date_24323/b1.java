/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Process;
import top.bienvenido.date_24323.b3;
import top.bienvenido.date_24323.m3;
import top.bienvenido.date_24323.n6;
import top.bienvenido.date_24323.q4;
import top.bienvenido.date_24323.r5;
import top.bienvenido.date_24323.s5;
import top.bienvenido.date_24323.u5;
import top.bienvenido.date_24323.w3;

public final class b1
extends Binder {
    public static final b1 ym0_;
    public static final Bundle ym2_;

    static {
        b1 b12;
        b1 b13 = b12;
        ym0_ = new b1();
        Bundle bundle = new Bundle();
        Binder binder = n6.ym2_;
        bundle.putBinder(binder.getInterfaceDescriptor(), (IBinder)binder);
        binder = r5.ym2_;
        bundle.putBinder(binder.getInterfaceDescriptor(), (IBinder)binder);
        binder = w3.ym2_;
        bundle.putBinder(binder.getInterfaceDescriptor(), (IBinder)binder);
        binder = q4.ym2_;
        bundle.putBinder(binder.getInterfaceDescriptor(), (IBinder)binder);
        binder = m3.ym2_;
        bundle.putBinder(binder.getInterfaceDescriptor(), (IBinder)binder);
        bundle.putBinder("https://www.62v.net/jnative/binder", (IBinder)b13);
        bundle.putInt(Integer.TYPE.getName(), Process.myPid());
        ym2_ = bundle;
    }

    public final String getInterfaceDescriptor() {
        return "https://www.62v.net/jnative/binder";
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive exception aggregation
     */
    public final boolean onTransact(int var1_4, Parcel var2_6, Parcel var3_7, int var4_8) {
        block14: {
            block13: {
                if (var1_4 != 7001) break block14;
                v0 = var2_6 /* !! */ .readLong();
                var0_1 = (int)((v0 & -4294967296L) >>> 32);
                var1_5 = u5.ym5_;
                ** synchronized (var1_5)
lbl-1000:
                // 1 sources

                {
                    v1 = var1_5.ym0_.ym0_((int)(v0 & 0xFFFFFFFFL));
                }
                var2_6 /* !! */  = (s5)v1;
                var4_8 = -1;
                if (var2_6 /* !! */  == null) ** GOTO lbl31
                var0_2 = (s5)var1_5.ym0_(var0_1);
                if (var0_2 == null) ** GOTO lbl31
                try {
                    block15: {
                        if (var0_2.ym0_.hashCode() != var2_6 /* !! */ .ym0_.hashCode()) break block15;
                        v2 = b3.ym5_;
lbl21:
                        // 2 sources

                        while (true) {
                            var4_8 = v2;
                            ** GOTO lbl31
                            break;
                        }
                    }
                    var4_8 = var2_6 /* !! */ .ym15_;
                }
                catch (Exception v3) {}
                if (var4_8 == var0_2.ym15_) {
                    v2 = b3.ym5_;
                    ** continue;
                }
lbl31:
                // 5 sources

                var3_7.writeInt(var4_8);
                break block13;
                {
                    catch (Throwable var0_3) {
                        throw var0_3;
                    }
                }
            }
            return true;
        }
        return super.onTransact(var1_4, var2_6 /* !! */ , var3_7, var4_8);
    }
}

