/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.app.servertransaction.ClientTransaction;
import android.app.servertransaction.ClientTransactionItem;
import android.app.servertransaction.LaunchActivityItem;
import android.app.servertransaction.NewIntentItem;
import java.lang.reflect.Method;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import top.bienvenido.date_24323.i;
import top.bienvenido.date_24323.l4;
import top.bienvenido.date_24323.r3;
import top.bienvenido.date_24323.s3;
import top.bienvenido.date_24323.t2;
import top.bienvenido.date_24323.u2;
import top.bienvenido.date_24323.ym76_;
import top.bienvenido.date_24323.ym77_;
import top.bienvenido.date_24323.ym78_;
import top.bienvenido.date_24323.ym3_;
import top.bienvenido.date_24323.ym4_;

public final class ym28_
extends ym3_ {
    public static final ym28_ ym2_ = new ym28_();

    public static final Unit ym0_(Ref.ObjectRef objectRef, LaunchActivityItem launchActivityItem) {
        try {
            LaunchActivityItem launchActivityItem2 = launchActivityItem;
            ((Function2)objectRef.element).invoke((Object)launchActivityItem2, (Object)launchActivityItem2.getActivityToken());
        }
        catch (Throwable throwable) {}
        return Unit.INSTANCE;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static final Unit ym0_(Function1 object, Ref.ObjectRef objectRef, Function1 function1, ClientTransaction clientTransaction) {
        Object object2;
        block6: {
            try {
                object = (List)object.invoke((Object)clientTransaction);
                if (object == null) return Unit.INSTANCE;
                object = CollectionsKt.firstOrNull((List)object);
                if (object == null) {
                    return Unit.INSTANCE;
                }
                if (!(object instanceof LaunchActivityItem)) break block6;
                object2 = ((Function2)objectRef.element).invoke(object, (Object)clientTransaction.getActivityToken());
                return Unit.INSTANCE;
            }
            catch (Throwable throwable) {
                return Unit.INSTANCE;
            }
        }
        if (!(object instanceof NewIntentItem)) return Unit.INSTANCE;
        object2 = function1.invoke(object);
        return Unit.INSTANCE;
    }

    @Override
    public final void ym0_() {
        r3 r32;
        Ref.ObjectRef objectRef;
        s3 s32;
        boolean bl = ym4_.ym13_djym14_;
        if (!bl && ym4_.ym7_) {
            try {
                Method method = ClientTransactionItem.class.getDeclaredMethod("getActivityToken", i.ym2_);
                method.setAccessible(true);
                bl = method.getReturnType().isInterface();
            }
            catch (Throwable throwable) {
                bl = false;
            }
        }
        u2 u22 = t2.ym0_(LaunchActivityItem.class, "mIntent");
        Object object = t2.ym0_(LaunchActivityItem.class, "mInfo");
        u2 u23 = t2.ym0_(LaunchActivityItem.class, "mReferrer");
        Object object2 = s32;
        s32 = new s3(u22, (u2)object, u23);
        u22 = objectRef;
        objectRef = new Ref.ObjectRef();
        if (ym4_.ym18_5ym19_) {
            ym77_ ym77_2;
            object = ym77_2;
            ym77_2 = new ym77_((Ref.ObjectRef)u22, (s3)object2);
            object2 = object;
        }
        ((Ref.ObjectRef)u22).element = object2;
        Object object3 = t2.ym0_(NewIntentItem.class, "mIntents");
        object = r32;
        r32 = new r3((u2)object3);
        if (bl) {
            l4.ym0_(LaunchActivityItem.class, arg_0 -> ym28_.ym0_((Ref.ObjectRef)u22, arg_0));
            l4.ym0_(NewIntentItem.class, (Function1)object);
        } else {
            if (ym4_.ym20_) {
                object3 = ym78_.ym0_;
            } else {
                ym76_ ym76_2;
                object3 = ym76_2;
                ym76_2 = new ym76_();
            }
            l4.ym0_(ClientTransaction.class, arg_0 -> ym28_.ym0_((Function1)object3, (Ref.ObjectRef)u22, (Function1)object, arg_0));
        }
    }
}

