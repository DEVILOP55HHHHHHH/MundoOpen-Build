/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.functions.Function1;

public final class m4
implements Parcelable.Creator {
    public final Parcelable.Creator ym0_;
    public final Function1 ym2_;

    public m4(Parcelable.Creator creator, Function1 function1) {
        this.ym0_ = creator;
        this.ym2_ = function1;
    }

    public final Object createFromParcel(Parcel parcel) {
        Object object = this.ym0_.createFromParcel(parcel);
        this.ym2_.invoke(object);
        return object;
    }

    public final Object[] newArray(int n10) {
        return this.ym0_.newArray(n10);
    }
}

