/*
 * Decompiled with CFR 0.152.
 */
package top.bienvenido.date_24323;

import android.accounts.Account;
import android.accounts.AuthenticatorDescription;
import android.accounts.IAccountManagerResponse;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import top.bienvenido.date_24323.b3;
import top.bienvenido.date_24323.c3;
import top.bienvenido.date_24323.d3;
import top.bienvenido.date_24323.f3;
import top.bienvenido.date_24323.g3;
import top.bienvenido.date_24323.h3;
import top.bienvenido.date_24323.i3;
import top.bienvenido.date_24323.j3;
import top.bienvenido.date_24323.k3;
import top.bienvenido.date_24323.l3;
import top.bienvenido.date_24323.m;
import top.bienvenido.date_24323.m1;
import top.bienvenido.date_24323.v8;
import top.bienvenido.date_24323.w3;
import top.bienvenido.date_24323.w9;
import top.bienvenido.date_24323.y9;
import top.bienvenido.date_24323.z;
import top.bienvenido.date_24323.ym50_;
import top.bienvenido.date_24323.ym11_;
import top.bienvenido.date_24323.ym22_;
import top.bienvenido.date_24323.ym4_;
import top.bienvenido.date_24323.ym0_;

public final class m3
extends z {
    public static final m3 ym2_ = new m3();
    public static final k3 ym5_ = new k3();

    @Override
    public final String ym5_(Account account) {
        block8: {
            ym0_ ym0_2;
            if (account == null) {
                return null;
            }
            Iterator iterator = m3.ym5_.ym0_.iterator();
            while (true) {
                if (!iterator.hasNext()) break block8;
                ym0_2 = (ym0_)iterator.next();
                if (!Intrinsics.areEqual((Object)ym0_2.ym0_, (Object)account)) continue;
                break;
            }
            try {
                return ym0_2.ym2_;
            }
            catch (Exception exception) {}
        }
        return null;
    }

    @Override
    public final String ym5_(Account account, String string) {
        if (account != null && string != null) {
            block8: {
                ym0_ ym0_2;
                Iterator iterator = m3.ym5_.ym0_.iterator();
                while (true) {
                    if (!iterator.hasNext()) break block8;
                    ym0_2 = (ym0_)iterator.next();
                    if (!Intrinsics.areEqual((Object)ym0_2.ym0_, (Object)account)) continue;
                    break;
                }
                try {
                    return (String)ym0_2.ym5_.get(string);
                }
                catch (Exception exception) {}
            }
            return null;
        }
        return null;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public final AuthenticatorDescription[] ym8_ziweiym9_piyanym10_() {
        m1 m12;
        ArrayList arrayList;
        ArrayList arrayList2 = arrayList;
        try {
            arrayList = new ArrayList();
            Iterator iterator = m3.ym5_.ym0_.iterator();
            while (iterator.hasNext()) {
                m12 = (m1)((Object)m3.ym5_.ym2_.get(((ym0_)iterator.next()).ym0_.type));
                if (m12 == null) continue;
            }
        }
        catch (Exception exception) {
            return new AuthenticatorDescription[0];
        }
        {
            arrayList2.add(m12);
            continue;
        }
        return arrayList2.toArray(new AuthenticatorDescription[0]);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public final Account[] ym21_(String string) {
        ArrayList arrayList;
        ArrayList arrayList2 = arrayList;
        try {
            arrayList = new ArrayList();
            for (ym0_ ym0_2 : m3.ym5_.ym0_) {
                if (string != null && !Intrinsics.areEqual((Object)ym0_2.ym0_.type, (Object)string)) continue;
            }
        }
        catch (Exception exception) {
            return new Account[0];
        }
        {
            ym0_ ym0_2;
            arrayList2.add(ym0_2.ym0_);
            continue;
        }
        return arrayList2.toArray(new Account[0]);
    }

    @Override
    public final void ym0_(IBinder iBinder, Account account, String[] stringArray) {
        if (iBinder != null && account != null && stringArray != null) {
            try {
                new w9(IAccountManagerResponse.Stub.asInterface((IBinder)iBinder), account, stringArray).ym18_5ym19_();
                return;
            }
            catch (Throwable throwable) {}
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public final void ym0_(IBinder var1_1, String var2_2, String[] var3_3) {
        if (var1_1 == null) return;
        if (var2_2 == null) {
            return;
        }
        if (var3_3 == null) ** GOTO lbl-1000
        try {
            if (var3_3.length != 0) {
                new m(IAccountManagerResponse.Stub.asInterface((IBinder)var1_1), var2_2, var3_3).ym18_5ym19_();
                return;
            }
        }
        catch (Throwable v0) {
            return;
        }
lbl-1000:
        // 2 sources

        {
            v1 = var1_1;
            this /* !! */  = this /* !! */ .ym21_(var2_2);
        }
        var1_1 = v2;
        {
            v3 = this /* !! */ ;
            var1_1();
            this /* !! */  = "accounts";
            v2.putParcelableArray((String)this /* !! */ , (Parcelable[])v3);
            try {
                IAccountManagerResponse.Stub.asInterface((IBinder)v1).onResult((Bundle)var1_1);
                return;
            }
            catch (Exception v4) {
                return;
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public final void ym2_(IBinder iBinder, String string, String[] stringArray) {
        block6: {
            if (iBinder == null) return;
            if (string == null) {
                return;
            }
            if (stringArray != null) {
                h3 h32;
                if (stringArray.length == 0) break block6;
                Object object = h32;
                h32 = new h3(iBinder);
                new m((IAccountManagerResponse)object, string, stringArray).ym18_5ym19_();
                return;
            }
        }
        try {
            m3.ym0_(iBinder, object.ym21_(string));
            return;
        }
        catch (Throwable throwable) {
            return;
        }
    }

    @Override
    public final void ym0_(IBinder iBinder, Account account, boolean bl) {
        if (iBinder != null && account != null) {
            try {
                new v8(IAccountManagerResponse.Stub.asInterface((IBinder)iBinder), account, bl).ym18_5ym19_();
                return;
            }
            catch (Throwable throwable) {}
        }
    }

    @Override
    public final boolean ym0_(Account account) {
        if (account == null) {
            return false;
        }
        return m3.ym12_(account);
    }

    @Override
    public final void ym0_(String string, String string2) {
        block9: {
            if (string != null && string2 != null) {
                ym0_ ym0_2;
                k3 k32 = ym5_;
                k32.ym5_.ym0_.ym0_(string, string2);
                Iterator iterator = k32.ym0_.iterator();
                while (true) {
                    if (!iterator.hasNext()) break block9;
                    ym0_2 = (ym0_)iterator.next();
                    if (!Intrinsics.areEqual((Object)ym0_2.ym0_.type, (Object)string)) continue;
                    break;
                }
                try {
                    if (!ym0_2.ym12_.values().remove(string2)) break block9;
                }
                catch (Exception exception) {}
                m3.ym23_();
                return;
            }
        }
    }

    @Override
    public final String ym2_(Account account, String string) {
        if (account != null && string != null) {
            block8: {
                ym0_ ym0_2;
                Iterator iterator = m3.ym5_.ym0_.iterator();
                while (true) {
                    if (!iterator.hasNext()) break block8;
                    ym0_2 = (ym0_)iterator.next();
                    if (!Intrinsics.areEqual((Object)ym0_2.ym0_, (Object)account)) continue;
                    break;
                }
                try {
                    return (String)ym0_2.ym12_.get(string);
                }
                catch (Exception exception) {}
            }
            return null;
        }
        return null;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public final void ym2_(Account account, String string, String string2) {
        Object object;
        block7: {
            if (account == null) return;
            if (string == null) {
                return;
            }
            try {
                ym0_ ym0_2;
                Object object2 = m3.ym5_.ym0_.iterator();
                do {
                    if (!object2.hasNext()) return;
                    ym0_2 = (ym0_)object2.next();
                } while (!Intrinsics.areEqual((Object)ym0_2.ym0_, (Object)account));
                object2 = ym0_2.ym12_;
                if (string2 != null) break block7;
                object = ((ym22_)object2).remove(string);
            }
            catch (Exception exception) {
                return;
            }
        }
        object = ((ym22_)object2).put(string, string2);
        m3.ym23_();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public final void ym0_(Account account, String string) {
        if (account == null) {
            return;
        }
        try {
            ym0_ ym0_2;
            Object object = m3.ym5_.ym0_.iterator();
            do {
                if (!object.hasNext()) return;
                ym0_2 = (ym0_)object.next();
            } while (!Intrinsics.areEqual((Object)ym0_2.ym0_, (Object)account));
            ym0_2.ym2_ = string;
            ym0_2.ym12_.clear();
            object = (y9)m3.ym5_.ym5_.ym0_.ym2_.get(account);
            if (object != null) {
                ((y9)object).ym0_();
            }
            m3.ym7_();
            return;
        }
        catch (Exception exception) {}
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public final void ym0_(Account account, String string, String string2) {
        block8: {
            if (account == null) return;
            if (string == null) {
                return;
            }
            try {
                ym0_ ym0_2;
                Object object = m3.ym5_.ym0_.iterator();
                do {
                    if (!object.hasNext()) return;
                    ym0_2 = (ym0_)object.next();
                } while (!Intrinsics.areEqual((Object)ym0_2.ym0_, (Object)account));
                object = ym0_2.ym5_;
                if (string2 != null) break block8;
                if (((ym22_)object).remove(string) == null) return;
                m3.ym23_();
                return;
            }
            catch (Exception exception) {
                return;
            }
        }
        ((ym22_)object).put(string, string2);
        m3.ym23_();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public final void ym0_(IBinder var1_1, Account var2_2, String var3_4, boolean var4_5, boolean var5_6, Bundle var6_7) {
        block16: {
            block15: {
                if (var1_1 == null) {
                    return;
                }
                try {
                    var1_1 = IAccountManagerResponse.Stub.asInterface((IBinder)var1_1);
                    if (var2_2 == null || var3_4 == null) {
                        var1_1.onError(7, "argument should not be null");
                        return;
                    }
                    var7_8 = m3.ym5_;
                    var8_9 = (m1)var7_8.ym2_.get(var2_2.type);
                    if (var8_9 == null) break block15;
                }
                catch (Throwable v0) {
                    return;
                }
                if (!var8_9.customTokens) break block15;
                var8_10 = true;
                ** GOTO lbl-1000
            }
            var8_10 = false;
lbl-1000:
            // 2 sources

            {
                if (var8_10 || (this = this.ym2_(var2_2, var3_4)) == null) ** GOTO lbl-1000
            }
            {
                v1 = var1_1;
            }
            var1_1 = v2;
            {
                v3 = var1_1;
                v3();
                v3.putString("authtoken", (String)this);
                this = "authAccount";
                var1_1.putString((String)this, var2_2.name);
                this = "accountType";
                v2.putString((String)this, var2_2.type);
                try {
                    v1.onResult(v2);
                    return;
                }
                catch (Exception v4) {
                    return;
                }
            }
lbl-1000:
            // 1 sources

            {
                if (!var8_10 || (this = var7_8.ym5_.ym0_(var2_2, var3_4)) == null) break block16;
            }
            {
                v5 = var1_1;
            }
            var1_1 = v6;
            v7 = this;
            v8 = this;
            var1_1();
            this = "authtoken";
            var1_1.putString((String)this, v8.ym0_);
            this = "android.accounts.expiry";
            var2_3 = v7.ym2_;
            var1_1.putLong((String)this, var2_3);
            this = "authAccount";
            var1_1.putString((String)this, var2_2.name);
            this = "accountType";
            v6.putString((String)this, var2_2.type);
            {
                v5.onResult((Bundle)var1_1);
                return;
            }
        }
        v9 = var2_2;
        this = v9.type;
        var7_8 = v9.name;
        new i3((IAccountManagerResponse)var1_1, var5_6, var2_2, var3_4, var6_7, var8_10, var4_5, (String)this, (String)var7_8).ym18_5ym19_();
    }

    @Override
    public final void ym0_(IBinder iBinder, String string, String string2, String[] stringArray, boolean bl, Bundle bundle) {
        if (iBinder != null && string != null) {
            try {
                m3 m32 = IAccountManagerResponse.Stub.asInterface((IBinder)iBinder);
            }
            catch (Throwable throwable) {}
            new c3(string, bl, string2, stringArray, bundle, (IAccountManagerResponse)m32).ym18_5ym19_();
            return;
        }
    }

    @Override
    public final void ym0_(IBinder object, Account account, String string, boolean bl, Bundle bundle) {
        if (object != null && account != null) {
            Account account2;
            Account account3;
            try {
                Account account4 = account;
                account3 = account4;
                account2 = account4;
                m3 m32 = IAccountManagerResponse.Stub.asInterface((IBinder)object);
            }
            catch (Throwable throwable) {}
            object = account3.type;
            String string2 = account2.name;
            new l3(bl, account, string, bundle, (IAccountManagerResponse)m32, (String)object, string2).ym18_5ym19_();
            return;
        }
    }

    @Override
    public final void ym0_(IBinder iBinder, String string, boolean bl) {
        if (iBinder != null && string != null) {
            try {
                m3 m32 = IAccountManagerResponse.Stub.asInterface((IBinder)iBinder);
            }
            catch (Throwable throwable) {}
            new g3(string, bl, (IAccountManagerResponse)m32).ym18_5ym19_();
            return;
        }
    }

    @Override
    public final void ym0_(IBinder object, Account account, Bundle bundle, boolean bl) {
        if (object != null && account != null) {
            Account account2;
            Account account3;
            try {
                Account account4 = account;
                account3 = account4;
                account2 = account4;
                m3 m32 = IAccountManagerResponse.Stub.asInterface((IBinder)object);
            }
            catch (Throwable throwable) {}
            object = account3.type;
            String string = account2.name;
            new d3(bl, account, bundle, (IAccountManagerResponse)m32, (String)object, string).ym18_5ym19_();
            return;
        }
    }

    @Override
    public final boolean ym2_(Account account) {
        block8: {
            if (account == null) {
                return false;
            }
            Iterator iterator = m3.ym5_.ym0_.iterator();
            while (true) {
                if (!iterator.hasNext()) break block8;
                ym0_ ym0_2 = (ym0_)iterator.next();
                if (!Intrinsics.areEqual((Object)ym0_2.ym0_, (Object)account)) continue;
                break;
            }
            try {
                ym0_2.ym8_ziweiym9_piyanym10_ = System.currentTimeMillis();
                m3.ym23_();
                return true;
            }
            catch (Exception exception) {}
        }
        return false;
    }

    @Override
    public final void ym0_(IBinder iBinder, String string, String string2) {
        if (string != null && string2 != null) {
            try {
                m3 m32 = IAccountManagerResponse.Stub.asInterface((IBinder)iBinder);
            }
            catch (Throwable throwable) {}
            new j3(string, string2, (IAccountManagerResponse)m32).ym18_5ym19_();
            return;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public final void ym0_(IBinder var1_1, Account var2_2, String var3_3) {
        if (var2_2 == null) {
            return;
        }
        if (var3_3 == null) return;
        try {
            if (var3_3.length() > 200) {
                return;
            }
            this = null;
lbl8:
            // 2 sources

            for (ym0_ var5_5 : m3.ym5_.ym0_) {
                ** GOTO lbl-1000
            }
            ** GOTO lbl-1000
        }
        catch (Throwable v0) {
            return;
        }
lbl-1000:
        // 1 sources

        {
            if (!Intrinsics.areEqual((Object)var5_5.ym0_, (Object)var2_2)) ** GOTO lbl8
            v1 = var5_5;
        }
        this = v2;
        {
            v1.ym0_ = new Account(var3_3, var2_2.type);
            if ((var2_2 = (y9)m3.ym5_.ym5_.ym0_.ym2_.get(var2_2)) == null) ** GOTO lbl19
        }
        {
            var2_2.ym0_();
lbl19:
            // 2 sources

            m3.ym7_();
        }
lbl-1000:
        // 2 sources

        {
            v3 = this;
        }
        var2_2 = v4;
        {
            v4 = new Bundle();
            var3_3 = "authAccount";
            var4_4 = v3 != null ? this.name : null;
            var2_2.putString(var3_3, var4_4);
            var3_3 = "accountType";
            this = this != null ? this.type : null;
            var2_2.putString(var3_3, (String)this);
            this = IAccountManagerResponse.Stub.asInterface((IBinder)var1_1);
            if (this == null) return;
        }
        {
            this.onResult((Bundle)var2_2);
            return;
        }
    }

    @Override
    public final void ym0_(IBinder object, Account account) {
        if (object != null && account != null) {
            Account account2;
            Account account3;
            try {
                Account account4 = account;
                account3 = account4;
                account2 = account4;
                m3 m32 = IAccountManagerResponse.Stub.asInterface((IBinder)object);
            }
            catch (Throwable throwable) {}
            object = account3.type;
            String string = account2.name;
            new f3((IAccountManagerResponse)m32, account, (String)object, string).ym18_5ym19_();
            return;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public final boolean ym0_(Account var1_1, String var2_2, Bundle var3_3, Map var4_4) {
        block13: {
            if (var1_1 == null) {
                return false;
            }
            this = null;
            try {
                for (ym0_ var5_5 : m3.ym5_.ym0_) {
                    if (!Intrinsics.areEqual((Object)var5_5.ym0_, (Object)var1_1)) continue;
                    this = var5_5;
                    break;
                }
                if (this != null) break block13;
            }
            catch (Exception v0) {
                return true;
            }
            this = v1;
            v1 = new ym0_((Account)var1_1);
            m3.ym5_.ym0_.add(this);
        }
        this.ym2_ = var2_2;
        if (var3_3 != null) {
            var1_1 = var3_3.keySet().iterator();
        }
        ** GOTO lbl-1000
        while (var1_1.hasNext()) {
            v2 = var3_3;
            {
                var2_2 = (String)var1_1.next();
                var4_4 = v2.get(var2_2);
                if (!(var4_4 instanceof String)) continue;
                this.ym5_.put(var2_2, var4_4);
            }
        }
lbl-1000:
        // 2 sources

        {
            m3.ym7_();
            return true;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public final Account[] ym20_() {
        ArrayList<Account> arrayList;
        Iterator iterator = m3.ym5_.ym0_;
        ArrayList<Account> arrayList2 = arrayList;
        try {
            arrayList = new ArrayList<Account>(CollectionsKt.collectionSizeOrDefault((Iterable)((Object)iterator), (int)10));
            iterator = ((ArrayList)((Object)iterator)).iterator();
            while (iterator.hasNext()) {
                arrayList2.add(((ym0_)iterator.next()).ym0_);
            }
        }
        catch (Exception exception) {
            return new Account[0];
        }
        {
            continue;
        }
        return arrayList2.toArray(new Account[0]);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public final HashMap ym6_(String iterator, String string) {
        block7: {
            HashMap hashMap;
            if (iterator == null) {
                return new HashMap();
            }
            Object object = hashMap;
            try {
                hashMap = new HashMap();
                iterator = m3.ym5_.ym0_.iterator();
                break block7;
            }
            catch (Exception exception) {}
            if (string == null) {
                string = "";
            }
            Object object2 = object;
            object2(string, "name");
            object = TuplesKt.to((Object)object2, (Object)1);
            return MapsKt.hashMapOf((Pair[])new Pair[]{object});
        }
        while (iterator.hasNext()) {
            ym0_ ym0_2 = (ym0_)iterator.next();
            if (string != null && !Intrinsics.areEqual((Object)ym0_2.ym0_.type, (Object)string)) continue;
            ((HashMap)object).put(ym0_2.ym0_, 1);
        }
        return object;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static final void ym6_() {
        ym22_ ym22_2;
        ArrayList arrayList;
        File file;
        Object object;
        m1 m12;
        Object object2;
        ym22_ ym22_3;
        block18: {
            ym22_ ym22_4;
            ym22_3 = ym22_4;
            ym22_4 = new ym22_(0);
            try {
                object2 = ym50_.ym0_().iterator();
                while (object2.hasNext()) {
                    m12 = ym50_.ym0_((ResolveInfo)object2.next());
                    object = m12 != null ? m12.type : null;
                    if (object == null) continue;
                    ym22_3.put(object, (Object)m12);
                }
            }
            catch (Exception exception) {}
            if (ym22_3.isEmpty()) break block18;
            m3.ym5_.ym2_ = ym22_3;
        }
        object2 = file;
        if (!new File(b3.ym0_.getCacheDir(), "mundo_legacy_accounts.bin").exists()) return;
        object2 = FilesKt.readBytes((File)object2);
        m12 = Parcel.obtain();
        Object object3 = object2;
        int n10 = 0;
        m12.unmarshall((byte[])object3, n10, ((Object)object3).length);
        m12.setDataPosition(0);
        n10 = m12.readInt();
        object = arrayList;
        try {
            arrayList = new ArrayList(n10);
            Iterator iterator = RangesKt.until((int)0, (int)n10).iterator();
            while (iterator.hasNext()) {
                ym22_2 = ym22_3;
                ((IntIterator)iterator).nextInt();
            }
        }
        catch (Exception exception) {}
        {
            ym0_ ym0_2;
            ym0_ ym0_3 = ym0_2;
            try {
                if (!ym22_2.containsKey(new ym0_((Parcel)m12).ym0_.type)) continue;
                ((ArrayList)object).add(ym0_3);
            }
            catch (Throwable throwable) {
            }
            continue;
        }
        m12.recycle();
        m3.ym5_.ym0_ = object;
        return;
    }

    /*
     * Exception decompiling
     */
    public static final void ym27_() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Back jump on a try block [egrp 5[TRYBLOCK] [5 : 45->48)] java.lang.Exception
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.insertExceptionBlocks(Op02WithProcessedDataAndRefs.java:2283)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:415)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static final void ym13_djym14_() {
        Intent intent;
        block8: {
            try {
                // empty try
            }
            catch (Throwable throwable) {}
            if (!ym4_.ym8_ziweiym9_piyanym10_) break block8;
            ym2_.getClass();
            w3.ym2_.ym2_(new Intent("android.accounts.action.VISIBLE_ACCOUNTS_CHANGED").setFlags(0x40000000), null);
        }
        ym2_.getClass();
        Intent intent2 = intent;
        try {
            intent = new Intent("android.accounts.LOGIN_ACCOUNTS_CHANGED");
            w3.ym2_.ym2_(intent2, null);
        }
        finally {
            return;
        }
    }

    public static void ym23_() {
        ym11_.ym2_.execute(m3::ym27_);
    }

    public static void ym0_(IBinder iBinder, Account[] accountArray) {
        block3: {
            try {
                iBinder = IAccountManagerResponse.Stub.asInterface((IBinder)iBinder);
                if (iBinder == null) break block3;
            }
            catch (Throwable throwable) {}
            m3.ym0_((IAccountManagerResponse)iBinder, accountArray);
            return;
        }
    }

    public static void ym0_(IAccountManagerResponse iAccountManagerResponse, Account[] accountArray) {
        Bundle bundle;
        if (accountArray.length == 0) {
            Bundle bundle2;
            IAccountManagerResponse iAccountManagerResponse2 = iAccountManagerResponse;
            iAccountManagerResponse = bundle2;
            bundle2 = new Bundle();
            try {
                iAccountManagerResponse2.onResult((Bundle)iAccountManagerResponse);
                return;
            }
            catch (Exception exception) {
                return;
            }
        }
        IAccountManagerResponse iAccountManagerResponse3 = iAccountManagerResponse;
        iAccountManagerResponse = bundle;
        iAccountManagerResponse();
        iAccountManagerResponse.putString("authAccount", accountArray[0].name);
        bundle.putString("accountType", accountArray[0].type);
        try {
            iAccountManagerResponse3.onResult(bundle);
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    public static void ym7_() {
        m3.ym23_();
        ym11_.ym2_.execute(m3::ym13_djym14_);
    }

    public static void ym18_5ym19_() {
        ym11_.ym2_.execute(m3::ym6_);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean ym12_(Account object) {
        try {
            Iterator iterator = m3.ym5_.ym0_.iterator();
            do {
                if (!iterator.hasNext()) return false;
            } while (!Intrinsics.areEqual((Object)((ym0_)iterator.next()).ym0_, (Object)object));
            if ((object = (y9)m3.ym5_.ym5_.ym0_.ym2_.get(object)) != null) {
                ((y9)object).ym0_();
            }
            iterator.remove();
            m3.ym23_();
            return true;
        }
        catch (Exception exception) {
            return false;
        }
    }
}

