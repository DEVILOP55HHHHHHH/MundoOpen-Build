/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ProviderInfo;
import android.os.IBinder;
import android.os.Parcel;
import java.util.ArrayList;
import top.bienvenido.date_24323.f0;

public final class c0
implements f0 {
    public final IBinder ym0_;

    public c0(IBinder iBinder) {
        this.ym0_ = iBinder;
    }

    public final IBinder asBinder() {
        return this.ym0_;
    }

    @Override
    public final IBinder ym0_(String string, String string2, ProviderInfo[] providerInfoArray, String[] stringArray, int n10) {
        Parcel parcel = Parcel.obtain();
        Parcel parcel2 = Parcel.obtain();
        try {
            parcel.writeInterfaceToken("MundoActivityManagerService");
            parcel.writeString(string);
            parcel.writeString(string2);
            parcel.writeInt(providerInfoArray.length);
            parcel.writeInt(stringArray.length);
            parcel.writeInt(n10);
            this.ym0_.transact(1, parcel, parcel2, 0);
        }
        catch (Throwable throwable) {
            parcel2.recycle();
            parcel.recycle();
            throw throwable;
        }
        parcel2.readException();
        IBinder iBinder = parcel2.readStrongBinder();
        Parcel parcel3 = parcel2;
        parcel2.readTypedArray((Object[])providerInfoArray, ProviderInfo.CREATOR);
        parcel3.readStringArray(stringArray);
        parcel3.recycle();
        parcel.recycle();
        return iBinder;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public final ComponentName ym8_ziweiym9_piyanym10_(Intent intent, String string) {
        Parcel parcel = Parcel.obtain();
        Parcel parcel2 = Parcel.obtain();
        parcel.writeInterfaceToken("MundoActivityManagerService");
        int n10 = 0;
        if (intent != null) {
            parcel.writeInt(1);
            intent.writeToParcel(parcel, n10);
        } else {
            parcel.writeInt(0);
        }
        Parcel parcel3 = parcel2;
        Parcel parcel4 = parcel3;
        Parcel parcel5 = parcel3;
        parcel.writeString(string);
        ((c0)object).ym0_.transact(2, parcel, parcel2, 0);
        try {
            parcel4.readException();
            Object object = ComponentName.CREATOR;
            if (parcel5.readInt() != 0) {
                object = object.createFromParcel(parcel2);
                return (ComponentName)object;
            }
            object = null;
            return (ComponentName)object;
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
    public final int ym5_(Intent intent, String string) {
        Parcel parcel = Parcel.obtain();
        Parcel parcel2 = Parcel.obtain();
        parcel.writeInterfaceToken("MundoActivityManagerService");
        int n10 = 0;
        if (intent != null) {
            parcel.writeInt(1);
            intent.writeToParcel(parcel, n10);
        } else {
            parcel.writeInt(0);
        }
        Parcel parcel3 = parcel2;
        Parcel parcel4 = parcel3;
        Parcel parcel5 = parcel3;
        parcel.writeString(string);
        this.ym0_.transact(3, parcel, parcel2, 0);
        try {
            parcel4.readException();
            return parcel5.readInt();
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
    public final boolean ym0_(ComponentName componentName, IBinder iBinder, int n10) {
        boolean bl;
        Parcel parcel;
        Parcel parcel2;
        Parcel parcel3 = Parcel.obtain();
        Parcel parcel4 = Parcel.obtain();
        try {
            parcel3.writeInterfaceToken("MundoActivityManagerService");
            int n11 = 0;
            if (componentName != null) {
                Parcel parcel5 = parcel3;
                parcel5.writeInt(1);
                componentName.writeToParcel(parcel5, n11);
            } else {
                parcel3.writeInt(0);
            }
            Parcel parcel6 = parcel4;
            parcel2 = parcel6;
            parcel = parcel6;
            parcel3.writeStrongBinder(iBinder);
            parcel3.writeInt(n10);
            this.ym0_.transact(4, parcel3, parcel4, 0);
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

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public final int ym2_(Intent intent, IBinder iBinder, String string) {
        Parcel parcel = Parcel.obtain();
        Parcel parcel2 = Parcel.obtain();
        parcel.writeInterfaceToken("MundoActivityManagerService");
        int n10 = 0;
        if (intent != null) {
            parcel.writeInt(1);
            intent.writeToParcel(parcel, n10);
        } else {
            parcel.writeInt(0);
        }
        Parcel parcel3 = parcel2;
        Parcel parcel4 = parcel3;
        Parcel parcel5 = parcel3;
        parcel.writeStrongBinder(iBinder);
        parcel.writeString(string);
        this.ym0_.transact(5, parcel, parcel2, 0);
        try {
            parcel4.readException();
            return parcel5.readInt();
        }
        finally {
            parcel2.recycle();
            parcel.recycle();
        }
    }

    @Override
    public final boolean ym5_(IBinder iBinder) {
        Parcel parcel = Parcel.obtain();
        Parcel parcel2 = Parcel.obtain();
        try {
            parcel.writeInterfaceToken("MundoActivityManagerService");
            parcel.writeStrongBinder(iBinder);
            this.ym0_.transact(6, parcel, parcel2, 0);
        }
        catch (Throwable throwable) {
            parcel2.recycle();
            parcel.recycle();
            throw throwable;
        }
        parcel2.readException();
        boolean bl = parcel2.readInt() != 0;
        parcel2.recycle();
        parcel.recycle();
        return bl;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public final boolean ym0_(IBinder iBinder, Intent intent, IBinder iBinder2) {
        boolean bl;
        IBinder iBinder3;
        IBinder iBinder4;
        Parcel parcel = Parcel.obtain();
        IBinder iBinder5 = iBinder;
        iBinder = Parcel.obtain();
        try {
            parcel.writeInterfaceToken("MundoActivityManagerService");
            parcel.writeStrongBinder(iBinder5);
            int n10 = 0;
            if (intent != null) {
                Parcel parcel2 = parcel;
                parcel2.writeInt(1);
                intent.writeToParcel(parcel2, n10);
            } else {
                parcel.writeInt(0);
            }
            IBinder iBinder6 = iBinder;
            iBinder4 = iBinder6;
            iBinder3 = iBinder6;
            parcel.writeStrongBinder(iBinder2);
            this.ym0_.transact(7, parcel, (Parcel)iBinder, 0);
        }
        catch (Throwable throwable) {
            iBinder.recycle();
            parcel.recycle();
            throw throwable;
        }
        {
            iBinder4.readException();
            bl = iBinder3.readInt() != 0;
        }
        iBinder.recycle();
        parcel.recycle();
        return bl;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public final IBinder ym0_(ComponentName componentName, String string) {
        Parcel parcel = Parcel.obtain();
        Parcel parcel2 = Parcel.obtain();
        parcel.writeInterfaceToken("MundoActivityManagerService");
        int n10 = 0;
        if (componentName != null) {
            parcel.writeInt(1);
            componentName.writeToParcel(parcel, n10);
        } else {
            parcel.writeInt(0);
        }
        Parcel parcel3 = parcel2;
        Parcel parcel4 = parcel3;
        Parcel parcel5 = parcel3;
        parcel.writeString(string);
        this.ym0_.transact(8, parcel, parcel2, 0);
        try {
            parcel4.readException();
            return parcel5.readStrongBinder();
        }
        finally {
            parcel2.recycle();
            parcel.recycle();
        }
    }

    @Override
    public final ArrayList ym15_(int n10) {
        Parcel parcel = Parcel.obtain();
        Parcel parcel2 = Parcel.obtain();
        try {
            parcel.writeInterfaceToken("MundoActivityManagerService");
            parcel.writeInt(n10);
            this.ym0_.transact(9, parcel, parcel2, 0);
        }
        catch (Throwable throwable) {
            parcel2.recycle();
            parcel.recycle();
            throw throwable;
        }
        parcel2.readException();
        ArrayList arrayList = parcel2.createTypedArrayList(ActivityManager.RunningAppProcessInfo.CREATOR);
        parcel2.recycle();
        parcel.recycle();
        return arrayList;
    }

    @Override
    public final String[] ym12_(int n10) {
        Parcel parcel = Parcel.obtain();
        Parcel parcel2 = Parcel.obtain();
        try {
            parcel.writeInterfaceToken("MundoActivityManagerService");
            parcel.writeInt(n10);
            this.ym0_.transact(10, parcel, parcel2, 0);
        }
        catch (Throwable throwable) {
            parcel2.recycle();
            parcel.recycle();
            throw throwable;
        }
        parcel2.readException();
        String[] stringArray = parcel2.createStringArray();
        parcel2.recycle();
        parcel.recycle();
        return stringArray;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public final void ym0_(int n10, IBinder iBinder, IntentFilter intentFilter) {
        Parcel parcel;
        Parcel parcel2 = Parcel.obtain();
        try {
            parcel2.writeInterfaceToken("MundoActivityManagerService");
            parcel2.writeInt(n10);
            parcel2.writeStrongBinder(iBinder);
            n10 = 0;
            if (intentFilter != null) {
                parcel2.writeInt(1);
                intentFilter.writeToParcel(parcel2, n10);
            } else {
                parcel2.writeInt(0);
            }
            parcel = parcel2;
            this.ym0_.transact(11, parcel2, null, 1);
        }
        catch (Throwable throwable) {
            parcel2.recycle();
            throw throwable;
        }
        parcel.recycle();
    }

    @Override
    public final void ym2_(IBinder iBinder) {
        Parcel parcel = Parcel.obtain();
        try {
            parcel.writeInterfaceToken("MundoActivityManagerService");
            parcel.writeStrongBinder(iBinder);
            this.ym0_.transact(12, parcel, null, 1);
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
    public final int ym2_(Intent intent, String string) {
        Parcel parcel = Parcel.obtain();
        Parcel parcel2 = Parcel.obtain();
        parcel.writeInterfaceToken("MundoActivityManagerService");
        int n10 = 0;
        if (intent != null) {
            parcel.writeInt(1);
            intent.writeToParcel(parcel, n10);
        } else {
            parcel.writeInt(0);
        }
        Parcel parcel3 = parcel2;
        Parcel parcel4 = parcel3;
        Parcel parcel5 = parcel3;
        parcel.writeString(string);
        this.ym0_.transact(13, parcel, parcel2, 0);
        try {
            parcel4.readException();
            return parcel5.readInt();
        }
        finally {
            parcel2.recycle();
            parcel.recycle();
        }
    }

    @Override
    public final void ym12_(String string, String string2) {
        Parcel parcel = Parcel.obtain();
        try {
            parcel.writeInterfaceToken("MundoActivityManagerService");
            parcel.writeString(string);
            parcel.writeString(string2);
            this.ym0_.transact(14, parcel, null, 1);
        }
        catch (Throwable throwable) {
            parcel.recycle();
            throw throwable;
        }
        parcel.recycle();
    }

    @Override
    public final boolean ym15_(String string, String string2) {
        Parcel parcel = Parcel.obtain();
        Parcel parcel2 = Parcel.obtain();
        try {
            parcel.writeInterfaceToken("MundoActivityManagerService");
            parcel.writeString(string);
            parcel.writeString(string2);
            this.ym0_.transact(15, parcel, parcel2, 0);
        }
        catch (Throwable throwable) {
            parcel2.recycle();
            parcel.recycle();
            throw throwable;
        }
        parcel2.readException();
        boolean bl = parcel2.readInt() != 0;
        parcel2.recycle();
        parcel.recycle();
        return bl;
    }

    @Override
    public final void ym12_() {
        Parcel parcel = Parcel.obtain();
        try {
            parcel.writeInterfaceToken("MundoActivityManagerService");
            this.ym0_.transact(16, parcel, null, 1);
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
    public final IBinder ym12_(Intent intent, String string) {
        Parcel parcel = Parcel.obtain();
        Parcel parcel2 = Parcel.obtain();
        parcel.writeInterfaceToken("MundoActivityManagerService");
        int n10 = 0;
        if (intent != null) {
            parcel.writeInt(1);
            intent.writeToParcel(parcel, n10);
        } else {
            parcel.writeInt(0);
        }
        Parcel parcel3 = parcel2;
        Parcel parcel4 = parcel3;
        Parcel parcel5 = parcel3;
        parcel.writeString(string);
        this.ym0_.transact(17, parcel, parcel2, 0);
        try {
            parcel4.readException();
            return parcel5.readStrongBinder();
        }
        finally {
            parcel2.recycle();
            parcel.recycle();
        }
    }

    @Override
    public final void ym18_5ym19_(String string) {
        Parcel parcel = Parcel.obtain();
        Parcel parcel2 = Parcel.obtain();
        try {
            parcel.writeInterfaceToken("MundoActivityManagerService");
            parcel.writeString(string);
            this.ym0_.transact(18, parcel, parcel2, 0);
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
    public final void ym0_(String string, String string2, String string3) {
        Parcel parcel = Parcel.obtain();
        Parcel parcel2 = Parcel.obtain();
        try {
            parcel.writeInterfaceToken("MundoActivityManagerService");
            parcel.writeString(string);
            parcel.writeString(string2);
            parcel.writeString(string3);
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
}

