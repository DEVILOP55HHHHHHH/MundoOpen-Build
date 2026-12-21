/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.os.Parcel;
import android.os.Parcelable;

public abstract class e0 {
    public static Object ym0_(Parcel parcel, Parcelable.Creator creator) {
        if (parcel.readInt() != 0) {
            return creator.createFromParcel(parcel);
        }
        return null;
    }
}

