/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.net.Uri;
import android.os.Bundle;
import java.util.Locale;

public abstract class f {
    public static String ym0_(String string) {
        int n10 = 0;
        char c10 = 'ym26_';
        for (int i10 = 0; i10 < string.length(); ++i10) {
            char c11 = string.charAt(i10);
            if (c11 == '\'' || c11 == '\"') {
                if (c10 == 'ym26_') {
                    c10 = c11;
                } else if (c10 == c11) {
                    c10 = 'ym26_';
                }
            }
            if (c10 != 'ym26_') continue;
            if (c11 == '(') {
                ++n10;
                continue;
            }
            if (c11 != ')') continue;
            --n10;
        }
        if (n10 != 0) {
            StringBuilder stringBuilder;
            StringBuilder stringBuilder2 = stringBuilder;
            int n11 = string.length();
            stringBuilder2(Math.abs(n10) + n11);
            stringBuilder.append(string);
            while (n10 > 0) {
                stringBuilder2.append(')');
                --n10;
            }
            while (n10 < 0) {
                stringBuilder2.insert(0, '(');
                ++n10;
            }
            return stringBuilder2.toString();
        }
        return string;
    }

    public static void ym0_(Uri object, Bundle bundle) {
        if ((object = object.getQueryParameter("limit")) != null && !((String)object).isEmpty()) {
            bundle.putString("android:query-arg-sql-limit", (String)object);
            return;
        }
    }

    public static void ym0_(Bundle object) {
        String string = object.getString("android:query-arg-sql-selection");
        int n10 = string != null ? string.toUpperCase(Locale.ROOT).indexOf(" GROUP BY ") : -1;
        if (n10 != -1) {
            Bundle bundle = object;
            object = string.substring(0, n10);
            object = f.ym0_((String)object);
            string = f.ym0_(string.substring(n10 + 10));
            bundle.putString("android:query-arg-sql-selection", (String)object);
            bundle.putString("android:query-arg-sql-group-by", string);
            return;
        }
    }

    public static void ym2_(Bundle object) {
        String string = object.getString("android:query-arg-sql-sort-order");
        int n10 = string != null ? string.toUpperCase(Locale.ROOT).indexOf(" LIMIT ") : -1;
        if (n10 != -1) {
            Bundle bundle = object;
            object = string.substring(0, n10);
            string = string.substring(n10 + 7);
            bundle.putString("android:query-arg-sql-sort-order", (String)object);
            bundle.putString("android:query-arg-sql-limit", string);
            return;
        }
    }
}

