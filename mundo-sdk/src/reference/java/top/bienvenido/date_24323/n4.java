/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.ResultReceiver;
import android.os.ShellCallback;
import java.io.FileDescriptor;
import java.lang.reflect.Method;
import java.util.concurrent.Executor;
import top.bienvenido.date_24323.i;
import top.bienvenido.date_24323.q2;
import top.bienvenido.date_24323.u2;
import top.bienvenido.date_24323.ym4_;

public final class n4
implements IBinder {
    public static final u2 ym5_;
    public final IBinder ym0_;
    public final IInterface ym2_;

    public n4(IBinder iBinder, IInterface iInterface) {
        this.ym0_ = iBinder;
        this.ym2_ = iInterface;
    }

    static {
        u2 u22;
        if (ym4_.ym20_) {
            q2 q22;
            Method method = IBinder.class.getDeclaredMethod("getExtension", i.ym2_);
            method.setAccessible(true);
            u22 = q22;
            try {
                q22 = new q2(method);
            }
            catch (Exception exception) {
                u22 = u2.ym0_;
            }
        } else {
            u22 = u2.ym0_;
        }
        ym5_ = u22;
    }

    public final void shellCommand(FileDescriptor fileDescriptor, FileDescriptor fileDescriptor2, FileDescriptor fileDescriptor3, String[] stringArray, ShellCallback shellCallback, ResultReceiver resultReceiver) {
    }

    public final void addFrozenStateChangeCallback(Executor executor, IBinder.FrozenStateChangeCallback frozenStateChangeCallback) {
        this.ym0_.addFrozenStateChangeCallback(executor, frozenStateChangeCallback);
    }

    public final IInterface queryLocalInterface(String string) {
        return this.ym2_;
    }

    public final boolean removeFrozenStateChangeCallback(IBinder.FrozenStateChangeCallback frozenStateChangeCallback) {
        return this.ym0_.removeFrozenStateChangeCallback(frozenStateChangeCallback);
    }

    public final IBinder getExtension() {
        return (IBinder)ym5_.ym0_((Object)this.ym0_, new Object[0]);
    }

    public final void dump(FileDescriptor fileDescriptor, String[] stringArray) {
        this.ym0_.dump(fileDescriptor, stringArray);
    }

    public final void dumpAsync(FileDescriptor fileDescriptor, String[] stringArray) {
        this.ym0_.dumpAsync(fileDescriptor, stringArray);
    }

    public final String getInterfaceDescriptor() {
        return this.ym0_.getInterfaceDescriptor();
    }

    public final boolean isBinderAlive() {
        return this.ym0_.isBinderAlive();
    }

    public final void linkToDeath(IBinder.DeathRecipient deathRecipient, int n10) {
        this.ym0_.linkToDeath(deathRecipient, n10);
    }

    public final boolean pingBinder() {
        return this.ym0_.pingBinder();
    }

    public final boolean transact(int n10, Parcel parcel, Parcel parcel2, int n11) {
        return this.ym0_.transact(n10, parcel, parcel2, n11);
    }

    public final boolean unlinkToDeath(IBinder.DeathRecipient deathRecipient, int n10) {
        return this.ym0_.unlinkToDeath(deathRecipient, n10);
    }
}

