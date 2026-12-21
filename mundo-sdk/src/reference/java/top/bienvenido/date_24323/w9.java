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

public final class w9
extends c9 {
    public final Account ym7_;
    public final String[] ym13_djym14_;

    public w9(IAccountManagerResponse iAccountManagerResponse, Account account, String[] stringArray) {
        w9 w92 = object;
        Account account2 = account;
        Object object = account2.type;
        String string = account2.name;
        super(iAccountManagerResponse, (String)object, false, true, string, false, false);
        w92.ym7_ = account;
        w92.ym13_djym14_ = stringArray;
    }

    @Override
    public final void ym13_djym14_() {
        block6: {
            block5: {
                IAccountAuthenticator iAccountAuthenticator;
                try {
                    iAccountAuthenticator = this.ym20_;
                    if (iAccountAuthenticator == null) break block5;
                }
                catch (Exception exception) {}
                IAccountAuthenticator iAccountAuthenticator2 = iAccountAuthenticator;
                w9 w92 = this;
                w9 w93 = w92;
                iAccountAuthenticator = w92.ym7_;
                String[] stringArray = w93.ym13_djym14_;
                iAccountAuthenticator2.hasFeatures((IAccountAuthenticatorResponse)this, (Account)iAccountAuthenticator, stringArray);
                return;
                break block6;
            }
            return;
        }
        this.onError(1, "remote exception");
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public final void onResult(Bundle var1_1) {
        if ((this /* !! */  = this /* !! */ .ym7_()) == null) return;
        if (var1_1 != null) ** GOTO lbl-1000
        try {
            this /* !! */ .onError(5, "null bundle");
            return;
        }
        catch (Exception v0) {
            return;
        }
lbl-1000:
        // 1 sources

        {
            v1 = this /* !! */ ;
        }
        {
            v2 = new Bundle();
            this /* !! */  = "booleanResult";
            v2.putBoolean((String)this /* !! */ , var1_1.getBoolean("booleanResult", false));
            v1.onResult(v2);
            return;
        }
    }
}

