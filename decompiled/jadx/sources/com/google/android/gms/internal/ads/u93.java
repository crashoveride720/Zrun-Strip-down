package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class u93 implements ff4 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ p93 f57836a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ z93 f57837b;

    public u93(z93 z93Var, p93 p93Var) {
        this.f57836a = p93Var;
        Objects.requireNonNull(z93Var);
        this.f57837b = z93Var;
    }

    @Override // com.google.android.gms.internal.ads.ff4
    /* JADX INFO: renamed from: a */
    public final void mo46076a(Throwable th2) {
        this.f57837b.f60929f.m46133g().mo46897g(this.f57836a, th2);
    }

    @Override // com.google.android.gms.internal.ads.ff4
    /* JADX INFO: renamed from: b */
    public final void mo46077b(Object obj) {
        this.f57837b.f60929f.m46133g().mo46894J(this.f57836a);
    }
}
