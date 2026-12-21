/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.content.pm.ResolveInfo;
import java.io.File;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;

public abstract class q1 {
    public static final boolean ym0_(int n10, int n11) {
        return (n10 & n11) == n11;
    }

    public static final File ym0_(File file, String ... stringArray) {
        for (String string : stringArray) {
            File file2;
            File file3 = file2;
            file2 = new File(file, string);
            file = file3;
        }
        return file;
    }

    public static final List ym0_(List list) {
        List list2 = list;
        CollectionsKt.sortWith((List)list2, (arg_0, arg_1) -> q1.ym0_(q1::ym0_, arg_0, arg_1));
        return list2;
    }

    public static final int ym0_(ResolveInfo resolveInfo, ResolveInfo resolveInfo2) {
        int n10 = resolveInfo.priority;
        int n11 = resolveInfo2.priority;
        if (n10 != n11) {
            if (n10 > n11) {
                return -1;
            }
            return 1;
        }
        boolean bl = resolveInfo.isDefault;
        if (bl != resolveInfo2.isDefault) {
            if (bl) {
                return -1;
            }
            return 1;
        }
        return 0;
    }

    public static final int ym0_(Function2 function2, Object object, Object object2) {
        return ((Number)function2.invoke(object, object2)).intValue();
    }
}

