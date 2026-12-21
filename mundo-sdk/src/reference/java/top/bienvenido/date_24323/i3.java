/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.accounts.Account;
import android.accounts.IAccountAuthenticator;
import android.accounts.IAccountAuthenticatorResponse;
import android.accounts.IAccountManagerResponse;
import android.content.Intent;
import android.os.Bundle;
import top.bienvenido.date_24323.aa;
import top.bienvenido.date_24323.ba;
import top.bienvenido.date_24323.c9;
import top.bienvenido.date_24323.m3;
import top.bienvenido.date_24323.x9;

public final class i3
extends c9 {
    public final /* synthetic */ Account ym7_;
    public final /* synthetic */ String ym13_djym14_;
    public final /* synthetic */ Bundle ym23_;
    public final /* synthetic */ boolean ym27_;
    public final /* synthetic */ boolean ym37_;

    public i3(IAccountManagerResponse iAccountManagerResponse, boolean bl, Account account, String string, Bundle bundle, boolean bl2, boolean bl3, String string2, String string3) {
        this.ym7_ = account;
        this.ym13_djym14_ = string;
        this.ym23_ = bundle;
        this.ym27_ = bl2;
        this.ym37_ = bl3;
        super(iAccountManagerResponse, string2, bl, false, string3, false, false);
    }

    @Override
    public final void ym13_djym14_() {
        block7: {
            block6: {
                IAccountAuthenticator iAccountAuthenticator;
                try {
                    iAccountAuthenticator = this.ym20_;
                    if (iAccountAuthenticator == null) break block6;
                }
                catch (Exception exception) {}
                IAccountAuthenticator iAccountAuthenticator2 = iAccountAuthenticator;
                i3 i32 = this;
                i3 i33 = i32;
                i3 i34 = i32;
                iAccountAuthenticator = i32.ym7_;
                String string = i34.ym13_djym14_;
                Bundle bundle = i33.ym23_;
                iAccountAuthenticator2.getAuthToken((IAccountAuthenticatorResponse)this, (Account)iAccountAuthenticator, string, bundle);
                return;
                break block7;
            }
            return;
        }
    }

    @Override
    public final void onResult(Bundle bundle) {
        if (bundle != null) {
            String string = bundle.getString("authtoken");
            if (string != null) {
                Bundle bundle2 = bundle;
                String string2 = bundle2.getString("authAccount");
                String string3 = bundle2.getString("accountType");
                if (string3 != null && string3.length() != 0 && string2 != null && string2.length() != 0) {
                    Object object;
                    if (!this.ym27_) {
                        Account account;
                        object = account;
                        account = new Account(string2, string3);
                        m3.ym2_.ym2_((Account)object, this.ym13_djym14_, string);
                    }
                    long l10 = bundle.getLong("android.accounts.expiry", 0L);
                    if (this.ym27_ && l10 > System.currentTimeMillis()) {
                        object = m3.ym2_;
                        Account account = this.ym7_;
                        Account account2 = object;
                        object = this.ym13_djym14_;
                        account2.getClass();
                        if (account != null && object != null) {
                            Object object2 = m3.ym5_.ym5_;
                            object2.getClass();
                            if (System.currentTimeMillis() <= l10) {
                                aa aa2;
                                x9 x92;
                                ba ba2 = object2;
                                object2 = x92;
                                x92 = new x9(account, (String)object);
                                object = aa2;
                                aa2 = new aa(string, l10);
                                ba2.ym0_.ym0_((x9)object2, (aa)object);
                            }
                        }
                    }
                } else {
                    this.onError(5, "the type and name should not be empty");
                    return;
                }
            }
            if ((Intent)bundle.getParcelable("intent") != null && this.ym37_ && !this.ym27_) {
                c9.ym0_(bundle);
            }
        }
        super.onResult(bundle);
    }
}

