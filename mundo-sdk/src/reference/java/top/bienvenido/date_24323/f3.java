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
import top.bienvenido.date_24323.e3;

public final class f3
extends c9 {
    public final /* synthetic */ IAccountManagerResponse ym7_;
    public final /* synthetic */ Account ym13_djym14_;

    public f3(IAccountManagerResponse iAccountManagerResponse, Account account, String string, String string2) {
        this.ym7_ = iAccountManagerResponse;
        this.ym13_djym14_ = account;
        super(iAccountManagerResponse, string, false, false, string2, false, false);
    }

    @Override
    public final void ym13_djym14_() {
        IAccountAuthenticator iAccountAuthenticator = this.ym20_;
        if (iAccountAuthenticator != null) {
            iAccountAuthenticator.getAccountCredentialsForCloning((IAccountAuthenticatorResponse)this, this.ym13_djym14_);
            return;
        }
    }

    @Override
    public final void onResult(Bundle bundle) {
        if (bundle != null && bundle.getBoolean("booleanResult", false)) {
            Account account = this.ym13_djym14_;
            String string = account.type;
            String string2 = account.name;
            new e3(this.ym7_, account, bundle, string, string2).ym18_5ym19_();
            return;
        }
        super.onResult(bundle);
    }
}

