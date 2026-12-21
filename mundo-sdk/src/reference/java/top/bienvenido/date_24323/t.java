/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Process;
import top.bienvenido.date_24323.a5;
import top.bienvenido.date_24323.h6;
import top.bienvenido.date_24323.u;

public abstract class t
extends Binder
implements u {
    public static final /* synthetic */ int ym0_;

    public t() {
        t t10 = this;
        t10.attachInterface(this, "MundoAppThread");
    }

    public final IBinder asBinder() {
        return this;
    }

    public final boolean onTransact(int n10, Parcel parcel, Parcel object, int n11) {
        String string = "MundoAppThread";
        if (n10 >= 1 && n10 <= 0xFFFFFF) {
            parcel.enforceInterface(string);
        }
        if (n10 == 1598968902) {
            object.writeString(string);
            return true;
        }
        switch (n10) {
            default: {
                return super.onTransact(n10, parcel, object, n11);
            }
            case 9: {
                t t10 = object2;
                Object object2 = parcel.readString();
                ((h6)t10).ym6_((String)object2);
                break;
            }
            case 8: {
                Object object2 = parcel.readStrongBinder();
                String string2 = parcel.readString();
                object = Intent.CREATOR;
                parcel = (Intent)(parcel.readInt() != 0 ? object.createFromParcel(parcel) : null);
                if (string2 != null) {
                    a5.ym0_((Intent)parcel, string2);
                    break;
                }
                a5.ym0_((IBinder)object2, (Intent)parcel);
                break;
            }
            case 7: {
                Parcel parcel2 = object;
                t t11 = object2;
                Object object2 = parcel.readString();
                object2 = ((h6)t11).ym13_djym14_((String)object2);
                parcel2.writeNoException();
                parcel2.writeStrongBinder((IBinder)object2);
                break;
            }
            case 6: {
                Process.killProcess((int)Process.myPid());
                break;
            }
            case 5: {
                t t12 = object2;
                Object object2 = parcel.readStrongBinder();
                ((h6)t12).ym1_((IBinder)object2);
                break;
            }
            case 4: {
                IBinder iBinder = parcel.readStrongBinder();
                object = parcel.readString();
                n11 = parcel.readInt();
                string = Intent.CREATOR;
                parcel = (Intent)(parcel.readInt() != 0 ? string.createFromParcel(parcel) : null);
                ((h6)object2).ym0_((String)object, (Intent)parcel, iBinder, n11);
                break;
            }
            case 3: {
                IBinder iBinder = parcel.readStrongBinder();
                object = Intent.CREATOR;
                parcel = (Intent)(parcel.readInt() != 0 ? object.createFromParcel(parcel) : null);
                ((h6)object2).ym2_(iBinder, (Intent)parcel);
                break;
            }
            case 2: {
                IBinder iBinder = parcel.readStrongBinder();
                object = Intent.CREATOR;
                parcel = (Intent)(parcel.readInt() != 0 ? object.createFromParcel(parcel) : null);
                ((h6)object2).ym0_(iBinder, (Intent)parcel);
                break;
            }
            case 1: {
                String string3 = parcel.readString();
                object = parcel.readString();
                String string4 = parcel.readString();
                boolean bl = parcel.readInt() != 0;
                Object object3 = object2;
                Object object2 = parcel.readString();
                ((h6)object3).ym0_(string3, (String)object, string4, bl, (String)object2);
            }
        }
        return true;
    }
}

