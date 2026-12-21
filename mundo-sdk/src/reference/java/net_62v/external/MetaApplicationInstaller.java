/*
 * Decompiled with CFR 0.152.
 */
package net_62v.external;

import top.bienvenido.date_24323.e5;
import top.bienvenido.date_24323.p0;

public final class MetaApplicationInstaller {
    public static int cloneApp(String string, String string2) {
        e5 e52 = e5.ym8_ziweiym9_piyanym10_;
        int n10 = ((p0)e52.ym0_()).ym0_(string, 2);
        ((p0)e52.ym0_()).ym20_(string, string2);
        return n10;
    }

    public static int cloneApp(String string) {
        return MetaApplicationInstaller.cloneApp(string, "0");
    }

    public static int installAppByPath(String string) {
        return ((p0)e5.ym8_ziweiym9_piyanym10_.ym0_()).ym0_(string, 0);
    }

    public static int installAppByPathAndMove(String string) {
        return ((p0)e5.ym8_ziweiym9_piyanym10_.ym0_()).ym0_(string, 3);
    }

    public static int installAppsByPath(String string) {
        return ((p0)e5.ym8_ziweiym9_piyanym10_.ym0_()).ym0_(string, 1);
    }

    public static int installAppsByPathAndMove(String string) {
        return ((p0)e5.ym8_ziweiym9_piyanym10_.ym0_()).ym0_(string, 4);
    }

    public static String convertResultToString(int n10) {
        return "Not Support.";
    }
}

