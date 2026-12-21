/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.content.pm.UserInfo;
import android.os.PersistableBundle;
import kotlin.collections.CollectionsKt;
import top.bienvenido.date_24323.b9;
import top.bienvenido.date_24323.d1;
import top.bienvenido.date_24323.d2;
import top.bienvenido.date_24323.t4;
import top.bienvenido.date_24323.u4;
import top.bienvenido.date_24323.ym3_;
import top.bienvenido.date_24323.ym4_;

public final class da
extends ym3_ {
    public static final da ym2_ = new da();

    @Override
    public final void ym0_() {
        da da2 = object;
        Object object = u4.ym5_;
        da2.ym0_ = object;
        if ((object = b9.ym0_("user", (d2)object, null)) != null) {
            t4 t42;
            t4 t43;
            t4 t44;
            t4 t45 = t44;
            t44 = new t4("user");
            ((d1)object).ym0_.ym0_(1811233388, t45);
            if (ym4_.ym20_) {
                UserInfo userInfo;
                t45 = userInfo;
                userInfo = new UserInfo(0, "user", null, 16387, "android.os.usertype.profile.MANAGED");
            } else {
                UserInfo userInfo;
                t45 = userInfo;
                userInfo = new UserInfo(0, "user", null, 16387);
            }
            Object object2 = object;
            Object object3 = CollectionsKt.arrayListOf((Object[])new UserInfo[]{t45});
            t4 t46 = t43;
            t43 = new t4(object3);
            ((d1)object2).ym0_.ym0_(1967404114, t46);
            object3 = t42;
            t42 = new t4(t45);
            ((d1)object2).ym0_(new int[]{2016450557, 1811096719}, (d2)object3);
            t45 = u4.ym12_;
            ((d1)object2).ym0_.ym0_(223144277, t45);
            if (ym4_.ym5_) {
                t4 t47;
                Object object4 = object;
                object = PersistableBundle.EMPTY;
                t45 = t47;
                t47 = new t4(object);
                ((d1)object4).ym0_.ym0_(-255616392, t45);
                return;
            }
        }
    }
}

