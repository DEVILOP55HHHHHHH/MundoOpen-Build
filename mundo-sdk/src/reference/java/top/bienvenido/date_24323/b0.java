/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.accounts.Account;
import android.accounts.AuthenticatorDescription;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import java.util.HashMap;
import java.util.Map;

public interface b0
extends IInterface {
    public String ym5_(Account var1);

    public String ym5_(Account var1, String var2);

    public AuthenticatorDescription[] ym8_ziweiym9_piyanym10_();

    public Account[] ym20_();

    public Account[] ym21_(String var1);

    public void ym0_(IBinder var1, Account var2, String[] var3);

    public void ym0_(IBinder var1, String var2, String[] var3);

    public void ym2_(IBinder var1, String var2, String[] var3);

    public void ym0_(IBinder var1, Account var2, boolean var3);

    public boolean ym0_(Account var1);

    public void ym0_(String var1, String var2);

    public String ym2_(Account var1, String var2);

    public void ym2_(Account var1, String var2, String var3);

    public void ym0_(Account var1, String var2);

    public void ym0_(Account var1, String var2, String var3);

    public void ym0_(IBinder var1, Account var2, String var3, boolean var4, boolean var5, Bundle var6);

    public void ym0_(IBinder var1, String var2, String var3, String[] var4, boolean var5, Bundle var6);

    public void ym0_(IBinder var1, Account var2, String var3, boolean var4, Bundle var5);

    public void ym0_(IBinder var1, String var2, boolean var3);

    public void ym0_(IBinder var1, Account var2, Bundle var3, boolean var4);

    public boolean ym2_(Account var1);

    public void ym0_(IBinder var1, String var2, String var3);

    public void ym0_(IBinder var1, Account var2, String var3);

    public void ym0_(IBinder var1, Account var2);

    public boolean ym0_(Account var1, String var2, Bundle var3, Map var4);

    public HashMap ym6_(String var1, String var2);
}

