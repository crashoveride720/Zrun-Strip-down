package com.google.android.gms.internal.ads;

import com.umeng.analytics.pro.C11807bt;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p002a1.C0063b;

/* JADX INFO: loaded from: classes4.dex */
public final class wd4 extends vd4 {

    /* JADX INFO: renamed from: a */
    public static final AtomicReferenceFieldUpdater<ae4, Thread> f59042a = AtomicReferenceFieldUpdater.newUpdater(ae4.class, Thread.class, C11807bt.f67018aB);

    /* JADX INFO: renamed from: b */
    public static final AtomicReferenceFieldUpdater<ae4, ae4> f59043b = AtomicReferenceFieldUpdater.newUpdater(ae4.class, ae4.class, "b");

    /* JADX INFO: renamed from: c */
    public static final AtomicReferenceFieldUpdater<? super be4<?>, ae4> f59044c = AtomicReferenceFieldUpdater.newUpdater(be4.class, ae4.class, C11807bt.f67028aL);

    /* JADX INFO: renamed from: d */
    public static final AtomicReferenceFieldUpdater<? super be4<?>, qd4> f59045d = AtomicReferenceFieldUpdater.newUpdater(be4.class, qd4.class, "b");

    /* JADX INFO: renamed from: e */
    public static final AtomicReferenceFieldUpdater<? super be4<?>, Object> f59046e = AtomicReferenceFieldUpdater.newUpdater(be4.class, Object.class, C11807bt.f67018aB);

    public /* synthetic */ wd4(byte[] bArr) {
        super(null);
    }

    @Override // com.google.android.gms.internal.ads.vd4
    /* JADX INFO: renamed from: a */
    public final void mo56935a(ae4 ae4Var, Thread thread) {
        f59042a.lazySet(ae4Var, thread);
    }

    @Override // com.google.android.gms.internal.ads.vd4
    /* JADX INFO: renamed from: b */
    public final void mo56936b(ae4 ae4Var, ae4 ae4Var2) {
        f59043b.lazySet(ae4Var, ae4Var2);
    }

    @Override // com.google.android.gms.internal.ads.vd4
    /* JADX INFO: renamed from: c */
    public final boolean mo56937c(be4 be4Var, ae4 ae4Var, ae4 ae4Var2) {
        return C0063b.m260a(f59044c, be4Var, ae4Var, ae4Var2);
    }

    @Override // com.google.android.gms.internal.ads.vd4
    /* JADX INFO: renamed from: d */
    public final boolean mo56938d(be4 be4Var, qd4 qd4Var, qd4 qd4Var2) {
        return C0063b.m260a(f59045d, be4Var, qd4Var, qd4Var2);
    }

    @Override // com.google.android.gms.internal.ads.vd4
    /* JADX INFO: renamed from: e */
    public final ae4 mo56939e(be4 be4Var, ae4 ae4Var) {
        return f59044c.getAndSet(be4Var, ae4Var);
    }

    @Override // com.google.android.gms.internal.ads.vd4
    /* JADX INFO: renamed from: f */
    public final qd4 mo56940f(be4 be4Var, qd4 qd4Var) {
        return f59045d.getAndSet(be4Var, qd4Var);
    }

    @Override // com.google.android.gms.internal.ads.vd4
    /* JADX INFO: renamed from: g */
    public final boolean mo56941g(be4 be4Var, Object obj, Object obj2) {
        return C0063b.m260a(f59046e, be4Var, obj, obj2);
    }
}
