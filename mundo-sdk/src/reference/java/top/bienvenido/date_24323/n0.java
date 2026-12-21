/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import top.bienvenido.date_24323.o0;
import top.bienvenido.date_24323.p0;
import top.bienvenido.date_24323.q1;
import top.bienvenido.date_24323.r5;

public abstract class n0
extends Binder
implements p0 {
    public static final /* synthetic */ int ym0_;

    public n0() {
        n0 n02 = this;
        n02.attachInterface(this, "MundoPackageManagerService");
    }

    public final IBinder asBinder() {
        return this;
    }

    public final boolean onTransact(int n10, Parcel parcel, Parcel parcel2, int n11) {
        String string = "MundoPackageManagerService";
        if (n10 >= 1 && n10 <= 0xFFFFFF) {
            parcel.enforceInterface(string);
        }
        if (n10 == 1598968902) {
            parcel2.writeString(string);
            return true;
        }
        switch (n10) {
            default: {
                n0 n02;
                return super.onTransact(n10, parcel, parcel2, n11);
            }
            case 37: {
                n0 n02;
                int n12 = ((r5)n02).ym0_((ComponentName)o0.ym0_(parcel, ComponentName.CREATOR));
                parcel2.writeNoException();
                parcel2.writeInt(n12);
                break;
            }
            case 36: {
                n0 n02;
                n10 = parcel.readInt();
                ((r5)n02).ym0_((ComponentName)o0.ym0_(parcel, ComponentName.CREATOR), n10);
                parcel2.writeNoException();
                break;
            }
            case 35: {
                n0 n02;
                ((r5)n02).ym0_(parcel.createTypedArrayList(PackageManager.ComponentEnabledSetting.CREATOR));
                parcel2.writeNoException();
                break;
            }
            case 34: {
                n0 n02;
                int n13 = ((r5)n02).ym8_ziweiym9_piyanym10_(parcel.readString());
                parcel2.writeNoException();
                parcel2.writeInt(n13);
                break;
            }
            case 33: {
                n0 n02;
                ((r5)n02).ym2_(parcel.readInt());
                break;
            }
            case 32: {
                n0 n02;
                ArrayList arrayList = ((r5)n02).ym2_();
                parcel2.writeNoException();
                parcel2.writeStringList((List)arrayList);
                break;
            }
            case 31: {
                n0 n02;
                int n14 = ((r5)n02).ym2_(parcel.readString());
                parcel2.writeNoException();
                parcel2.writeInt(n14);
                break;
            }
            case 30: {
                r5.ym8_ziweiym9_piyanym10_.block(10000L);
                parcel2.writeNoException();
                break;
            }
            case 29: {
                n0 n02;
                String[] stringArray = ((r5)n02).ym1_(parcel.readString());
                parcel2.writeNoException();
                parcel2.writeStringArray(stringArray);
                break;
            }
            case 28: {
                n0 n02;
                String string2 = parcel.readString();
                ((r5)n02).ym5_(parcel.readString(), string2);
                break;
            }
            case 27: {
                n0 n02;
                String string3 = parcel.readString();
                ((r5)n02).ym20_(parcel.readString(), string3);
                break;
            }
            case 26: {
                n0 n02;
                n10 = parcel.readInt();
                int n15 = ((r5)n02).ym0_(parcel.readString(), n10);
                parcel2.writeNoException();
                parcel2.writeInt(n15);
                break;
            }
            case 25: {
                n0 n02;
                int n16 = ((r5)n02).ym15_(parcel.readString());
                parcel2.writeNoException();
                parcel2.writeInt(n16);
                break;
            }
            case 24: {
                n0 n02;
                String[] stringArray = ((r5)n02).ym0_(parcel.createIntArray());
                parcel2.writeNoException();
                parcel2.writeStringArray(stringArray);
                break;
            }
            case 23: {
                n0 n02;
                String string2 = ((r5)n02).ym0_(parcel.readInt());
                parcel2.writeNoException();
                parcel2.writeString(string2);
                break;
            }
            case 22: {
                n0 n02;
                String[] stringArray = ((r5)n02).ym1_(parcel.readInt());
                parcel2.writeNoException();
                parcel2.writeStringArray(stringArray);
                break;
            }
            case 21: {
                n0 n02;
                int n17 = ((r5)n02).ym37_(parcel.readString());
                parcel2.writeNoException();
                parcel2.writeInt(n17);
                break;
            }
            case 20: {
                n0 n02;
                ((r5)n02).ym7_(parcel.readString());
                break;
            }
            case 19: {
                n0 n02;
                String string3 = ((r5)n02).ym27_(parcel.readString());
                parcel2.writeNoException();
                parcel2.writeString(string3);
                break;
            }
            case 18: {
                n0 n02;
                String string6 = parcel.readString();
                ArrayList arrayList = ((r5)n02).ym18_5ym19_(parcel.readString(), string6);
                parcel2.writeNoException();
                o0.ym0_(parcel2, arrayList, 1);
                break;
            }
            case 17: {
                n0 n02;
                n02 = ((r5)n02).ym20_(parcel.readString());
                parcel2.writeNoException();
                n10 = 1;
                if (n02 != null) {
                    parcel2.writeInt(1);
                    n02.writeToParcel(parcel2, n10);
                    break;
                }
                parcel2.writeInt(0);
                break;
            }
            case 16: {
                n0 n02;
                ArrayList arrayList = ((r5)n02).ym8_ziweiym9_piyanym10_(parcel.readInt());
                parcel2.writeNoException();
                o0.ym0_(parcel2, arrayList, 1);
                break;
            }
            case 15: {
                n0 n02;
                ArrayList arrayList = ((r5)n02).ym5_(parcel.readInt());
                parcel2.writeNoException();
                o0.ym0_(parcel2, arrayList, 1);
                break;
            }
            case 14: {
                n0 n02;
                String string7 = parcel.readString();
                int n18 = parcel.readInt();
                List list = ((r5)n02).ym15_((Intent)o0.ym0_(parcel, Intent.CREATOR), string7, n18);
                parcel2.writeNoException();
                o0.ym0_(parcel2, list, 1);
                break;
            }
            case 13: {
                n0 n02;
                String string8 = parcel.readString();
                int n19 = parcel.readInt();
                List list = ((r5)n02).ym2_((Intent)o0.ym0_(parcel, Intent.CREATOR), string8, n19);
                parcel2.writeNoException();
                o0.ym0_(parcel2, list, 1);
                break;
            }
            case 12: {
                n0 n02;
                String string9 = parcel.readString();
                int n20 = parcel.readInt();
                n02 = (ResolveInfo)CollectionsKt.firstOrNull((List)q1.ym0_(((r5)n02).ym5_((Intent)o0.ym0_(parcel, Intent.CREATOR), string9, n20)));
                parcel2.writeNoException();
                int n21 = 1;
                if (n02 != null) {
                    parcel2.writeInt(1);
                    n02.writeToParcel(parcel2, n21);
                    break;
                }
                parcel2.writeInt(0);
                break;
            }
            case 11: {
                n0 n02;
                String string10 = parcel.readString();
                int n22 = parcel.readInt();
                n02 = (ResolveInfo)CollectionsKt.firstOrNull((List)q1.ym0_(((r5)n02).ym2_((Intent)o0.ym0_(parcel, Intent.CREATOR), string10, n22)));
                parcel2.writeNoException();
                int n23 = 1;
                if (n02 != null) {
                    parcel2.writeInt(1);
                    n02.writeToParcel(parcel2, n23);
                    break;
                }
                parcel2.writeInt(0);
                break;
            }
            case 10: {
                n0 n02;
                String string11 = parcel.readString();
                int n24 = parcel.readInt();
                List list = ((r5)n02).ym0_((Intent)o0.ym0_(parcel, Intent.CREATOR), string11, n24);
                parcel2.writeNoException();
                o0.ym0_(parcel2, list, 1);
                break;
            }
            case 9: {
                n0 n02;
                String string12 = parcel.readString();
                int n25 = parcel.readInt();
                List list = ((r5)n02).ym5_((Intent)o0.ym0_(parcel, Intent.CREATOR), string12, n25);
                parcel2.writeNoException();
                o0.ym0_(parcel2, list, 1);
                break;
            }
            case 8: {
                n0 n02 = (ProviderInfo)r5.ym15_((ComponentName)o0.ym0_(parcel, ComponentName.CREATOR));
                parcel2.writeNoException();
                n10 = 1;
                if (n02 != null) {
                    parcel2.writeInt(1);
                    n02.writeToParcel(parcel2, n10);
                    break;
                }
                parcel2.writeInt(0);
                break;
            }
            case 7: {
                n0 n02 = (ServiceInfo)r5.ym15_((ComponentName)o0.ym0_(parcel, ComponentName.CREATOR));
                parcel2.writeNoException();
                n10 = 1;
                if (n02 != null) {
                    parcel2.writeInt(1);
                    n02.writeToParcel(parcel2, n10);
                    break;
                }
                parcel2.writeInt(0);
                break;
            }
            case 6: {
                n0 n02 = (ActivityInfo)r5.ym15_((ComponentName)o0.ym0_(parcel, ComponentName.CREATOR));
                parcel2.writeNoException();
                n10 = 1;
                if (n02 != null) {
                    parcel2.writeInt(1);
                    n02.writeToParcel(parcel2, n10);
                    break;
                }
                parcel2.writeInt(0);
                break;
            }
            case 5: {
                n0 n02 = (ActivityInfo)r5.ym15_((ComponentName)o0.ym0_(parcel, ComponentName.CREATOR));
                parcel2.writeNoException();
                n10 = 1;
                if (n02 != null) {
                    parcel2.writeInt(1);
                    n02.writeToParcel(parcel2, n10);
                    break;
                }
                parcel2.writeInt(0);
                break;
            }
            case 4: {
                n0 n02;
                n10 = parcel.readInt();
                n02 = ((r5)n02).ym2_(parcel.readString(), n10);
                parcel2.writeNoException();
                n10 = 1;
                if (n02 != null) {
                    parcel2.writeInt(1);
                    n02.writeToParcel(parcel2, n10);
                    break;
                }
                parcel2.writeInt(0);
                break;
            }
            case 3: {
                n0 n02;
                n10 = parcel.readInt();
                n02 = ((r5)n02).ym5_(parcel.readString(), n10);
                parcel2.writeNoException();
                n10 = 1;
                if (n02 != null) {
                    parcel2.writeInt(1);
                    n02.writeToParcel(parcel2, n10);
                    break;
                }
                parcel2.writeInt(0);
                break;
            }
            case 2: {
                int n18 = r5.ym5_.containsKey(parcel.readString());
                parcel2.writeNoException();
                parcel2.writeInt(n18);
                break;
            }
            case 1: {
                n0 n02;
                int n19 = ((r5)n02).ym23_(parcel.readString());
                parcel2.writeNoException();
                parcel2.writeInt(n19);
            }
        }
        return true;
    }
}

