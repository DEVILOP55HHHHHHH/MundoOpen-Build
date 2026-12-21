/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.accounts.Account;
import android.accounts.IAccountAuthenticator;
import android.accounts.IAccountAuthenticatorResponse;
import android.accounts.IAccountManagerResponse;
import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;
import top.bienvenido.date_24323.c9;
import top.bienvenido.date_24323.m3;
import top.bienvenido.date_24323.ym0_;

public final class e3
extends c9 {
    public final /* synthetic */ Account ym7_;
    public final /* synthetic */ Bundle ym13_djym14_;

    public e3(IAccountManagerResponse iAccountManagerResponse, Account account, Bundle bundle, String string, String string2) {
        this.ym7_ = account;
        this.ym13_djym14_ = bundle;
        super(iAccountManagerResponse, string, false, false, string2, false, false);
    }

    @Override
    public final void ym13_djym14_() {
        IAccountAuthenticator iAccountAuthenticator = m3.ym5_.ym0_.iterator();
        while (iAccountAuthenticator.hasNext()) {
            if (!Intrinsics.areEqual((Object)((ym0_)iAccountAuthenticator.next()).ym0_, (Object)this.ym7_)) continue;
            iAccountAuthenticator = this.ym20_;
            if (iAccountAuthenticator == null) break;
            IAccountAuthenticator iAccountAuthenticator2 = iAccountAuthenticator;
            e3 e32 = this;
            iAccountAuthenticator = e32.ym7_;
            Bundle bundle = e32.ym13_djym14_;
            iAccountAuthenticator2.addAccountFromCredentials((IAccountAuthenticatorResponse)this, (Account)iAccountAuthenticator, bundle);
            return;
        }
    }
}

