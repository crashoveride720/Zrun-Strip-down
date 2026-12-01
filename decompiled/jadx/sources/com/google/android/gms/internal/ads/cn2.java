package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class cn2 implements ln2 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ dn2 f45425a;

    public cn2(dn2 dn2Var) {
        Objects.requireNonNull(dn2Var);
        this.f45425a = dn2Var;
    }

    @Override // com.google.android.gms.internal.ads.ln2
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ void mo47867b(Object obj) {
        dn2 dn2Var = this.f45425a;
        io1 io1Var = (io1) obj;
        synchronized (dn2Var) {
            dn2Var.m48283c6(io1Var);
            dn2Var.m48282b6().mo46533b();
        }
    }

    @Override // com.google.android.gms.internal.ads.ln2
    /* JADX INFO: renamed from: k */
    public final void mo47868k() {
        dn2 dn2Var = this.f45425a;
        synchronized (dn2Var) {
            dn2Var.m48283c6(null);
        }
    }
}
