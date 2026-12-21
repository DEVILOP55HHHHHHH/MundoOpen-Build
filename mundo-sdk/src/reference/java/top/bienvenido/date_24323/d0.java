/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.content.ComponentName;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ProviderInfo;
import android.os.BadParcelableException;
import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import top.bienvenido.date_24323.e0;
import top.bienvenido.date_24323.f0;
import top.bienvenido.date_24323.n6;
import top.bienvenido.date_24323.u5;
import top.bienvenido.date_24323.w3;

public abstract class d0
extends Binder
implements f0 {
    public static final /* synthetic */ int ym0_;

    public d0() {
        d0 d02 = this;
        d02.attachInterface(this, "MundoActivityManagerService");
    }

    public final IBinder asBinder() {
        return this;
    }

    public final boolean onTransact(int n10, Parcel object, Parcel parcel, int n11) {
        int n12;
        block26: {
            int n13;
            block27: {
                String string = "MundoActivityManagerService";
                if (n10 >= 1 && n10 <= 0xFFFFFF) {
                    object.enforceInterface(string);
                }
                if (n10 == 1598968902) {
                    parcel.writeString(string);
                    return true;
                }
                switch (n10) {
                    default: {
                        Object object2;
                        return super.onTransact(n10, (Parcel)object, parcel, n11);
                    }
                    case 19: {
                        Object object2;
                        d0 d02 = object2;
                        object2 = object.readString();
                        String string2 = object.readString();
                        object = object.readString();
                        ((w3)d02).ym0_((String)object2, string2, (String)object);
                        parcel.writeNoException();
                        break;
                    }
                    case 18: {
                        Object object2;
                        d0 d03 = object2;
                        object2 = object.readString();
                        ((w3)d03).ym18_5ym19_((String)object2);
                        parcel.writeNoException();
                        break;
                    }
                    case 17: {
                        Object object2;
                        d0 d04 = object2;
                        object2 = (Intent)e0.ym0_((Parcel)object, Intent.CREATOR);
                        String string3 = object.readString();
                        IBinder iBinder = ((w3)d04).ym12_((Intent)object2, string3);
                        parcel.writeNoException();
                        parcel.writeStrongBinder(iBinder);
                        break;
                    }
                    case 16: {
                        u5.ym0_();
                        break;
                    }
                    case 15: {
                        Object object2 = object.readString();
                        int n14 = n6.ym2_.ym15_(object.readString(), (String)object2);
                        parcel.writeNoException();
                        parcel.writeInt(n14);
                        break;
                    }
                    case 14: {
                        Object object2;
                        d0 d05 = object2;
                        object2 = object.readString();
                        String string4 = object.readString();
                        ((w3)d05).ym12_((String)object2, string4);
                        break;
                    }
                    case 13: {
                        Object object2;
                        d0 d06 = object2;
                        object2 = (Intent)e0.ym0_((Parcel)object, Intent.CREATOR);
                        String string5 = object.readString();
                        int n15 = ((w3)d06).ym2_((Intent)object2, string5);
                        parcel.writeNoException();
                        parcel.writeInt(n15);
                        break;
                    }
                    case 12: {
                        Object object2;
                        d0 d07 = object2;
                        object2 = object.readStrongBinder();
                        ((w3)d07).ym2_((IBinder)object2);
                        break;
                    }
                    case 11: {
                        Object object2;
                        n10 = object.readInt();
                        parcel = object.readStrongBinder();
                        Parcelable.Creator creator = IntentFilter.CREATOR;
                        object = (IntentFilter)(object.readInt() != 0 ? creator.createFromParcel((Parcel)object) : null);
                        ((w3)object2).ym0_(n10, (IBinder)parcel, (IntentFilter)object);
                        break;
                    }
                    case 10: {
                        Object object2;
                        int n16 = object.readInt();
                        String[] stringArray = ((w3)object2).ym12_(n16);
                        parcel.writeNoException();
                        parcel.writeStringArray(stringArray);
                        break;
                    }
                    case 9: {
                        Object object2;
                        int n17 = object.readInt();
                        ArrayList arrayList = ((w3)object2).ym15_(n17);
                        parcel.writeNoException();
                        n10 = 1;
                        int n18 = arrayList.size();
                        parcel.writeInt(n18);
                        for (n11 = 0; n11 < n18; ++n11) {
                            string = (Parcelable)arrayList.get(n11);
                            if (string != null) {
                                parcel.writeInt(1);
                                string.writeToParcel(parcel, n10);
                                continue;
                            }
                            parcel.writeInt(0);
                        }
                        break;
                    }
                    case 8: {
                        Object object2;
                        d0 d08 = object2;
                        object2 = (ComponentName)e0.ym0_((Parcel)object, ComponentName.CREATOR);
                        String string6 = object.readString();
                        IBinder iBinder = ((w3)d08).ym0_((ComponentName)object2, string6);
                        parcel.writeNoException();
                        parcel.writeStrongBinder(iBinder);
                        break;
                    }
                    case 7: {
                        Object object2;
                        IBinder iBinder = object.readStrongBinder();
                        Parcelable.Creator creator = Intent.CREATOR;
                        creator = (Intent)(object.readInt() != 0 ? creator.createFromParcel((Parcel)object) : null);
                        Object object3 = object2;
                        object2 = object.readStrongBinder();
                        int n16 = ((w3)object3).ym0_(iBinder, (Intent)creator, (IBinder)object2);
                        parcel.writeNoException();
                        parcel.writeInt(n16);
                        break;
                    }
                    case 6: {
                        Object object2;
                        d0 d09 = object2;
                        object2 = object.readStrongBinder();
                        int n17 = ((w3)d09).ym5_((IBinder)object2);
                        parcel.writeNoException();
                        parcel.writeInt(n17);
                        break;
                    }
                    case 5: {
                        Object object2;
                        d0 d010 = object2;
                        object2 = (Intent)e0.ym0_((Parcel)object, Intent.CREATOR);
                        IBinder iBinder = object.readStrongBinder();
                        object = object.readString();
                        int n18 = ((w3)d010).ym2_((Intent)object2, iBinder, (String)object);
                        parcel.writeNoException();
                        parcel.writeInt(n18);
                        break;
                    }
                    case 4: {
                        Object object2;
                        d0 d011 = object2;
                        object2 = (ComponentName)e0.ym0_((Parcel)object, ComponentName.CREATOR);
                        IBinder iBinder = object.readStrongBinder();
                        int n22 = object.readInt();
                        int n19 = ((w3)d011).ym0_((ComponentName)object2, iBinder, n22);
                        parcel.writeNoException();
                        parcel.writeInt(n19);
                        break;
                    }
                    case 3: {
                        Object object2;
                        d0 d012 = object2;
                        object2 = (Intent)e0.ym0_((Parcel)object, Intent.CREATOR);
                        String string7 = object.readString();
                        int n20 = ((w3)d012).ym5_((Intent)object2, string7);
                        parcel.writeNoException();
                        parcel.writeInt(n20);
                        break;
                    }
                    case 2: {
                        Object object2;
                        d0 d013 = object2;
                        object2 = (Intent)e0.ym0_((Parcel)object, Intent.CREATOR);
                        String string8 = object.readString();
                        object2 = ((w3)d013).ym8_ziweiym9_piyanym10_((Intent)object2, string8);
                        parcel.writeNoException();
                        int n25 = 1;
                        if (object2 != null) {
                            parcel.writeInt(1);
                            object2.writeToParcel(parcel, n25);
                            break;
                        }
                        parcel.writeInt(0);
                        break;
                    }
                    case 1: {
                        Object object2;
                        String string9 = object.readString();
                        String string10 = object.readString();
                        n12 = object.readInt();
                        if (n12 > 1000000) break block26;
                        ProviderInfo[] providerInfoArray = n12 < 0 ? null : new ProviderInfo[n12];
                        n13 = object.readInt();
                        if (n13 > 1000000) break block27;
                        String[] stringArray = n13 < 0 ? null : new String[n13];
                        int n26 = object.readInt();
                        IBinder iBinder = ((w3)object2).ym0_(string9, string10, providerInfoArray, stringArray, n26);
                        parcel.writeNoException();
                        parcel.writeStrongBinder(iBinder);
                        parcel.writeTypedArray((Parcelable[])providerInfoArray, 1);
                        parcel.writeStringArray(stringArray);
                    }
                }
                return true;
            }
            throw new BadParcelableException("Array too large: " + n13);
        }
        throw new BadParcelableException("Array too large: " + n12);
    }
}

