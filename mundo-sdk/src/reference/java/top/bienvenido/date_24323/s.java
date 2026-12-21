/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.content.Intent;
import android.os.IBinder;
import android.os.Parcel;
import top.bienvenido.date_24323.u;

public final class s
implements u {
    public final IBinder ym0_;

    public s(IBinder iBinder) {
        this.ym0_ = iBinder;
    }

    public final IBinder asBinder() {
        return this.ym0_;
    }

    @Override
    public final void ym0_(String string, String string2, String string3, boolean bl, String string4) {
        Parcel parcel = Parcel.obtain();
        try {
            parcel.writeInterfaceToken("MundoAppThread");
            parcel.writeString(string);
            parcel.writeString(string2);
            parcel.writeString(string3);
            parcel.writeInt(bl ? 1 : 0);
            parcel.writeString(string4);
            this.ym0_.transact(1, parcel, null, 1);
        }
        catch (Throwable throwable) {
            parcel.recycle();
            throw throwable;
        }
        parcel.recycle();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public final void ym0_(IBinder iBinder, Intent intent) {
        Parcel parcel;
        Parcel parcel2 = Parcel.obtain();
        try {
            parcel2.writeInterfaceToken("MundoAppThread");
            parcel2.writeStrongBinder(iBinder);
            int n10 = 0;
            if (intent != null) {
                parcel2.writeInt(1);
                intent.writeToParcel(parcel2, n10);
            } else {
                parcel2.writeInt(0);
            }
            parcel = parcel2;
            this.ym0_.transact(2, parcel2, null, 1);
        }
        catch (Throwable throwable) {
            parcel2.recycle();
            throw throwable;
        }
        parcel.recycle();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public final void ym2_(IBinder iBinder, Intent intent) {
        Parcel parcel;
        Parcel parcel2 = Parcel.obtain();
        try {
            parcel2.writeInterfaceToken("MundoAppThread");
            parcel2.writeStrongBinder(iBinder);
            int n10 = 0;
            if (intent != null) {
                parcel2.writeInt(1);
                intent.writeToParcel(parcel2, n10);
            } else {
                parcel2.writeInt(0);
            }
            parcel = parcel2;
            this.ym0_.transact(3, parcel2, null, 1);
        }
        catch (Throwable throwable) {
            parcel2.recycle();
            throw throwable;
        }
        parcel.recycle();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public final void ym0_(String string, Intent intent, IBinder iBinder, int n10) {
        Parcel parcel;
        Parcel parcel2 = Parcel.obtain();
        try {
            parcel2.writeInterfaceToken("MundoAppThread");
            parcel2.writeStrongBinder(iBinder);
            parcel2.writeString(string);
            parcel2.writeInt(n10);
            int n11 = 0;
            if (intent != null) {
                parcel2.writeInt(1);
                intent.writeToParcel(parcel2, n11);
            } else {
                parcel2.writeInt(0);
            }
            parcel = parcel2;
            this.ym0_.transact(4, parcel2, null, 1);
        }
        catch (Throwable throwable) {
            parcel2.recycle();
            throw throwable;
        }
        parcel.recycle();
    }

    @Override
    public final void ym1_(IBinder iBinder) {
        Parcel parcel = Parcel.obtain();
        try {
            parcel.writeInterfaceToken("MundoAppThread");
            parcel.writeStrongBinder(iBinder);
            this.ym0_.transact(5, parcel, null, 1);
        }
        catch (Throwable throwable) {
            parcel.recycle();
            throw throwable;
        }
        parcel.recycle();
    }

    @Override
    public final void ym15_() {
        Parcel parcel = Parcel.obtain();
        try {
            parcel.writeInterfaceToken("MundoAppThread");
            this.ym0_.transact(6, parcel, null, 1);
        }
        catch (Throwable throwable) {
            parcel.recycle();
            throw throwable;
        }
        parcel.recycle();
    }

    @Override
    public final IBinder ym13_djym14_(String string) {
        Parcel parcel = Parcel.obtain();
        Parcel parcel2 = Parcel.obtain();
        try {
            parcel.writeInterfaceToken("MundoAppThread");
            parcel.writeString(string);
            this.ym0_.transact(7, parcel, parcel2, 0);
        }
        catch (Throwable throwable) {
            parcel2.recycle();
            parcel.recycle();
            throw throwable;
        }
        parcel2.readException();
        IBinder iBinder = parcel2.readStrongBinder();
        parcel2.recycle();
        parcel.recycle();
        return iBinder;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public final void ym0_(Intent intent, IBinder iBinder, String string) {
        Parcel parcel;
        Parcel parcel2 = Parcel.obtain();
        try {
            parcel2.writeInterfaceToken("MundoAppThread");
            parcel2.writeStrongBinder(iBinder);
            parcel2.writeString(string);
            int n10 = 0;
            if (intent != null) {
                parcel2.writeInt(1);
                intent.writeToParcel(parcel2, n10);
            } else {
                parcel2.writeInt(0);
            }
            parcel = parcel2;
            this.ym0_.transact(8, parcel2, null, 1);
        }
        catch (Throwable throwable) {
            parcel2.recycle();
            throw throwable;
        }
        parcel.recycle();
    }

    @Override
    public final void ym6_(String string) {
        Parcel parcel = Parcel.obtain();
        try {
            parcel.writeInterfaceToken("MundoAppThread");
            parcel.writeString(string);
            this.ym0_.transact(9, parcel, null, 1);
        }
        catch (Throwable throwable) {
            parcel.recycle();
            throw throwable;
        }
        parcel.recycle();
    }
}

