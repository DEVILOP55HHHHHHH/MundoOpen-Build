/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.mundo.common.ext;

import android.app.IBinderSession;
import android.app.IServiceConnection;
import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import kotlin.Metadata;

@Metadata(mv={2, 2, 0}, k=1, d1={"ym26_0\nym116_\nym116_\nym116_\nym119_\bym125_\nym116_\nym26_\nym116_\nym26_\nym116_\nym26_\nym157_\nym26_\nym134_\nym119_\bym158_\bym136_2ym119_0ym123_Bym159_\bym160_0ym161_\bym162_J5ym163_0ym164_2\bym130_0ym158_2\bym132_\tym129_0\b2\bym165_0\n2ym146_\rym145_0\fHym131_\bym166_J+ym163_0ym164_2\bym130_0ym158_2\bym132_\tym129_0\b2ym167_0\fHym131_\bym168_J#ym163_0ym164_2\bym130_0ym158_2\bym132_\tym129_0\bHym131_\bym169_"}, d2={"Ltop/bienvenido/mundo/common/ext/MundoServiceConnection;", "Landroid/app/IServiceConnection$Stub;", "Landroid/content/ServiceConnection;", "serviceConnection", "<init>", "(Landroid/content/ServiceConnection;)V", "Landroid/content/ComponentName;", "name", "Landroid/os/IBinder;", "service", "Landroid/app/IBinderSession;", "iBinderSession", "", "z", "", "connected", "(Landroid/content/ComponentName;Landroid/os/IBinder;Landroid/app/IBinderSession;Z)V", "dead", "(Landroid/content/ComponentName;Landroid/os/IBinder;Z)V", "(Landroid/content/ComponentName;Landroid/os/IBinder;)V", "mundo"}, xi=48)
public class MundoServiceConnection
extends IServiceConnection.Stub {
    public final ServiceConnection ym0_;

    public MundoServiceConnection(ServiceConnection serviceConnection) {
        this.ym0_ = serviceConnection;
    }

    public void connected(ComponentName componentName, IBinder iBinder, IBinderSession iBinderSession, boolean bl) {
        MundoServiceConnection mundoServiceConnection = mundoServiceConnection.ym0_;
        if (mundoServiceConnection != null && iBinder != null) {
            mundoServiceConnection.onServiceConnected(componentName, iBinder);
            return;
        }
    }

    public void connected(ComponentName componentName, IBinder iBinder, boolean bl) {
        MundoServiceConnection mundoServiceConnection = mundoServiceConnection.ym0_;
        if (mundoServiceConnection != null && iBinder != null) {
            mundoServiceConnection.onServiceConnected(componentName, iBinder);
            return;
        }
    }

    public void connected(ComponentName componentName, IBinder iBinder) {
        MundoServiceConnection mundoServiceConnection = mundoServiceConnection.ym0_;
        if (mundoServiceConnection != null && iBinder != null) {
            mundoServiceConnection.onServiceConnected(componentName, iBinder);
            return;
        }
    }
}
