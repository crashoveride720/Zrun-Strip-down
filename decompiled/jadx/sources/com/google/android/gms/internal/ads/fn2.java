package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class fn2 implements ln2 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ gn2 f47662a;

    public fn2(gn2 gn2Var) {
        Objects.requireNonNull(gn2Var);
        this.f47662a = gn2Var;
    }

    @Override // com.google.android.gms.internal.ads.ln2
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ void mo47867b(Object obj) {
        f91 f91Var = (f91) obj;
        gn2 gn2Var = this.f47662a;
        synchronized (gn2Var) {
            gn2Var.m49799e(f91Var.m49146d());
            f91Var.mo46533b();
        }
    }

    @Override // com.google.android.gms.internal.ads.ln2
    /* JADX INFO: renamed from: k */
    public final void mo47868k() {
        synchronized (this.f47662a) {
        }
    }
}
