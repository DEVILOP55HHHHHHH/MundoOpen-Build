/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.accounts.IAccountAuthenticator;
import android.accounts.IAccountAuthenticatorResponse;
import android.accounts.IAccountManagerResponse;
import android.os.Bundle;
import top.bienvenido.date_24323.c9;

public final class j3
extends c9 {
    public final /* synthetic */ String ym7_;

    public j3(String string, String string2, IAccountManagerResponse iAccountManagerResponse) {
        this.ym7_ = string2;
        super(iAccountManagerResponse, string, false, false, null, false, false);
    }

    @Override
    public final void ym13_djym14_() {
        IAccountAuthenticator iAccountAuthenticator = this.ym20_;
        if (iAccountAuthenticator != null) {
            iAccountAuthenticator.getAuthTokenLabel((IAccountAuthenticatorResponse)this, this.ym7_);
            return;
        }
    }

    @Override
    public final void onResult(Bundle bundle) {
        if (bundle != null) {
            Bundle bundle2;
            j3 j32 = object;
            Object object = bundle.getString("authTokenLabelKey");
            bundle = bundle2;
            new Bundle().putString("authTokenLabelKey", (String)object);
            super.onResult(bundle);
            return;
        }
        super.onResult(bundle);
    }
}

