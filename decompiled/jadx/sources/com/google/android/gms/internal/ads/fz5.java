package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public final class fz5 extends C9404r6 {

    /* JADX INFO: renamed from: b */
    public final c06 f47805b;

    /* JADX INFO: renamed from: c */
    public final C9664y5 f47806c;

    /* JADX INFO: renamed from: d */
    public final AtomicBoolean f47807d;

    public fz5(c06 c06Var) {
        super(c06Var);
        this.f47805b = c06Var;
        this.f47806c = new C9664y5();
        this.f47807d = new AtomicBoolean(false);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9293o7
    /* JADX INFO: renamed from: a */
    public final void mo49521a(rq2 rq2Var, int i10) {
        m49525j().mo49521a(rq2Var, i10);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9293o7
    /* JADX INFO: renamed from: d */
    public final int mo49522d(ti5 ti5Var, int i10, boolean z10) throws IOException {
        return m49525j().mo49522d(ti5Var, i10, z10);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9293o7
    /* JADX INFO: renamed from: e */
    public final void mo47479e(long j10, int i10, int i11, int i12, C9218m7 c9218m7) {
        m49525j().mo47479e(j10, i10, i11, i12, c9218m7);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9293o7
    /* JADX INFO: renamed from: f */
    public final void mo47480f(rq2 rq2Var, int i10, int i11) {
        m49525j().mo47480f(rq2Var, i10, i11);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9293o7
    /* JADX INFO: renamed from: g */
    public final int mo47481g(ti5 ti5Var, int i10, boolean z10, int i11) throws IOException {
        return m49525j().mo47481g(ti5Var, i10, z10, 0);
    }

    /* JADX INFO: renamed from: h */
    public final void m49523h(boolean z10) {
        this.f47807d.set(!z10);
        if (z10) {
            return;
        }
        this.f47805b.m47483i();
    }

    /* JADX INFO: renamed from: i */
    public final boolean m49524i() {
        return !this.f47807d.get();
    }

    /* JADX INFO: renamed from: j */
    public final InterfaceC9293o7 m49525j() {
        return this.f47807d.get() ? this.f47806c : this.f47805b;
    }
}
