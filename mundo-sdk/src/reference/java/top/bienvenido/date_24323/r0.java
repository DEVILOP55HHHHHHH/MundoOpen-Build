/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
import top.bienvenido.date_24323.n6;
import top.bienvenido.date_24323.s0;

public abstract class r0
extends Binder
implements s0 {
    public static final /* synthetic */ int ym0_;

    public r0() {
        r0 r02 = this;
        r02.attachInterface(this, "MundoWindowManagerService");
    }

    public final IBinder asBinder() {
        return this;
    }

    public final boolean onTransact(int n10, Parcel parcel, Parcel parcel2, int n11) {
        String string = "MundoWindowManagerService";
        if (n10 >= 1 && n10 <= 0xFFFFFF) {
            parcel.enforceInterface(string);
        }
        if (n10 == 1598968902) {
            parcel2.writeString(string);
            return true;
        }
        switch (n10) {
            default: {
                Object object2;
                return super.onTransact(n10, parcel, parcel2, n11);
            }
            case 20: {
                parcel.readString();
                break;
            }
            case 19: {
                Object object2;
                int n12 = ((n6)object2).ym5_();
                parcel2.writeNoException();
                parcel2.writeInt(n12);
                break;
            }
            case 18: {
                Object object2;
                String string2 = ((n6)object2).ym0_();
                parcel2.writeNoException();
                parcel2.writeString(string2);
                break;
            }
            case 17: {
                Object object2;
                r0 r02 = object2;
                object2 = parcel.readString();
                ((n6)r02).ym5_((String)object2);
                break;
            }
            case 16: {
                Object object2;
                r0 r03 = object2;
                object2 = parcel.readStrongBinder();
                int n13 = ((n6)r03).ym12_((IBinder)object2);
                parcel2.writeNoException();
                parcel2.writeInt(n13);
                break;
            }
            case 15: {
                Object object2;
                r0 r04 = object2;
                object2 = parcel.readString();
                String string3 = parcel.readString();
                ((n6)r04).ym8_ziweiym9_piyanym10_((String)object2, string3);
                break;
            }
            case 14: {
                Object object2;
                r0 r05 = object2;
                object2 = parcel.readString();
                String string4 = parcel.readString();
                int n14 = ((n6)r05).ym2_((String)object2, string4);
                parcel2.writeNoException();
                parcel2.writeInt(n14);
                break;
            }
            case 13: {
                Object object2;
                r0 r06 = object2;
                object2 = parcel.readStrongBinder();
                String string3 = ((n6)r06).ym20_((IBinder)object2);
                parcel2.writeNoException();
                parcel2.writeString(string3);
                break;
            }
            case 12: {
                Object object2;
                r0 r07 = object2;
                object2 = parcel.readStrongBinder();
                object2 = ((n6)r07).ym0_((IBinder)object2);
                parcel2.writeNoException();
                n10 = 1;
                if (object2 != null) {
                    parcel2.writeInt(1);
                    object2.writeToParcel(parcel2, n10);
                    break;
                }
                parcel2.writeInt(0);
                break;
            }
            case 11: {
                Object object2;
                r0 r08 = object2;
                object2 = parcel.readStrongBinder();
                String string6 = parcel.readString();
                String string7 = parcel.readString();
                string = parcel.readString();
                int n15 = parcel.readInt();
                ((n6)r08).ym0_((IBinder)object2, string6, string7, string, n15);
                parcel2.writeNoException();
                break;
            }
            case 10: {
                Object object2;
                long l10 = parcel.readLong();
                int n16 = parcel.readInt();
                List list = ((n6)object2).ym0_(l10, n16);
                parcel2.writeNoException();
                n10 = 1;
                if (list == null) {
                    parcel2.writeInt(-1);
                    break;
                }
                n16 = list.size();
                parcel2.writeInt(n16);
                for (n11 = 0; n11 < n16; ++n11) {
                    string = (Parcelable)list.get(n11);
                    if (string != null) {
                        parcel2.writeInt(1);
                        string.writeToParcel(parcel2, n10);
                        continue;
                    }
                    parcel2.writeInt(0);
                }
                break;
            }
            case 9: {
                Object object2;
                long l11 = parcel.readLong();
                List list = ((n6)object2).ym0_(l11);
                parcel2.writeNoException();
                n10 = 1;
                if (list == null) {
                    parcel2.writeInt(-1);
                    break;
                }
                int n17 = list.size();
                parcel2.writeInt(n17);
                for (n11 = 0; n11 < n17; ++n11) {
                    string = (Parcelable)list.get(n11);
                    if (string != null) {
                        parcel2.writeInt(1);
                        string.writeToParcel(parcel2, n10);
                        continue;
                    }
                    parcel2.writeInt(0);
                }
                break;
            }
            case 8: {
                Object object2;
                r0 r09 = object2;
                object2 = parcel.readStrongBinder();
                ((n6)r09).ym15_((IBinder)object2);
                break;
            }
            case 7: {
                Object object2 = parcel.readString();
                n6.ym0_(null, parcel.readString(), (String)object2);
                break;
            }
            case 6: {
                Object object2;
                r0 r010 = object2;
                object2 = parcel.readString();
                String string8 = parcel.readString();
                int n15 = ((n6)r010).ym15_((String)object2, string8);
                parcel2.writeNoException();
                parcel2.writeInt(n15);
                break;
            }
            case 5: {
                Object object2;
                r0 r011 = object2;
                object2 = parcel.readStrongBinder();
                IBinder iBinder = parcel.readStrongBinder();
                ((n6)r011).ym0_((IBinder)object2, iBinder);
                break;
            }
            case 4: {
                Object object2;
                long l12 = parcel.readLong();
                Parcelable.Creator creator = Intent.CREATOR;
                creator = (Intent)(parcel.readInt() != 0 ? creator.createFromParcel(parcel) : null);
                object2 = ((n6)object2).ym0_(l12, (Intent)creator);
                parcel2.writeNoException();
                int n19 = 1;
                if (object2 != null) {
                    parcel2.writeInt(1);
                    object2.writeToParcel(parcel2, n19);
                    break;
                }
                parcel2.writeInt(0);
                break;
            }
            case 3: {
                Object object2;
                Parcelable.Creator creator = Intent.CREATOR;
                Object object = object2;
                object2 = parcel.readString();
                ((n6)object).ym0_((Intent)(parcel.readInt() != 0 ? creator.createFromParcel(parcel) : null), (String)object2);
                break;
            }
            case 2: {
                Object object2;
                r0 r012 = object2;
                object2 = parcel.readStrongBinder();
                Intent[] intentArray = (Intent[])parcel.createTypedArray(Intent.CREATOR);
                int n20 = parcel.readInt();
                Intent[] intentArray2 = ((n6)r012).ym0_((IBinder)object2, intentArray, n20);
                parcel2.writeNoException();
                parcel2.writeTypedArray((Parcelable[])intentArray2, 1);
                break;
            }
            case 1: {
                Object object2;
                IBinder iBinder = parcel.readStrongBinder();
                Parcelable.Creator creator = Intent.CREATOR;
                creator = (Intent)(parcel.readInt() != 0 ? creator.createFromParcel(parcel) : null);
                int n21 = parcel.readInt();
                boolean bl = parcel.readInt() != 0;
                object2 = ((n6)object2).ym0_(iBinder, (Intent)creator, n21, bl);
                parcel2.writeNoException();
                int n22 = 1;
                if (object2 != null) {
                    parcel2.writeInt(1);
                    object2.writeToParcel(parcel2, n22);
                    break;
                }
                parcel2.writeInt(0);
            }
        }
        return true;
    }
}

