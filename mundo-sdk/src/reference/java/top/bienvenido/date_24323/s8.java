/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.SocketAddress;
import java.net.URI;
import java.util.Collections;
import java.util.List;

public final class s8
extends ProxySelector {
    public final List ym0_ = Collections.singletonList(Proxy.NO_PROXY);
    public final List ym2_;

    public s8(Proxy proxy) {
        this.ym2_ = Collections.singletonList(proxy);
    }

    public static void ym0_(String string, String string2) {
        if (string != null) {
            System.setProperty("http.proxyHost", string);
            System.setProperty("https.proxyHost", string);
            System.setProperty("http.nonProxyHosts", "localhost|127.*|[::1]|0.0.0.0|[::0]");
            System.setProperty("https.nonProxyHosts", "localhost|127.*|[::1]|0.0.0.0|[::0]");
            System.setProperty("http.proxyPort", string2);
            System.setProperty("https.proxyPort", string2);
            return;
        }
        System.clearProperty("http.proxyHost");
        System.clearProperty("https.proxyHost");
        System.clearProperty("http.nonProxyHosts");
        System.clearProperty("https.nonProxyHosts");
        System.clearProperty("http.proxyPort");
        System.clearProperty("https.proxyPort");
    }

    @Override
    public final void connectFailed(URI uRI, SocketAddress socketAddress, IOException iOException) {
    }

    public final List select(URI object) {
        block20: {
            Object object2;
            block25: {
                block24: {
                    block21: {
                        block22: {
                            block23: {
                                if (object == null) {
                                    return ((s8)object3).ym0_;
                                }
                                object2 = ((URI)object).getHost();
                                if (object2 == null) {
                                    return ((s8)object3).ym0_;
                                }
                                if (object2.equalsIgnoreCase("localhost")) break block20;
                                char c10 = object2.charAt(0);
                                if (c10 == '0') break block21;
                                if (c10 == '1') break block22;
                                if (c10 == ':') break block23;
                                if (c10 != '[') break block24;
                                if (!object2.equals("[::1]") && !object2.equals("[::0]")) break block25;
                                break block20;
                            }
                            if (!object2.equals("::1") && !object2.equals("::0")) break block25;
                            break block20;
                        }
                        if (!object2.startsWith("127.") && !object2.startsWith("10.") && !object2.startsWith("192.168.") && !object2.startsWith("169.254.")) break block24;
                        break block20;
                    }
                    if (object2.equals("0.0.0.0")) break block20;
                }
                if (object2.endsWith(".local") || object2.endsWith(".internal") || object2.endsWith(".lan") || object2.indexOf(46) == -1 && object2.indexOf(58) == -1) break block20;
            }
            if ((object = ((URI)object).getScheme()) == null) {
                return ((s8)object3).ym0_;
            }
            if (!"https".equalsIgnoreCase((String)object) && !"http".equalsIgnoreCase((String)object)) {
                if ("ftp".equalsIgnoreCase((String)object)) {
                    boolean bl;
                    object = System.getProperty("ftp.nonProxyHosts");
                    if (object == null) {
                        bl = false;
                    } else {
                        StringBuilder stringBuilder;
                        StringBuilder stringBuilder2 = stringBuilder;
                        stringBuilder = new StringBuilder();
                        for (int i10 = 0; i10 < ((String)object).length(); ++i10) {
                            char c11 = ((String)object).charAt(i10);
                            if (c11 != '*') {
                                if (c11 != '.') {
                                    stringBuilder2.append(c11);
                                    continue;
                                }
                                stringBuilder2.append("\\.");
                                continue;
                            }
                            stringBuilder2.append(".*");
                        }
                        bl = object2.matches(stringBuilder2.toString());
                    }
                    if (bl) {
                        return ((s8)object3).ym0_;
                    }
                    Object object3 = "ftp.proxyPort";
                    int n10 = 80;
                    object2 = System.getProperty("ftp.proxyHost");
                    if (object2 != null && !object2.isEmpty()) {
                        Proxy proxy;
                        if ((object3 = System.getProperty((String)object3)) != null) {
                            try {
                                n10 = Integer.parseInt((String)object3);
                            }
                            catch (NumberFormatException numberFormatException) {}
                        }
                        object3 = proxy;
                        String string = object2;
                        object2 = Proxy.Type.HTTP;
                        proxy = new Proxy((Proxy.Type)((Object)object2), InetSocketAddress.createUnresolved(string, n10));
                    } else {
                        object3 = null;
                    }
                    return Collections.singletonList(object3);
                }
                if ("socket".equalsIgnoreCase((String)object)) {
                    if (!((Object)((Object)((Proxy)((s8)object3).ym2_.get(0)).type())).equals((Object)Proxy.Type.SOCKS)) {
                        return ((s8)object3).ym0_;
                    }
                    return ((s8)object3).ym2_;
                }
                return ((s8)object3).ym0_;
            }
            return ((s8)object3).ym2_;
        }
        return ((s8)object3).ym0_;
    }
}

