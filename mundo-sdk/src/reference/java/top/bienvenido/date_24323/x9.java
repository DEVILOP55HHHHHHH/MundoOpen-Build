/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.accounts.Account;
import java.util.Objects;

public final class x9 {
    public final Account ym0_;
    public final String ym2_;

    public x9(Account account, String string) {
        this.ym0_ = account;
        this.ym2_ = string;
    }

    public final boolean equals(Object object) {
        if (object instanceof x9) {
            object = (x9)object;
            return Objects.equals(this.ym0_, ((x9)object).ym0_) && Objects.equals(this.ym2_, ((x9)object).ym2_);
        }
        return false;
    }

    public final int hashCode() {
        return this.ym0_.hashCode() ^ this.ym2_.hashCode();
    }
}

