/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.media.session.MediaSession;
import android.os.Parcel;
import java.lang.invoke.LambdaMetafactory;
import java.lang.reflect.Field;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import top.bienvenido.date_24323.b9;
import top.bienvenido.date_24323.c1;
import top.bienvenido.date_24323.ca;
import top.bienvenido.date_24323.d2;
import top.bienvenido.date_24323.l4;
import top.bienvenido.date_24323.r2;
import top.bienvenido.date_24323.s2;
import top.bienvenido.date_24323.u2;
import top.bienvenido.date_24323.u4;
import top.bienvenido.date_24323.z2;
import top.bienvenido.date_24323.ym3_;
import top.bienvenido.date_24323.ym4_;

public final class a3
extends ym3_ {
    public static final a3 ym2_ = new a3();

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static final Unit ym0_(u2 u22, MediaSession.Token token) {
        try {
            Object object = u22.ym0_(token);
            if (object == null) {
                return Unit.INSTANCE;
            }
            u22.ym0_((Object)token, c1.ym0_(object, u4.ym5_));
            return Unit.INSTANCE;
        }
        catch (Exception exception) {}
        return Unit.INSTANCE;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public final void ym0_() {
        block26: {
            block23: {
                block25: {
                    block22: {
                        block21: {
                            v0 = this;
                            this = u4.ym5_;
                            v0.ym0_ = this;
                            if ((this = b9.ym0_("media_session", (d2)this, null)) == null) {
                                return;
                            }
                            v1 = this;
                            this = v2;
                            v2 = new z2();
                            v1.ym0_.ym0_(-63461894, this);
                            try {
                                this = MediaSession.Token.class.getDeclaredField("mBinder");
                            }
                            catch (Exception v3) {
                                var1_1 = u2.ym0_;
                                break block21;
                            }
                            {
                                this.setAccessible(true);
                                if ((this.getModifiers() & 8) == 0 && !this.getType().isPrimitive()) ** GOTO lbl21
                            }
                            var1_1 = v4;
                            {
                                v4 = new r2((Field)this);
                                break block21;
lbl21:
                                // 1 sources

                                var1_2 = ca.ym0_.objectFieldOffset((Field)this);
                            }
                            this = v5;
                            {
                                v5 = new s2(var1_2);
                                var1_1 = this;
                            }
                        }
                        l4.ym0_(MediaSession.Token.class, (Function1)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, ym0_(top.bienvenido.date_24323.u2 android.media.session.MediaSession$Token ), (Landroid/media/session/MediaSession$Token;)Lkotlin/Unit;)((u2)var1_1));
                        this = null;
                        if (!ym4_.ym6_) break block25;
                        try {
                            this = Parcel.class.getDeclaredField("sPairedCreators");
                        }
                        catch (Exception v6) {
                            var1_1 = u2.ym0_;
                            break block22;
                        }
                        {
                            this.setAccessible(true);
                            if ((this.getModifiers() & 8) == 0 && !this.getType().isPrimitive()) ** GOTO lbl40
                        }
                        var1_1 = v7;
                        {
                            v7 = new r2((Field)this);
                            break block22;
lbl40:
                            // 1 sources

                            var1_3 = ca.ym0_.objectFieldOffset((Field)this);
                        }
                        this = v8;
                        {
                            v8 = new s2(var1_3);
                            var1_1 = this;
                        }
                    }
                    this = var1_1.ym0_(null);
                    if (ym4_.ym7_ && this == null) {
                        return;
                    }
                }
                if (this != null) break block26;
                try {
                    this = Parcel.class.getDeclaredField("mCreators");
                }
                catch (Exception v9) {
                    var1_1 = u2.ym0_;
                    break block23;
                }
                {
                    this.setAccessible(true);
                    if ((this.getModifiers() & 8) == 0 && !this.getType().isPrimitive()) ** GOTO lbl61
                }
                var1_1 = v10;
                {
                    v10 = new r2((Field)this);
                    break block23;
lbl61:
                    // 1 sources

                    var1_4 = ca.ym0_.objectFieldOffset((Field)this);
                }
                this = v11;
                {
                    v11 = new s2(var1_4);
                    var1_1 = this;
                }
            }
            this = var1_1.ym0_(null);
        }
        if (this == null) return;
        v12 = this;
        synchronized (v12) {
            block24: {
                try {
                    var1_1 = ((Map)v12).values().iterator();
                    while (var1_1.hasNext()) {
                        ((Map)var1_1.next()).clear();
                    }
                }
                catch (Throwable v13) {
                    break block24;
                }
                return;
            }
            // ** MonitorExit[this] (shouldn't be in output)
            throw v13;
        }
    }
}

