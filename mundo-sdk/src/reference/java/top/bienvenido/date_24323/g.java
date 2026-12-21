/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.telephony.SubscriptionInfo;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Random;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import top.bienvenido.date_24323.ca;
import top.bienvenido.date_24323.i;
import top.bienvenido.date_24323.p2;
import top.bienvenido.date_24323.ym4_;

public final class g {
    public static final String ym0_;
    public static final String ym2_;
    public static final ArrayList ym5_;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    static {
        Object object;
        block18: {
            Object[] objectArray;
            int n10;
            StringBuilder stringBuilder;
            SecureRandom secureRandom;
            int n11;
            SecureRandom secureRandom2;
            StringBuilder stringBuilder2;
            Object object2 = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
            CharSequence charSequence = stringBuilder2;
            stringBuilder2 = new StringBuilder();
            int n12 = 36;
            SecureRandom secureRandom3 = secureRandom2;
            secureRandom2 = new SecureRandom();
            for (n11 = 0; n11 < 16; ++n11) {
                charSequence.append(((String)object2).charAt(secureRandom3.nextInt(n12)));
            }
            ym0_ = charSequence.toString();
            object2 = secureRandom;
            charSequence = (new String[]{"35133133", "86576905", "86811305", "86538206", "35619596", "86415006", "86953506", "86866106"})[new SecureRandom().nextInt(8)];
            StringBuilder stringBuilder3 = stringBuilder;
            stringBuilder = new StringBuilder((String)charSequence);
            for (n10 = 0; n10 < 6; ++n10) {
                stringBuilder3.append(((Random)object2).nextInt(10));
            }
            object2 = stringBuilder3.toString();
            int n13 = 0;
            n11 = 0;
            for (n10 = 0; n10 < 14; ++n10) {
                if (n10 % 2 == 0) {
                    n13 = ((String)object2).charAt(n10) + n13 - 48;
                    continue;
                }
                int n14 = (((String)object2).charAt(n10) - 48) * 2;
                if (n14 < 10) {
                    n11 += n14;
                    continue;
                }
                n11 = n11 + 1 + n14 - 10;
            }
            char c10 = (n13 + n11) % 10;
            c10 = c10 == 'ym26_' ? (char)'0' : (char)((char)(58 - c10));
            StringBuilder stringBuilder4 = stringBuilder3;
            stringBuilder4.append(c10);
            ym2_ = stringBuilder4.toString();
            try {
                block19: {
                    if (!ym4_.ym2_) break block18;
                    object = new SubscriptionInfo[1];
                    n10 = 0;
                    stringBuilder3 = (SubscriptionInfo)ca.ym0_.allocateInstance(SubscriptionInfo.class);
                    Pair pair = TuplesKt.to((Object)"mDisplayName", (Object)"Three.62v.net");
                    String string = ym0_;
                    Pair pair2 = TuplesKt.to((Object)"mIccId", (Object)string);
                    Object object3 = TuplesKt.to((Object)"mCarrierName", (Object)"Three.62v.net");
                    Pair[] pairArray = TuplesKt.to((Object)"mNumber", (Object)String.valueOf(System.currentTimeMillis()));
                    Pair pair3 = TuplesKt.to((Object)"mCountryIso", (Object)"826");
                    Pair[] pairArray2 = new Pair[5];
                    Pair[] pairArray3 = pairArray2;
                    pairArray2[0] = pair;
                    pairArray2[1] = pair2;
                    pairArray2[2] = object3;
                    pairArray2[3] = pairArray;
                    pairArray2[4] = pair3;
                    int n15 = 5;
                    for (int i10 = 0; i10 < n15; ++i10) {
                        Pair pair4 = pairArray3[i10];
                        object3 = (String)pair4.getFirst();
                        pairArray = pair4.getSecond();
                        new p2((String)object3).ym2_.ym0_((Object)stringBuilder3, (Object)pairArray);
                    }
                    if (!ym4_.ym1_) break block19;
                    Pair pair5 = TuplesKt.to((Object)"mGroupOwner", (Object)"");
                    string = TuplesKt.to((Object)"mCardString", (Object)string);
                    String string2 = "mEhplmns";
                    Object object4 = i.ym12_;
                    object3 = TuplesKt.to((Object)string2, (Object)object4);
                    object4 = TuplesKt.to((Object)"mHplmns", (Object)object4);
                    Pair[] pairArray4 = new Pair[4];
                    pairArray = pairArray4;
                    try {
                        pairArray4[0] = pair5;
                        pairArray4[1] = string;
                        pairArray4[2] = object3;
                        pairArray4[3] = object4;
                        int n16 = 4;
                        for (int i11 = 0; i11 < n16; ++i11) {
                            Pair pair6 = pairArray[i11];
                            object4 = (String)pair6.getFirst();
                            object3 = pair6.getSecond();
                            new p2((String)object4).ym2_.ym0_((Object)stringBuilder3, object3);
                        }
                    }
                    catch (Exception exception) {}
                }
                Object[] objectArray2 = object;
                objectArray = object;
            }
            catch (Throwable throwable) {}
            objectArray2[n10] = stringBuilder3;
            object = CollectionsKt.arrayListOf((Object[])objectArray);
        }
        object = null;
        ym5_ = object;
    }
}

