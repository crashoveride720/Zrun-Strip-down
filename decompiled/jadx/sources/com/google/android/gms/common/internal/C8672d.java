package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.view.View;
import com.google.android.gms.common.api.C8623a;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.util.VisibleForTesting;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import p284df.C13071a;
import p743y0.C20365c;

/* JADX INFO: renamed from: com.google.android.gms.common.internal.d */
/* JADX INFO: loaded from: classes3.dex */
@VisibleForTesting
public final class C8672d {

    /* JADX INFO: renamed from: a */
    public final Account f42299a;

    /* JADX INFO: renamed from: b */
    public final Set<Scope> f42300b;

    /* JADX INFO: renamed from: c */
    public final Set<Scope> f42301c;

    /* JADX INFO: renamed from: d */
    public final Map<C8623a<?>, C8708t> f42302d;

    /* JADX INFO: renamed from: e */
    public final int f42303e;

    /* JADX INFO: renamed from: f */
    public final View f42304f;

    /* JADX INFO: renamed from: g */
    public final String f42305g;

    /* JADX INFO: renamed from: h */
    public final String f42306h;

    /* JADX INFO: renamed from: i */
    public final C13071a f42307i;

    /* JADX INFO: renamed from: j */
    public Integer f42308j;

    /* JADX INFO: renamed from: com.google.android.gms.common.internal.d$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public Account f42309a;

        /* JADX INFO: renamed from: b */
        public C20365c<Scope> f42310b;

        /* JADX INFO: renamed from: c */
        public String f42311c;

        /* JADX INFO: renamed from: d */
        public String f42312d;

        /* JADX INFO: renamed from: e */
        public C13071a f42313e = C13071a.f73716j;

        /* JADX INFO: renamed from: a */
        public C8672d m45759a() {
            return new C8672d(this.f42309a, this.f42310b, null, 0, null, this.f42311c, this.f42312d, this.f42313e, false);
        }

        /* JADX INFO: renamed from: b */
        public a m45760b(String str) {
            this.f42311c = str;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public final a m45761c(Collection<Scope> collection) {
            if (this.f42310b == null) {
                this.f42310b = new C20365c<>();
            }
            this.f42310b.addAll(collection);
            return this;
        }

        /* JADX INFO: renamed from: d */
        public final a m45762d(Account account) {
            this.f42309a = account;
            return this;
        }

        /* JADX INFO: renamed from: e */
        public final a m45763e(String str) {
            this.f42312d = str;
            return this;
        }
    }

    public C8672d(Account account, Set<Scope> set, Map<C8623a<?>, C8708t> map, int i10, View view, String str, String str2, C13071a c13071a, boolean z10) {
        this.f42299a = account;
        Set<Scope> setUnmodifiableSet = set == null ? Collections.EMPTY_SET : Collections.unmodifiableSet(set);
        this.f42300b = setUnmodifiableSet;
        map = map == null ? Collections.EMPTY_MAP : map;
        this.f42302d = map;
        this.f42304f = view;
        this.f42303e = i10;
        this.f42305g = str;
        this.f42306h = str2;
        this.f42307i = c13071a == null ? C13071a.f73716j : c13071a;
        HashSet hashSet = new HashSet(setUnmodifiableSet);
        Iterator<C8708t> it = map.values().iterator();
        while (it.hasNext()) {
            hashSet.addAll(it.next().f42352a);
        }
        this.f42301c = Collections.unmodifiableSet(hashSet);
    }

    /* JADX INFO: renamed from: a */
    public Account m45750a() {
        return this.f42299a;
    }

    /* JADX INFO: renamed from: b */
    public Account m45751b() {
        Account account = this.f42299a;
        return account != null ? account : new Account("<<default account>>", "com.google");
    }

    /* JADX INFO: renamed from: c */
    public Set<Scope> m45752c() {
        return this.f42301c;
    }

    /* JADX INFO: renamed from: d */
    public String m45753d() {
        return this.f42305g;
    }

    /* JADX INFO: renamed from: e */
    public Set<Scope> m45754e() {
        return this.f42300b;
    }

    /* JADX INFO: renamed from: f */
    public final C13071a m45755f() {
        return this.f42307i;
    }

    /* JADX INFO: renamed from: g */
    public final Integer m45756g() {
        return this.f42308j;
    }

    /* JADX INFO: renamed from: h */
    public final String m45757h() {
        return this.f42306h;
    }

    /* JADX INFO: renamed from: i */
    public final void m45758i(Integer num) {
        this.f42308j = num;
    }
}
