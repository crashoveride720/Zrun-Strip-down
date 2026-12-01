package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class z24 implements ff4 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ y24 f60671a;

    public z24(a34 a34Var, y24 y24Var) {
        this.f60671a = y24Var;
        Objects.requireNonNull(a34Var);
    }

    @Override // com.google.android.gms.internal.ads.ff4
    /* JADX INFO: renamed from: a */
    public final void mo46076a(Throwable th2) {
        y24 y24Var = this.f60671a;
        y24Var.m58088b(th2);
        y24Var.m58089c();
    }

    @Override // com.google.android.gms.internal.ads.ff4
    /* JADX INFO: renamed from: b */
    public final void mo46077b(Object obj) {
        this.f60671a.m58089c();
    }
}
