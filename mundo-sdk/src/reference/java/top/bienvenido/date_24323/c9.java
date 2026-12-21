/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.accounts.Account;
import android.accounts.IAccountAuthenticator;
import android.accounts.IAccountManagerResponse;
import android.content.ClipData;
import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ComponentInfo;
import android.os.Bundle;
import android.os.IBinder;
import kotlin.jvm.internal.Intrinsics;
import top.bienvenido.date_24323.m1;
import top.bienvenido.date_24323.m3;
import top.bienvenido.date_24323.u8;
import top.bienvenido.date_24323.w3;
import top.bienvenido.date_24323.ym0_;
import top.bienvenido.mundo.common.ext.MundoAccountSession;
import top.bienvenido.mundo.common.ext.MundoServiceConnection;

public abstract class c9
extends MundoAccountSession
implements IBinder.DeathRecipient,
ServiceConnection {
    public static final u8 ym6_ = new u8();
    public final String ym0_;
    public final boolean ym2_;
    public final boolean ym5_;
    public final String ym12_;
    public final boolean ym8_ziweiym9_piyanym10_;
    public final boolean ym15_;
    public IAccountManagerResponse ym1_;
    public IAccountAuthenticator ym20_;
    public final MundoServiceConnection ym18_5ym19_;

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public c9(IAccountManagerResponse iAccountManagerResponse, String object, boolean bl, boolean bl2, String string, boolean bl3, boolean bl4) {
        block5: {
            void var7_9;
            void var6_8;
            void var5_7;
            void var4_6;
            c9 c92 = this;
            this.ym0_ = object;
            this.ym2_ = bl;
            this.ym5_ = var4_6;
            this.ym12_ = var5_7;
            this.ym8_ziweiym9_piyanym10_ = var6_8;
            this.ym15_ = var7_9;
            c92.ym1_ = iAccountManagerResponse;
            c92.ym18_5ym19_ = new MundoServiceConnection(this);
            object = ym6_;
            int n10 = ((Object)((Object)this)).toString().hashCode();
            synchronized (object) {
                ((u8)object).ym0_.ym0_(n10, (Object)this);
                // MONITOREXIT @DISABLED, blocks:[0, 2] lbl16 : MonitorExitStatement: MONITOREXIT : object
                if (iAccountManagerResponse == null) break block5;
            }
            try {
                iAccountManagerResponse.asBinder().linkToDeath((IBinder.DeathRecipient)this, 0);
                return;
            }
            catch (Exception exception) {
                this.ym1_ = null;
                this.ym6_();
                return;
            }
        }
    }

    public static void ym0_(Bundle bundle) {
        if ((bundle = (Intent)bundle.getParcelable("intent")) != null && bundle.getClipData() == null) {
            bundle.setClipData(ClipData.newPlainText(null, null));
            return;
        }
    }

    public final IAccountManagerResponse ym7_() {
        IAccountManagerResponse iAccountManagerResponse = this.ym1_;
        if (iAccountManagerResponse == null) {
            this.ym6_();
            return null;
        }
        this.ym6_();
        return iAccountManagerResponse;
    }

    public final void binderDied() {
        this.ym1_ = null;
        this.ym6_();
    }

    public final void ym18_5ym19_() {
        m3.ym2_.getClass();
        Object object = (m1)((Object)m3.ym5_.ym2_.get(this.ym0_));
        if (object != null) {
            Intent intent;
            Intent intent2 = intent;
            intent2("android.accounts.AccountAuthenticator");
            m1 m12 = object = object.ym0_;
            object = ((ComponentInfo)m12).packageName;
            intent.setComponent(new ComponentName((String)object, ((ComponentInfo)m12).name));
            if (w3.ym2_.ym2_(intent2, (IBinder)this.ym18_5ym19_, "0") != -1) {
                return;
            }
        }
        this.onError(1, "bind failure");
    }

    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.ym20_ = IAccountAuthenticator.Stub.asInterface((IBinder)iBinder);
        try {
            this.ym13_djym14_();
            return;
        }
        catch (Exception exception) {
            this.onError(1, "remote exception");
            return;
        }
    }

    public final void onServiceDisconnected(ComponentName componentName) {
        if ((this = this.ym7_()) != null) {
            try {
                this.onError(1, "disconnected");
                return;
            }
            catch (Exception exception) {
                return;
            }
        }
    }

    public abstract void ym13_djym14_();

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void onResult(Bundle var1_2) {
        block27: {
            block24: {
                block23: {
                    if (var1_2 == null) break block27;
                    v0 = var1_2;
                    var2_3 = v0.getBoolean("booleanResult", false);
                    var3_8 = v0.containsKey("authAccount") != false && var1_2.containsKey("accountType") != false;
                    var2_3 = this.ym15_ != false && (var2_3 != false || var3_8 != false);
                    if (!var2_3 && !this.ym8_ziweiym9_piyanym10_) break block27;
                    v1 = this;
                    var3_9 = v1.ym12_;
                    var4_12 = v1.ym0_;
                    m3.ym2_.getClass();
                    try {
                        var5_13 = m3.ym5_.ym0_.iterator();
lbl14:
                        // 2 sources

                        while (var5_13.hasNext()) {
                            var6_14 = ((ym0_)var5_13.next()).ym0_;
                            ** GOTO lbl-1000
                        }
                        break block23;
                    }
                    catch (Exception v2) {
                        ** GOTO lbl21
                    }
lbl-1000:
                    // 1 sources

                    {
                        if (!Intrinsics.areEqual((Object)var6_14.type, (Object)var4_12) || !Intrinsics.areEqual((Object)var6_14.name, (Object)var3_9)) ** GOTO lbl14
lbl21:
                        // 2 sources

                        var3_10 = true;
                        break block24;
                    }
                }
                var3_10 = false;
            }
            if (var2_3 && var3_10) {
                var2_4 = m3.ym2_;
                var5_13 = this.ym12_;
                if (var5_13 == null) {
                    var5_13 = "com.google";
                }
                var4_12 = new Account((String)var5_13, this.ym0_);
                var2_4.getClass();
                try {
                    for (Object var5_13 : m3.ym5_.ym0_) {
                        if (!Intrinsics.areEqual((Object)var5_13.ym0_, (Object)var4_12)) continue;
                        var5_13.ym8_ziweiym9_piyanym10_ = System.currentTimeMillis();
                        break;
                    }
                }
                catch (Exception v3) {}
            }
            if (this.ym8_ziweiym9_piyanym10_) {
                block26: {
                    var2_5 = -1L;
                    if (var3_10) {
                        var2_6 = m3.ym2_;
                        var4_12 = this.ym12_;
                        if (var4_12 == null) {
                            var4_12 = "com.google";
                        }
                        var3_11 = new Account((String)var4_12, this.ym0_);
                        var2_6.getClass();
                        try {
                            for (Object var4_12 : m3.ym5_.ym0_) {
                                if (!Intrinsics.areEqual((Object)var4_12.ym0_, (Object)var3_11)) continue;
                                var2_5 = var4_12.ym8_ziweiym9_piyanym10_;
                                break block26;
                            }
                        }
                        catch (Exception v4) {}
                        var2_5 = -1L;
                    }
                }
                var1_2.putLong("lastAuthenticatedTime", var2_5);
            }
        }
        if (var1_2 != null) {
            c9.ym0_(var1_2);
        }
        var2_7 = this.ym2_ != false && var1_2 != null && var1_2.containsKey("intent") != false ? this.ym1_ : this.ym7_();
        if (var2_7 == null) return;
        if (var1_2 != null) ** GOTO lbl-1000
        try {
            var2_7.onError(5, "null bundle returned");
            return;
        }
        catch (Exception v5) {
            return;
        }
lbl-1000:
        // 1 sources

        {
            if (this.ym5_) {
                var1_2.remove("authtoken");
            }
            if (var1_2.getInt("errorCode", -1) > 0) {
                v6 = var1_2;
                var0_1 = v6.getInt("errorCode");
                var2_7.onError(var0_1, v6.getString("errorMessage"));
                return;
            }
            var2_7.onResult(var1_2);
        }
    }

    @Override
    public final void onRequestContinued() {
    }

    @Override
    public final void onError(int n10, String string) {
        if ((this = this.ym7_()) != null) {
            try {
                this.onError(n10, string);
                return;
            }
            catch (Exception exception) {
                return;
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void ym6_() {
        block4: {
            u8 u82 = ym6_;
            int n10 = ((Object)((Object)this)).toString().hashCode();
            synchronized (u82) {
                // MONITOREXIT @DISABLED, blocks:[0, 1] lbl5 : MonitorExitStatement: MONITOREXIT : u82
                if (!u82.ym0_.ym2_(n10)) {
                    return;
                }
                u82 = this.ym1_;
                if (u82 == null) break block4;
            }
            u82.asBinder().unlinkToDeath((IBinder.DeathRecipient)this, 0);
            this.ym1_ = null;
        }
        if (this.ym20_ == null) return;
        this.ym20_ = null;
        w3.ym2_.ym5_((IBinder)this.ym18_5ym19_);
    }
}

