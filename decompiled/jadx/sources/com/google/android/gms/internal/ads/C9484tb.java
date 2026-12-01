package com.google.android.gms.internal.ads;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.tb */
/* JADX INFO: loaded from: classes4.dex */
public final class C9484tb implements InterfaceC9297ob {

    /* JADX INFO: renamed from: a */
    public final rq2 f56915a;

    /* JADX INFO: renamed from: b */
    public final int f56916b;

    /* JADX INFO: renamed from: c */
    public final int f56917c;

    /* JADX INFO: renamed from: d */
    public int f56918d;

    /* JADX INFO: renamed from: e */
    public int f56919e;

    public C9484tb(on3 on3Var) {
        rq2 rq2Var = on3Var.f53983b;
        this.f56915a = rq2Var;
        rq2Var.m55238G(12);
        this.f56917c = rq2Var.m55264h() & 255;
        this.f56916b = rq2Var.m55264h();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9297ob
    /* JADX INFO: renamed from: k */
    public final int mo53780k() {
        return this.f56916b;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9297ob
    /* JADX INFO: renamed from: p */
    public final int mo53781p() {
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9297ob
    public final int zzc() {
        int i10 = this.f56917c;
        if (i10 == 8) {
            return this.f56915a.m55249R();
        }
        if (i10 == 16) {
            return this.f56915a.m55250S();
        }
        int i11 = this.f56918d;
        this.f56918d = i11 + 1;
        if (i11 % 2 != 0) {
            return this.f56919e & 15;
        }
        int iM55249R = this.f56915a.m55249R();
        this.f56919e = iM55249R;
        return (iM55249R & 240) >> 4;
    }
}
