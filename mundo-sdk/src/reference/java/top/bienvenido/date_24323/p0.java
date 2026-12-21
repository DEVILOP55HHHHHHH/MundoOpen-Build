/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.IInterface;
import java.util.ArrayList;
import java.util.List;

public interface p0
extends IInterface {
    public boolean ym23_(String var1);

    public boolean ym12_(String var1);

    public PackageInfo ym5_(String var1, int var2);

    public ApplicationInfo ym2_(String var1, int var2);

    public ActivityInfo ym2_(ComponentName var1);

    public ActivityInfo ym12_(ComponentName var1);

    public ServiceInfo ym8_ziweiym9_piyanym10_(ComponentName var1);

    public ProviderInfo ym5_(ComponentName var1);

    public List ym5_(Intent var1, String var2, int var3);

    public List ym0_(Intent var1, String var2, int var3);

    public ResolveInfo ym12_(Intent var1, String var2, int var3);

    public ResolveInfo ym8_ziweiym9_piyanym10_(Intent var1, String var2, int var3);

    public List ym2_(Intent var1, String var2, int var3);

    public List ym15_(Intent var1, String var2, int var3);

    public ProviderInfo ym20_(String var1);

    public String ym27_(String var1);

    public void ym7_(String var1);

    public int ym37_(String var1);

    public String[] ym1_(int var1);

    public String ym0_(int var1);

    public String[] ym0_(int[] var1);

    public int ym15_(String var1);

    public int ym0_(String var1, int var2);

    public void ym20_(String var1, String var2);

    public void ym5_(String var1, String var2);

    public String[] ym1_(String var1);

    public void ym1_();

    public boolean ym2_(String var1);

    public void ym2_(int var1);

    public boolean ym8_ziweiym9_piyanym10_(String var1);

    public void ym0_(List var1);

    public void ym0_(ComponentName var1, int var2);

    public int ym0_(ComponentName var1);

    public ArrayList ym5_(int var1);

    public ArrayList ym8_ziweiym9_piyanym10_(int var1);

    public ArrayList ym18_5ym19_(String var1, String var2);

    public ArrayList ym2_();
}

