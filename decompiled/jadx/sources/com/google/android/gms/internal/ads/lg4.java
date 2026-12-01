package com.google.android.gms.internal.ads;

import java.util.Objects;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes4.dex */
public final class lg4 extends qf4 {

    /* JADX INFO: renamed from: c */
    public final Callable f51980c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ mg4 f51981d;

    public lg4(mg4 mg4Var, Callable callable) {
        Objects.requireNonNull(mg4Var);
        this.f51981d = mg4Var;
        callable.getClass();
        this.f51980c = callable;
    }

    @Override // com.google.android.gms.internal.ads.qf4
    /* JADX INFO: renamed from: a */
    public final Object mo51796a() throws Exception {
        return this.f51980c.call();
    }

    @Override // com.google.android.gms.internal.ads.qf4
    /* JADX INFO: renamed from: c */
    public final String mo51797c() {
        return this.f51980c.toString();
    }

    @Override // com.google.android.gms.internal.ads.qf4
    /* JADX INFO: renamed from: d */
    public final boolean mo51798d() {
        return this.f51981d.isDone();
    }

    @Override // com.google.android.gms.internal.ads.qf4
    /* JADX INFO: renamed from: e */
    public final void mo51799e(Object obj) {
        this.f51981d.mo49719k(obj);
    }

    @Override // com.google.android.gms.internal.ads.qf4
    /* JADX INFO: renamed from: f */
    public final void mo51800f(Throwable th2) {
        this.f51981d.mo49720l(th2);
    }
}
