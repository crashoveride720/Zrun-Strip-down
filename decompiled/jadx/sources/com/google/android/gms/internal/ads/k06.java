package com.google.android.gms.internal.ads;

import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public final class k06 implements gy5, fy5 {

    /* JADX INFO: renamed from: a */
    public final gy5 f51081a;

    /* JADX INFO: renamed from: b */
    public final long f51082b;

    /* JADX INFO: renamed from: c */
    public fy5 f51083c;

    public k06(gy5 gy5Var, long j10) {
        this.f51081a = gy5Var;
        this.f51082b = j10;
    }

    @Override // com.google.android.gms.internal.ads.gy5
    /* JADX INFO: renamed from: M0 */
    public final void mo46702M0() throws IOException {
        this.f51081a.mo46702M0();
    }

    @Override // com.google.android.gms.internal.ads.gy5
    /* JADX INFO: renamed from: O0 */
    public final n06 mo46703O0() {
        return this.f51081a.mo46703O0();
    }

    @Override // com.google.android.gms.internal.ads.gy5, com.google.android.gms.internal.ads.f06
    /* JADX INFO: renamed from: a */
    public final void mo46704a(long j10) {
        this.f51081a.mo46704a(j10 - this.f51082b);
    }

    @Override // com.google.android.gms.internal.ads.gy5
    /* JADX INFO: renamed from: b */
    public final void mo46705b(long j10, boolean z10) {
        this.f51081a.mo46705b(j10 - this.f51082b, false);
    }

    @Override // com.google.android.gms.internal.ads.gy5, com.google.android.gms.internal.ads.f06
    /* JADX INFO: renamed from: c */
    public final boolean mo46706c(hm5 hm5Var) {
        long j10 = hm5Var.f49353a;
        long j11 = this.f51082b;
        gm5 gm5VarM50395a = hm5Var.m50395a();
        gm5VarM50395a.m49788a(j10 - j11);
        return this.f51081a.mo46706c(gm5VarM50395a.m49791d());
    }

    @Override // com.google.android.gms.internal.ads.gy5
    /* JADX INFO: renamed from: d */
    public final void mo46707d(fy5 fy5Var, long j10) {
        this.f51083c = fy5Var;
        this.f51081a.mo46707d(this, j10 - this.f51082b);
    }

    /* JADX INFO: renamed from: e */
    public final gy5 m51577e() {
        return this.f51081a;
    }

    @Override // com.google.android.gms.internal.ads.gy5
    /* JADX INFO: renamed from: f */
    public final long mo46709f() {
        long jMo46709f = this.f51081a.mo46709f();
        if (jMo46709f == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return jMo46709f + this.f51082b;
    }

    @Override // com.google.android.gms.internal.ads.gy5
    /* JADX INFO: renamed from: h */
    public final long mo46711h(long j10) {
        long j11 = this.f51082b;
        return this.f51081a.mo46711h(j10 - j11) + j11;
    }

    @Override // com.google.android.gms.internal.ads.gy5, com.google.android.gms.internal.ads.f06
    /* JADX INFO: renamed from: i */
    public final boolean mo46712i() {
        return this.f51081a.mo46712i();
    }

    @Override // com.google.android.gms.internal.ads.gy5
    /* JADX INFO: renamed from: j */
    public final long mo46713j(long j10, qn5 qn5Var) {
        long j11 = this.f51082b;
        return this.f51081a.mo46713j(j10 - j11, qn5Var) + j11;
    }

    @Override // com.google.android.gms.internal.ads.fy5
    /* JADX INFO: renamed from: k */
    public final void mo46714k(gy5 gy5Var) {
        fy5 fy5Var = this.f51083c;
        fy5Var.getClass();
        fy5Var.mo46714k(this);
    }

    @Override // com.google.android.gms.internal.ads.gy5
    /* JADX INFO: renamed from: l */
    public final void mo46715l() {
        String str = m93.f52494a;
        this.f51081a.mo46715l();
    }

    @Override // com.google.android.gms.internal.ads.gy5
    /* JADX INFO: renamed from: m */
    public final long mo46716m(InterfaceC9248n0[] interfaceC9248n0Arr, boolean[] zArr, d06[] d06VarArr, boolean[] zArr2, long j10) {
        d06[] d06VarArr2 = new d06[d06VarArr.length];
        int i10 = 0;
        while (true) {
            d06 d06VarM51058c = null;
            if (i10 >= d06VarArr.length) {
                break;
            }
            j06 j06Var = (j06) d06VarArr[i10];
            if (j06Var != null) {
                d06VarM51058c = j06Var.m51058c();
            }
            d06VarArr2[i10] = d06VarM51058c;
            i10++;
        }
        gy5 gy5Var = this.f51081a;
        long j11 = this.f51082b;
        long jMo46716m = gy5Var.mo46716m(interfaceC9248n0Arr, zArr, d06VarArr2, zArr2, j10 - j11);
        for (int i11 = 0; i11 < d06VarArr.length; i11++) {
            d06 d06Var = d06VarArr2[i11];
            if (d06Var == null) {
                d06VarArr[i11] = null;
            } else {
                d06 d06Var2 = d06VarArr[i11];
                if (d06Var2 == null || ((j06) d06Var2).m51058c() != d06Var) {
                    d06VarArr[i11] = new j06(d06Var, j11);
                }
            }
        }
        return jMo46716m + j11;
    }

    @Override // com.google.android.gms.internal.ads.e06
    /* JADX INFO: renamed from: n */
    public final /* bridge */ /* synthetic */ void mo46717n(f06 f06Var) {
        fy5 fy5Var = this.f51083c;
        fy5Var.getClass();
        fy5Var.mo46717n(this);
    }

    @Override // com.google.android.gms.internal.ads.gy5, com.google.android.gms.internal.ads.f06
    /* JADX INFO: renamed from: p */
    public final long mo46719p() {
        long jMo46719p = this.f51081a.mo46719p();
        if (jMo46719p == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return jMo46719p + this.f51082b;
    }

    @Override // com.google.android.gms.internal.ads.gy5, com.google.android.gms.internal.ads.f06
    public final long zzc() {
        long jZzc = this.f51081a.zzc();
        if (jZzc == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return jZzc + this.f51082b;
    }
}
