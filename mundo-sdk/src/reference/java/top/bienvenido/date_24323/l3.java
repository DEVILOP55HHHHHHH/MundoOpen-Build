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

public final class l3
extends c9 {
    public final /* synthetic */ Account ym7_;
    public final /* synthetic */ String ym13_djym14_;
    public final /* synthetic */ Bundle ym23_;

    public l3(boolean bl, Account account, String string, Bundle bundle, IAccountManagerResponse iAccountManagerResponse, String string2, String string3) {
        this.ym7_ = account;
        this.ym13_djym14_ = string;
        this.ym23_ = bundle;
        super(iAccountManagerResponse, string2, bl, true, string3, false, true);
    }

    @Override
    public final void ym13_djym14_() {
        IAccountAuthenticator iAccountAuthenticator = this.ym20_;
        if (iAccountAuthenticator != null) {
            IAccountAuthenticator iAccountAuthenticator2 = iAccountAuthenticator;
            l3 l32 = this;
            iAccountAuthenticator = l32.ym7_;
            String string = l32.ym13_djym14_;
            Bundle bundle = l32.ym23_;
            iAccountAuthenticator2.updateCredentials((IAccountAuthenticatorResponse)this, (Account)iAccountAuthenticator, string, bundle);
            return;
        }
    }
}

