package com.google.android.gms.internal.ads;

import com.umeng.analytics.pro.C11807bt;
import java.util.Set;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p002a1.C0063b;

/* JADX INFO: loaded from: classes4.dex */
public final class le4 extends ke4 {

    /* JADX INFO: renamed from: a */
    public static final AtomicReferenceFieldUpdater f51961a = AtomicReferenceFieldUpdater.newUpdater(ne4.class, Set.class, C11807bt.f67029aM);

    /* JADX INFO: renamed from: b */
    public static final AtomicIntegerFieldUpdater f51962b = AtomicIntegerFieldUpdater.newUpdater(ne4.class, C11807bt.f67025aI);

    public /* synthetic */ le4(byte[] bArr) {
        super(null);
    }

    @Override // com.google.android.gms.internal.ads.ke4
    /* JADX INFO: renamed from: a */
    public final void mo51788a(ne4 ne4Var, Set set, Set set2) {
        C0063b.m260a(f51961a, ne4Var, null, set2);
    }

    @Override // com.google.android.gms.internal.ads.ke4
    /* JADX INFO: renamed from: b */
    public final int mo51789b(ne4 ne4Var) {
        return f51962b.decrementAndGet(ne4Var);
    }
}
