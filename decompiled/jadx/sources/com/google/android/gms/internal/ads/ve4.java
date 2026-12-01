package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class ve4 extends je4 {

    /* JADX INFO: renamed from: p */
    public ue4 f58448p;

    public ve4(h94 h94Var, boolean z10, Executor executor, Callable callable) {
        super(h94Var, z10, false);
        this.f58448p = new te4(this, callable, executor);
        m51291M();
    }

    @Override // com.google.android.gms.internal.ads.je4
    /* JADX INFO: renamed from: F */
    public final void mo51286F(int i10) {
        super.mo51286F(i10);
        if (i10 == 1) {
            this.f58448p = null;
        }
    }

    @Override // com.google.android.gms.internal.ads.je4
    /* JADX INFO: renamed from: N */
    public final void mo51292N(int i10, Object obj) {
    }

    @Override // com.google.android.gms.internal.ads.je4
    /* JADX INFO: renamed from: O */
    public final void mo51293O() {
        ue4 ue4Var = this.f58448p;
        if (ue4Var != null) {
            ue4Var.m56566i();
        }
    }

    /* JADX INFO: renamed from: R */
    public final /* synthetic */ void m56954R(ue4 ue4Var) {
        this.f58448p = null;
    }

    @Override // com.google.android.gms.internal.ads.td4
    /* JADX INFO: renamed from: s */
    public final void mo56105s() {
        ue4 ue4Var = this.f58448p;
        if (ue4Var != null) {
            ue4Var.m54688g();
        }
    }
}
