/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.bluetooth.IBluetooth;
import android.bluetooth.IBluetoothManagerCallback;
import android.os.IBinder;
import android.os.IInterface;
import top.bienvenido.date_24323.c1;
import top.bienvenido.date_24323.d2;
import top.bienvenido.date_24323.n4;
import top.bienvenido.mundo.common.ext.MundoBleCallback;

public final class ym112_
extends MundoBleCallback {
    public final /* synthetic */ IBluetoothManagerCallback ym0_;
    public final /* synthetic */ d2 ym2_;

    public ym112_(IBluetoothManagerCallback iBluetoothManagerCallback, d2 d22) {
        this.ym0_ = iBluetoothManagerCallback;
        this.ym2_ = d22;
    }

    public final void onBluetoothServiceDown() {
        try {
            this.ym0_.onBluetoothServiceDown();
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void onBluetoothServiceUp(IBluetooth iBluetooth) {
        IBluetoothManagerCallback iBluetoothManagerCallback;
        try {
            iBluetoothManagerCallback = ym112_2.ym0_;
            ym112_ ym112_2 = iBluetooth != null ? (IBluetooth)c1.ym0_((Object)iBluetooth, (d2)ym112_2.ym2_) : null;
        }
        catch (Exception exception) {
            return;
        }
        {
            iBluetoothManagerCallback.onBluetoothServiceUp((IBluetooth)ym112_2);
            return;
        }
    }

    public final void onBluetoothServiceUp(IBinder iBinder) {
        try {
            IBinder iBinder2 = iBinder;
            this.ym0_.onBluetoothServiceUp((IBinder)new n4(iBinder2, (IInterface)c1.ym0_((Object)IBluetooth.Stub.asInterface((IBinder)iBinder2), (d2)this.ym2_)));
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    public final void onBrEdrDown() {
        try {
            this.ym0_.onBrEdrDown();
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    public final void onBluetoothOn() {
        try {
            this.ym0_.onBluetoothOn();
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    public final void onBluetoothOff() {
        try {
            this.ym0_.onBluetoothOff();
            return;
        }
        catch (Exception exception) {
            return;
        }
    }
}
