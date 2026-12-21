/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.content.ComponentName;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import kotlin.Triple;
import top.bienvenido.date_24323.b3;
import top.bienvenido.date_24323.x3;
import top.bienvenido.mundo.manifest.MundoActivity;
import top.bienvenido.mundo.manifest.MundoReceiver;

public abstract class xxxym51_ {
    public static Intent ym0_(Intent intent, int n10, x3 x32, boolean bl, String string) {
        Bundle bundle;
        ComponentName componentName;
        Intent intent2;
        String string2 = MundoActivity.Companion.STUB.class.getName() + n10;
        Intent intent3 = intent2;
        intent2 = new Intent();
        String string3 = b3.ym2_;
        if (bl) {
            string2 = string2 + "H";
        }
        ComponentName componentName2 = componentName;
        componentName2(string3, string2);
        string2 = intent3.setComponent(componentName2);
        intent3 = bundle;
        new Bundle().putParcelable("android.intent.extra.INTENT", (Parcelable)intent);
        intent3.putBinder(x3.class.getName(), (IBinder)x32);
        if (string != null) {
            intent3.putString(String.class.getName(), string);
        }
        Intent intent4 = intent3;
        intent4.putString("user", x32.ym5_.ym5_);
        return string2.putExtras((Bundle)intent4).setType(String.valueOf(intent.filterHashCode()));
    }

    public static Intent ym0_(Intent intent, String string) {
        if (intent.getComponent() == null && intent.getPackage() == null) {
            return null;
        }
        String string2 = b3.ym2_;
        intent = new Intent(string2 + ".mundo.receiver.stub").setComponent(new ComponentName(string2, MundoReceiver.class.getName())).putExtra("android.intent.extra.INTENT", (Parcelable)intent);
        if (string != null) {
            Intent intent2 = intent;
            intent2.putExtra(String.class.getName(), string);
            return intent2;
        }
        return intent;
    }

    public static Triple ym0_(Intent intent) {
        Triple triple;
        Intent intent2;
        block7: {
            block6: {
                try {
                    intent = intent.getExtras();
                    if (intent != null) break block6;
                    return null;
                }
                catch (Exception exception) {
                    return null;
                }
            }
            Intent intent3 = intent;
            intent2 = (Intent)intent3.getParcelable("android.intent.extra.INTENT");
            if (intent2 != null) break block7;
            return null;
        }
        Triple triple2 = triple;
        Triple triple3 = triple2;
        Triple triple4 = triple2;
        Intent intent4 = intent2;
        Intent intent5 = intent;
        Intent intent6 = intent5;
        intent = intent5.getBinder(x3.class.getName());
        triple3((Object)intent4, (Object)intent, (Object)intent6.getString(String.class.getName()));
        return triple4;
    }
}

