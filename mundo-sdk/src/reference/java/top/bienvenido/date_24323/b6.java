/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.res.Resources;
import android.graphics.drawable.AdaptiveIconDrawable;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import java.lang.invoke.LambdaMetafactory;
import java.lang.reflect.Method;
import kotlin.Triple;
import top.bienvenido.date_24323.a6;
import top.bienvenido.date_24323.b3;
import top.bienvenido.date_24323.n9;
import top.bienvenido.date_24323.q2;
import top.bienvenido.date_24323.r5;
import top.bienvenido.date_24323.u2;
import top.bienvenido.date_24323.x4;
import top.bienvenido.date_24323.ym11_;
import top.bienvenido.date_24323.ym4_;

public abstract class b6 {
    public static n9 ym0_;
    public static final u2 ym2_;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static final void ym0_(boolean var0, Context var1_2, String var2_3, ApplicationInfo var3_4, n9 var4_5) {
        if (var0) ** GOTO lbl-1000
        try {
            v0 = var1_2.createPackageContext(var2_3, 3);
        }
        catch (Exception v1) {
            return;
        }
lbl4:
        // 2 sources

        while (true) {
            var0_1 /* !! */  = v0;
            ** GOTO lbl18
            break;
        }
lbl-1000:
        // 1 sources

        {
            v2 = b6.ym2_;
            v3 = var1_2;
            var0_1 /* !! */  = Integer.valueOf(0);
            v4 = new Object[2];
        }
        var1_2 = v4;
        {
            v4[0] = var3_4;
            v4[1] = var0_1 /* !! */ ;
            v0 = (Context)v2.ym0_((Object)v3, var1_2);
            ** continue;
lbl18:
            // 1 sources

            var0_1 /* !! */  = b6.ym0_(var0_1 /* !! */ );
            if (var0_1 /* !! */  != null) ** GOTO lbl-1000
            return;
        }
lbl-1000:
        // 1 sources

        {
            v5 = var4_5;
            v6 = v5;
            v7 = v5;
            v8 = var2_3;
            ** synchronized (var4_5)
        }
lbl-1000:
        // 1 sources

        {
            v6.ym0_(v8.hashCode(), var0_1 /* !! */ );
            {
                catch (Throwable v9) {
                    throw v9;
                }
                // ** MonitorExit[v7] (shouldn't be in output)
                return;
            }
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static final void ym2_() {
        var0 = v0;
        try {
            b6.ym0_ = new n9(0);
            var1_1 = b3.ym0_;
            var2_2 = r5.ym2_.ym2_().iterator();
lbl6:
            // 2 sources

            while (true) {
                if (var2_2.hasNext() == false) return;
                var3_3 = (String)var2_2.next();
                var4_4 /* !! */  = r5.ym2_;
                break;
            }
        }
        catch (Exception v1) {
            return;
        }
        {
            var4_4 /* !! */ .getClass();
        }
        {
            var5_5 = r5.ym5_.containsKey(var3_3);
            var4_4 /* !! */  = var5_5 != false ? var4_4 /* !! */ .ym2_(var3_3, 0) : null;
        }
        {
            v2 = var5_5;
            v3 = var1_1;
        }
        {
            ym11_.ym2_.execute((Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, ym0_(boolean android.content.Context java.lang.String android.content.pm.ApplicationInfo top.bienvenido.date_24323.n9 ), ()V)((boolean)v2, (Context)v3, (String)var3_3, (ApplicationInfo)var4_4 /* !! */ , (n9)var0));
            ** continue;
        }
    }

    static {
        q2 q22;
        ym0_ = new n9(0);
        Method method = Context.class.getDeclaredMethod("createApplicationContext", ApplicationInfo.class, Integer.TYPE);
        method.setAccessible(true);
        u2 u22 = q22;
        try {
            q22 = new q2(method);
        }
        catch (Exception exception) {
            u22 = u2.ym0_;
        }
        ym2_ = u22;
    }

    public static void ym0_() {
        ym11_.ym2_.execute(b6::ym2_);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static a6 ym0_(Resources.Theme object, TypedValue typedValue) {
        Triple triple;
        a6 a62;
        Drawable drawable;
        Drawable drawable2;
        block10: {
            int n10;
            block9: {
                try {
                    if (!object.resolveAttribute(16844333, typedValue, true)) return null;
                    int n11 = typedValue.resourceId;
                    if (n11 == 0) {
                        return null;
                    }
                    drawable2 = object.getDrawable(n11);
                    if (drawable2 == null) {
                        return null;
                    }
                    if (object.resolveAttribute(16844335, typedValue, true) && (n10 = typedValue.resourceId) != 0) break block9;
                    drawable = null;
                    break block10;
                }
                catch (Exception exception) {
                    return null;
                }
            }
            drawable = object.getDrawable(n10);
        }
        Integer n12 = object.resolveAttribute(16844332, typedValue, true) ? Integer.valueOf(typedValue.data) : null;
        object = (!ym4_.ym8_ziweiym9_piyanym10_ || !(drawable2 instanceof AdaptiveIconDrawable)) && object.resolveAttribute(16844336, typedValue, true) ? Integer.valueOf(typedValue.data) : null;
        a6 a63 = a62;
        a6 a64 = a62;
        typedValue = triple;
        triple = new Triple((Object)drawable, (Object)n12, object);
        a63(drawable2, (Triple)typedValue);
        return a64;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static a6 ym0_(Context context) {
        TypedValue typedValue;
        block11: {
            int n10;
            TypedValue typedValue2;
            int n11;
            try {
                ActivityInfo activityInfo = x4.ym0_(context.getPackageName());
                if (activityInfo == null) {
                    return null;
                }
                n11 = activityInfo.getThemeResource();
                if (n11 == 0) return null;
                context = context.getResources().newTheme();
            }
            catch (Exception exception) {
                return null;
            }
            context.applyStyle(n11, true);
            typedValue = typedValue2;
            typedValue2 = new TypedValue();
            if (!context.resolveAttribute(16842836, typedValue, true) || (n10 = typedValue.resourceId) == 0) break block11;
            int n12 = typedValue.type;
            if (n12 >= 28 && n12 <= 31) break block11;
            Drawable drawable = context.getDrawable(n10);
            if (drawable == null) break block11;
            return new a6(drawable, null);
        }
        if (!ym4_.ym18_5ym19_) return null;
        return b6.ym0_((Resources.Theme)context, typedValue);
    }
}

