/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.IBinder;
import android.os.Parcel;
import java.util.ArrayList;
import java.util.List;
import top.bienvenido.date_24323.o0;
import top.bienvenido.date_24323.p0;

public final class m0
implements p0 {
    public final IBinder ym0_;

    public m0(IBinder iBinder) {
        this.ym0_ = iBinder;
    }

    public final IBinder asBinder() {
        return this.ym0_;
    }

    @Override
    public final boolean ym23_(String string) {
        Parcel parcel = Parcel.obtain();
        Parcel parcel2 = Parcel.obtain();
        try {
            parcel.writeInterfaceToken("MundoPackageManagerService");
            parcel.writeString(string);
            this.ym0_.transact(1, parcel, parcel2, 0);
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
    public final boolean ym12_(String string) {
        Parcel parcel = Parcel.obtain();
        Parcel parcel2 = Parcel.obtain();
        try {
            parcel.writeInterfaceToken("MundoPackageManagerService");
            parcel.writeString(string);
            this.ym0_.transact(2, parcel, parcel2, 0);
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
    public final PackageInfo ym5_(String string, int n10) {
        Parcel parcel = Parcel.obtain();
        Parcel parcel2 = Parcel.obtain();
        parcel.writeInterfaceToken("MundoPackageManagerService");
        parcel.writeString(string);
        parcel.writeInt(n10);
        ((m0)object).ym0_.transact(3, parcel, parcel2, 0);
        try {
            parcel2.readException();
            Object object = PackageInfo.CREATOR;
            object = parcel2.readInt() != 0 ? object.createFromParcel(parcel2) : null;
            return (PackageInfo)object;
        }
        finally {
            parcel2.recycle();
            parcel.recycle();
        }
    }

    @Override
    public final ApplicationInfo ym2_(String string, int n10) {
        Parcel parcel = Parcel.obtain();
        Parcel parcel2 = Parcel.obtain();
        parcel.writeInterfaceToken("MundoPackageManagerService");
        parcel.writeString(string);
        parcel.writeInt(n10);
        ((m0)object).ym0_.transact(4, parcel, parcel2, 0);
        try {
            parcel2.readException();
            Object object = ApplicationInfo.CREATOR;
            object = parcel2.readInt() != 0 ? object.createFromParcel(parcel2) : null;
            return (ApplicationInfo)object;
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
    public final ActivityInfo ym2_(ComponentName componentName) {
        Parcel parcel = Parcel.obtain();
        Parcel parcel2 = Parcel.obtain();
        parcel.writeInterfaceToken("MundoPackageManagerService");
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
        ((m0)object).ym0_.transact(5, parcel, parcel2, 0);
        try {
            parcel4.readException();
            Object object = ActivityInfo.CREATOR;
            if (parcel5.readInt() != 0) {
                object = object.createFromParcel(parcel2);
                return (ActivityInfo)object;
            }
            object = null;
            return (ActivityInfo)object;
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
    public final ActivityInfo ym12_(ComponentName componentName) {
        Parcel parcel = Parcel.obtain();
        Parcel parcel2 = Parcel.obtain();
        parcel.writeInterfaceToken("MundoPackageManagerService");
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
        ((m0)object).ym0_.transact(6, parcel, parcel2, 0);
        try {
            parcel4.readException();
            Object object = ActivityInfo.CREATOR;
            if (parcel5.readInt() != 0) {
                object = object.createFromParcel(parcel2);
                return (ActivityInfo)object;
            }
            object = null;
            return (ActivityInfo)object;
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
    public final ServiceInfo ym8_ziweiym9_piyanym10_(ComponentName componentName) {
        Parcel parcel = Parcel.obtain();
        Parcel parcel2 = Parcel.obtain();
        parcel.writeInterfaceToken("MundoPackageManagerService");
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
        ((m0)object).ym0_.transact(7, parcel, parcel2, 0);
        try {
            parcel4.readException();
            Object object = ServiceInfo.CREATOR;
            if (parcel5.readInt() != 0) {
                object = object.createFromParcel(parcel2);
                return (ServiceInfo)object;
            }
            object = null;
            return (ServiceInfo)object;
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
    public final ProviderInfo ym5_(ComponentName componentName) {
        Parcel parcel = Parcel.obtain();
        Parcel parcel2 = Parcel.obtain();
        parcel.writeInterfaceToken("MundoPackageManagerService");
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
        ((m0)object).ym0_.transact(8, parcel, parcel2, 0);
        try {
            parcel4.readException();
            Object object = ProviderInfo.CREATOR;
            if (parcel5.readInt() != 0) {
                object = object.createFromParcel(parcel2);
                return (ProviderInfo)object;
            }
            object = null;
            return (ProviderInfo)object;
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
    public final List ym5_(Intent intent, String string, int n10) {
        Parcel parcel = Parcel.obtain();
        Parcel parcel2 = Parcel.obtain();
        parcel.writeInterfaceToken("MundoPackageManagerService");
        int n11 = 0;
        if (intent != null) {
            parcel.writeInt(1);
            intent.writeToParcel(parcel, n11);
        } else {
            parcel.writeInt(0);
        }
        Parcel parcel3 = parcel2;
        Parcel parcel4 = parcel3;
        Parcel parcel5 = parcel3;
        parcel.writeString(string);
        parcel.writeInt(n10);
        this.ym0_.transact(9, parcel, parcel2, 0);
        try {
            parcel4.readException();
            return parcel5.createTypedArrayList(ResolveInfo.CREATOR);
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
    public final List ym0_(Intent intent, String string, int n10) {
        Parcel parcel = Parcel.obtain();
        Parcel parcel2 = Parcel.obtain();
        parcel.writeInterfaceToken("MundoPackageManagerService");
        int n11 = 0;
        if (intent != null) {
            parcel.writeInt(1);
            intent.writeToParcel(parcel, n11);
        } else {
            parcel.writeInt(0);
        }
        Parcel parcel3 = parcel2;
        Parcel parcel4 = parcel3;
        Parcel parcel5 = parcel3;
        parcel.writeString(string);
        parcel.writeInt(n10);
        this.ym0_.transact(10, parcel, parcel2, 0);
        try {
            parcel4.readException();
            return parcel5.createTypedArrayList(ResolveInfo.CREATOR);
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
    public final ResolveInfo ym12_(Intent intent, String string, int n10) {
        Parcel parcel = Parcel.obtain();
        Parcel parcel2 = Parcel.obtain();
        parcel.writeInterfaceToken("MundoPackageManagerService");
        int n11 = 0;
        if (intent != null) {
            parcel.writeInt(1);
            intent.writeToParcel(parcel, n11);
        } else {
            parcel.writeInt(0);
        }
        Parcel parcel3 = parcel2;
        Parcel parcel4 = parcel3;
        Parcel parcel5 = parcel3;
        parcel.writeString(string);
        parcel.writeInt(n10);
        ((m0)object).ym0_.transact(11, parcel, parcel2, 0);
        try {
            parcel4.readException();
            Object object = ResolveInfo.CREATOR;
            if (parcel5.readInt() != 0) {
                object = object.createFromParcel(parcel2);
                return (ResolveInfo)object;
            }
            object = null;
            return (ResolveInfo)object;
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
    public final ResolveInfo ym8_ziweiym9_piyanym10_(Intent intent, String string, int n10) {
        Parcel parcel = Parcel.obtain();
        Parcel parcel2 = Parcel.obtain();
        parcel.writeInterfaceToken("MundoPackageManagerService");
        int n11 = 0;
        if (intent != null) {
            parcel.writeInt(1);
            intent.writeToParcel(parcel, n11);
        } else {
            parcel.writeInt(0);
        }
        Parcel parcel3 = parcel2;
        Parcel parcel4 = parcel3;
        Parcel parcel5 = parcel3;
        parcel.writeString(string);
        parcel.writeInt(n10);
        ((m0)object).ym0_.transact(12, parcel, parcel2, 0);
        try {
            parcel4.readException();
            Object object = ResolveInfo.CREATOR;
            if (parcel5.readInt() != 0) {
                object = object.createFromParcel(parcel2);
                return (ResolveInfo)object;
            }
            object = null;
            return (ResolveInfo)object;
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
    public final List ym2_(Intent intent, String string, int n10) {
        Parcel parcel = Parcel.obtain();
        Parcel parcel2 = Parcel.obtain();
        parcel.writeInterfaceToken("MundoPackageManagerService");
        int n11 = 0;
        if (intent != null) {
            parcel.writeInt(1);
            intent.writeToParcel(parcel, n11);
        } else {
            parcel.writeInt(0);
        }
        Parcel parcel3 = parcel2;
        Parcel parcel4 = parcel3;
        Parcel parcel5 = parcel3;
        parcel.writeString(string);
        parcel.writeInt(n10);
        this.ym0_.transact(13, parcel, parcel2, 0);
        try {
            parcel4.readException();
            return parcel5.createTypedArrayList(ResolveInfo.CREATOR);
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
    public final List ym15_(Intent intent, String string, int n10) {
        Parcel parcel = Parcel.obtain();
        Parcel parcel2 = Parcel.obtain();
        parcel.writeInterfaceToken("MundoPackageManagerService");
        int n11 = 0;
        if (intent != null) {
            parcel.writeInt(1);
            intent.writeToParcel(parcel, n11);
        } else {
            parcel.writeInt(0);
        }
        Parcel parcel3 = parcel2;
        Parcel parcel4 = parcel3;
        Parcel parcel5 = parcel3;
        parcel.writeString(string);
        parcel.writeInt(n10);
        this.ym0_.transact(14, parcel, parcel2, 0);
        try {
            parcel4.readException();
            return parcel5.createTypedArrayList(ResolveInfo.CREATOR);
        }
        finally {
            parcel2.recycle();
            parcel.recycle();
        }
    }

    @Override
    public final ProviderInfo ym20_(String string) {
        Parcel parcel = Parcel.obtain();
        Parcel parcel2 = Parcel.obtain();
        parcel.writeInterfaceToken("MundoPackageManagerService");
        parcel.writeString(string);
        ((m0)object).ym0_.transact(17, parcel, parcel2, 0);
        try {
            parcel2.readException();
            Object object = ProviderInfo.CREATOR;
            object = parcel2.readInt() != 0 ? object.createFromParcel(parcel2) : null;
            return (ProviderInfo)object;
        }
        finally {
            parcel2.recycle();
            parcel.recycle();
        }
    }

    @Override
    public final String ym27_(String string) {
        Parcel parcel = Parcel.obtain();
        Parcel parcel2 = Parcel.obtain();
        try {
            parcel.writeInterfaceToken("MundoPackageManagerService");
            parcel.writeString(string);
            this.ym0_.transact(19, parcel, parcel2, 0);
        }
        catch (Throwable throwable) {
            parcel2.recycle();
            parcel.recycle();
            throw throwable;
        }
        parcel2.readException();
        String string2 = parcel2.readString();
        parcel2.recycle();
        parcel.recycle();
        return string2;
    }

    @Override
    public final void ym7_(String string) {
        Parcel parcel = Parcel.obtain();
        try {
            parcel.writeInterfaceToken("MundoPackageManagerService");
            parcel.writeString(string);
            this.ym0_.transact(20, parcel, null, 1);
        }
        catch (Throwable throwable) {
            parcel.recycle();
            throw throwable;
        }
        parcel.recycle();
    }

    @Override
    public final int ym37_(String string) {
        Parcel parcel = Parcel.obtain();
        Parcel parcel2 = Parcel.obtain();
        try {
            parcel.writeInterfaceToken("MundoPackageManagerService");
            parcel.writeString(string);
            this.ym0_.transact(21, parcel, parcel2, 0);
        }
        catch (Throwable throwable) {
            parcel2.recycle();
            parcel.recycle();
            throw throwable;
        }
        parcel2.readException();
        int n10 = parcel2.readInt();
        parcel2.recycle();
        parcel.recycle();
        return n10;
    }

    @Override
    public final String[] ym1_(int n10) {
        Parcel parcel = Parcel.obtain();
        Parcel parcel2 = Parcel.obtain();
        try {
            parcel.writeInterfaceToken("MundoPackageManagerService");
            parcel.writeInt(n10);
            this.ym0_.transact(22, parcel, parcel2, 0);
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

    @Override
    public final String ym0_(int n10) {
        Parcel parcel = Parcel.obtain();
        Parcel parcel2 = Parcel.obtain();
        try {
            parcel.writeInterfaceToken("MundoPackageManagerService");
            parcel.writeInt(n10);
            this.ym0_.transact(23, parcel, parcel2, 0);
        }
        catch (Throwable throwable) {
            parcel2.recycle();
            parcel.recycle();
            throw throwable;
        }
        parcel2.readException();
        String string = parcel2.readString();
        parcel2.recycle();
        parcel.recycle();
        return string;
    }

    @Override
    public final String[] ym0_(int[] nArray) {
        Parcel parcel = Parcel.obtain();
        Parcel parcel2 = Parcel.obtain();
        try {
            parcel.writeInterfaceToken("MundoPackageManagerService");
            parcel.writeIntArray(nArray);
            this.ym0_.transact(24, parcel, parcel2, 0);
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

    @Override
    public final int ym15_(String string) {
        Parcel parcel = Parcel.obtain();
        Parcel parcel2 = Parcel.obtain();
        try {
            parcel.writeInterfaceToken("MundoPackageManagerService");
            parcel.writeString(string);
            this.ym0_.transact(25, parcel, parcel2, 0);
        }
        catch (Throwable throwable) {
            parcel2.recycle();
            parcel.recycle();
            throw throwable;
        }
        parcel2.readException();
        int n10 = parcel2.readInt();
        parcel2.recycle();
        parcel.recycle();
        return n10;
    }

    @Override
    public final int ym0_(String string, int n10) {
        Parcel parcel = Parcel.obtain();
        Parcel parcel2 = Parcel.obtain();
        try {
            parcel.writeInterfaceToken("MundoPackageManagerService");
            parcel.writeString(string);
            parcel.writeInt(n10);
            this.ym0_.transact(26, parcel, parcel2, 0);
        }
        catch (Throwable throwable) {
            parcel2.recycle();
            parcel.recycle();
            throw throwable;
        }
        parcel2.readException();
        int n11 = parcel2.readInt();
        parcel2.recycle();
        parcel.recycle();
        return n11;
    }

    @Override
    public final void ym20_(String string, String string2) {
        Parcel parcel = Parcel.obtain();
        try {
            parcel.writeInterfaceToken("MundoPackageManagerService");
            parcel.writeString(string);
            parcel.writeString(string2);
            this.ym0_.transact(27, parcel, null, 1);
        }
        catch (Throwable throwable) {
            parcel.recycle();
            throw throwable;
        }
        parcel.recycle();
    }

    @Override
    public final void ym5_(String string, String string2) {
        Parcel parcel = Parcel.obtain();
        try {
            parcel.writeInterfaceToken("MundoPackageManagerService");
            parcel.writeString(string);
            parcel.writeString(string2);
            this.ym0_.transact(28, parcel, null, 1);
        }
        catch (Throwable throwable) {
            parcel.recycle();
            throw throwable;
        }
        parcel.recycle();
    }

    @Override
    public final String[] ym1_(String string) {
        Parcel parcel = Parcel.obtain();
        Parcel parcel2 = Parcel.obtain();
        try {
            parcel.writeInterfaceToken("MundoPackageManagerService");
            parcel.writeString(string);
            this.ym0_.transact(29, parcel, parcel2, 0);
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

    @Override
    public final void ym1_() {
        Parcel parcel = Parcel.obtain();
        Parcel parcel2 = Parcel.obtain();
        try {
            parcel.writeInterfaceToken("MundoPackageManagerService");
            this.ym0_.transact(30, parcel, parcel2, 0);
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
    public final boolean ym2_(String string) {
        Parcel parcel = Parcel.obtain();
        Parcel parcel2 = Parcel.obtain();
        try {
            parcel.writeInterfaceToken("MundoPackageManagerService");
            parcel.writeString(string);
            this.ym0_.transact(31, parcel, parcel2, 0);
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
    public final void ym2_(int n10) {
        Parcel parcel = Parcel.obtain();
        try {
            parcel.writeInterfaceToken("MundoPackageManagerService");
            parcel.writeInt(n10);
            this.ym0_.transact(33, parcel, null, 1);
        }
        catch (Throwable throwable) {
            parcel.recycle();
            throw throwable;
        }
        parcel.recycle();
    }

    @Override
    public final boolean ym8_ziweiym9_piyanym10_(String string) {
        Parcel parcel = Parcel.obtain();
        Parcel parcel2 = Parcel.obtain();
        try {
            parcel.writeInterfaceToken("MundoPackageManagerService");
            parcel.writeString(string);
            this.ym0_.transact(34, parcel, parcel2, 0);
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
    public final void ym0_(List list) {
        Parcel parcel = Parcel.obtain();
        Parcel parcel2 = Parcel.obtain();
        try {
            parcel.writeInterfaceToken("MundoPackageManagerService");
            o0.ym0_(parcel, list, 0);
            this.ym0_.transact(35, parcel, parcel2, 0);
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
    public final void ym0_(ComponentName componentName, int n10) {
        Parcel parcel;
        Parcel parcel2;
        Parcel parcel3;
        Parcel parcel4 = Parcel.obtain();
        Parcel parcel5 = Parcel.obtain();
        try {
            parcel4.writeInterfaceToken("MundoPackageManagerService");
            int n11 = 0;
            if (componentName != null) {
                parcel4.writeInt(1);
                componentName.writeToParcel(parcel4, n11);
            } else {
                parcel4.writeInt(0);
            }
            parcel3 = parcel4;
            Parcel parcel6 = parcel5;
            parcel2 = parcel6;
            parcel = parcel6;
            parcel4.writeInt(n10);
            this.ym0_.transact(36, parcel4, parcel5, 0);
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
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public final int ym0_(ComponentName componentName) {
        Parcel parcel = Parcel.obtain();
        Parcel parcel2 = Parcel.obtain();
        parcel.writeInterfaceToken("MundoPackageManagerService");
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
        this.ym0_.transact(37, parcel, parcel2, 0);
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
    public final ArrayList ym5_(int n10) {
        Parcel parcel = Parcel.obtain();
        Parcel parcel2 = Parcel.obtain();
        try {
            parcel.writeInterfaceToken("MundoPackageManagerService");
            parcel.writeInt(n10);
            this.ym0_.transact(15, parcel, parcel2, 0);
        }
        catch (Throwable throwable) {
            parcel2.recycle();
            parcel.recycle();
            throw throwable;
        }
        parcel2.readException();
        ArrayList arrayList = parcel2.createTypedArrayList(PackageInfo.CREATOR);
        parcel2.recycle();
        parcel.recycle();
        return arrayList;
    }

    @Override
    public final ArrayList ym8_ziweiym9_piyanym10_(int n10) {
        Parcel parcel = Parcel.obtain();
        Parcel parcel2 = Parcel.obtain();
        try {
            parcel.writeInterfaceToken("MundoPackageManagerService");
            parcel.writeInt(n10);
            this.ym0_.transact(16, parcel, parcel2, 0);
        }
        catch (Throwable throwable) {
            parcel2.recycle();
            parcel.recycle();
            throw throwable;
        }
        parcel2.readException();
        ArrayList arrayList = parcel2.createTypedArrayList(ApplicationInfo.CREATOR);
        parcel2.recycle();
        parcel.recycle();
        return arrayList;
    }

    @Override
    public final ArrayList ym18_5ym19_(String string, String string2) {
        Parcel parcel = Parcel.obtain();
        Parcel parcel2 = Parcel.obtain();
        try {
            parcel.writeInterfaceToken("MundoPackageManagerService");
            parcel.writeString(string);
            parcel.writeString(string2);
            this.ym0_.transact(18, parcel, parcel2, 0);
        }
        catch (Throwable throwable) {
            parcel2.recycle();
            parcel.recycle();
            throw throwable;
        }
        parcel2.readException();
        ArrayList arrayList = parcel2.createTypedArrayList(ProviderInfo.CREATOR);
        parcel2.recycle();
        parcel.recycle();
        return arrayList;
    }

    @Override
    public final ArrayList ym2_() {
        Parcel parcel = Parcel.obtain();
        Parcel parcel2 = Parcel.obtain();
        try {
            parcel.writeInterfaceToken("MundoPackageManagerService");
            this.ym0_.transact(32, parcel, parcel2, 0);
        }
        catch (Throwable throwable) {
            parcel2.recycle();
            parcel.recycle();
            throw throwable;
        }
        parcel2.readException();
        ArrayList arrayList = parcel2.createStringArrayList();
        parcel2.recycle();
        parcel.recycle();
        return arrayList;
    }
}

