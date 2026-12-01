package com.google.android.gms.internal.ads;

import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public final class j06 implements d06 {

    /* JADX INFO: renamed from: a */
    public final d06 f50464a;

    /* JADX INFO: renamed from: b */
    public final long f50465b;

    public j06(d06 d06Var, long j10) {
        this.f50464a = d06Var;
        this.f50465b = j10;
    }

    @Override // com.google.android.gms.internal.ads.d06
    /* JADX INFO: renamed from: a */
    public final int mo47418a(long j10) {
        return this.f50464a.mo47418a(j10 - this.f50465b);
    }

    @Override // com.google.android.gms.internal.ads.d06
    /* JADX INFO: renamed from: b */
    public final int mo47419b(dm5 dm5Var, wi5 wi5Var, int i10) {
        int iMo47419b = this.f50464a.mo47419b(dm5Var, wi5Var, i10);
        if (iMo47419b != -4) {
            return iMo47419b;
        }
        wi5Var.f59111e += this.f50465b;
        return -4;
    }

    /* JADX INFO: renamed from: c */
    public final d06 m51058c() {
        return this.f50464a;
    }

    @Override // com.google.android.gms.internal.ads.d06
    /* JADX INFO: renamed from: e */
    public final int mo47422e() {
        return this.f50464a.mo47422e();
    }

    @Override // com.google.android.gms.internal.ads.d06
    /* JADX INFO: renamed from: j */
    public final void mo47424j() throws IOException {
        this.f50464a.mo47424j();
    }

    @Override // com.google.android.gms.internal.ads.d06
    public final boolean zzc() {
        return this.f50464a.zzc();
    }
}
