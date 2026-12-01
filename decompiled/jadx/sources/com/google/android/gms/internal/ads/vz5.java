package com.google.android.gms.internal.ads;

import android.os.Looper;

/* JADX INFO: loaded from: classes4.dex */
public final class vz5 extends ix5 implements hz5 {

    /* JADX INFO: renamed from: i */
    public final tw4 f58820i;

    /* JADX INFO: renamed from: j */
    public final cz5 f58821j;

    /* JADX INFO: renamed from: k */
    public final iv5 f58822k;

    /* JADX INFO: renamed from: l */
    public final int f58823l;

    /* JADX INFO: renamed from: m */
    public boolean f58824m = true;

    /* JADX INFO: renamed from: n */
    public long f58825n = -9223372036854775807L;

    /* JADX INFO: renamed from: o */
    public boolean f58826o;

    /* JADX INFO: renamed from: p */
    public boolean f58827p;

    /* JADX INFO: renamed from: q */
    public boolean f58828q;

    /* JADX INFO: renamed from: r */
    public ni5 f58829r;

    /* JADX INFO: renamed from: s */
    public C9332p9 f58830s;

    /* JADX INFO: renamed from: t */
    public final C9100j1 f58831t;

    public /* synthetic */ vz5(C9332p9 c9332p9, tw4 tw4Var, cz5 cz5Var, iv5 iv5Var, C9100j1 c9100j1, int i10, boolean z10, int i11, lv5 lv5Var, z64 z64Var, byte[] bArr) {
        this.f58830s = c9332p9;
        this.f58820i = tw4Var;
        this.f58821j = cz5Var;
        this.f58822k = iv5Var;
        this.f58831t = c9100j1;
        this.f58823l = i10;
    }

    /* JADX INFO: renamed from: B */
    public final void m57202B() {
        long j10 = this.f58825n;
        boolean z10 = this.f58826o;
        boolean z11 = this.f58827p;
        C9332p9 c9332p9Mo46748r = mo46748r();
        AbstractC9653xv h06Var = new h06(-9223372036854775807L, -9223372036854775807L, -9223372036854775807L, j10, j10, 0L, 0L, z10, false, false, null, c9332p9Mo46748r, z11 ? c9332p9Mo46748r.f54287c : null);
        if (this.f58824m) {
            h06Var = new sz5(this, h06Var);
        }
        m50959t(h06Var);
    }

    @Override // com.google.android.gms.internal.ads.ky5
    /* JADX INFO: renamed from: a */
    public final void mo46743a(gy5 gy5Var) {
        ((rz5) gy5Var).m55373Q();
    }

    @Override // com.google.android.gms.internal.ads.hz5
    /* JADX INFO: renamed from: g */
    public final void mo50505g(long j10, InterfaceC8920e7 interfaceC8920e7, boolean z10) {
        if (this.f58828q && interfaceC8920e7.mo48575M0()) {
            return;
        }
        this.f58828q = !interfaceC8920e7.mo48575M0();
        if (j10 == -9223372036854775807L) {
            j10 = this.f58825n;
        }
        boolean zMo46910p = interfaceC8920e7.mo46910p();
        if (!this.f58824m && this.f58825n == j10 && this.f58826o == zMo46910p && this.f58827p == z10) {
            return;
        }
        this.f58825n = j10;
        this.f58826o = zMo46910p;
        this.f58827p = z10;
        this.f58824m = false;
        m57202B();
    }

    @Override // com.google.android.gms.internal.ads.ky5
    /* JADX INFO: renamed from: j */
    public final synchronized void mo46744j(C9332p9 c9332p9) {
        this.f58830s = c9332p9;
    }

    @Override // com.google.android.gms.internal.ads.ky5
    /* JADX INFO: renamed from: l */
    public final gy5 mo46745l(iy5 iy5Var, InterfaceC9659y0 interfaceC9659y0, long j10) {
        ux4 ux4VarMo46011k = this.f58820i.mo46011k();
        ni5 ni5Var = this.f58829r;
        if (ni5Var != null) {
            ux4VarMo46011k.mo46822a(ni5Var);
        }
        C9216m5 c9216m5 = mo46748r().f54286b;
        c9216m5.getClass();
        return new rz5(c9216m5.f52437a, ux4VarMo46011k, this.f58821j.mo47994a(m50965z()), this.f58822k, m50962w(iy5Var), this.f58831t, m50960u(iy5Var), this, interfaceC9659y0, null, this.f58823l, true, 0, null, m93.m52699T(-9223372036854775807L), null);
    }

    @Override // com.google.android.gms.internal.ads.ky5
    /* JADX INFO: renamed from: m */
    public final void mo46746m() {
    }

    @Override // com.google.android.gms.internal.ads.ix5
    /* JADX INFO: renamed from: p */
    public final void mo46747p(ni5 ni5Var) {
        this.f58829r = ni5Var;
        Looper.myLooper().getClass();
        m50965z();
        m57202B();
    }

    @Override // com.google.android.gms.internal.ads.ky5
    /* JADX INFO: renamed from: r */
    public final synchronized C9332p9 mo46748r() {
        return this.f58830s;
    }

    @Override // com.google.android.gms.internal.ads.ix5
    /* JADX INFO: renamed from: s */
    public final void mo46749s() {
    }
}
