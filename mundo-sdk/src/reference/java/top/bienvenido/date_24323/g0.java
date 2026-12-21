/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.net.Uri;
import android.os.IBinder;
import android.os.Parcel;
import top.bienvenido.date_24323.i0;

public final class g0
implements i0 {
    public final IBinder ym0_;

    public g0(IBinder iBinder) {
        this.ym0_ = iBinder;
    }

    public final IBinder asBinder() {
        return this.ym0_;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public final void ym2_(Uri uri, IBinder iBinder, boolean bl) {
        Parcel parcel;
        Parcel parcel2;
        Parcel parcel3;
        Parcel parcel4 = Parcel.obtain();
        Parcel parcel5 = Parcel.obtain();
        try {
            parcel4.writeInterfaceToken("MundoContentService");
            int n10 = 0;
            if (uri != null) {
                parcel4.writeInt(1);
                uri.writeToParcel(parcel4, n10);
            } else {
                parcel4.writeInt(0);
            }
            parcel3 = parcel4;
            Parcel parcel6 = parcel5;
            parcel2 = parcel6;
            parcel = parcel6;
            parcel4.writeInt(bl ? 1 : 0);
            parcel4.writeStrongBinder(iBinder);
            this.ym0_.transact(1, parcel4, parcel5, 0);
        }
        catch (Throwable throwable) {
            parcel5.recycle();
            parcel4.recycle();
            throw throwable;
        }
        {
            parcel2.readException();
        }
        parcel.recycle();
        parcel3.recycle();
    }

    @Override
    public final void ym8_ziweiym9_piyanym10_(IBinder iBinder) {
        Parcel parcel = Parcel.obtain();
        Parcel parcel2 = Parcel.obtain();
        try {
            parcel.writeInterfaceToken("MundoContentService");
            parcel.writeStrongBinder(iBinder);
            this.ym0_.transact(2, parcel, parcel2, 0);
        }
        catch (Throwable throwable) {
            parcel2.recycle();
            parcel.recycle();
            throw throwable;
        }
        parcel2.readException();
        parcel2.recycle();
        parcel.recycle();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public final void ym0_(Uri uri, IBinder iBinder, boolean bl) {
        Parcel parcel;
        Parcel parcel2;
        Parcel parcel3;
        Parcel parcel4 = Parcel.obtain();
        Parcel parcel5 = Parcel.obtain();
        try {
            parcel4.writeInterfaceToken("MundoContentService");
            int n10 = 0;
            if (uri != null) {
                parcel4.writeInt(1);
                uri.writeToParcel(parcel4, n10);
            } else {
                parcel4.writeInt(0);
            }
            parcel3 = parcel4;
            Parcel parcel6 = parcel5;
            parcel2 = parcel6;
            parcel = parcel6;
            parcel4.writeStrongBinder(iBinder);
            parcel4.writeInt(bl ? 1 : 0);
            this.ym0_.transact(3, parcel4, parcel5, 0);
        }
        catch (Throwable throwable) {
            parcel5.recycle();
            parcel4.recycle();
            throw throwable;
        }
        {
            parcel2.readException();
        }
        parcel.recycle();
        parcel3.recycle();
    }
}

