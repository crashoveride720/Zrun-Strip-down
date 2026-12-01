package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class n14 implements k14 {

    /* JADX INFO: renamed from: a */
    public final a34 f53080a;

    /* JADX INFO: renamed from: b */
    public final long f53081b;

    public n14(vo3 vo3Var, a34 a34Var, long j10) {
        this.f53080a = a34Var;
        this.f53081b = j10;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m53238c(es3 es3Var) {
        return C9606wl.m57474a((short) es3Var.m48841g0().m58373f0().m47966f0(), es3Var.m48841g0().m58373f0().m47967g0(), C8899dm.m48274a());
    }

    @Override // com.google.android.gms.internal.ads.k14
    /* JADX INFO: renamed from: a */
    public final boolean mo51587a(es3 es3Var) {
        if (es3Var == null || es3Var.equals(es3.m48838m0())) {
            this.f53080a.m46006b(20204);
            return false;
        }
        if (m53238c(es3Var)) {
            return true;
        }
        this.f53080a.m46006b(20206);
        return false;
    }

    @Override // com.google.android.gms.internal.ads.k14
    /* JADX INFO: renamed from: b */
    public final boolean mo51588b(es3 es3Var) {
        if (es3Var == null || es3Var.equals(es3.m48838m0())) {
            this.f53080a.m46006b(20202);
            return true;
        }
        if (!m53238c(es3Var)) {
            this.f53080a.m46006b(20205);
            return true;
        }
        boolean z10 = es3Var.m48841g0().m58375h0() - System.currentTimeMillis() <= this.f53081b;
        if (z10) {
            this.f53080a.m46006b(20203);
        }
        return z10;
    }
}
