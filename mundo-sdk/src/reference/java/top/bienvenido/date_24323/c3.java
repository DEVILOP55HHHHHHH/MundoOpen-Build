/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.accounts.IAccountAuthenticator;
import android.accounts.IAccountAuthenticatorResponse;
import android.accounts.IAccountManagerResponse;
import android.os.Bundle;
import top.bienvenido.date_24323.c9;

public final class c3
extends c9 {
    public final /* synthetic */ String ym7_;
    public final /* synthetic */ String[] ym13_djym14_;
    public final /* synthetic */ Bundle ym23_;

    public c3(String string, boolean bl, String string2, String[] stringArray, Bundle bundle, IAccountManagerResponse iAccountManagerResponse) {
        this.ym7_ = string2;
        this.ym13_djym14_ = stringArray;
        this.ym23_ = bundle;
        super(iAccountManagerResponse, string, bl, true, null, false, true);
    }

    @Override
    public final void ym13_djym14_() {
        Object object = this.ym20_;
        if (object != null) {
            IAccountAuthenticator iAccountAuthenticator = object;
            c3 c32 = this;
            object = c32.ym0_;
            String string = c32.ym7_;
            String[] stringArray = c32.ym13_djym14_;
            Bundle bundle = c32.ym23_;
            iAccountAuthenticator.addAccount((IAccountAuthenticatorResponse)this, (String)object, string, stringArray, bundle);
            return;
        }
    }
}

