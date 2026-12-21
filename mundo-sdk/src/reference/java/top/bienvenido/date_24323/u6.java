/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.content.IClipboardManagerExt;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import system.ext.loader.core.ExtCreator;
import system.ext.loader.core.ExtRegistry;
import top.bienvenido.date_24323.i;
import top.bienvenido.date_24323.p2;
import top.bienvenido.date_24323.t2;
import top.bienvenido.date_24323.y6;
import top.bienvenido.date_24323.ym3_;
import top.bienvenido.date_24323.ym4_;

public final class u6
extends ym3_ {
    public static final u6 ym2_ = new u6();

    public static final Object ym0_(Object object, Method method, Object[] objectArray) {
        return new y6();
    }

    @Override
    public final void ym0_() {
        if (ym4_.ym6_) {
            ExtRegistry.registerExt(IClipboardManagerExt.class, (ExtCreator)((ExtCreator)Proxy.newProxyInstance(IClipboardManagerExt.class.getClassLoader(), new Class[]{ExtCreator.class}, u6::ym0_)));
            return;
        }
        Object object = t2.ym0_("android.content.ClipboardManagerExtPlugin", "constructor").ym0_(null);
        Constructor constructor = y6.class.getDeclaredConstructor(i.ym2_);
        constructor.setAccessible(true);
        new p2((String)"ctor").ym2_.ym0_(object, (Object)constructor);
    }
}

