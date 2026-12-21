/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.accounts.Account;
import top.bienvenido.date_24323.aa;
import top.bienvenido.date_24323.x9;
import top.bienvenido.date_24323.z9;

public final class ba {
    public final z9 ym0_;

    public ba() {
        z9 z92;
        Object object = z92;
        z92 = new z9();
        v1.ym0_ = object;
    }

    public final aa ym0_(Account object, String object2) {
        x9 x92;
        x9 x93 = x92;
        x92 = new x9((Account)object, (String)object2);
        object2 = (aa)((ba)((Object)string)).ym0_.get(x93);
        long l10 = System.currentTimeMillis();
        if (object2 != null && l10 < ((aa)object2).ym2_) {
            return object2;
        }
        if (object2 != null) {
            ba ba2 = string;
            String string = object.type;
            object = ((aa)object2).ym0_;
            ba2.ym0_.ym0_(string, (String)object);
        }
        return null;
    }
}

