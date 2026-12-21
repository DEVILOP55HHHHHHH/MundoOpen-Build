/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.accounts.Account;
import android.accounts.IAccountAuthenticator;
import android.accounts.IAccountAuthenticatorResponse;
import android.accounts.IAccountManagerResponse;
import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
import top.bienvenido.date_24323.c9;
import top.bienvenido.date_24323.m3;

public final class m
extends c9 {
    public final String[] ym7_;
    public Account[] ym13_djym14_;
    public ArrayList ym23_;
    public int ym27_;

    public m(IAccountManagerResponse iAccountManagerResponse, String string, String[] stringArray) {
        super(iAccountManagerResponse, string, false, true, null, false, false);
        this.ym7_ = stringArray;
    }

    @Override
    public final void ym13_djym14_() {
        Account[] accountArray = accountArray3;
        Account[] accountArray2 = accountArray3;
        Account[] accountArray3 = m3.ym2_.ym21_(accountArray3.ym0_);
        accountArray.ym23_ = new ArrayList(accountArray3.length);
        accountArray2.ym13_djym14_ = accountArray3;
        accountArray.ym27_ = 0;
        accountArray2.ym23_();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void ym23_() {
        int n10 = m10.ym27_;
        Object[] objectArray = m10.ym13_djym14_;
        if (n10 >= m10.ym13_djym14_.length) {
            Bundle bundle;
            IAccountManagerResponse iAccountManagerResponse;
            Account[] accountArray;
            int n11;
            Object object = m10.ym7_();
            if (object == null) return;
            try {
                n11 = m10.ym23_.size();
            }
            catch (Exception exception) {
                return;
            }
            {
                accountArray = new Account[n11];
                for (int i10 = 0; i10 < n11; ++i10) {
                    accountArray[i10] = m10.ym23_.get(i10);
                }
            }
            {
                iAccountManagerResponse = object;
            }
            m m10 = bundle;
            {
                m10();
                object = "accounts";
                bundle.putParcelableArray((String)object, (Parcelable[])accountArray);
                iAccountManagerResponse.onResult((Bundle)m10);
                return;
            }
        }
        IAccountAuthenticator iAccountAuthenticator = m10.ym20_;
        if (iAccountAuthenticator == null) {
            return;
        }
        try {
            Account account = objectArray[n10];
            objectArray = m10.ym7_;
            iAccountAuthenticator.hasFeatures((IAccountAuthenticatorResponse)m10, account, (String[])objectArray);
            return;
        }
        catch (Exception exception) {
            m10.onError(1, "remote exception");
            return;
        }
    }

    @Override
    public final void onResult(Bundle bundle) {
        if (bundle == null) {
            this.onError(5, "null bundle");
            return;
        }
        if (bundle.getBoolean("booleanResult", false)) {
            this.ym23_.add(this.ym13_djym14_[this.ym27_]);
        }
        m m10 = this;
        ++m10.ym27_;
        m10.ym23_();
    }
}

