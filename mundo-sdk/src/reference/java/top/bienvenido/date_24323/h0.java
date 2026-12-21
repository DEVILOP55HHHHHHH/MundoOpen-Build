/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.net.Uri;
import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import top.bienvenido.date_24323.i0;
import top.bienvenido.date_24323.q4;

public abstract class h0
extends Binder
implements i0 {
    public static final /* synthetic */ int ym0_;

    public h0() {
        h0 h02 = this;
        h02.attachInterface(this, "MundoContentService");
    }

    public final IBinder asBinder() {
        return this;
    }

    public final boolean onTransact(int n10, Parcel parcel, Parcel parcel2, int n11) {
        String string = "MundoContentService";
        if (n10 >= 1 && n10 <= 0xFFFFFF) {
            parcel.enforceInterface(string);
        }
        if (n10 == 1598968902) {
            parcel2.writeString(string);
            return true;
        }
        if (n10 != 1) {
            if (n10 != 2) {
                if (n10 != 3) {
                    return super.onTransact(n10, parcel, parcel2, n11);
                }
                Parcelable.Creator creator = Uri.CREATOR;
                creator = (Uri)(parcel.readInt() != 0 ? creator.createFromParcel(parcel) : null);
                Parcel parcel3 = parcel;
                parcel = parcel3.readStrongBinder();
                n11 = parcel3.readInt() != 0 ? 1 : 0;
                ((q4)this).ym0_((Uri)creator, (IBinder)parcel, n11 != 0);
                parcel2.writeNoException();
            } else {
                h0 h02 = this;
                this = parcel.readStrongBinder();
                ((q4)h02).ym8_ziweiym9_piyanym10_((IBinder)this);
                parcel2.writeNoException();
            }
        } else {
            Parcelable.Creator creator = Uri.CREATOR;
            creator = (Uri)(parcel.readInt() != 0 ? creator.createFromParcel(parcel) : null);
            n11 = parcel.readInt() != 0 ? 1 : 0;
            h0 h03 = this;
            this = parcel.readStrongBinder();
            ((q4)h03).ym2_((Uri)creator, (IBinder)this, n11 != 0);
            parcel2.writeNoException();
        }
        return true;
    }
}

