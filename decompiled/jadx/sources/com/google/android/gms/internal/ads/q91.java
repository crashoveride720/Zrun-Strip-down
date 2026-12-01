package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class q91 implements ff4 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ff4 f54876a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ v91 f54877b;

    public q91(v91 v91Var, ff4 ff4Var) {
        this.f54876a = ff4Var;
        Objects.requireNonNull(v91Var);
        this.f54877b = v91Var;
    }

    @Override // com.google.android.gms.internal.ads.ff4
    /* JADX INFO: renamed from: a */
    public final void mo46076a(Throwable th2) {
        this.f54877b.m56885f();
        this.f54876a.mo46076a(th2);
    }

    @Override // com.google.android.gms.internal.ads.ff4
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ void mo46077b(Object obj) {
        this.f54877b.m56885f();
        this.f54876a.mo46077b((f91) obj);
    }
}
