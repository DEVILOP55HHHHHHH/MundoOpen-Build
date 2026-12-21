/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.accounts.Account;
import android.accounts.AuthenticatorDescription;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import java.util.HashMap;
import java.util.Map;
import top.bienvenido.date_24323.b0;

public final class y
implements b0 {
    public final IBinder ym0_;

    public y(IBinder iBinder) {
        this.ym0_ = iBinder;
    }

    public final IBinder asBinder() {
        return this.ym0_;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public final String ym5_(Account account) {
        Parcel parcel = Parcel.obtain();
        Parcel parcel2 = Parcel.obtain();
        parcel.writeInterfaceToken("MundoAccountManagerService");
        int n10 = 0;
        if (account != null) {
            parcel.writeInt(1);
            account.writeToParcel(parcel, n10);
        } else {
            parcel.writeInt(0);
        }
        Parcel parcel3 = parcel2;
        Parcel parcel4 = parcel3;
        Parcel parcel5 = parcel3;
        this.ym0_.transact(1, parcel, parcel2, 0);
        try {
            parcel4.readException();
            return parcel5.readString();
        }
        finally {
            parcel2.recycle();
            parcel.recycle();
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public final String ym5_(Account account, String string) {
        Parcel parcel = Parcel.obtain();
        Parcel parcel2 = Parcel.obtain();
        parcel.writeInterfaceToken("MundoAccountManagerService");
        int n10 = 0;
        if (account != null) {
            parcel.writeInt(1);
            account.writeToParcel(parcel, n10);
        } else {
            parcel.writeInt(0);
        }
        Parcel parcel3 = parcel2;
        Parcel parcel4 = parcel3;
        Parcel parcel5 = parcel3;
        parcel.writeString(string);
        this.ym0_.transact(2, parcel, parcel2, 0);
        try {
            parcel4.readException();
            return parcel5.readString();
        }
        finally {
            parcel2.recycle();
            parcel.recycle();
        }
    }

    @Override
    public final AuthenticatorDescription[] ym8_ziweiym9_piyanym10_() {
        Parcel parcel = Parcel.obtain();
        Parcel parcel2 = Parcel.obtain();
        try {
            parcel.writeInterfaceToken("MundoAccountManagerService");
            this.ym0_.transact(3, parcel, parcel2, 0);
        }
        catch (Throwable throwable) {
            parcel2.recycle();
            parcel.recycle();
            throw throwable;
        }
        parcel2.readException();
        AuthenticatorDescription[] authenticatorDescriptionArray = (AuthenticatorDescription[])parcel2.createTypedArray(AuthenticatorDescription.CREATOR);
        parcel2.recycle();
        parcel.recycle();
        return authenticatorDescriptionArray;
    }

    @Override
    public final Account[] ym20_() {
        String string = null;
        int n10 = 0;
        Parcel parcel = Parcel.obtain();
        Parcel parcel2 = Parcel.obtain();
        try {
            parcel.writeInterfaceToken("MundoAccountManagerService");
            parcel.writeString(string);
            parcel.writeInt(n10);
            this.ym0_.transact(4, parcel, parcel2, 0);
        }
        catch (Throwable throwable) {
            parcel2.recycle();
            parcel.recycle();
            throw throwable;
        }
        parcel2.readException();
        Account[] accountArray = (Account[])parcel2.createTypedArray(Account.CREATOR);
        parcel2.recycle();
        parcel.recycle();
        return accountArray;
    }

    @Override
    public final Account[] ym21_(String string) {
        Parcel parcel = Parcel.obtain();
        Parcel parcel2 = Parcel.obtain();
        try {
            parcel.writeInterfaceToken("MundoAccountManagerService");
            parcel.writeString(string);
            this.ym0_.transact(5, parcel, parcel2, 0);
        }
        catch (Throwable throwable) {
            parcel2.recycle();
            parcel.recycle();
            throw throwable;
        }
        parcel2.readException();
        Account[] accountArray = (Account[])parcel2.createTypedArray(Account.CREATOR);
        parcel2.recycle();
        parcel.recycle();
        return accountArray;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public final void ym0_(IBinder iBinder, Account account, String[] stringArray) {
        IBinder iBinder2;
        IBinder iBinder3;
        Parcel parcel;
        Parcel parcel2 = Parcel.obtain();
        IBinder iBinder4 = iBinder;
        iBinder = Parcel.obtain();
        try {
            parcel2.writeInterfaceToken("MundoAccountManagerService");
            parcel2.writeStrongBinder(iBinder4);
            int n10 = 0;
            if (account != null) {
                parcel2.writeInt(1);
                account.writeToParcel(parcel2, n10);
            } else {
                parcel2.writeInt(0);
            }
            parcel = parcel2;
            IBinder iBinder5 = iBinder;
            iBinder3 = iBinder5;
            iBinder2 = iBinder5;
            parcel2.writeStringArray(stringArray);
            this.ym0_.transact(6, parcel2, (Parcel)iBinder, 0);
        }
        catch (Throwable throwable) {
            iBinder.recycle();
            parcel2.recycle();
            throw throwable;
        }
        {
            iBinder3.readException();
        }
        iBinder2.recycle();
        parcel.recycle();
    }

    @Override
    public final void ym0_(IBinder iBinder, String string, String[] stringArray) {
        Parcel parcel = Parcel.obtain();
        Parcel parcel2 = Parcel.obtain();
        try {
            parcel.writeInterfaceToken("MundoAccountManagerService");
            parcel.writeStrongBinder(iBinder);
            parcel.writeString(string);
            parcel.writeStringArray(stringArray);
            this.ym0_.transact(7, parcel, parcel2, 0);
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

    @Override
    public final void ym2_(IBinder iBinder, String string, String[] stringArray) {
        Parcel parcel = Parcel.obtain();
        Parcel parcel2 = Parcel.obtain();
        try {
            parcel.writeInterfaceToken("MundoAccountManagerService");
            parcel.writeStrongBinder(iBinder);
            parcel.writeString(string);
            parcel.writeStringArray(stringArray);
            this.ym0_.transact(8, parcel, parcel2, 0);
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
    public final void ym0_(IBinder iBinder, Account account, boolean bl) {
        IBinder iBinder2;
        IBinder iBinder3;
        Parcel parcel;
        Parcel parcel2 = Parcel.obtain();
        IBinder iBinder4 = iBinder;
        iBinder = Parcel.obtain();
        try {
            parcel2.writeInterfaceToken("MundoAccountManagerService");
            parcel2.writeStrongBinder(iBinder4);
            int n10 = 0;
            if (account != null) {
                parcel2.writeInt(1);
                account.writeToParcel(parcel2, n10);
            } else {
                parcel2.writeInt(0);
            }
            parcel = parcel2;
            IBinder iBinder5 = iBinder;
            iBinder3 = iBinder5;
            iBinder2 = iBinder5;
            parcel2.writeInt(bl ? 1 : 0);
            this.ym0_.transact(9, parcel2, (Parcel)iBinder, 0);
        }
        catch (Throwable throwable) {
            iBinder.recycle();
            parcel2.recycle();
            throw throwable;
        }
        {
            iBinder3.readException();
        }
        iBinder2.recycle();
        parcel.recycle();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public final boolean ym0_(Account account) {
        boolean bl;
        Parcel parcel;
        Parcel parcel2;
        Parcel parcel3 = Parcel.obtain();
        Parcel parcel4 = Parcel.obtain();
        try {
            parcel3.writeInterfaceToken("MundoAccountManagerService");
            int n10 = 0;
            if (account != null) {
                Parcel parcel5 = parcel3;
                parcel5.writeInt(1);
                account.writeToParcel(parcel5, n10);
            } else {
                parcel3.writeInt(0);
            }
            Parcel parcel6 = parcel4;
            parcel2 = parcel6;
            parcel = parcel6;
            this.ym0_.transact(10, parcel3, parcel4, 0);
        }
        catch (Throwable throwable) {
            parcel4.recycle();
            parcel3.recycle();
            throw throwable;
        }
        {
            parcel2.readException();
            bl = parcel.readInt() != 0;
        }
        parcel4.recycle();
        parcel3.recycle();
        return bl;
    }

    @Override
    public final void ym0_(String string, String string2) {
        Parcel parcel = Parcel.obtain();
        Parcel parcel2 = Parcel.obtain();
        try {
            parcel.writeInterfaceToken("MundoAccountManagerService");
            parcel.writeString(string);
            parcel.writeString(string2);
            this.ym0_.transact(11, parcel, parcel2, 0);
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
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public final String ym2_(Account account, String string) {
        Parcel parcel = Parcel.obtain();
        Parcel parcel2 = Parcel.obtain();
        parcel.writeInterfaceToken("MundoAccountManagerService");
        int n10 = 0;
        if (account != null) {
            parcel.writeInt(1);
            account.writeToParcel(parcel, n10);
        } else {
            parcel.writeInt(0);
        }
        Parcel parcel3 = parcel2;
        Parcel parcel4 = parcel3;
        Parcel parcel5 = parcel3;
        parcel.writeString(string);
        this.ym0_.transact(12, parcel, parcel2, 0);
        try {
            parcel4.readException();
            return parcel5.readString();
        }
        finally {
            parcel2.recycle();
            parcel.recycle();
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public final void ym2_(Account account, String string, String string2) {
        Parcel parcel;
        Parcel parcel2;
        Parcel parcel3;
        Parcel parcel4 = Parcel.obtain();
        Parcel parcel5 = Parcel.obtain();
        try {
            parcel4.writeInterfaceToken("MundoAccountManagerService");
            int n10 = 0;
            if (account != null) {
                parcel4.writeInt(1);
                account.writeToParcel(parcel4, n10);
            } else {
                parcel4.writeInt(0);
            }
            parcel3 = parcel4;
            Parcel parcel6 = parcel5;
            parcel2 = parcel6;
            parcel = parcel6;
            parcel4.writeString(string);
            parcel4.writeString(string2);
            this.ym0_.transact(13, parcel4, parcel5, 0);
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

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public final void ym0_(Account account, String string) {
        Parcel parcel;
        Parcel parcel2;
        Parcel parcel3;
        Parcel parcel4 = Parcel.obtain();
        Parcel parcel5 = Parcel.obtain();
        try {
            parcel4.writeInterfaceToken("MundoAccountManagerService");
            int n10 = 0;
            if (account != null) {
                parcel4.writeInt(1);
                account.writeToParcel(parcel4, n10);
            } else {
                parcel4.writeInt(0);
            }
            parcel3 = parcel4;
            Parcel parcel6 = parcel5;
            parcel2 = parcel6;
            parcel = parcel6;
            parcel4.writeString(string);
            this.ym0_.transact(14, parcel4, parcel5, 0);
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

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public final void ym0_(Account account, String string, String string2) {
        Parcel parcel;
        Parcel parcel2;
        Parcel parcel3;
        Parcel parcel4 = Parcel.obtain();
        Parcel parcel5 = Parcel.obtain();
        try {
            parcel4.writeInterfaceToken("MundoAccountManagerService");
            int n10 = 0;
            if (account != null) {
                parcel4.writeInt(1);
                account.writeToParcel(parcel4, n10);
            } else {
                parcel4.writeInt(0);
            }
            parcel3 = parcel4;
            Parcel parcel6 = parcel5;
            parcel2 = parcel6;
            parcel = parcel6;
            parcel4.writeString(string);
            parcel4.writeString(string2);
            this.ym0_.transact(15, parcel4, parcel5, 0);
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

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public final void ym0_(IBinder iBinder, Account account, String string, boolean bl, boolean bl2, Bundle bundle) {
        IBinder iBinder2;
        IBinder iBinder3;
        Parcel parcel;
        Parcel parcel2 = Parcel.obtain();
        IBinder iBinder4 = iBinder;
        iBinder = Parcel.obtain();
        try {
            parcel2.writeInterfaceToken("MundoAccountManagerService");
            parcel2.writeStrongBinder(iBinder4);
            int n10 = 0;
            if (account != null) {
                parcel2.writeInt(1);
                account.writeToParcel(parcel2, n10);
            } else {
                parcel2.writeInt(0);
            }
            Parcel parcel3 = parcel2;
            parcel3.writeString(string);
            parcel3.writeInt(bl ? 1 : 0);
            parcel3.writeInt(bl2 ? 1 : 0);
            int n11 = 0;
            if (bundle != null) {
                parcel2.writeInt(1);
                bundle.writeToParcel(parcel2, n11);
            } else {
                parcel2.writeInt(0);
            }
            parcel = parcel2;
            IBinder iBinder5 = iBinder;
            iBinder3 = iBinder5;
            iBinder2 = iBinder5;
            this.ym0_.transact(16, parcel2, (Parcel)iBinder, 0);
        }
        catch (Throwable throwable) {
            iBinder.recycle();
            parcel2.recycle();
            throw throwable;
        }
        {
            iBinder3.readException();
        }
        iBinder2.recycle();
        parcel.recycle();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public final void ym0_(IBinder iBinder, String string, String string2, String[] stringArray, boolean bl, Bundle bundle) {
        IBinder iBinder2;
        IBinder iBinder3;
        Parcel parcel;
        Parcel parcel2 = Parcel.obtain();
        IBinder iBinder4 = iBinder;
        iBinder = Parcel.obtain();
        try {
            parcel2.writeInterfaceToken("MundoAccountManagerService");
            parcel2.writeStrongBinder(iBinder4);
            parcel2.writeString(string);
            parcel2.writeString(string2);
            parcel2.writeStringArray(stringArray);
            parcel2.writeInt(bl ? 1 : 0);
            int n10 = 0;
            if (bundle != null) {
                parcel2.writeInt(1);
                bundle.writeToParcel(parcel2, n10);
            } else {
                parcel2.writeInt(0);
            }
            parcel = parcel2;
            IBinder iBinder5 = iBinder;
            iBinder3 = iBinder5;
            iBinder2 = iBinder5;
            this.ym0_.transact(17, parcel2, (Parcel)iBinder, 0);
        }
        catch (Throwable throwable) {
            iBinder.recycle();
            parcel2.recycle();
            throw throwable;
        }
        {
            iBinder3.readException();
        }
        iBinder2.recycle();
        parcel.recycle();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public final void ym0_(IBinder iBinder, Account account, String string, boolean bl, Bundle bundle) {
        IBinder iBinder2;
        IBinder iBinder3;
        Parcel parcel;
        Parcel parcel2 = Parcel.obtain();
        IBinder iBinder4 = iBinder;
        iBinder = Parcel.obtain();
        try {
            parcel2.writeInterfaceToken("MundoAccountManagerService");
            parcel2.writeStrongBinder(iBinder4);
            int n10 = 0;
            if (account != null) {
                parcel2.writeInt(1);
                account.writeToParcel(parcel2, n10);
            } else {
                parcel2.writeInt(0);
            }
            Parcel parcel3 = parcel2;
            parcel3.writeString(string);
            parcel3.writeInt(bl ? 1 : 0);
            int n11 = 0;
            if (bundle != null) {
                parcel2.writeInt(1);
                bundle.writeToParcel(parcel2, n11);
            } else {
                parcel2.writeInt(0);
            }
            parcel = parcel2;
            IBinder iBinder5 = iBinder;
            iBinder3 = iBinder5;
            iBinder2 = iBinder5;
            this.ym0_.transact(18, parcel2, (Parcel)iBinder, 0);
        }
        catch (Throwable throwable) {
            iBinder.recycle();
            parcel2.recycle();
            throw throwable;
        }
        {
            iBinder3.readException();
        }
        iBinder2.recycle();
        parcel.recycle();
    }

    @Override
    public final void ym0_(IBinder iBinder, String string, boolean bl) {
        Parcel parcel = Parcel.obtain();
        Parcel parcel2 = Parcel.obtain();
        try {
            parcel.writeInterfaceToken("MundoAccountManagerService");
            parcel.writeStrongBinder(iBinder);
            parcel.writeString(string);
            parcel.writeInt(bl ? 1 : 0);
            this.ym0_.transact(19, parcel, parcel2, 0);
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
    public final void ym0_(IBinder iBinder, Account account, Bundle bundle, boolean bl) {
        IBinder iBinder2;
        IBinder iBinder3;
        Parcel parcel;
        Parcel parcel2 = Parcel.obtain();
        IBinder iBinder4 = iBinder;
        iBinder = Parcel.obtain();
        try {
            parcel2.writeInterfaceToken("MundoAccountManagerService");
            parcel2.writeStrongBinder(iBinder4);
            int n10 = 0;
            if (account != null) {
                parcel2.writeInt(1);
                account.writeToParcel(parcel2, n10);
            } else {
                parcel2.writeInt(0);
            }
            int n11 = 0;
            if (bundle != null) {
                parcel2.writeInt(1);
                bundle.writeToParcel(parcel2, n11);
            } else {
                parcel2.writeInt(0);
            }
            parcel = parcel2;
            IBinder iBinder5 = iBinder;
            iBinder3 = iBinder5;
            iBinder2 = iBinder5;
            parcel2.writeInt(bl ? 1 : 0);
            this.ym0_.transact(20, parcel2, (Parcel)iBinder, 0);
        }
        catch (Throwable throwable) {
            iBinder.recycle();
            parcel2.recycle();
            throw throwable;
        }
        {
            iBinder3.readException();
        }
        iBinder2.recycle();
        parcel.recycle();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public final boolean ym2_(Account account) {
        boolean bl;
        Parcel parcel;
        Parcel parcel2;
        Parcel parcel3 = Parcel.obtain();
        Parcel parcel4 = Parcel.obtain();
        try {
            parcel3.writeInterfaceToken("MundoAccountManagerService");
            int n10 = 0;
            if (account != null) {
                Parcel parcel5 = parcel3;
                parcel5.writeInt(1);
                account.writeToParcel(parcel5, n10);
            } else {
                parcel3.writeInt(0);
            }
            Parcel parcel6 = parcel4;
            parcel2 = parcel6;
            parcel = parcel6;
            this.ym0_.transact(21, parcel3, parcel4, 0);
        }
        catch (Throwable throwable) {
            parcel4.recycle();
            parcel3.recycle();
            throw throwable;
        }
        {
            parcel2.readException();
            bl = parcel.readInt() != 0;
        }
        parcel4.recycle();
        parcel3.recycle();
        return bl;
    }

    @Override
    public final void ym0_(IBinder iBinder, String string, String string2) {
        Parcel parcel = Parcel.obtain();
        Parcel parcel2 = Parcel.obtain();
        try {
            parcel.writeInterfaceToken("MundoAccountManagerService");
            parcel.writeStrongBinder(iBinder);
            parcel.writeString(string);
            parcel.writeString(string2);
            this.ym0_.transact(22, parcel, parcel2, 0);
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
    public final void ym0_(IBinder iBinder, Account account, String string) {
        IBinder iBinder2;
        IBinder iBinder3;
        Parcel parcel;
        Parcel parcel2 = Parcel.obtain();
        IBinder iBinder4 = iBinder;
        iBinder = Parcel.obtain();
        try {
            parcel2.writeInterfaceToken("MundoAccountManagerService");
            parcel2.writeStrongBinder(iBinder4);
            int n10 = 0;
            if (account != null) {
                parcel2.writeInt(1);
                account.writeToParcel(parcel2, n10);
            } else {
                parcel2.writeInt(0);
            }
            parcel = parcel2;
            IBinder iBinder5 = iBinder;
            iBinder3 = iBinder5;
            iBinder2 = iBinder5;
            parcel2.writeString(string);
            this.ym0_.transact(23, parcel2, (Parcel)iBinder, 0);
        }
        catch (Throwable throwable) {
            iBinder.recycle();
            parcel2.recycle();
            throw throwable;
        }
        {
            iBinder3.readException();
        }
        iBinder2.recycle();
        parcel.recycle();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public final void ym0_(IBinder iBinder, Account account) {
        IBinder iBinder2;
        IBinder iBinder3;
        Parcel parcel;
        Parcel parcel2 = Parcel.obtain();
        IBinder iBinder4 = iBinder;
        iBinder = Parcel.obtain();
        try {
            parcel2.writeInterfaceToken("MundoAccountManagerService");
            parcel2.writeStrongBinder(iBinder4);
            int n10 = 0;
            if (account != null) {
                parcel2.writeInt(1);
                account.writeToParcel(parcel2, n10);
            } else {
                parcel2.writeInt(0);
            }
            parcel = parcel2;
            IBinder iBinder5 = iBinder;
            iBinder3 = iBinder5;
            iBinder2 = iBinder5;
            this.ym0_.transact(24, parcel2, (Parcel)iBinder, 0);
        }
        catch (Throwable throwable) {
            iBinder.recycle();
            parcel2.recycle();
            throw throwable;
        }
        {
            iBinder3.readException();
        }
        iBinder2.recycle();
        parcel.recycle();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public final boolean ym0_(Account account, String string, Bundle bundle, Map map) {
        boolean bl;
        Parcel parcel;
        Parcel parcel2;
        Parcel parcel3 = Parcel.obtain();
        Parcel parcel4 = Parcel.obtain();
        try {
            parcel3.writeInterfaceToken("MundoAccountManagerService");
            int n10 = 0;
            if (account != null) {
                Parcel parcel5 = parcel3;
                parcel5.writeInt(1);
                account.writeToParcel(parcel5, n10);
            } else {
                parcel3.writeInt(0);
            }
            parcel3.writeString(string);
            int n11 = 0;
            if (bundle != null) {
                Parcel parcel6 = parcel3;
                parcel6.writeInt(1);
                bundle.writeToParcel(parcel6, n11);
            } else {
                parcel3.writeInt(0);
            }
            Parcel parcel7 = parcel4;
            parcel2 = parcel7;
            parcel = parcel7;
            parcel3.writeMap(map);
            this.ym0_.transact(25, parcel3, parcel4, 0);
        }
        catch (Throwable throwable) {
            parcel4.recycle();
            parcel3.recycle();
            throw throwable;
        }
        {
            parcel2.readException();
            bl = parcel.readInt() != 0;
        }
        parcel4.recycle();
        parcel3.recycle();
        return bl;
    }

    @Override
    public final HashMap ym6_(String string, String string2) {
        Parcel parcel = Parcel.obtain();
        Parcel parcel2 = Parcel.obtain();
        try {
            parcel.writeInterfaceToken("MundoAccountManagerService");
            parcel.writeString(string);
            parcel.writeString(string2);
            this.ym0_.transact(26, parcel, parcel2, 0);
        }
        catch (Throwable throwable) {
            parcel2.recycle();
            parcel.recycle();
            throw throwable;
        }
        parcel2.readException();
        HashMap hashMap = parcel2.readHashMap(y.class.getClassLoader());
        parcel2.recycle();
        parcel.recycle();
        return hashMap;
    }
}

