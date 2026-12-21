/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.accounts.Account;
import android.accounts.IAccountAuthenticator;
import android.accounts.IAccountAuthenticatorResponse;
import android.accounts.IAccountManagerResponse;
import android.os.Bundle;
import top.bienvenido.date_24323.c9;

public final class d3
extends c9 {
    public final /* synthetic */ Account ym7_;
    public final /* synthetic */ Bundle ym13_djym14_;

    public d3(boolean bl, Account account, Bundle bundle, IAccountManagerResponse iAccountManagerResponse, String string, String string2) {
        this.ym7_ = account;
        this.ym13_djym14_ = bundle;
        super(iAccountManagerResponse, string, bl, true, string2, true, true);
    }

    @Override
    public final void ym13_djym14_() {
        IAccountAuthenticator iAccountAuthenticator = this.ym20_;
        if (iAccountAuthenticator != null) {
            IAccountAuthenticator iAccountAuthenticator2 = iAccountAuthenticator;
            d3 d32 = this;
            iAccountAuthenticator = d32.ym7_;
            Bundle bundle = d32.ym13_djym14_;
            iAccountAuthenticator2.confirmCredentials((IAccountAuthenticatorResponse)this, (Account)iAccountAuthenticator, bundle);
            return;
        }
    }
}

