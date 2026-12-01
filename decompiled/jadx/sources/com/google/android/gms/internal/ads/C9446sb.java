package com.google.android.gms.internal.ads;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.sb */
/* JADX INFO: loaded from: classes4.dex */
public final class C9446sb implements InterfaceC9297ob {

    /* JADX INFO: renamed from: a */
    public final int f56323a;

    /* JADX INFO: renamed from: b */
    public final int f56324b;

    /* JADX INFO: renamed from: c */
    public final rq2 f56325c;

    public C9446sb(on3 on3Var, lv5 lv5Var) {
        rq2 rq2Var = on3Var.f53983b;
        this.f56325c = rq2Var;
        rq2Var.m55238G(12);
        int iM55264h = rq2Var.m55264h();
        if ("audio/raw".equals(lv5Var.f52281p)) {
            int iM52714i = m93.m52714i(lv5Var.f52259L) * lv5Var.f52256I;
            if (iM55264h % iM52714i != 0) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(iM52714i).length() + 66 + String.valueOf(iM55264h).length());
                sb2.append("Audio sample size mismatch. stsd sample size: ");
                sb2.append(iM52714i);
                sb2.append(", stsz sample size: ");
                sb2.append(iM55264h);
                t82.m56035c("BoxParsers", sb2.toString());
                iM55264h = iM52714i;
            }
        }
        this.f56323a = iM55264h == 0 ? -1 : iM55264h;
        this.f56324b = rq2Var.m55264h();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9297ob
    /* JADX INFO: renamed from: k */
    public final int mo53780k() {
        return this.f56324b;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9297ob
    /* JADX INFO: renamed from: p */
    public final int mo53781p() {
        return this.f56323a;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9297ob
    public final int zzc() {
        int i10 = this.f56323a;
        return i10 == -1 ? this.f56325c.m55264h() : i10;
    }
}
