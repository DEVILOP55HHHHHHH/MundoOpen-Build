/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.IBinder;
import android.os.ParcelFileDescriptor;
import android.os.Process;
import top.bienvenido.date_24323.b3;
import top.bienvenido.date_24323.f4;
import top.bienvenido.date_24323.h6;
import top.bienvenido.date_24323.i4;
import top.bienvenido.date_24323.n;
import top.bienvenido.date_24323.r8;
import top.bienvenido.mundo.manifest.MundoService;

public abstract class v5
extends ContentProvider {
    public final boolean onCreate() {
        return true;
    }

    public final ParcelFileDescriptor openFile(Uri uri, String string) {
        v5 v52 = r8.ym0_(uri);
        if (v52 != null) {
            try {
                return ((ContentProvider)v52.getSecond()).openFile((Uri)v52.getFirst(), string);
            }
            catch (Exception exception) {
                return null;
            }
        }
        return null;
    }

    public final String[] getStreamTypes(Uri uri, String string) {
        v5 v52 = r8.ym0_(uri);
        if (v52 != null) {
            try {
                return ((ContentProvider)v52.getSecond()).getStreamTypes((Uri)v52.getFirst(), string);
            }
            catch (Exception exception) {
                return null;
            }
        }
        return null;
    }

    public final boolean refresh(Uri uri, Bundle bundle, CancellationSignal cancellationSignal) {
        if (uri == null) {
            return false;
        }
        v5 v52 = r8.ym0_(uri);
        if (v52 != null) {
            try {
                return ((ContentProvider)v52.getSecond()).refresh((Uri)v52.getFirst(), bundle, cancellationSignal);
            }
            catch (Exception exception) {
                return false;
            }
        }
        return false;
    }

    public final Cursor query(Uri uri, String[] stringArray, String string, String[] stringArray2, String string2) {
        v5 v52 = r8.ym0_(uri);
        if (v52 != null) {
            try {
                return ((ContentProvider)v52.getSecond()).query((Uri)v52.getFirst(), stringArray, string, stringArray2, string2);
            }
            catch (Exception exception) {
                return null;
            }
        }
        return null;
    }

    public final String getType(Uri uri) {
        v5 v52 = r8.ym0_(uri);
        if (v52 != null) {
            try {
                return ((ContentProvider)v52.getSecond()).getType((Uri)v52.getFirst());
            }
            catch (Exception exception) {
                return null;
            }
        }
        return null;
    }

    public final Uri insert(Uri uri, ContentValues contentValues) {
        v5 v52 = r8.ym0_(uri);
        if (v52 != null) {
            try {
                return ((ContentProvider)v52.getSecond()).insert((Uri)v52.getFirst(), contentValues);
            }
            catch (Exception exception) {
                return null;
            }
        }
        return null;
    }

    public final int delete(Uri uri, String string, String[] stringArray) {
        v5 v52 = r8.ym0_(uri);
        if (v52 != null) {
            try {
                return ((ContentProvider)v52.getSecond()).delete((Uri)v52.getFirst(), string, stringArray);
            }
            catch (Exception exception) {
                return 0;
            }
        }
        return 0;
    }

    public final int update(Uri uri, ContentValues contentValues, String string, String[] stringArray) {
        v5 v52 = r8.ym0_(uri);
        if (v52 != null) {
            try {
                return ((ContentProvider)v52.getSecond()).update((Uri)v52.getFirst(), contentValues, string, stringArray);
            }
            catch (Exception exception) {
                return 0;
            }
        }
        return 0;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    public final Bundle call(String string, String string2, Bundle bundle) {
        Object object;
        block15: {
            Intent intent;
            block16: {
                Bundle bundle2;
                Bundle bundle3;
                try {
                    if (f4.ym1_ != 0) break block15;
                    f4.ym1_ = Integer.parseInt(string);
                    if (bundle == null) break block16;
                    Bundle bundle4 = bundle;
                    bundle3 = bundle4;
                    bundle2 = bundle4;
                }
                catch (Exception exception) {}
                // empty try
                // empty try
                // empty try
                // empty try
                // empty try
                i4.ym0_(bundle3);
                n.ym0_ = bundle2.getBoolean("mundo_base_bundle", false);
            }
            object = b3.ym0_;
            string = intent;
            intent = new Intent((Context)object, MundoService.Companion.STUB.class);
            object.startService((Intent)string);
        }
        object = h6.ym2_;
        // MONITORENTER : object
        h6.ym37_.invoke();
        // empty try
        Bundle bundle5 = new Bundle();
        bundle5.putBinder("user_handler", (IBinder)object);
        bundle5.putBoolean(object.getInterfaceDescriptor(), f4.ym0_);
        bundle5.putInt("user_pid", Process.myPid());
        return bundle5;
    }
}

