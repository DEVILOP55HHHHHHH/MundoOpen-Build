/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import top.bienvenido.date_24323.b3;
import top.bienvenido.date_24323.g4;
import top.bienvenido.date_24323.i4;
import top.bienvenido.mundo.manifest.MundoService;

public abstract class j4 {
    public static final ArrayList ym12_ = new ArrayList();
    public final Function1 ym0_;
    public final String ym2_;
    public Object ym5_;

    public j4(Function1 function1, String string) {
        this.ym0_ = function1;
        this.ym2_ = string;
        try {
            ym12_.add(arg_0 -> j4.ym0_(this, arg_0));
        }
        catch (Exception exception) {
            return;
        }
    }

    public static final Unit ym0_(j4 j42, Bundle bundle) {
        if ((bundle = bundle.getBinder(j42.ym2_)) != null) {
            Object object = j42.ym0_.invoke((Object)bundle);
            if (object != null) {
                g4 g42;
                g4 g43 = g42;
                g42 = new g4((IBinder)bundle, j42);
                bundle.linkToDeath((IBinder.DeathRecipient)g43, 0);
            } else {
                object = null;
            }
            j42.ym5_ = object;
        }
        return Unit.INSTANCE;
    }

    public final Object ym0_() {
        Object object = this.ym5_;
        if (object == null) {
            i4.ym0_();
            return this.ym5_;
        }
        return object;
    }

    public final Object ym0_(Function1 function1) {
        try {
            return function1.invoke(j42.ym0_());
        }
        catch (Exception exception) {
            Intent intent;
            try {
                j4 j42 = b3.ym0_;
            }
            catch (Exception exception2) {}
            function1 = intent;
            intent = new Intent((Context)j42, MundoService.Companion.STUB.class);
            j42.startService((Intent)function1);
            return null;
        }
    }
}

