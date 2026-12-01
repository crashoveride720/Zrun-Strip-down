package com.google.android.gms.internal.ads;

import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class te4 extends ue4 {

    /* JADX INFO: renamed from: e */
    public final Callable f56968e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ ve4 f56969f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public te4(ve4 ve4Var, Callable callable, Executor executor) {
        super(ve4Var, executor);
        Objects.requireNonNull(ve4Var);
        this.f56969f = ve4Var;
        this.f56968e = callable;
    }

    @Override // com.google.android.gms.internal.ads.qf4
    /* JADX INFO: renamed from: a */
    public final Object mo51796a() throws Exception {
        return this.f56968e.call();
    }

    @Override // com.google.android.gms.internal.ads.qf4
    /* JADX INFO: renamed from: c */
    public final String mo51797c() {
        return this.f56968e.toString();
    }

    @Override // com.google.android.gms.internal.ads.ue4
    /* JADX INFO: renamed from: h */
    public final void mo56113h(Object obj) {
        this.f56969f.mo49719k(obj);
    }
}
