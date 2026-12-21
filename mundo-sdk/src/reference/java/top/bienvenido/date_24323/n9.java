/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import java.util.Arrays;
import top.bienvenido.date_24323.a;
import top.bienvenido.date_24323.i;
import top.bienvenido.date_24323.m9;

public final class n9 {
    public int[] ym0_;
    public Object[] ym2_;
    public int ym5_;

    public n9(int n10) {
        if (n10 == 0) {
            n9 n92 = this;
            n92.ym0_ = i.ym0_;
            n92.ym2_ = i.ym5_;
        } else {
            this.ym2_ = new Object[n10];
            this.ym0_ = new int[n10];
        }
        this.ym5_ = 0;
    }

    public final Object ym0_(int n10) {
        if ((n10 = a.ym0_(this.ym0_, this.ym5_, n10)) < 0) {
            return null;
        }
        return this.ym2_[n10];
    }

    public final void ym0_(int n10, Object object) {
        int[] nArray = this.ym0_;
        int n11 = this.ym5_;
        int n12 = a.ym0_(this.ym0_, n11, n10);
        if (n12 >= 0) {
            this.ym2_[n12] = object;
            return;
        }
        int n13 = ~n12;
        this.ym0_ = m9.ym0_(nArray, n11, n13, n10);
        n12 = n11 + 1;
        Object[] objectArray = this.ym2_;
        if (n12 <= objectArray.length) {
            int n14 = n11;
            n11 = n13 + 1;
            int n15 = n14 - n13;
            System.arraycopy(objectArray, n13, objectArray, n11, n15);
            objectArray[n13] = object;
        } else {
            Object[] objectArray2 = new Object[(n11 | 1) << 1];
            Object[] objectArray3 = objectArray2;
            System.arraycopy(objectArray, 0, objectArray3, 0, n13);
            objectArray2[n13] = object;
            int n16 = n13 + 1;
            int n17 = objectArray.length - n13;
            System.arraycopy(objectArray, n13, objectArray3, n16, n17);
            objectArray = objectArray3;
        }
        n9 n92 = this;
        n92.ym2_ = objectArray;
        n92.ym5_ = n12;
    }

    public final Object[] ym0_() {
        return Arrays.copyOf(this.ym2_, this.ym5_);
    }

    public final boolean ym2_(int n10) {
        int[] nArray = this.ym0_;
        int n11 = this.ym5_;
        if ((n10 = a.ym0_(this.ym0_, n11, n10)) < 0) {
            return false;
        }
        if (n11 == 1) {
            n9 n92 = this;
            n92.ym5_ = 0;
            n92.ym0_ = i.ym0_;
            n92.ym2_ = i.ym5_;
            return true;
        }
        int n12 = --n11 - n10;
        Object[] objectArray = this.ym2_;
        if (n11 < this.ym2_.length >> 2) {
            int n13 = n11;
            Object[] objectArray2 = new Object[n13];
            int[] nArray2 = new int[n13];
            if (n10 != 0) {
                System.arraycopy(objectArray, 0, objectArray2, 0, n10);
                System.arraycopy(nArray, 0, nArray2, 0, n10);
            }
            if (n12 != 0) {
                int n14 = n10 + 1;
                System.arraycopy(objectArray, n14, objectArray2, n10, n12);
                System.arraycopy(nArray, n14, nArray2, n10, n12);
            }
            n9 n93 = this;
            n93.ym2_ = objectArray2;
            n93.ym0_ = nArray2;
        } else {
            if (n12 != 0) {
                int n15 = n10 + 1;
                System.arraycopy(objectArray, n15, objectArray, n10, n12);
                System.arraycopy(nArray, n15, nArray, n10, n12);
            }
            objectArray[n11] = null;
        }
        this.ym5_ = n11;
        return true;
    }
}

