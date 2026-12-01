package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ne4 extends sd4 {

    /* JADX INFO: renamed from: j */
    public static final ke4 f53290j;

    /* JADX INFO: renamed from: k */
    public static final rf4 f53291k = new rf4(ne4.class);

    /* JADX INFO: renamed from: h */
    public volatile Set<Throwable> f53292h = null;

    /* JADX INFO: renamed from: i */
    public volatile int f53293i;

    static {
        Throwable th2;
        ke4 me4Var;
        byte[] bArr = null;
        try {
            me4Var = new le4(bArr);
            th2 = null;
        } catch (Throwable th3) {
            th2 = th3;
            me4Var = new me4(bArr);
        }
        f53290j = me4Var;
        if (th2 != null) {
            f53291k.m55114a().logp(Level.SEVERE, "com.google.common.util.concurrent.AggregateFutureState", "<clinit>", "SafeAtomicHelper is broken!", th2);
        }
    }

    public ne4(int i10) {
        this.f53293i = i10;
    }

    /* JADX INFO: renamed from: C */
    public final Set m53424C() {
        Set<Throwable> set = this.f53292h;
        if (set != null) {
            return set;
        }
        Set setNewSetFromMap = Collections.newSetFromMap(new ConcurrentHashMap());
        mo51285E(setNewSetFromMap);
        f53290j.mo51788a(this, null, setNewSetFromMap);
        Set<Throwable> set2 = this.f53292h;
        Objects.requireNonNull(set2);
        return set2;
    }

    /* JADX INFO: renamed from: D */
    public final int m53425D() {
        return f53290j.mo51789b(this);
    }

    /* JADX INFO: renamed from: E */
    public abstract void mo51285E(Set set);
}
