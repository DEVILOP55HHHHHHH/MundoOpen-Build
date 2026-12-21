/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.content.Intent;
import android.net.ProxyInfo;
import android.os.Parcelable;
import java.net.URI;
import java.util.Collections;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import top.bienvenido.date_24323.w3;

public abstract class w5 {
    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void ym0_(String object, String string, String string2) {
        block7: {
            Throwable throwable2;
            block6: {
                ProxyInfo proxyInfo;
                Object object2;
                try {
                    object2 = object;
                }
                catch (Throwable throwable2) {
                    break block6;
                }
                if (((String)object2).length() == 0) {
                    proxyInfo = ProxyInfo.buildDirectProxy((String)"", (int)0, (List)Collections.EMPTY_LIST);
                } else {
                    object = URI.create((String)object);
                    proxyInfo = ProxyInfo.buildDirectProxy((String)((URI)object).getHost(), (int)((URI)object).getPort(), (List)CollectionsKt.listOf((Object[])new String[]{"*.cn", "localhost", "127.*", "[::1]", "0.0.0.0", "[::0]"}));
                }
                object = proxyInfo;
                object = Result.constructor-impl((Object)w3.ym2_.ym2_(new Intent("android.intent.action.PROXY_CHANGE").addFlags(0x24000000).putExtra("android.intent.extra.PROXY_INFO", (Parcelable)object).setPackage(string), string2));
                break block7;
            }
            object = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)throwable2));
        }
        Result.exceptionOrNull-impl((Object)object);
    }
}

