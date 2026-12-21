/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.mundo.supervisor;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.net.Uri;
import android.os.Bundle;
import kotlin.Metadata;
import top.bienvenido.date_24323.b1;
import top.bienvenido.date_24323.e4;
import top.bienvenido.date_24323.e5;
import top.bienvenido.date_24323.l6;
import top.bienvenido.date_24323.m3;
import top.bienvenido.date_24323.n6;
import top.bienvenido.date_24323.o3;
import top.bienvenido.date_24323.p3;
import top.bienvenido.date_24323.p4;
import top.bienvenido.date_24323.q4;
import top.bienvenido.date_24323.r5;
import top.bienvenido.date_24323.w3;

@Metadata(mv={2, 2, 0}, k=1, d1={"ym26_\f\nym116_\nym116_\nym119_\bym219_2ym119_0ym123_Bym137_\bym253_"}, d2={"Ltop/bienvenido/mundo/supervisor/MundoSupervisorProvider;", "Landroid/content/ContentProvider;", "<init>", "()V", "mundo"}, xi=48)
public final class MundoSupervisorProvider
extends ContentProvider {
    public final boolean onCreate() {
        p3.ym2_();
        l6.ym8_ziweiym9_piyanym10_.ym5_ = n6.ym2_;
        e5.ym8_ziweiym9_piyanym10_.ym5_ = r5.ym2_;
        p4.ym8_ziweiym9_piyanym10_.ym5_ = q4.ym2_;
        e4.ym8_ziweiym9_piyanym10_.ym5_ = w3.ym2_;
        o3.ym8_ziweiym9_piyanym10_.ym5_ = m3.ym2_;
        return true;
    }

    public final int delete(Uri uri, String string, String[] stringArray) {
        return 0;
    }

    public final int update(Uri uri, ContentValues contentValues, String string, String[] stringArray) {
        return 0;
    }

    public final Bundle call(String string, String string2, Bundle bundle) {
        b1.ym0_.getClass();
        return b1.ym2_;
    }
}
