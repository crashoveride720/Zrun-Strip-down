package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class l14 implements k14 {

    /* JADX INFO: renamed from: a */
    public final lh5 f51779a;

    /* JADX INFO: renamed from: b */
    public final a34 f51780b;

    /* JADX INFO: renamed from: c */
    public final long f51781c;

    public l14(lh5 lh5Var, a34 a34Var, vo3 vo3Var, long j10) {
        this.f51779a = lh5Var;
        this.f51780b = a34Var;
        this.f51781c = j10;
    }

    @Override // com.google.android.gms.internal.ads.k14
    /* JADX INFO: renamed from: a */
    public final boolean mo51587a(es3 es3Var) {
        if (es3Var == null || es3Var.equals(es3.m48838m0())) {
            this.f51780b.m46006b(15102);
            return false;
        }
        if (es3Var.m48842h0() == this.f51779a.m52294p()) {
            return true;
        }
        this.f51780b.m46006b(15103);
        return false;
    }

    @Override // com.google.android.gms.internal.ads.k14
    /* JADX INFO: renamed from: b */
    public final boolean mo51588b(es3 es3Var) {
        if (es3Var == null || es3Var.equals(es3.m48838m0())) {
            this.f51780b.m46006b(15104);
            return true;
        }
        if (es3Var.m48842h0() != this.f51779a.m52294p()) {
            this.f51780b.m46006b(15105);
            return true;
        }
        boolean z10 = (es3Var.m48840f0().m46648h0() * 1000) - System.currentTimeMillis() <= this.f51781c;
        if (z10) {
            this.f51780b.m46006b(15106);
        }
        return z10;
    }
}
