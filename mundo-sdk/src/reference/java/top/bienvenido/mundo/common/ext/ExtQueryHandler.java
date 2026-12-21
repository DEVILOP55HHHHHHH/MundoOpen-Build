/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.mundo.common.ext;

import android.os.IpcDataCache;
import kotlin.Metadata;

@Metadata(mv={2, 2, 0}, k=1, d1={"ym115_\nym116_\nym116_\nym117_\nym118_\b\nym119_\bym120_2ym121_0ym122_0ym119_0ym123_Bym124_0ym122_0ym125_0ym126_\bym127_Jym128_\bym129_0ym119_2\bym130_0ym119_Hym131_\b\bym132_\tym133_\n"}, d2={"Ltop/bienvenido/mundo/common/ext/ExtQueryHandler;", "Landroid/os/IpcDataCache$QueryHandler;", "", "", "origin", "<init>", "(Landroid/os/IpcDataCache$QueryHandler;)V", "serviceQuery", "apply", "(Ljava/lang/Object;)Ljava/lang/Object;", "mundo"}, xi=48)
public final class ExtQueryHandler
extends IpcDataCache.QueryHandler<Object, Object> {
    public final IpcDataCache.QueryHandler ym0_;

    public ExtQueryHandler(IpcDataCache.QueryHandler<Object, Integer> queryHandler) {
        this.ym0_ = queryHandler;
    }

    public Object apply(Object object) {
        try {
            return this.ym0_.apply(object);
        }
        catch (Exception exception) {
            return 0;
        }
    }
}
