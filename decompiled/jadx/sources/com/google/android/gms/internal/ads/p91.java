package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class p91 implements ff4 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ff4 f54292a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ v91 f54293b;

    public p91(v91 v91Var, ff4 ff4Var) {
        this.f54292a = ff4Var;
        Objects.requireNonNull(v91Var);
        this.f54293b = v91Var;
    }

    @Override // com.google.android.gms.internal.ads.ff4
    /* JADX INFO: renamed from: a */
    public final void mo46076a(Throwable th2) {
        this.f54292a.mo46076a(th2);
        this.f54293b.m56885f();
    }

    @Override // com.google.android.gms.internal.ads.ff4
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ void mo46077b(Object obj) {
        this.f54293b.m56884e(((o91) obj).f53739a, this.f54292a);
    }
}
