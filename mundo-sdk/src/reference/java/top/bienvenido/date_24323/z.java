/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.accounts.Account;
import android.accounts.AuthenticatorDescription;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.HashMap;
import java.util.Map;
import top.bienvenido.date_24323.a0;
import top.bienvenido.date_24323.b0;
import top.bienvenido.date_24323.m3;

public abstract class z
extends Binder
implements b0 {
    public static final /* synthetic */ int ym0_;

    public z() {
        z z10 = this;
        z10.attachInterface(this, "MundoAccountManagerService");
    }

    public final IBinder asBinder() {
        return this;
    }

    public final boolean onTransact(int n10, Parcel bundle, Parcel parcel, int n11) {
        String string = "MundoAccountManagerService";
        if (n10 >= 1 && n10 <= 0xFFFFFF) {
            bundle.enforceInterface(string);
        }
        if (n10 == 1598968902) {
            parcel.writeString(string);
            return true;
        }
        switch (n10) {
            default: {
                z z10;
                return super.onTransact(n10, (Parcel)bundle, parcel, n11);
            }
            case 26: {
                z z10;
                String string2 = bundle.readString();
                HashMap hashMap = ((m3)z10).ym6_(bundle.readString(), string2);
                parcel.writeNoException();
                parcel.writeMap((Map)hashMap);
                break;
            }
            case 25: {
                z z10;
                Account account = (Account)a0.ym0_((Parcel)bundle, Account.CREATOR);
                String string3 = bundle.readString();
                string = Bundle.CREATOR;
                string = (Bundle)(bundle.readInt() != 0 ? string.createFromParcel((Parcel)bundle) : null);
                bundle = bundle.readHashMap(z10.getClass().getClassLoader());
                int n12 = ((m3)z10).ym0_(account, string3, (Bundle)string, (Map)bundle);
                parcel.writeNoException();
                parcel.writeInt(n12);
                break;
            }
            case 24: {
                z z10;
                IBinder iBinder = bundle.readStrongBinder();
                Parcelable.Creator creator = Account.CREATOR;
                bundle = (Account)(bundle.readInt() != 0 ? creator.createFromParcel((Parcel)bundle) : null);
                ((m3)z10).ym0_(iBinder, (Account)bundle);
                parcel.writeNoException();
                break;
            }
            case 23: {
                z z10;
                IBinder iBinder = bundle.readStrongBinder();
                Parcelable.Creator creator = Account.CREATOR;
                creator = (Account)(bundle.readInt() != 0 ? creator.createFromParcel((Parcel)bundle) : null);
                bundle = bundle.readString();
                ((m3)z10).ym0_(iBinder, (Account)creator, (String)bundle);
                parcel.writeNoException();
                break;
            }
            case 22: {
                z z10;
                IBinder iBinder = bundle.readStrongBinder();
                String string4 = bundle.readString();
                bundle = bundle.readString();
                ((m3)z10).ym0_(iBinder, string4, (String)bundle);
                parcel.writeNoException();
                break;
            }
            case 21: {
                z z10;
                int n13 = ((m3)z10).ym2_((Account)a0.ym0_((Parcel)bundle, Account.CREATOR));
                parcel.writeNoException();
                parcel.writeInt(n13);
                break;
            }
            case 20: {
                z z10;
                IBinder iBinder = bundle.readStrongBinder();
                Parcelable.Creator creator = Account.CREATOR;
                creator = (Account)(bundle.readInt() != 0 ? creator.createFromParcel((Parcel)bundle) : null);
                string = Bundle.CREATOR;
                string = (Bundle)(bundle.readInt() != 0 ? string.createFromParcel((Parcel)bundle) : null);
                boolean bl = bundle.readInt() != 0;
                ((m3)z10).ym0_(iBinder, (Account)creator, (Bundle)string, bl);
                parcel.writeNoException();
                break;
            }
            case 19: {
                z z10;
                IBinder iBinder = bundle.readStrongBinder();
                String string5 = bundle.readString();
                boolean bl = bundle.readInt() != 0;
                ((m3)z10).ym0_(iBinder, string5, bl);
                parcel.writeNoException();
                break;
            }
            case 18: {
                z z10;
                IBinder iBinder = bundle.readStrongBinder();
                Parcelable.Creator creator = Account.CREATOR;
                creator = (Account)(bundle.readInt() != 0 ? creator.createFromParcel((Parcel)bundle) : null);
                string = bundle.readString();
                boolean bl = bundle.readInt() != 0;
                Parcelable.Creator creator2 = Bundle.CREATOR;
                bundle = (Bundle)(bundle.readInt() != 0 ? creator2.createFromParcel((Parcel)bundle) : null);
                ((m3)z10).ym0_(iBinder, (Account)creator, string, bl, bundle);
                parcel.writeNoException();
                break;
            }
            case 17: {
                z z10;
                IBinder iBinder = bundle.readStrongBinder();
                String string6 = bundle.readString();
                string = bundle.readString();
                String[] stringArray = bundle.createStringArray();
                boolean bl = bundle.readInt() != 0;
                Parcelable.Creator creator = Bundle.CREATOR;
                bundle = (Bundle)(bundle.readInt() != 0 ? creator.createFromParcel((Parcel)bundle) : null);
                ((m3)z10).ym0_(iBinder, string6, string, stringArray, bl, bundle);
                parcel.writeNoException();
                break;
            }
            case 16: {
                z z10;
                IBinder iBinder = bundle.readStrongBinder();
                Parcelable.Creator creator = Account.CREATOR;
                creator = (Account)(bundle.readInt() != 0 ? creator.createFromParcel((Parcel)bundle) : null);
                string = bundle.readString();
                boolean bl = bundle.readInt() != 0;
                boolean bl2 = bundle.readInt() != 0;
                Parcelable.Creator creator3 = Bundle.CREATOR;
                bundle = (Bundle)(bundle.readInt() != 0 ? creator3.createFromParcel((Parcel)bundle) : null);
                ((m3)z10).ym0_(iBinder, (Account)creator, string, bl, bl2, bundle);
                parcel.writeNoException();
                break;
            }
            case 15: {
                z z10;
                Account account = (Account)a0.ym0_((Parcel)bundle, Account.CREATOR);
                String string7 = bundle.readString();
                bundle = bundle.readString();
                ((m3)z10).ym0_(account, string7, (String)bundle);
                parcel.writeNoException();
                break;
            }
            case 14: {
                z z10;
                String string8 = bundle.readString();
                ((m3)z10).ym0_((Account)a0.ym0_((Parcel)bundle, Account.CREATOR), string8);
                parcel.writeNoException();
                break;
            }
            case 13: {
                z z10;
                Account account = (Account)a0.ym0_((Parcel)bundle, Account.CREATOR);
                String string9 = bundle.readString();
                bundle = bundle.readString();
                ((m3)z10).ym2_(account, string9, (String)bundle);
                parcel.writeNoException();
                break;
            }
            case 12: {
                z z10;
                String string10 = bundle.readString();
                String string2 = ((m3)z10).ym2_((Account)a0.ym0_((Parcel)bundle, Account.CREATOR), string10);
                parcel.writeNoException();
                parcel.writeString(string2);
                break;
            }
            case 11: {
                z z10;
                String string12 = bundle.readString();
                ((m3)z10).ym0_(bundle.readString(), string12);
                parcel.writeNoException();
                break;
            }
            case 10: {
                z z10 = (Account)a0.ym0_((Parcel)bundle, Account.CREATOR);
                int n14 = z10 == null ? 0 : m3.ym12_((Account)z10);
                parcel.writeNoException();
                parcel.writeInt(n14);
                break;
            }
            case 9: {
                z z10;
                IBinder iBinder = bundle.readStrongBinder();
                Parcelable.Creator creator = Account.CREATOR;
                creator = (Account)(bundle.readInt() != 0 ? creator.createFromParcel((Parcel)bundle) : null);
                boolean bl = bundle.readInt() != 0;
                ((m3)z10).ym0_(iBinder, (Account)creator, bl);
                parcel.writeNoException();
                break;
            }
            case 8: {
                z z10;
                IBinder iBinder = bundle.readStrongBinder();
                String string13 = bundle.readString();
                bundle = bundle.createStringArray();
                ((m3)z10).ym2_(iBinder, string13, (String[])bundle);
                parcel.writeNoException();
                break;
            }
            case 7: {
                z z10;
                IBinder iBinder = bundle.readStrongBinder();
                String string14 = bundle.readString();
                bundle = bundle.createStringArray();
                ((m3)z10).ym0_(iBinder, string14, (String[])bundle);
                parcel.writeNoException();
                break;
            }
            case 6: {
                z z10;
                IBinder iBinder = bundle.readStrongBinder();
                Parcelable.Creator creator = Account.CREATOR;
                creator = (Account)(bundle.readInt() != 0 ? creator.createFromParcel((Parcel)bundle) : null);
                bundle = bundle.createStringArray();
                ((m3)z10).ym0_(iBinder, (Account)creator, (String[])bundle);
                parcel.writeNoException();
                break;
            }
            case 5: {
                z z10;
                Account[] accountArray = ((m3)z10).ym21_(bundle.readString());
                parcel.writeNoException();
                parcel.writeTypedArray((Parcelable[])accountArray, 1);
                break;
            }
            case 4: {
                z z10;
                bundle.readString();
                bundle.readInt();
                Account[] accountArray = ((m3)z10).ym20_();
                parcel.writeNoException();
                parcel.writeTypedArray((Parcelable[])accountArray, 1);
                break;
            }
            case 3: {
                z z10;
                AuthenticatorDescription[] authenticatorDescriptionArray = ((m3)z10).ym8_ziweiym9_piyanym10_();
                parcel.writeNoException();
                parcel.writeTypedArray((Parcelable[])authenticatorDescriptionArray, 1);
                break;
            }
            case 2: {
                z z10;
                String string15 = bundle.readString();
                String string3 = ((m3)z10).ym5_((Account)a0.ym0_((Parcel)bundle, Account.CREATOR), string15);
                parcel.writeNoException();
                parcel.writeString(string3);
                break;
            }
            case 1: {
                z z10;
                String string4 = ((m3)z10).ym5_((Account)a0.ym0_((Parcel)bundle, Account.CREATOR));
                parcel.writeNoException();
                parcel.writeString(string4);
            }
        }
        return true;
    }
}

