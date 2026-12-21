/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.app.job.IJobCallback;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.content.ComponentName;
import android.content.Intent;
import android.os.IBinder;
import android.os.IInterface;
import java.lang.invoke.LambdaMetafactory;
import kotlin.jvm.functions.Function1;
import top.bienvenido.date_24323.c1;
import top.bienvenido.date_24323.ca;
import top.bienvenido.date_24323.e4;
import top.bienvenido.date_24323.f0;
import top.bienvenido.date_24323.f4;
import top.bienvenido.date_24323.h6;
import top.bienvenido.date_24323.n4;
import top.bienvenido.date_24323.o;
import top.bienvenido.date_24323.p2;
import top.bienvenido.date_24323.r2;
import top.bienvenido.date_24323.s2;
import top.bienvenido.date_24323.u2;
import top.bienvenido.date_24323.w3;
import top.bienvenido.date_24323.ym4_;

public abstract class y5
extends JobService {
    public final p2 ym0_;
    public final u2 ym2_;

    /*
     * Unable to fully structure code
     */
    public y5() {
        block9: {
            block10: {
                block8: {
                    super();
                    this.ym0_ = new p2("extras");
                    if (!ym4_.ym7_) break block10;
                    var1_1 = JobParameters.class.getDeclaredField("callback");
                    var1_1.setAccessible(true);
                    if ((var1_1.getModifiers() & 8) != 0) break block8;
                    if (!var1_1.getType().isPrimitive()) ** GOTO lbl16
                }
                var2_3 = v0;
                v0 = new r2(var1_1);
                break block9;
lbl16:
                // 1 sources

                var1_2 = ca.ym0_.objectFieldOffset(var1_1);
                var3_4 = v1;
                try {
                    v1 = new s2(var1_2);
                    var2_3 = var3_4;
                }
                catch (Exception v2) {
                    var2_3 = u2.ym0_;
                }
                break block9;
            }
            var2_3 = u2.ym0_;
        }
        this.ym2_ = var2_3;
    }

    public static final JobService ym0_(ComponentName object, f0 f02) {
        if ((object = f02.ym0_((ComponentName)object, f4.ym12_)) != null) {
            h6.ym2_.getClass();
            object = h6.ym38_3ym39_.get(object);
            if (object instanceof JobService) {
                return (JobService)object;
            }
            return null;
        }
        return null;
    }

    public final void onNetworkChanged(JobParameters jobParameters) {
        if ((this = this.ym0_(jobParameters)) != null) {
            this.onNetworkChanged(jobParameters);
            return;
        }
    }

    public final boolean onStartJob(JobParameters jobParameters) {
        if ((this = this.ym0_(jobParameters)) != null) {
            return this.onStartJob(jobParameters);
        }
        return true;
    }

    public final boolean onStopJob(JobParameters jobParameters) {
        if ((this = this.ym0_(jobParameters)) != null) {
            return this.onStopJob(jobParameters);
        }
        return true;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final int onStartCommand(Intent object, int n10, int n11) {
        String string;
        block5: {
            y5 y52;
            if (object != null) {
                y52 = (Intent)object.getParcelableExtra("android.intent.extra.INTENT");
            }
            y52 = null;
            if (y52 == null) return 2;
            try {
                object = w3.ym2_;
                string = y52.getStringExtra("user");
                if (string != null) break block5;
            }
            catch (Exception exception) {
                return 2;
            }
            string = "0";
        }
        ((w3)object).ym8_ziweiym9_piyanym10_((Intent)y52, string);
        return 2;
    }

    /*
     * Unable to fully structure code
     */
    public final JobService ym0_(JobParameters var1_1) {
        block9: {
            block12: {
                block11: {
                    block10: {
                        if (var1_1 == null) break block9;
                        try {
                            var2_2 = var1_1.getExtras();
                            if (var2_2 == null) break block9;
                        }
                        catch (Throwable v0) {
                            return null;
                        }
                        var3_3 = ComponentName.unflattenFromString((String)var2_2.getString("mundo_base_string", ""));
                        if (var3_3 != null) break block10;
                        return null;
                    }
                    var2_2 = var2_2.getPersistableBundle("mundo_base_bundle");
                    if (var2_2 != null) break block11;
                    return null;
                }
                if (!ym4_.ym7_) ** GOTO lbl27
                var4_4 = (IBinder)this.ym2_.ym0_(var1_1);
                if (var4_4 == null) ** GOTO lbl27
                v1 = this;
                var5_5 = IJobCallback.Stub.asInterface((IBinder)var4_4);
                v1.ym2_.ym0_((Object)var1_1, (Object)new n4(var4_4, (IInterface)c1.ym0_(var5_5, o.ym2_)));
lbl27:
                // 3 sources

                if ((var3_3 = (JobService)e4.ym8_ziweiym9_piyanym10_.ym0_((Function1)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, ym0_(android.content.ComponentName top.bienvenido.date_24323.f0 ), (Ltop/bienvenido/date_24323/f0;)Landroid/app/job/JobService;)((ComponentName)var3_3))) != null) break block12;
                return null;
            }
            this.ym0_.ym2_.ym0_((Object)var1_1, (Object)var2_2);
            return var3_3;
        }
        return null;
    }
}

