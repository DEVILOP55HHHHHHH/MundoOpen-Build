/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.text.StringsKt;
import top.bienvenido.date_24323.a;
import top.bienvenido.date_24323.m9;
import top.bienvenido.date_24323.n9;
import top.bienvenido.date_24323.p9;
import top.bienvenido.date_24323.x0;
import top.bienvenido.date_24323.ym66_;

public abstract class y0 {
    public final n9 ym0_;
    public final n9 ym2_;
    public final n9 ym5_;
    public final n9 ym12_;
    public final n9 ym8_ziweiym9_piyanym10_;
    public final n9 ym15_;

    public y0() {
        n9 n92;
        n9 n93;
        n9 n94;
        n9 n95;
        n9 n96;
        n9 n97;
        Object object = n97;
        n97 = new n9(0);
        v1.ym0_ = object;
        object = n96;
        n96 = new n9(0);
        v1.ym2_ = object;
        object = n95;
        n95 = new n9(0);
        v1.ym5_ = object;
        object = n94;
        n94 = new n9(0);
        v1.ym12_ = object;
        object = n93;
        n93 = new n9(0);
        v1.ym8_ziweiym9_piyanym10_ = object;
        object = n92;
        n92 = new n9(0);
        v1.ym15_ = object;
    }

    public void ym0_(IntentFilter intentFilter) {
        Object object;
        int n10;
        Object[] objectArray;
        int n11;
        Iterator iterator = intentFilter.schemesIterator();
        Object object2 = ((y0)((Object)n93)).ym12_;
        if (iterator == null) {
            n11 = 0;
        } else {
            int n12 = 0;
            while (iterator.hasNext()) {
                ++n12;
                int n13 = ((String)iterator.next()).hashCode();
                objectArray = x0.ym0_;
                int[] nArray = ((n9)object2).ym0_;
                int n14 = ((n9)object2).ym5_;
                n10 = a.ym0_(((n9)object2).ym0_, n14, n13);
                if (n10 >= 0) {
                    object = ((n9)object2).ym2_[n10];
                } else {
                    int n15 = ~n10;
                    ((n9)object2).ym0_ = m9.ym0_(nArray, n14, n15, n13);
                    ((n9)object2).ym5_ = n13 = n14 + 1;
                    object = objectArray.invoke();
                    objectArray = ((n9)object2).ym2_;
                    if (n13 <= ((n9)object2).ym2_.length) {
                        int n16 = n14;
                        n14 = n15 + 1;
                        n10 = n16 - n15;
                        System.arraycopy(objectArray, n15, objectArray, n14, n10);
                        objectArray[n15] = object;
                    } else {
                        int n17 = n15;
                        Object[] objectArray2 = new Object[(n14 | 1) << 1];
                        Object[] objectArray3 = objectArray2;
                        System.arraycopy(objectArray, 0, objectArray3, 0, n15);
                        objectArray2[n15] = object;
                        int n18 = n15 + 1;
                        n15 = objectArray.length - n15;
                        System.arraycopy(objectArray, n17, objectArray3, n18, n15);
                        objectArray = objectArray3;
                    }
                    ((n9)object2).ym2_ = objectArray;
                }
                ((n9)object).ym0_(intentFilter.hashCode(), intentFilter);
            }
            n11 = n12;
        }
        int n19 = n11;
        n11 = ((y0)((Object)n93)).ym5_(intentFilter);
        if (n19 == 0 && n11 == 0) {
            object2 = intentFilter.actionsIterator();
            n9 n92 = ((y0)((Object)n93)).ym8_ziweiym9_piyanym10_;
            if (object2 != null) {
                while (object2.hasNext()) {
                    int n20 = ((String)object2.next()).hashCode();
                    objectArray = x0.ym0_;
                    int[] nArray = n92.ym0_;
                    int n21 = n92.ym5_;
                    n10 = a.ym0_(n92.ym0_, n21, n20);
                    if (n10 >= 0) {
                        object = n92.ym2_[n10];
                    } else {
                        int n22 = ~n10;
                        n92.ym0_ = m9.ym0_(nArray, n21, n22, n20);
                        n92.ym5_ = n20 = n21 + 1;
                        object = objectArray.invoke();
                        objectArray = n92.ym2_;
                        if (n20 <= n92.ym2_.length) {
                            int n23 = n21;
                            n21 = n22 + 1;
                            n10 = n23 - n22;
                            System.arraycopy(objectArray, n22, objectArray, n21, n10);
                            objectArray[n22] = object;
                        } else {
                            int n24 = n22;
                            Object[] objectArray4 = new Object[(n21 | 1) << 1];
                            Object[] objectArray5 = objectArray4;
                            System.arraycopy(objectArray, 0, objectArray5, 0, n22);
                            objectArray4[n22] = object;
                            int n25 = n22 + 1;
                            n22 = objectArray.length - n22;
                            System.arraycopy(objectArray, n24, objectArray5, n25, n22);
                            objectArray = objectArray5;
                        }
                        n92.ym2_ = objectArray;
                    }
                    ((n9)object).ym0_(intentFilter.hashCode(), intentFilter);
                }
            }
        }
        if (n11 != 0) {
            Iterator iterator2 = intentFilter.actionsIterator();
            n9 n93 = ((y0)((Object)n93)).ym15_;
            if (iterator2 == null) {
                return;
            }
            while (iterator2.hasNext()) {
                int n26 = ((String)iterator2.next()).hashCode();
                Object[] objectArray6 = x0.ym0_;
                int[] nArray = n93.ym0_;
                int n27 = n93.ym5_;
                int n28 = a.ym0_(n93.ym0_, n27, n26);
                if (n28 >= 0) {
                    object2 = n93.ym2_[n28];
                } else {
                    int n29 = ~n28;
                    n93.ym0_ = m9.ym0_(nArray, n27, n29, n26);
                    n93.ym5_ = n26 = n27 + 1;
                    object2 = objectArray6.invoke();
                    objectArray6 = n93.ym2_;
                    if (n26 <= n93.ym2_.length) {
                        int n30 = n27;
                        n27 = n29 + 1;
                        n28 = n30 - n29;
                        System.arraycopy(objectArray6, n29, objectArray6, n27, n28);
                        objectArray6[n29] = object2;
                    } else {
                        int n31 = n29;
                        Object[] objectArray7 = new Object[(n27 | 1) << 1];
                        Object[] objectArray8 = objectArray7;
                        System.arraycopy(objectArray6, 0, objectArray8, 0, n29);
                        objectArray7[n29] = object2;
                        int n32 = n29 + 1;
                        n29 = objectArray6.length - n29;
                        System.arraycopy(objectArray6, n31, objectArray8, n32, n29);
                        objectArray6 = objectArray8;
                    }
                    n93.ym2_ = objectArray6;
                }
                ((n9)object2).ym0_(intentFilter.hashCode(), intentFilter);
            }
        }
    }

    public void ym0_(ym66_ ym66_2) {
        n9 n92;
        int n10;
        int n11;
        Iterator iterator = ym66_2.schemesIterator();
        Object object = ((y0)((Object)n94)).ym12_;
        if (iterator == null) {
            n11 = 0;
        } else {
            int n12 = 0;
            while (iterator.hasNext()) {
                ++n12;
                n10 = ((String)iterator.next()).hashCode();
                n92 = (n9)((n9)object).ym0_(n10);
                if (n92 == null || !n92.ym2_(((Object)((Object)ym66_2)).hashCode()) || n92.ym5_ != 0) continue;
                ((n9)object).ym2_(n10);
            }
            n11 = n12;
        }
        int n13 = n11;
        n11 = ((y0)((Object)n94)).ym12_(ym66_2);
        if (n13 == 0 && n11 == 0) {
            object = ym66_2.actionsIterator();
            n9 n93 = ((y0)((Object)n94)).ym8_ziweiym9_piyanym10_;
            if (object != null) {
                while (object.hasNext()) {
                    n10 = ((String)object.next()).hashCode();
                    n92 = (n9)n93.ym0_(n10);
                    if (n92 == null || !n92.ym2_(((Object)((Object)ym66_2)).hashCode()) || n92.ym5_ != 0) continue;
                    n93.ym2_(n10);
                }
            }
        }
        if (n11 != 0) {
            Iterator iterator2 = ym66_2.actionsIterator();
            n9 n94 = ((y0)((Object)n94)).ym15_;
            if (iterator2 == null) {
                return;
            }
            while (iterator2.hasNext()) {
                int n14 = ((String)iterator2.next()).hashCode();
                n9 n95 = (n9)n94.ym0_(n14);
                if (n95 == null || !n95.ym2_(((Object)((Object)ym66_2)).hashCode()) || n95.ym5_ != 0) continue;
                n94.ym2_(n14);
            }
        }
    }

    public final ArrayList ym0_(Intent intent, String string, boolean bl, int n10) {
        p9 p92;
        int n11;
        ArrayList arrayList;
        Intent intent2 = intent;
        String string2 = intent2.getScheme();
        ArrayList arrayList2 = arrayList;
        arrayList = new ArrayList();
        n9 n92 = null;
        n9 n93 = null;
        n9 n94 = null;
        n9 n95 = null;
        Object object = intent2.getAction();
        if (string != null && (n11 = StringsKt.indexOf$default((CharSequence)string, (char)'/', (int)0, (boolean)false, (int)6, null)) > 0) {
            if (n11 == 1 && string.charAt(0) == '*') {
                if (object != null) {
                    n92 = (n9)this.ym15_.ym0_(((String)object).hashCode());
                }
            } else {
                String string3 = string;
                int n12 = StringsKt.take((String)string3, (int)n11).hashCode();
                n93 = string3.length() == n11 + 2 && string.charAt(n11 + 1) == '*' ? (n9)this.ym2_.ym0_(n12) : (n9)this.ym0_.ym0_(string.hashCode());
                y0 y02 = this;
                n92 = (n9)y02.ym5_.ym0_(n12);
                n94 = (n9)y02.ym5_.ym0_(42);
                n9 n96 = n93;
                n93 = n92;
                n92 = n96;
            }
        }
        if (string2 != null) {
            n95 = (n9)this.ym12_.ym0_(string2.hashCode());
        } else if (string == null && object != null) {
            n92 = (n9)this.ym8_ziweiym9_piyanym10_.ym0_(((String)object).hashCode());
        }
        object = intent.getCategories();
        p9 p93 = p92;
        p92 = new p9(8);
        if (n92 != null) {
            this.ym0_(intent, (Set)object, bl, string, string2, n92, arrayList2, n10, p93);
        }
        if (n93 != null) {
            this.ym0_(intent, (Set)object, bl, string, string2, n93, arrayList2, n10, p93);
        }
        if (n94 != null) {
            this.ym0_(intent, (Set)object, bl, string, string2, n94, arrayList2, n10, p93);
        }
        if (n95 != null) {
            this.ym0_(intent, (Set)object, bl, string, string2, n95, arrayList2, n10, p93);
            return arrayList2;
        }
        return arrayList2;
    }

    public abstract int ym2_(IntentFilter var1);

    public boolean ym0_(String string, IntentFilter intentFilter) {
        return true;
    }

    public abstract Object ym0_(IntentFilter var1, int var2, int var3);

    public final int ym5_(IntentFilter intentFilter) {
        Iterator iterator = intentFilter.typesIterator();
        if (iterator == null) {
            return 0;
        }
        int n10 = 0;
        while (iterator.hasNext()) {
            Object object;
            Object object2 = (String)iterator.next();
            ++n10;
            int n11 = StringsKt.indexOf$default((CharSequence)object2, (char)'/', (int)0, (boolean)false, (int)6, null);
            if (n11 > 0) {
                object = StringsKt.take((String)object2, (int)n11).intern();
            } else {
                object = (String)object2 + "/*";
                String string = object;
                object = object2;
                object2 = string;
            }
            n9 n92 = this.ym0_;
            int n12 = ((String)object2).hashCode();
            Object[] objectArray = x0.ym0_;
            int[] nArray = n92.ym0_;
            int n13 = n92.ym5_;
            int n14 = a.ym0_(n92.ym0_, n13, n12);
            if (n14 >= 0) {
                object2 = n92.ym2_[n14];
            } else {
                int n15 = ~n14;
                n92.ym0_ = m9.ym0_(nArray, n13, n15, n12);
                n92.ym5_ = n12 = n13 + 1;
                object2 = objectArray.invoke();
                Object[] objectArray2 = n92.ym2_;
                if (n12 <= n92.ym2_.length) {
                    int n16 = n13;
                    n13 = n15 + 1;
                    int n17 = n16 - n15;
                    System.arraycopy(objectArray2, n15, objectArray2, n13, n17);
                    objectArray2[n15] = object2;
                } else {
                    int n18 = n15;
                    Object[] objectArray3 = new Object[(n13 | 1) << 1];
                    Object[] objectArray4 = objectArray3;
                    System.arraycopy(objectArray2, 0, objectArray4, 0, n15);
                    objectArray3[n15] = object2;
                    int n19 = n15 + 1;
                    n15 = objectArray2.length - n15;
                    System.arraycopy(objectArray2, n18, objectArray4, n19, n15);
                    objectArray2 = objectArray4;
                }
                n92.ym2_ = objectArray2;
            }
            ((n9)object2).ym0_(intentFilter.hashCode(), intentFilter);
            object2 = n11 > 0 ? this.ym2_ : this.ym5_;
            n11 = ((String)object).hashCode();
            object = ((n9)object2).ym0_;
            int n20 = ((n9)object2).ym5_;
            int n21 = a.ym0_(((n9)object2).ym0_, n20, n11);
            if (n21 >= 0) {
                object2 = ((n9)object2).ym2_[n21];
            } else {
                int n22 = ~n21;
                ((n9)object2).ym0_ = m9.ym0_((int[])object, n20, n22, n11);
                ((n9)object2).ym5_ = n11 = n20 + 1;
                Object object3 = objectArray.invoke();
                objectArray = ((n9)object2).ym2_;
                if (n11 <= ((n9)object2).ym2_.length) {
                    int n23 = n20;
                    n20 = n22 + 1;
                    n21 = n23 - n22;
                    System.arraycopy(objectArray, n22, objectArray, n20, n21);
                    objectArray[n22] = object3;
                } else {
                    int n24 = n22;
                    Object[] objectArray5 = new Object[(n20 | 1) << 1];
                    Object[] objectArray6 = objectArray5;
                    System.arraycopy(objectArray, 0, objectArray6, 0, n22);
                    objectArray5[n22] = object3;
                    int n25 = n22 + 1;
                    n22 = objectArray.length - n22;
                    System.arraycopy(objectArray, n24, objectArray6, n25, n22);
                    objectArray = objectArray6;
                }
                ((n9)object2).ym2_ = objectArray;
                object2 = object3;
            }
            ((n9)object2).ym0_(intentFilter.hashCode(), intentFilter);
        }
        return n10;
    }

    public final int ym12_(IntentFilter intentFilter) {
        Iterator iterator = intentFilter.typesIterator();
        if (iterator == null) {
            return 0;
        }
        int n10 = 0;
        while (iterator.hasNext()) {
            Object object;
            Object object2 = (String)iterator.next();
            ++n10;
            int n11 = StringsKt.indexOf$default((CharSequence)object2, (char)'/', (int)0, (boolean)false, (int)6, null);
            if (n11 > 0) {
                object = StringsKt.take((String)object2, (int)n11).intern();
            } else {
                object = (String)object2 + "/*";
                String string = object;
                object = object2;
                object2 = string;
            }
            n9 n92 = this.ym0_;
            int n12 = ((String)object2).hashCode();
            n9 n93 = (n9)n92.ym0_(n12);
            if (n93 != null && n93.ym2_(intentFilter.hashCode()) && n93.ym5_ == 0) {
                n92.ym2_(n12);
            }
            if ((object = (n9)((n9)(object2 = n11 > 0 ? this.ym2_ : this.ym5_)).ym0_(n11 = ((String)object).hashCode())) == null || !((n9)object).ym2_(intentFilter.hashCode()) || ((n9)object).ym5_ != 0) continue;
            ((n9)object2).ym2_(n11);
        }
        return n10;
    }

    public final void ym0_(Intent object, Set set, boolean bl, String string, String string2, n9 n92, ArrayList arrayList, int n10, p9 p92) {
        Intent intent = object;
        object = intent.getAction();
        Uri uri = intent.getData();
        String string3 = intent.getPackage();
        int n11 = 0;
        while (n11 < n92.ym5_) {
            int n12;
            int n13;
            int n14;
            Object object2;
            if (!this.ym0_(string3, (IntentFilter)(object2 = (IntentFilter)n92.ym2_[n11++])) || (n14 = a.ym0_(p92.ym0_, p92.ym2_, n13 = this.ym2_((IntentFilter)object2))) >= 0 || bl && !object2.hasCategory("android.intent.category.DEFAULT") || (n12 = object2.match((String)object, string, string2, uri, set, null)) < 0 || (object2 = this.ym0_((IntentFilter)object2, n12, n10)) == null) continue;
            p9 p93 = p92;
            arrayList.add(object2);
            int n15 = p93.ym2_;
            int[] nArray = p93.ym0_;
            n12 = ~n14;
            int n16 = n15 + 1;
            if (n16 <= nArray.length) {
                int n17 = n15;
                n15 = n12 + 1;
                int n18 = n17 - n12;
                System.arraycopy(nArray, n12, nArray, n15, n18);
                nArray[n12] = n13;
            } else {
                int[] nArray2 = new int[(n15 | 1) << 1];
                int[] nArray3 = nArray2;
                System.arraycopy(nArray, 0, nArray3, 0, n12);
                nArray2[n12] = n13;
                n13 = n12 + 1;
                int n19 = nArray.length - n12;
                System.arraycopy(nArray, n12, nArray3, n13, n19);
                nArray = nArray3;
            }
            p9 p94 = p92;
            p94.ym0_ = nArray;
            p94.ym2_ = n16;
        }
    }
}

