/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.mundo.common.initialize;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;

@Metadata(mv={2, 2, 0}, k=1, d1={"ym170_\nym116_\nym117_\nym118_\b\nym119_\bym140_\bym171_2ym119_0ym123_J$ym172_0ym123_2ym173_0ym119_2\bym174_0ym123_Hym175_ ym176_\bym177_"}, d2={"Ltop/bienvenido/mundo/common/initialize/MNative;", "", "", "code", "obj", "ioctl", "(ILjava/lang/Object;)Ljava/lang/Object;", "mundo"}, xi=48)
public final class MNative {
    public static final /* synthetic */ int ym0_;

    @JvmStatic
    public static final native Object ioctl(int var0, Object var1);

    static {
        try {
            System.loadLibrary("xdfw8yegr");
        }
        catch (Throwable throwable) {}
    }

    public static Object ym0_(int n, Serializable serializable) {
        try {
            return MNative.ioctl(n, serializable);
        }
        catch (Throwable throwable) {
            return null;
        }
    }
}
