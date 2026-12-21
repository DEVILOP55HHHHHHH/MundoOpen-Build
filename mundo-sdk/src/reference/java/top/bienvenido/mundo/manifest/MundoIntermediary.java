/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.mundo.manifest;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.ComponentName;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import android.os.IBinder;
import java.lang.invoke.LambdaMetafactory;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import top.bienvenido.date_24323.a;
import top.bienvenido.date_24323.a1;
import top.bienvenido.date_24323.b3;
import top.bienvenido.date_24323.n6;
import top.bienvenido.date_24323.p9;
import top.bienvenido.date_24323.q1;
import top.bienvenido.date_24323.r5;
import top.bienvenido.date_24323.ym11_;

@Metadata(mv={2, 2, 0}, k=1, d1={"ym26_\f\nym116_\nym116_\nym119_\bym219_2ym119_0ym123_Bym137_\bym253_"}, d2={"Ltop/bienvenido/mundo/manifest/MundoIntermediary;", "Landroid/app/Activity;", "<init>", "()V", "mundo"}, xi=48)
public final class MundoIntermediary
extends Activity {
    public AtomicBoolean ym0_;

    public MundoIntermediary() {
        AtomicBoolean atomicBoolean;
        Object object = atomicBoolean;
        atomicBoolean = new AtomicBoolean(true);
        v1.ym0_ = object;
    }

    public static final Unit ym0_(Intent object, p9 p92, MundoIntermediary mundoIntermediary, Intent intent, ArrayList arrayList, PackageManager packageManager) {
        object = packageManager.queryIntentActivities((Intent)object, 131072).iterator();
        while (object.hasNext()) {
            PackageManager packageManager2 = packageManager = ((ResolveInfo)object.next()).activityInfo;
            String string = packageManager2.packageName;
            int n = new ComponentName(string, packageManager2.name).hashCode();
            if (a.ym0_((int[])p92.ym0_, (int)p92.ym2_, (int)n) >= 0 || Intrinsics.areEqual((Object)packageManager.packageName, (Object)mundoIntermediary.getPackageName()) && Intrinsics.areEqual((Object)intent.getScheme(), (Object)"fbconnect")) continue;
            arrayList.add(packageManager);
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static final void ym0_(ArrayList arrayList, MundoIntermediary mundoIntermediary, Intent intent, Pair object, Intent intent2, AtomicBoolean atomicBoolean, DialogInterface dialogInterface, int n) {
        block3: {
            try {
                arrayList = (ActivityInfo)arrayList.get(n);
                object = r5.ym2_.ym23_(((ActivityInfo)arrayList).packageName) ? (String)object.getSecond() : null;
            }
            catch (Exception exception) {
                break block3;
            }
            {
                mundoIntermediary.ym0_(intent, (String)object, (ActivityInfo)arrayList, intent2, atomicBoolean);
                return;
            }
        }
        mundoIntermediary.ym0_(atomicBoolean);
    }

    public static final void ym0_(MundoIntermediary mundoIntermediary, AtomicBoolean atomicBoolean, DialogInterface dialogInterface, int n) {
        mundoIntermediary.ym0_(atomicBoolean);
    }

    public static final void ym0_(MundoIntermediary mundoIntermediary, AtomicBoolean atomicBoolean, DialogInterface dialogInterface) {
        mundoIntermediary.ym0_(atomicBoolean);
    }

    public static final void ym0_(AlertDialog.Builder builder) {
        try {
            builder.show();
        }
        catch (Exception exception) {
            return;
        }
    }

    public static final void ym0_(MundoIntermediary mundoIntermediary, Intent intent, AtomicBoolean atomicBoolean) {
        mundoIntermediary.ym0_(intent, atomicBoolean);
    }

    public final void onPause() {
        MundoIntermediary mundoIntermediary = this;
        super.onPause();
        mundoIntermediary.finish();
    }

    public final void onNewIntent(Intent intent) {
        AtomicBoolean atomicBoolean;
        MundoIntermediary mundoIntermediary = object;
        MundoIntermediary mundoIntermediary2 = object;
        super.onNewIntent(intent);
        mundoIntermediary2.ym0_.set(false);
        Object object = atomicBoolean;
        mundoIntermediary2.ym0_ = new AtomicBoolean(true);
        mundoIntermediary.ym2_(intent, (AtomicBoolean)object);
    }

    public final void onCreate(Bundle bundle) {
        MundoIntermediary mundoIntermediary = mundoIntermediary2;
        super.onCreate(bundle);
        MundoIntermediary mundoIntermediary2 = mundoIntermediary.getIntent();
        mundoIntermediary.ym2_((Intent)mundoIntermediary2, mundoIntermediary.ym0_);
    }

    public final void ym0_(AtomicBoolean atomicBoolean) {
        if (atomicBoolean.get() && !this.isFinishing()) {
            this.finish();
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void ym0_(Intent object, String string, ActivityInfo activityInfo, Intent intent, AtomicBoolean atomicBoolean) {
        block10: {
            ComponentName componentName;
            Object object2;
            String string2;
            try {
                string2 = string;
                object2 = object;
            }
            catch (Exception exception) {
                return;
            }
            ComponentName componentName2 = componentName;
            ActivityInfo activityInfo2 = activityInfo;
            String string3 = activityInfo2.packageName;
            componentName = new ComponentName(string3, activityInfo2.name);
            object2.setComponent(componentName2);
            if (string2 != null) {
                Object object3 = object;
                String string4 = string;
                string = a1.ym0_((Intent)intent, (Intent)object);
                n6.ym2_.getClass();
                string = n6.ym0_((Intent)object3, (String)string4, (IBinder)string, (ActivityInfo)activityInfo);
            } else {
                string = null;
            }
            if (string != null) {
                object = string;
            }
            int n = 0x10000000;
            if (q1.ym0_((int)object.getFlags(), (int)n)) break block10;
            object.addFlags(0x2000000);
        }
        MundoIntermediary mundoIntermediary = this;
        mundoIntermediary.startActivity((Intent)object);
        mundoIntermediary.ym0_(atomicBoolean);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void ym0_(Intent var1_1, AtomicBoolean var2_2) {
        block33: {
            block31: {
                block32: {
                    block30: {
                        if (!Intrinsics.areEqual((Object)var1_1.getScheme(), (Object)"fbconnect")) break block30;
                        var1_1.setComponent(null);
                        var3_3 /* !! */  = "0";
                        var4_4 /* !! */  = v0;
                        v0 = new Pair((Object)var1_1, (Object)var3_3 /* !! */ );
                        ** GOTO lbl29
                    }
                    try {
                        var3_3 /* !! */  = var1_1.getExtras();
                        if (var3_3 /* !! */  == null || (var5_5 = (Intent)var3_3 /* !! */ .getParcelable("android.intent.extra.INTENT")) == null) break block31;
                        if ((var3_3 /* !! */  = var3_3 /* !! */ .getString(String.class.getName())) != null) break block32;
                    }
                    catch (Exception v1) {}
                    var3_3 /* !! */  = "0";
                }
                var4_4 /* !! */  = new Pair(var5_5, (Object)var3_3 /* !! */ );
            }
            var4_4 /* !! */  = var3_3 /* !! */  = null;
            if (var4_4 /* !! */  != null) ** GOTO lbl29
            this /* !! */ .ym0_(var2_2);
            return;
lbl29:
            // 2 sources

            var3_3 /* !! */  = (Intent)var4_4 /* !! */ .getFirst();
            var5_5 = r5.ym2_.ym5_((Intent)var3_3 /* !! */ , null, 0);
            var6_6 = v2;
            v2 = new ArrayList<ActivityInfo>();
            var7_7 = v3;
            try {
                v3 = new p9(8);
                if (var5_5.isEmpty()) break block33;
                var5_5 = var5_5.iterator();
                while (var5_5.hasNext()) {
                    v4 = var6_6;
                    v5 = var8_9 = ((ResolveInfo)var5_5.next()).activityInfo;
                    var9_11 = v5.packageName;
                    var7_7.ym0_(new ComponentName((String)var9_11, v5.name).hashCode());
                }
            }
            catch (Exception v6) {
                return;
            }
            {
                v4.add(var8_9);
                continue;
            }
        }
        v7 = var6_6;
        v8 /* !! */  = var3_3 /* !! */ ;
        v9 = var7_7;
        b3.ym0_((Function1)(Function1)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, ym0_(android.content.Intent top.bienvenido.date_24323.p9 top.bienvenido.mundo.manifest.MundoIntermediary android.content.Intent java.util.ArrayList android.content.pm.PackageManager ), (Landroid/content/pm/PackageManager;)Lkotlin/Unit;)((Intent)v8 /* !! */ , (p9)v9, (MundoIntermediary)this /* !! */ , (Intent)var1_1, var6_6));
        if (v7.isEmpty()) {
            this /* !! */ .ym0_(var2_2);
            return;
        }
        if (var6_6.size() == 1) {
            var5_5 = (ActivityInfo)var6_6.get(0);
            if (Intrinsics.areEqual((Object)((Intent)var4_4 /* !! */ .getFirst()).getScheme(), (Object)"fbconnect")) {
                v10 = var5_5;
                this /* !! */  = v10.packageName;
                n6.ym2_.ym0_(((Intent)var4_4 /* !! */ .getFirst()).setComponent(new ComponentName((String)this /* !! */ , v10.name)), (String)var4_4 /* !! */ .getSecond());
                return;
            }
            var4_4 /* !! */  = r5.ym2_.ym23_(var5_5.packageName) == false ? null : (String)var4_4 /* !! */ .getSecond();
            this /* !! */ .ym0_((Intent)var3_3 /* !! */ , (String)var4_4 /* !! */ , (ActivityInfo)var5_5, var1_1, var2_2);
            return;
        }
        var5_5 = this /* !! */ .getPackageManager();
        var8_10 = var6_6.size();
        var9_11 = new String[var8_10];
        for (var7_8 = 0; var7_8 < var8_10; ++var7_8) {
            var10_12 = (ActivityInfo)var6_6.get(var7_8);
            {
                var9_11[var7_8] = var10_12.loadLabel((PackageManager)var5_5) + " (" + var10_12.packageName + ")";
                continue;
            }
        }
        {
            v11 = this /* !! */ ;
        }
        var5_5 = v12;
        {
            v13 /* !! */  = this /* !! */ ;
            v14 = var2_2;
            v15 = var5_5;
            v16 /* !! */  = this /* !! */ ;
            v17 = var2_2;
            v18 /* !! */  = this /* !! */ ;
            var5_5((Context)this /* !! */ );
            this /* !! */  = var9_11;
            var5_5.setItems(this /* !! */ , (DialogInterface.OnClickListener)LambdaMetafactory.metafactory(null, null, null, (Landroid/content/DialogInterface;I)V, ym0_(java.util.ArrayList top.bienvenido.mundo.manifest.MundoIntermediary android.content.Intent kotlin.Pair android.content.Intent java.util.concurrent.atomic.AtomicBoolean android.content.DialogInterface int ), (Landroid/content/DialogInterface;I)V)(var6_6, (MundoIntermediary)v18 /* !! */ , (Intent)var3_3 /* !! */ , (Pair)var4_4 /* !! */ , (Intent)var1_1, (AtomicBoolean)var2_2));
        }
        {
            this /* !! */  = "X";
            v15.setNegativeButton((CharSequence)this /* !! */ , (DialogInterface.OnClickListener)LambdaMetafactory.metafactory(null, null, null, (Landroid/content/DialogInterface;I)V, ym0_(top.bienvenido.mundo.manifest.MundoIntermediary java.util.concurrent.atomic.AtomicBoolean android.content.DialogInterface int ), (Landroid/content/DialogInterface;I)V)((MundoIntermediary)v16 /* !! */ , (AtomicBoolean)v17));
        }
        {
            v12.setOnDismissListener((DialogInterface.OnDismissListener)LambdaMetafactory.metafactory(null, null, null, (Landroid/content/DialogInterface;)V, ym0_(top.bienvenido.mundo.manifest.MundoIntermediary java.util.concurrent.atomic.AtomicBoolean android.content.DialogInterface ), (Landroid/content/DialogInterface;)V)((MundoIntermediary)v13 /* !! */ , (AtomicBoolean)v14));
        }
        {
            v11.runOnUiThread((Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, ym0_(android.app.AlertDialog$Builder ), ()V)((AlertDialog.Builder)v12));
        }
    }

    public final void ym2_(Intent intent, AtomicBoolean atomicBoolean) {
        ym11_.ym0_.execute(() -> MundoIntermediary.ym0_(this, intent, atomicBoolean));
    }
}
