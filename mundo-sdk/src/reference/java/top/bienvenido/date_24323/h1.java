/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.app.job.JobInfo;
import java.lang.reflect.Method;
import top.bienvenido.date_24323.d2;
import top.bienvenido.date_24323.f4;
import top.bienvenido.date_24323.i1;
import top.bienvenido.mundo.blockade.sm.ym0_;

public final class h1
extends ym0_ {
    @Override
    public final Object ym0_(Object object, Method method, Object[] objectArray) {
        block5: {
            if (f4.ym0_) {
                JobInfo jobInfo;
                try {
                    jobInfo = (JobInfo)d2.ym0_(objectArray, JobInfo.class);
                    if (jobInfo == null) break block5;
                }
                catch (Throwable throwable) {}
                JobInfo jobInfo2 = jobInfo;
                i1.ym2_.getClass();
                i1.ym0_(jobInfo2);
            }
        }
        return super.ym0_(object, method, objectArray);
    }
}

