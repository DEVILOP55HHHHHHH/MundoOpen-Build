/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import top.bienvenido.date_24323.ca;
import top.bienvenido.date_24323.q2;
import top.bienvenido.date_24323.r2;
import top.bienvenido.date_24323.s2;
import top.bienvenido.date_24323.u2;

public abstract class t2 {
    public static u2 ym0_(String string, String string2) {
        try {
            return t2.ym0_(Class.forName(string), string2);
        }
        catch (Exception exception) {
            return u2.ym0_;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static u2 ym0_(Class annotatedElement, String string) {
        try {
            annotatedElement = ((Class)annotatedElement).getDeclaredField(string);
        }
        catch (Exception exception) {
            return u2.ym0_;
        }
        {
            ((AccessibleObject)annotatedElement).setAccessible(true);
            if ((((Field)annotatedElement).getModifiers() & 8) != 0) {
                return new r2((Field)annotatedElement);
            }
            if (((Field)annotatedElement).getType().isPrimitive()) {
                return new r2((Field)annotatedElement);
            }
            long l10 = ca.ym0_.objectFieldOffset((Field)annotatedElement);
            return new s2(l10);
        }
    }

    public static u2 ym0_(Class genericDeclaration, String string, Class[] classArray) {
        try {
            genericDeclaration = genericDeclaration.getDeclaredMethod(string, classArray);
        }
        catch (Exception exception) {
            return u2.ym0_;
        }
        ((Method)genericDeclaration).setAccessible(true);
        return new q2((Method)genericDeclaration);
    }
}

