/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import java.util.AbstractCollection;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

public final class o9
extends ArrayList {
    public o9() {
    }

    public o9(int n10) {
        super(n10);
    }

    public o9(String string) {
        o9 o92 = this;
        super(1);
        super.add(string);
    }

    @Override
    public final boolean contains(Object object) {
        return this.ym0_(object) >= 0;
    }

    @Override
    public final boolean add(Object object) {
        int n10 = this.ym0_(object);
        if (n10 < 0) {
            this.add(~n10, object);
            return true;
        }
        return false;
    }

    @Override
    public final int lastIndexOf(Object object) {
        return this.ym0_(object);
    }

    @Override
    public final int indexOf(Object object) {
        return this.ym0_(object);
    }

    @Override
    public final boolean addAll(Collection collection) {
        boolean bl = false;
        Iterator iterator = collection.iterator();
        while (iterator.hasNext()) {
            if (!this.add(iterator.next()) && !bl) {
                bl = false;
                continue;
            }
            bl = true;
        }
        return bl;
    }

    @Override
    public final boolean addAll(int n10, Collection collection) {
        return this.addAll(collection);
    }

    @Override
    public final boolean remove(Object object) {
        int n10 = this.ym0_(object);
        if (n10 >= 0) {
            this.remove(n10);
            return true;
        }
        return false;
    }

    public final int ym0_(Object object) {
        int n10 = 0;
        int n11 = ((AbstractCollection)this).size() - 1;
        int n12 = object.hashCode();
        while (n10 <= n11) {
            int n13 = n10 + n11 >>> 1;
            int n14 = ((AbstractList)this).get(n13).hashCode();
            if (n14 < n12) {
                n10 = n13 + 1;
                continue;
            }
            if (n14 > n12) {
                n11 = n13 - 1;
                continue;
            }
            return n13;
        }
        return ~n10;
    }
}

