/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

public abstract class a {
    public static int ym0_(int[] nArray, int n10, int n11) {
        int n12 = n10;
        n10 = 0;
        int n13 = n12 - 1;
        while (n10 <= n13) {
            int n14 = n10 + n13 >>> 1;
            int n15 = nArray[n14];
            if (n15 < n11) {
                n10 = n14 + 1;
                continue;
            }
            if (n15 > n11) {
                n13 = n14 - 1;
                continue;
            }
            return n14;
        }
        return ~n10;
    }
}

