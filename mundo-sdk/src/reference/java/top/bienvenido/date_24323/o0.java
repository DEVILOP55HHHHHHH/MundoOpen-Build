/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

public abstract class o0 {
    public static Object ym0_(Parcel parcel, Parcelable.Creator creator) {
        if (parcel.readInt() != 0) {
            return creator.createFromParcel(parcel);
        }
        return null;
    }

    public static void ym0_(Parcel parcel, List list, int n10) {
        if (list == null) {
            parcel.writeInt(-1);
            return;
        }
        int n11 = list.size();
        parcel.writeInt(n11);
        for (int i10 = 0; i10 < n11; ++i10) {
            Parcelable parcelable = (Parcelable)list.get(i10);
            if (parcelable != null) {
                parcel.writeInt(1);
                parcelable.writeToParcel(parcel, n10);
                continue;
            }
            parcel.writeInt(0);
        }
    }
}

