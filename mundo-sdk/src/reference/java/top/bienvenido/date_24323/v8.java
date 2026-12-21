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
import top.bienvenido.date_24323.m3;

public final class v8
extends c9 {
    public final Account ym7_;

    public v8(IAccountManagerResponse iAccountManagerResponse, Account account, boolean bl) {
        v8 v82 = object;
        Account account2 = account;
        Object object = account2.type;
        String string = account2.name;
        super(iAccountManagerResponse, (String)object, bl, true, string, false, false);
        v82.ym7_ = account;
    }

    @Override
    public final void ym13_djym14_() {
        IAccountAuthenticator iAccountAuthenticator = this.ym20_;
        if (iAccountAuthenticator != null) {
            iAccountAuthenticator.getAccountRemovalAllowed((IAccountAuthenticatorResponse)this, this.ym7_);
            return;
        }
    }

    @Override
    public final void onResult(Bundle bundle) {
        if (bundle != null && bundle.containsKey("booleanResult") && !bundle.containsKey("intent")) {
            m3 m32;
            if (bundle.getBoolean("booleanResult")) {
                m32 = m3.ym2_;
                m32.getClass();
                m3.ym12_(this.ym7_);
            }
            if ((m32 = this.ym7_()) != null) {
                try {
                    m32.onResult(bundle);
                }
                catch (Exception exception) {}
            }
        }
        super.onResult(bundle);
    }
}

