/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.app.PropertyInvalidatedCache;
import android.bluetooth.BluetoothAdapter;
import android.os.IpcDataCache;
import top.bienvenido.date_24323.t2;
import top.bienvenido.date_24323.ym3_;
import top.bienvenido.mundo.common.ext.ExtQueryHandler;

public final class ym96_
extends ym3_ {
    public static final ym96_ ym2_ = new ym96_();

    public final void ym0_() {
        ExtQueryHandler extQueryHandler;
        IpcDataCache.QueryHandler queryHandler;
        ym96_ ym96_2 = (IpcDataCache)t2.ym0_(BluetoothAdapter.class, (String)"sGetProfileConnectionStateCache").ym0_(null);
        if (ym96_2 == null || (queryHandler = (IpcDataCache.QueryHandler)t2.ym0_(BluetoothAdapter.class, (String)"sBluetoothProfileQuery").ym0_(null)) == null) {
            return;
        }
        ym96_ ym96_3 = ym96_2;
        ym96_ ym96_4 = ym96_2;
        ym96_2 = extQueryHandler;
        extQueryHandler = new ExtQueryHandler(queryHandler);
        t2.ym0_(PropertyInvalidatedCache.class, (String)"mComputer").ym0_((Object)ym96_4, (Object)ym96_2);
        ym96_3.clear();
    }
}
