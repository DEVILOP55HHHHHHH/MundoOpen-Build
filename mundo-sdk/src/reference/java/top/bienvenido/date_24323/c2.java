/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.os.Process;
import java.io.File;
import kotlin.text.StringsKt;
import top.bienvenido.date_24323.b3;
import top.bienvenido.date_24323.ea;
import top.bienvenido.date_24323.k;
import top.bienvenido.date_24323.q1;
import top.bienvenido.date_24323.ym4_;

public abstract class c2 {
    public static final boolean ym0_;
    public static final File ym2_;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    static {
        boolean bl;
        block4: {
            boolean bl2;
            try {
                if (!ym4_.ym2_) {
                    bl2 = (Boolean)ea.ym8_ziweiym9_piyanym10_.ym0_(ea.ym0_, new Object[0]);
                }
                bl2 = Process.is64Bit();
            }
            catch (Throwable throwable) {}
            bl = bl2;
            break block4;
            bl = true;
        }
        ym0_ = bl;
        ym2_ = b3.ym0_.getDir("interior", 0);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static File ym0_(String fileArray) {
        File file;
        block7: {
            File file2;
            file = file2;
            try {
                if (new File(b3.ym0_.getCodeCacheDir(), (String)fileArray).exists()) break block7;
                file.mkdir();
            }
            catch (Exception exception) {
                return file;
            }
        }
        fileArray = new File(ym2_, (String)fileArray).listFiles();
        if (fileArray == null) return file;
        int n10 = 0;
        int n11 = fileArray.length;
        while (n10 < n11) {
            block8: {
                File file3;
                File file4;
                File file5 = fileArray[n10];
                {
                    if (!file5.isFile() || !StringsKt.endsWith$default((String)file5.getName(), (String)".apk", (boolean)false, (int)2, null)) break block8;
                    file4 = file5;
                }
                File file6 = file3;
                {
                    file3 = new File(file, file5.getName());
                    file4.renameTo(file6);
                }
            }
            ++n10;
        }
        return file;
    }

    public static File ym2_(String object) {
        File file;
        object = q1.ym0_(ym2_, new String[]{object, "lib"});
        ((File)object).mkdirs();
        String string = ym0_ ? "arm64" : "arm";
        File file2 = file;
        file2((File)object, string);
        if (!file2.exists()) {
            if (!k.ym0_(((File)object).getAbsolutePath(), file.getAbsolutePath())) {
                return object;
            }
        }
        return file;
    }

    public static File ym0_(boolean bl) {
        File file;
        File file2 = file;
        file = new File(b3.ym0_.getCodeCacheDir(), "apks");
        if (bl) {
            File file3 = file2;
            file3.mkdirs();
            return file3;
        }
        return file2;
    }
}

