/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.mundo.manifest;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.lang.invoke.LambdaMetafactory;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import top.bienvenido.date_24323.a6;
import top.bienvenido.date_24323.b6;
import top.bienvenido.date_24323.n6;
import top.bienvenido.date_24323.ym4_;

@Metadata(mv={2, 2, 0}, k=1, d1={"ym26_\f\nym116_\nym116_\nym119_\bym219_2ym119_0ym123_Bym137_\bym253_"}, d2={"Ltop/bienvenido/mundo/manifest/MundoSplashLauncher;", "Landroid/app/Activity;", "<init>", "()V", "mundo"}, xi=48)
public final class MundoSplashLauncher
extends Activity {
    public static final void ym0_(String string, String string2) {
        n6 n62 = n6.ym2_;
        if (string2 == null || string2.length() == 0) {
            string2 = "0";
        }
        n62.getClass();
        n6.ym0_(null, (String)string, (String)string2);
    }

    public final void onCreate(Bundle bundle) {
        MundoSplashLauncher mundoSplashLauncher = this;
        super.onCreate(bundle);
        mundoSplashLauncher.ym0_(mundoSplashLauncher.getIntent());
    }

    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        if (intent != null) {
            this.ym0_(intent);
            return;
        }
        this.finish();
    }

    public final void onPause() {
        MundoSplashLauncher mundoSplashLauncher = this;
        super.onPause();
        mundoSplashLauncher.finish();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void ym0_(Intent var1_1) {
        try {
            var2_2 = var1_1.getStringExtra("mundo_base_string");
            if (var2_2 != null) {
            }
            ** GOTO lbl-1000
        }
        catch (Exception v0) {
            return;
        }
        {
            if (StringsKt.isBlank((CharSequence)var2_2)) ** GOTO lbl-1000
        }
        try {
            var3_3 = (a6)b6.ym0_.ym0_(var2_2.hashCode());
        }
        catch (Exception v1) {
            var3_3 = null;
        }
        if (var3_3 == null) ** GOTO lbl-1000
        {
            block25: {
                if (ym4_.ym15_) {
                    this /* !! */ .getWindow().getAttributes().layoutInDisplayCutoutMode = 1;
                }
                if (var3_3.ym2_ != null) break block25;
                this /* !! */ .getWindow().getDecorView().setBackground(var3_3.ym0_);
                ** GOTO lbl-1000
            }
            var4_7 = (int)TypedValue.applyDimension((int)1, (float)20.0f, (DisplayMetrics)this /* !! */ .getResources().getDisplayMetrics());
            {
                var5_8 = var3_3.ym2_;
            }
        }
        var6_9 = v2;
        {
            new FrameLayout((Context)this /* !! */ ).setLayoutParams((ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-1, -1));
            var7_10 = (Integer)var5_8.getSecond();
            var8_11 = (Integer)var5_8.getThird();
        }
        var9_12 = v3;
        {
            v4 = var3_3;
            v5 = var9_12;
            var9_12((Context)this /* !! */ );
            var3_4 = var4_7 * 14;
        }
        {
            v6 = var3_4;
            new FrameLayout.LayoutParams(v6, v6).gravity = 17;
            v5.setLayoutParams((ViewGroup.LayoutParams)new FrameLayout.LayoutParams(v6, v6));
            var3_5 = v4.ym0_;
        }
        {
            v3.setImageDrawable(var3_5);
            if (var3_5 instanceof Animatable) {
                ((Animatable)var3_5).start();
            }
            if (var8_11 != null && !Intrinsics.areEqual((Object)var8_11, (Object)var7_10) && var8_11 != 0) {
                var9_12.setBackgroundColor(var8_11.intValue());
            }
            var6_9.addView((View)var9_12);
            var3_5 = (Drawable)var5_8.getFirst();
            if (var3_5 == null) ** GOTO lbl57
        }
        var5_8 = v7;
        {
            v8 = var3_5;
            v9 = var5_8;
            v10 = v9;
            v9((Context)this /* !! */ );
            var3_6 = var4_7 * 10;
        }
        {
            new FrameLayout.LayoutParams((int)var3_6, (int)(v11 * 4)).gravity = 81;
        }
        {
            v12.bottomMargin = var4_7 * 3;
            v10.setLayoutParams((ViewGroup.LayoutParams)v12);
            v7.setBackground(v8);
            if (ym4_.ym5_) {
                var5_8.forceHasOverlappingRendering(false);
            }
            var6_9.addView((View)var5_8);
lbl57:
            // 2 sources

            if (var7_10 != null) {
                var6_9.setBackgroundColor(var7_10.intValue());
            } else {
                var6_9.setBackground(this /* !! */ .getWindow().getDecorView().getBackground());
            }
            this /* !! */ .setContentView((View)var6_9);
        }
lbl-1000:
        // 3 sources

        {
            v13 = this /* !! */ ;
            this /* !! */  = var1_1.getStringExtra("mundo_base_bundle");
            v13.getWindow().getDecorView().findViewById(0x1020002).post((Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, ym0_(java.lang.String java.lang.String ), ()V)((String)var2_2, (String)this /* !! */ ));
        }
        return;
lbl-1000:
        // 2 sources

        {
            this /* !! */ .finish();
            return;
        }
    }
}
