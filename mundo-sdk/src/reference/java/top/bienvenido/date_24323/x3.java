/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.os.Binder;
import android.os.IBinder;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.Deque;
import top.bienvenido.date_24323.s5;

public final class x3
extends Binder {
    public final ActivityInfo ym0_;
    public final Reference ym2_;
    public final s5 ym5_;
    public final Intent ym12_;
    public final String ym8_ziweiym9_piyanym10_;
    public IBinder ym15_;
    public int ym1_;
    public Deque ym20_;

    public x3(ActivityInfo activityInfo, WeakReference weakReference, s5 s52, Intent intent, String string) {
        this.ym0_ = activityInfo;
        this.ym2_ = weakReference;
        this.ym5_ = s52;
        this.ym12_ = intent;
        this.ym8_ziweiym9_piyanym10_ = string;
        this.ym1_ = -1;
    }
}

