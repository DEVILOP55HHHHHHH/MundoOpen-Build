/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.accounts.IAccountAuthenticator;
import android.accounts.IAccountAuthenticatorResponse;
import android.accounts.IAccountManagerResponse;
import top.bienvenido.date_24323.c9;

public final class g3
extends c9 {
    public g3(String string, boolean bl, IAccountManagerResponse iAccountManagerResponse) {
        super(iAccountManagerResponse, string, bl, true, null, false, false);
    }

    @Override
    public final void ym13_djym14_() {
        IAccountAuthenticator iAccountAuthenticator = this.ym20_;
        if (iAccountAuthenticator != null) {
            iAccountAuthenticator.editProperties((IAccountAuthenticatorResponse)this, this.ym0_);
            return;
        }
    }
}

