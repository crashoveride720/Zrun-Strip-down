package com.google.android.gms.internal.ads;

import java.util.Objects;
import p518og.InterfaceFutureC16850n;

/* JADX INFO: loaded from: classes4.dex */
public final class kg4 extends qf4 {

    /* JADX INFO: renamed from: c */
    public final oe4 f51401c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ mg4 f51402d;

    public kg4(mg4 mg4Var, oe4 oe4Var) {
        Objects.requireNonNull(mg4Var);
        this.f51402d = mg4Var;
        this.f51401c = oe4Var;
    }

    @Override // com.google.android.gms.internal.ads.qf4
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ Object mo51796a() throws Exception {
        oe4 oe4Var = this.f51401c;
        InterfaceFutureC16850n interfaceFutureC16850nMo46656k = oe4Var.mo46656k();
        g64.m49640k(interfaceFutureC16850nMo46656k, "AsyncCallable.call returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", oe4Var);
        return interfaceFutureC16850nMo46656k;
    }

    @Override // com.google.android.gms.internal.ads.qf4
    /* JADX INFO: renamed from: c */
    public final String mo51797c() {
        return this.f51401c.toString();
    }

    @Override // com.google.android.gms.internal.ads.qf4
    /* JADX INFO: renamed from: d */
    public final boolean mo51798d() {
        return this.f51402d.isDone();
    }

    @Override // com.google.android.gms.internal.ads.qf4
    /* JADX INFO: renamed from: e */
    public final /* synthetic */ void mo51799e(Object obj) {
        this.f51402d.m56107u((InterfaceFutureC16850n) obj);
    }

    @Override // com.google.android.gms.internal.ads.qf4
    /* JADX INFO: renamed from: f */
    public final void mo51800f(Throwable th2) {
        this.f51402d.mo49720l(th2);
    }
}
