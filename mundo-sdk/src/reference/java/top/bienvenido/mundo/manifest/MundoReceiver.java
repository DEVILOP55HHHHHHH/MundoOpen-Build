/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.mundo.manifest;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import kotlin.Metadata;
import top.bienvenido.date_24323.w3;

@Metadata(mv={2, 2, 0}, k=1, d1={"ym26_\f\nym116_\nym116_\nym119_\bym219_2ym119_0ym123_Bym137_\bym253_"}, d2={"Ltop/bienvenido/mundo/manifest/MundoReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "mundo"}, xi=48)
public final class MundoReceiver
extends BroadcastReceiver {
    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void onReceive(Context context, Intent object) {
        block6: {
            try {
                MundoReceiver mundoReceiver = w3.ym2_;
                if (object == null) return;
                context = (Intent)object.getParcelableExtra("android.intent.extra.INTENT");
                if (context == null) {
                    return;
                }
                if ((object = object.getStringExtra(String.class.getName())) != null) break block6;
                object = "0";
            }
            catch (Exception exception) {
                return;
            }
        }
        mundoReceiver.ym2_((Intent)context, (String)object);
    }
}
