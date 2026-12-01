package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class vq0 implements ff4 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ xq0 f58723a;

    public vq0(xq0 xq0Var) {
        Objects.requireNonNull(xq0Var);
        this.f58723a = xq0Var;
    }

    @Override // com.google.android.gms.internal.ads.ff4
    /* JADX INFO: renamed from: a */
    public final void mo46076a(Throwable th2) {
        this.f58723a.m57939f().set(-1);
    }

    @Override // com.google.android.gms.internal.ads.ff4
    /* JADX INFO: renamed from: b */
    public final void mo46077b(Object obj) {
        this.f58723a.m57939f().set(1);
    }
}
