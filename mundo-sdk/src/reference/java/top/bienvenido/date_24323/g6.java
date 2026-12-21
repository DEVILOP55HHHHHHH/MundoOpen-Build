/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import java.net.Authenticator;
import java.net.PasswordAuthentication;

public final class g6
extends Authenticator {
    public final /* synthetic */ String ym0_;
    public final /* synthetic */ char[] ym2_;

    public g6(String string, char[] cArray) {
        this.ym0_ = string;
        this.ym2_ = cArray;
    }

    @Override
    public final PasswordAuthentication getPasswordAuthentication() {
        if (((Authenticator)((Object)string)).getRequestorType() == Authenticator.RequestorType.PROXY) {
            g6 g62 = string;
            String string = g62.ym0_;
            return new PasswordAuthentication(string, g62.ym2_);
        }
        return super.getPasswordAuthentication();
    }
}

