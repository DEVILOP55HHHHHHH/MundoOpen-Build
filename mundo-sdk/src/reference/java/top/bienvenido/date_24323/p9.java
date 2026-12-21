/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import top.bienvenido.date_24323.a;
import top.bienvenido.date_24323.i;

public final class p9 {
    public int[] ym0_;
    public int ym2_;

    public p9(int n10) {
        if (n10 == 0) {
            this.ym0_ = i.ym0_;
            return;
        }
        this.ym0_ = new int[n10];
    }

    public final boolean ym0_(int n10) {
        int n11 = a.ym0_(this.ym0_, this.ym2_, n10);
        if (n11 < 0) {
            int n12 = this.ym2_;
            int[] nArray = this.ym0_;
            int n13 = ~n11;
            if (n12 + 1 <= nArray.length) {
                int n14 = n13 + 1;
                int n15 = n12 - n13;
                System.arraycopy(nArray, n13, nArray, n14, n15);
                nArray[n13] = n10;
            } else {
                int[] nArray2 = new int[(n12 | 1) << 1];
                int[] nArray3 = nArray2;
                System.arraycopy(nArray, 0, nArray3, 0, n13);
                nArray2[n13] = n10;
                n10 = n13 + 1;
                int n16 = nArray.length - n13;
                System.arraycopy(nArray, n13, nArray3, n10, n16);
                nArray = nArray3;
            }
            this.ym0_ = nArray;
            this.ym2_ = n12 + 1;
            return true;
        }
        return false;
    }
}

