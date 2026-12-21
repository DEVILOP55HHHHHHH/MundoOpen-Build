/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.accounts.Account;
import android.os.Bundle;
import android.os.IBinder;
import top.bienvenido.date_24323.m3;
import top.bienvenido.mundo.common.ext.MundoAccountResponse;

public final class h3
extends MundoAccountResponse {
    public final /* synthetic */ IBinder ym0_;

    public h3(IBinder iBinder) {
        this.ym0_ = iBinder;
    }

    @Override
    public final void onResult(Bundle parcelableArray) {
        if ((parcelableArray = parcelableArray.getParcelableArray("accounts")) == null) {
            return;
        }
        int n10 = parcelableArray.length;
        Account[] accountArray = new Account[n10];
        for (int i10 = 0; i10 < n10; ++i10) {
            accountArray[i10] = parcelableArray[i10];
        }
        h3 h32 = m32;
        m3 m32 = m3.ym2_;
        IBinder iBinder = h32.ym0_;
        m32.getClass();
        m3.ym0_(iBinder, accountArray);
    }

    @Override
    public final void onError(int n10, String string) {
    }
}

