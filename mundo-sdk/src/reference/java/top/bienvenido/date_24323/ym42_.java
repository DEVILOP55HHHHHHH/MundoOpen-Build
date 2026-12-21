/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.accounts.AuthenticatorDescription;
import java.lang.reflect.Method;
import top.bienvenido.date_24323.b0;
import top.bienvenido.date_24323.d2;
import top.bienvenido.date_24323.o3;

public final class ym42_
extends d2 {
    public static final AuthenticatorDescription[] ym0_(b0 b02) {
        return b02.ym8_ziweiym9_piyanym10_();
    }

    @Override
    public final Object ym0_(Object object, Method method, Object[] objectArray) {
        AuthenticatorDescription[] authenticatorDescriptionArray = (AuthenticatorDescription[])o3.ym8_ziweiym9_piyanym10_.ym0_(ym42_::ym0_);
        if (authenticatorDescriptionArray == null) {
            return new AuthenticatorDescription[0];
        }
        return authenticatorDescriptionArray;
    }
}

