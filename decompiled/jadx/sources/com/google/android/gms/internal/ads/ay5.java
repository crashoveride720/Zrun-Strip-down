package com.google.android.gms.internal.ads;

import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public final class ay5 implements gy5, fy5 {

    /* JADX INFO: renamed from: a */
    public final iy5 f43108a;

    /* JADX INFO: renamed from: b */
    public final long f43109b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC9659y0 f43110c;

    /* JADX INFO: renamed from: d */
    public ky5 f43111d;

    /* JADX INFO: renamed from: e */
    public gy5 f43112e;

    /* JADX INFO: renamed from: f */
    public fy5 f43113f;

    /* JADX INFO: renamed from: g */
    public long f43114g = -9223372036854775807L;

    /* JADX INFO: renamed from: h */
    public boolean f43115h;

    public ay5(iy5 iy5Var, InterfaceC9659y0 interfaceC9659y0, long j10) {
        this.f43108a = iy5Var;
        this.f43110c = interfaceC9659y0;
        this.f43109b = j10;
    }

    @Override // com.google.android.gms.internal.ads.gy5
    /* JADX INFO: renamed from: M0 */
    public final void mo46702M0() throws IOException {
        gy5 gy5Var = this.f43112e;
        if (gy5Var != null) {
            gy5Var.mo46702M0();
            return;
        }
        ky5 ky5Var = this.f43111d;
        if (ky5Var != null) {
            ky5Var.mo46746m();
        }
    }

    @Override // com.google.android.gms.internal.ads.gy5
    /* JADX INFO: renamed from: O0 */
    public final n06 mo46703O0() {
        gy5 gy5Var = this.f43112e;
        String str = m93.f52494a;
        return gy5Var.mo46703O0();
    }

    @Override // com.google.android.gms.internal.ads.gy5, com.google.android.gms.internal.ads.f06
    /* JADX INFO: renamed from: a */
    public final void mo46704a(long j10) {
        gy5 gy5Var = this.f43112e;
        String str = m93.f52494a;
        gy5Var.mo46704a(j10);
    }

    @Override // com.google.android.gms.internal.ads.gy5
    /* JADX INFO: renamed from: b */
    public final void mo46705b(long j10, boolean z10) {
        gy5 gy5Var = this.f43112e;
        String str = m93.f52494a;
        gy5Var.mo46705b(j10, false);
    }

    @Override // com.google.android.gms.internal.ads.gy5, com.google.android.gms.internal.ads.f06
    /* JADX INFO: renamed from: c */
    public final boolean mo46706c(hm5 hm5Var) {
        gy5 gy5Var = this.f43112e;
        return gy5Var != null && gy5Var.mo46706c(hm5Var);
    }

    @Override // com.google.android.gms.internal.ads.gy5
    /* JADX INFO: renamed from: d */
    public final void mo46707d(fy5 fy5Var, long j10) {
        this.f43113f = fy5Var;
        gy5 gy5Var = this.f43112e;
        if (gy5Var != null) {
            gy5Var.mo46707d(this, m46723t(this.f43109b));
        }
    }

    /* JADX INFO: renamed from: e */
    public final long m46708e() {
        return this.f43109b;
    }

    @Override // com.google.android.gms.internal.ads.gy5
    /* JADX INFO: renamed from: f */
    public final long mo46709f() {
        gy5 gy5Var = this.f43112e;
        String str = m93.f52494a;
        return gy5Var.mo46709f();
    }

    /* JADX INFO: renamed from: g */
    public final void m46710g(long j10) {
        this.f43114g = j10;
    }

    @Override // com.google.android.gms.internal.ads.gy5
    /* JADX INFO: renamed from: h */
    public final long mo46711h(long j10) {
        gy5 gy5Var = this.f43112e;
        String str = m93.f52494a;
        return gy5Var.mo46711h(j10);
    }

    @Override // com.google.android.gms.internal.ads.gy5, com.google.android.gms.internal.ads.f06
    /* JADX INFO: renamed from: i */
    public final boolean mo46712i() {
        gy5 gy5Var = this.f43112e;
        return gy5Var != null && gy5Var.mo46712i();
    }

    @Override // com.google.android.gms.internal.ads.gy5
    /* JADX INFO: renamed from: j */
    public final long mo46713j(long j10, qn5 qn5Var) {
        gy5 gy5Var = this.f43112e;
        String str = m93.f52494a;
        return gy5Var.mo46713j(j10, qn5Var);
    }

    @Override // com.google.android.gms.internal.ads.fy5
    /* JADX INFO: renamed from: k */
    public final void mo46714k(gy5 gy5Var) {
        fy5 fy5Var = this.f43113f;
        String str = m93.f52494a;
        fy5Var.mo46714k(this);
    }

    @Override // com.google.android.gms.internal.ads.gy5
    /* JADX INFO: renamed from: l */
    public final void mo46715l() {
        this.f43115h = true;
        gy5 gy5Var = this.f43112e;
        if (gy5Var != null) {
            gy5Var.mo46715l();
        }
    }

    @Override // com.google.android.gms.internal.ads.gy5
    /* JADX INFO: renamed from: m */
    public final long mo46716m(InterfaceC9248n0[] interfaceC9248n0Arr, boolean[] zArr, d06[] d06VarArr, boolean[] zArr2, long j10) {
        long j11 = this.f43114g;
        long j12 = (j11 == -9223372036854775807L || j10 != this.f43109b) ? j10 : j11;
        this.f43114g = -9223372036854775807L;
        gy5 gy5Var = this.f43112e;
        String str = m93.f52494a;
        return gy5Var.mo46716m(interfaceC9248n0Arr, zArr, d06VarArr, zArr2, j12);
    }

    @Override // com.google.android.gms.internal.ads.e06
    /* JADX INFO: renamed from: n */
    public final /* bridge */ /* synthetic */ void mo46717n(f06 f06Var) {
        fy5 fy5Var = this.f43113f;
        String str = m93.f52494a;
        fy5Var.mo46717n(this);
    }

    /* JADX INFO: renamed from: o */
    public final long m46718o() {
        return this.f43114g;
    }

    @Override // com.google.android.gms.internal.ads.gy5, com.google.android.gms.internal.ads.f06
    /* JADX INFO: renamed from: p */
    public final long mo46719p() {
        gy5 gy5Var = this.f43112e;
        String str = m93.f52494a;
        return gy5Var.mo46719p();
    }

    /* JADX INFO: renamed from: q */
    public final void m46720q(ky5 ky5Var) {
        g64.m49637h(this.f43111d == null);
        this.f43111d = ky5Var;
    }

    /* JADX INFO: renamed from: r */
    public final void m46721r(iy5 iy5Var) {
        long jM46723t = m46723t(this.f43109b);
        ky5 ky5Var = this.f43111d;
        ky5Var.getClass();
        gy5 gy5VarMo46745l = ky5Var.mo46745l(iy5Var, this.f43110c, jM46723t);
        this.f43112e = gy5VarMo46745l;
        if (this.f43115h) {
            gy5VarMo46745l.mo46715l();
        }
        if (this.f43113f != null) {
            this.f43112e.mo46707d(this, jM46723t);
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m46722s() {
        gy5 gy5Var = this.f43112e;
        if (gy5Var != null) {
            ky5 ky5Var = this.f43111d;
            ky5Var.getClass();
            ky5Var.mo46743a(gy5Var);
        }
    }

    /* JADX INFO: renamed from: t */
    public final long m46723t(long j10) {
        long j11 = this.f43114g;
        return j11 != -9223372036854775807L ? j11 : j10;
    }

    @Override // com.google.android.gms.internal.ads.gy5, com.google.android.gms.internal.ads.f06
    public final long zzc() {
        gy5 gy5Var = this.f43112e;
        String str = m93.f52494a;
        return gy5Var.zzc();
    }
}
