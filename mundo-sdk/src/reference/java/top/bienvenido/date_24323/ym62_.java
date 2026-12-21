/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import kotlin.jvm.internal.Intrinsics;

public abstract class ym62_ {
    public static String ym0_(String string) {
        return "mundo@" + string + "@";
    }

    public static String ym0_(String string, String string2) {
        if (Intrinsics.areEqual((Object)string2, (Object)"default_channel")) {
            return string2;
        }
        return ym62_.ym0_(string) + string2;
    }
}

