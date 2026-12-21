/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.content.ComponentName;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ProviderInfo;
import android.os.IBinder;
import android.os.IInterface;
import java.util.ArrayList;

public interface f0
extends IInterface {
    public IBinder ym0_(String var1, String var2, ProviderInfo[] var3, String[] var4, int var5);

    public ComponentName ym8_ziweiym9_piyanym10_(Intent var1, String var2);

    public int ym5_(Intent var1, String var2);

    public boolean ym0_(ComponentName var1, IBinder var2, int var3);

    public int ym2_(Intent var1, IBinder var2, String var3);

    public boolean ym5_(IBinder var1);

    public boolean ym0_(IBinder var1, Intent var2, IBinder var3);

    public IBinder ym0_(ComponentName var1, String var2);

    public ArrayList ym15_(int var1);

    public String[] ym12_(int var1);

    public void ym0_(int var1, IBinder var2, IntentFilter var3);

    public void ym2_(IBinder var1);

    public int ym2_(Intent var1, String var2);

    public void ym12_(String var1, String var2);

    public boolean ym15_(String var1, String var2);

    public void ym12_();

    public IBinder ym12_(Intent var1, String var2);

    public void ym18_5ym19_(String var1);

    public void ym0_(String var1, String var2, String var3);
}

