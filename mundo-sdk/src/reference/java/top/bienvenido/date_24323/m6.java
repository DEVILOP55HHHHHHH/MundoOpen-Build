/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import java.util.concurrent.ConcurrentLinkedDeque;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

public final class m6
extends FunctionReferenceImpl
implements Function0 {
    public static final m6 ym0_ = new m6();

    public m6() {
        super(0, ConcurrentLinkedDeque.class, "<init>", "<init>()V", 0);
    }

    public final Object invoke() {
        return new ConcurrentLinkedDeque();
    }
}

