/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import kotlin.Unit;
import top.bienvenido.date_24323.l6;
import top.bienvenido.date_24323.s0;
import top.bienvenido.date_24323.xxxym51_;
import top.bienvenido.date_24323.ym64_;
import top.bienvenido.date_24323.ym4_;

public abstract class q3
extends Activity {
    public static final Unit ym0_(Intent intent, String string, s0 s02) {
        s02.ym0_(intent, string);
        return Unit.INSTANCE;
    }

    public final void onCreate(Bundle bundle) {
        q3 q32 = this;
        super.onCreate(null);
        q32.finishAndRemoveTask();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void onDestroy() {
        q3 q32 = q33;
        super.onDestroy();
        try {
            String string;
            q3 q33 = q32.getIntent();
            if (ym4_.ym18_5ym19_) {
                ym64_.ym0_();
            }
            try {
                string = q33.getStringExtra("user");
            }
            catch (Exception exception) {
                string = null;
            }
            if (string == null) {
                return;
            }
            q33 = xxxym51_.ym0_((Intent)q33);
            if (q33 == null) return;
            q33 = (Intent)q33.getFirst();
            if (q33 == null) return;
            Unit cfr_ignored_0 = (Unit)l6.ym8_ziweiym9_piyanym10_.ym0_(arg_0 -> q3.ym0_((Intent)q33, string, arg_0));
        }
        finally {
            return;
        }
    }
}

