/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.app.Notification;
import android.app.NotificationChannel;
import android.provider.Settings;
import java.util.ArrayList;
import java.util.List;
import kotlin.text.StringsKt;
import top.bienvenido.date_24323.b3;
import top.bienvenido.date_24323.f4;
import top.bienvenido.date_24323.p2;
import top.bienvenido.date_24323.ym62_;
import top.bienvenido.date_24323.ym4_;

public abstract class ym63_ {
    public static final p2 ym0_ = new p2("mId");
    public static final p2 ym2_ = new p2("mType");
    public static final p2 ym5_ = new p2("mObj1");
    public static final p2 ym12_ = new p2("mString1");
    public static final p2 ym8_ziweiym9_piyanym10_ = new p2("mInt1");
    public static final p2 ym15_ = new p2("mChannelId");

    public static void ym0_(NotificationChannel notificationChannel, String string) {
        block9: {
            String string2;
            p2 p22;
            block10: {
                if (!StringsKt.startsWith$default((String)notificationChannel.getId(), (String)ym62_.ym0_((String)string), (boolean)false, (int)2, null)) break block9;
                NotificationChannel notificationChannel2 = notificationChannel;
                p22 = ym0_;
                string2 = notificationChannel2.getId();
                try {
                    string = ym62_.ym0_((String)string);
                }
                catch (Exception exception) {}
                if (!StringsKt.startsWith$default((String)string2, (String)string, (boolean)false, (int)2, null)) break block10;
                string2 = string2.substring(string.length());
            }
            try {
                p22.ym2_.ym0_((Object)notificationChannel, (Object)string2);
            }
            catch (Exception exception) {}
        }
    }

    public static void ym0_(List object, String string) {
        block5: {
            new ArrayList();
            try {
                object = object.iterator();
            }
            catch (Exception exception) {}
            while (true) {
                if (!object.hasNext()) break block5;
                break;
            }
            {
                ym63_.ym0_((NotificationChannel)object.next(), string);
                continue;
            }
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void ym0_(Notification var0, String var1_1) {
        try {
            if (!ym4_.ym8_ziweiym9_piyanym10_) ** GOTO lbl17
            var2_2 = var0.getChannelId();
            if (var2_2 != null) {
            }
            ** GOTO lbl-1000
        }
        catch (Exception v0) {
            return;
        }
        {
            if (var2_2.length() == 0) ** GOTO lbl-1000
            v1 = ym62_.ym0_((String)var1_1, (String)var2_2);
        }
lbl11:
        // 2 sources

        while (true) {
            var1_1 = v1;
            ** GOTO lbl16
            break;
        }
lbl-1000:
        // 2 sources

        {
            v1 = ym62_.ym0_((String)var1_1, (String)"default_channel");
            ** continue;
lbl16:
            // 1 sources

            ym63_.ym15_.ym2_.ym0_((Object)var0, (Object)var1_1);
lbl17:
            // 2 sources

            if (!f4.ym15_) ** GOTO lbl29
            if (!ym4_.ym2_) ** GOTO lbl24
            var1_1 = var0.getSmallIcon();
            if (var1_1 == null) ** GOTO lbl22
        }
        {
            ym63_.ym0_(var1_1);
lbl22:
            // 2 sources

            if ((var1_1 = var0.getLargeIcon()) == null) ** GOTO lbl24
        }
        {
            ym63_.ym0_(var1_1);
lbl24:
            // 3 sources

            v2 = var0;
            v2.tickerView = null;
            v2.contentView = null;
            v2.bigContentView = null;
            v2.headsUpContentView = null;
lbl29:
            // 2 sources

            v3 = var0;
            v3.icon = 0x10D0000;
            v3.flags &= -3;
            if (v3.sound == null) return;
            var0.sound = Settings.System.DEFAULT_NOTIFICATION_URI;
            return;
        }
    }

    public static void ym0_(Object object) {
        Object object2;
        p2 p22;
        try {
            p22 = ym2_;
            object2 = 2;
        }
        catch (Exception exception) {
            return;
        }
        p22.ym2_.ym0_(object, object2);
        p2 p23 = ym5_;
        object2 = b3.ym0_.getResources();
        p23.ym2_.ym0_(object, object2);
        p2 p24 = ym12_;
        object2 = b3.ym2_;
        p24.ym2_.ym0_(object, object2);
        p2 p25 = ym8_ziweiym9_piyanym10_;
        object2 = 0x10D0000;
        p25.ym2_.ym0_(object, object2);
    }
}
