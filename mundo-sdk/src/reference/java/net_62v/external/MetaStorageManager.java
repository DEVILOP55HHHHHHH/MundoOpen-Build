/*
 * Decompiled with CFR 0.152.
 */
package net_62v.external;

import java.io.File;
import top.bienvenido.date_24323.c6;
import top.bienvenido.date_24323.e5;
import top.bienvenido.date_24323.p0;
import top.bienvenido.date_24323.q1;

public final class MetaStorageManager {
    public static File obtainAppDataDir(String string, String string2) {
        return q1.ym0_(c6.ym0_, string, string2);
    }

    public static File obtainAppDataDir(String string, int n10) {
        return MetaStorageManager.obtainAppDataDir(string, String.valueOf(n10));
    }

    public static String obtainAppExternalStorageDir(String string) {
        return ((p0)e5.ym8_ziweiym9_piyanym10_.ym0_()).ym27_(string);
    }

    @Deprecated
    public static void setExternalRootDirectory(String string) {
        ((p0)e5.ym8_ziweiym9_piyanym10_.ym0_()).ym7_(string);
    }
}

