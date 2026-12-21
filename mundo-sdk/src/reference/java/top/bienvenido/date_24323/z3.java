/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.content.Intent;
import android.os.IBinder;
import java.lang.reflect.Method;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Ref;
import top.bienvenido.date_24323.f4;
import top.bienvenido.date_24323.l6;
import top.bienvenido.date_24323.s0;
import top.bienvenido.mundo.blockade.sm.ym0_;

public final class z3
extends ym0_ {
    public static final Intent[] ym0_(Ref.ObjectRef objectRef, Intent[] intentArray, s0 s02) {
        return s02.ym0_((IBinder)objectRef.element, intentArray, f4.ym1_);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public final Object ym0_(Object object, Method method, Object[] objectArray) {
        int n10;
        Intent[] intentArray;
        Intent[] intentArray2;
        int n11;
        block12: {
            Intent[] intentArray3;
            if (!f4.ym0_) return super.ym0_(object, method, objectArray);
            n11 = ArraysKt.indexOf((Object[])method.getParameterTypes(), IBinder.class);
            intentArray2 = intentArray3;
            try {
                block11: {
                    intentArray3 = new Ref.ObjectRef();
                    if (n11 >= 0) {
                        intentArray2.element = (IBinder)objectArray[n11];
                    }
                    intentArray = Intent[].class;
                    int n12 = objectArray.length;
                    for (n10 = 0; n10 < n12; ++n10) {
                        if (!intentArray.isInstance(objectArray[n10])) {
                            continue;
                        }
                        break block11;
                    }
                    n10 = -1;
                }
                if (n10 < 0) return super.ym0_(object, method, objectArray);
            }
            catch (Exception exception) {
                return super.ym0_(object, method, objectArray);
            }
            intentArray = (Intent[])objectArray[n10];
            IBinder iBinder = new IBinder[1];
            intentArray2 = (Intent[])l6.ym8_ziweiym9_piyanym10_.ym0_(arg_0 -> z3.ym0_((Ref.ObjectRef)intentArray2, intentArray, arg_0));
            if (intentArray2 == null) return super.ym0_(object, method, objectArray);
            if (intentArray2.length == 0) {
                return 0;
            }
            if ((iBinder = iBinder[0]) == null || n11 < 0) break block12;
            objectArray[n11] = iBinder;
        }
        objectArray[n10] = intentArray2;
        if (intentArray2.length == intentArray.length) return super.ym0_(object, method, objectArray);
        n11 = n10 + 1;
        if (!String[].class.isInstance(objectArray[n11])) return super.ym0_(object, method, objectArray);
        objectArray[n11] = new String[intentArray2.length];
        return super.ym0_(object, method, objectArray);
    }
}

