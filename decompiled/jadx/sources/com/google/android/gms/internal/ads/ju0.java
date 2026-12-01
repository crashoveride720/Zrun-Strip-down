package com.google.android.gms.internal.ads;

import p614rp.C18246q0;

/* JADX INFO: loaded from: classes4.dex */
public final class ju0 implements fm5 {

    /* JADX INFO: renamed from: a */
    public final C8951f1 f50986a = new C8951f1(true, 65536, 0);

    /* JADX INFO: renamed from: b */
    public long f50987b = 15000000;

    /* JADX INFO: renamed from: c */
    public long f50988c = 30000000;

    /* JADX INFO: renamed from: d */
    public long f50989d = 2500000;

    /* JADX INFO: renamed from: e */
    public long f50990e = 5000000;

    /* JADX INFO: renamed from: f */
    public int f50991f;

    /* JADX INFO: renamed from: g */
    public boolean f50992g;

    public ju0(int i10, int i11, long j10, long j11) {
    }

    @Override // com.google.android.gms.internal.ads.fm5
    /* JADX INFO: renamed from: a */
    public final void mo49377a(oq5 oq5Var) {
        m51482o(false);
    }

    @Override // com.google.android.gms.internal.ads.fm5
    /* JADX INFO: renamed from: b */
    public final long mo49378b(oq5 oq5Var) {
        return 0L;
    }

    @Override // com.google.android.gms.internal.ads.fm5
    /* JADX INFO: renamed from: c */
    public final InterfaceC9659y0 mo49379c(oq5 oq5Var) {
        return this.f50986a;
    }

    @Override // com.google.android.gms.internal.ads.fm5
    /* JADX INFO: renamed from: d */
    public final void mo49380d(em5 em5Var, n06 n06Var, InterfaceC9248n0[] interfaceC9248n0Arr) {
        int i10;
        this.f50991f = 0;
        for (InterfaceC9248n0 interfaceC9248n0 : interfaceC9248n0Arr) {
            if (interfaceC9248n0 != null) {
                int i11 = this.f50991f;
                int i12 = interfaceC9248n0.mo50510k().f60525c;
                if (i12 == 0) {
                    i10 = 144310272;
                } else if (i12 == 1) {
                    i10 = 13107200;
                } else if (i12 != 2) {
                    i10 = 131072;
                    if (i12 != 3 && i12 != 5 && i12 != 6) {
                        C18246q0.m88765a();
                        return;
                    }
                } else {
                    i10 = 131072000;
                }
                this.f50991f = i11 + i10;
            }
        }
        this.f50986a.m49012d(this.f50991f);
    }

    @Override // com.google.android.gms.internal.ads.fm5
    /* JADX INFO: renamed from: e */
    public final boolean mo49381e(oq5 oq5Var) {
        return false;
    }

    @Override // com.google.android.gms.internal.ads.fm5
    /* JADX INFO: renamed from: f */
    public final void mo49382f(oq5 oq5Var) {
        m51482o(true);
    }

    @Override // com.google.android.gms.internal.ads.fm5
    /* JADX INFO: renamed from: h */
    public final void mo49384h(oq5 oq5Var) {
        m51482o(true);
    }

    @Override // com.google.android.gms.internal.ads.fm5
    /* JADX INFO: renamed from: i */
    public final boolean mo49385i(em5 em5Var) {
        long j10 = em5Var.f47033g ? this.f50990e : this.f50989d;
        return j10 <= 0 || em5Var.f47031e >= j10;
    }

    @Override // com.google.android.gms.internal.ads.fm5
    /* JADX INFO: renamed from: j */
    public final boolean mo49386j(em5 em5Var) {
        char c10;
        long j10 = em5Var.f47031e;
        boolean z10 = true;
        if (j10 > this.f50988c) {
            c10 = 0;
        } else {
            c10 = j10 < this.f50987b ? (char) 2 : (char) 1;
        }
        int iM49013e = this.f50986a.m49013e();
        int i10 = this.f50991f;
        if (c10 != 2 && (c10 != 1 || !this.f50992g || iM49013e >= i10)) {
            z10 = false;
        }
        this.f50992g = z10;
        return z10;
    }

    /* JADX INFO: renamed from: k */
    public final synchronized void m51478k(int i10) {
        this.f50987b = ((long) i10) * 1000;
    }

    /* JADX INFO: renamed from: l */
    public final synchronized void m51479l(int i10) {
        this.f50988c = ((long) i10) * 1000;
    }

    /* JADX INFO: renamed from: m */
    public final synchronized void m51480m(int i10) {
        this.f50989d = ((long) i10) * 1000;
    }

    /* JADX INFO: renamed from: n */
    public final synchronized void m51481n(int i10) {
        this.f50990e = ((long) i10) * 1000;
    }

    /* JADX INFO: renamed from: o */
    public final void m51482o(boolean z10) {
        this.f50991f = 0;
        this.f50992g = false;
        if (z10) {
            this.f50986a.m49011c();
        }
    }
}
