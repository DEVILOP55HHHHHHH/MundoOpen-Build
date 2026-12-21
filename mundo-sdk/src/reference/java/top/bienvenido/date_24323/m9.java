/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

public abstract class m9 {
    public static int[] ym0_(int[] nArray, int n10, int n11, int n12) {
        if (n10 + 1 <= nArray.length) {
            int[] nArray2 = nArray;
            int n13 = n10;
            n10 = n11 + 1;
            int n14 = n13 - n11;
            System.arraycopy(nArray2, n11, nArray, n10, n14);
            nArray2[n11] = n12;
            return nArray;
        }
        int[] nArray3 = new int[(n10 | 1) << 1];
        int n15 = n11;
        System.arraycopy(nArray, 0, nArray3, 0, n11);
        nArray3[n11] = n12;
        int n16 = n11 + 1;
        n11 = nArray.length - n11;
        System.arraycopy(nArray, n15, nArray3, n16, n11);
        return nArray3;
    }
}

