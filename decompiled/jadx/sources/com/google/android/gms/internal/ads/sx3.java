package com.google.android.gms.internal.ads;

import java.util.Objects;
import p518og.InterfaceFutureC16850n;
import p614rp.C18227h;

/* JADX INFO: loaded from: classes4.dex */
public final class sx3 {

    /* JADX INFO: renamed from: a */
    public final k14 f56684a;

    /* JADX INFO: renamed from: b */
    public final mz3 f56685b;

    /* JADX INFO: renamed from: c */
    public final h04 f56686c;

    /* JADX INFO: renamed from: d */
    public final a34 f56687d;

    /* JADX INFO: renamed from: e */
    public final yq3 f56688e;

    /* JADX INFO: renamed from: f */
    public final boolean f56689f;

    /* JADX INFO: renamed from: g */
    public final long f56690g;

    /* JADX INFO: renamed from: h */
    public final long f56691h;

    public sx3(k14 k14Var, mz3 mz3Var, h04 h04Var, a34 a34Var, yq3 yq3Var, boolean z10, long j10, long j11) {
        this.f56684a = k14Var;
        this.f56685b = mz3Var;
        this.f56686c = h04Var;
        this.f56687d = a34Var;
        this.f56688e = yq3Var;
        this.f56689f = z10;
        this.f56690g = j10;
        this.f56691h = j11;
    }

    /* JADX INFO: renamed from: a */
    public final void m55910a(long j10) {
        if (j10 > 0) {
            this.f56688e.mo46496a(new Runnable() { // from class: com.google.android.gms.internal.ads.qx3
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f55248a.m55911b();
                }
            }, j10);
        } else {
            m55911b();
        }
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceFutureC16850n m55911b() {
        ze4 ze4Var = (ze4) jf4.m51324g(ze4.m58686C(this.f56686c.mo50140p()), Throwable.class, new x54() { // from class: com.google.android.gms.internal.ads.hx3
            @Override // com.google.android.gms.internal.ads.x54
            public final /* synthetic */ Object apply(Object obj) {
                return null;
            }
        }, ag4.m46226a());
        final k14 k14Var = this.f56684a;
        Objects.requireNonNull(k14Var);
        return (ze4) jf4.m51327j((ze4) jf4.m51328k(ze4Var, new x54() { // from class: com.google.android.gms.internal.ads.gx3
            @Override // com.google.android.gms.internal.ads.x54
            public final /* synthetic */ Object apply(Object obj) {
                return new Boolean(k14Var.mo51588b((es3) obj));
            }
        }, ag4.m46226a()), new pe4() { // from class: com.google.android.gms.internal.ads.ix3
            @Override // com.google.android.gms.internal.ads.pe4
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceFutureC16850n mo46697a(Object obj) {
                return this.f50122a.m55912c((Boolean) obj);
            }
        }, ag4.m46226a());
    }

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceFutureC16850n m55912c(Boolean bool) {
        if (bool.booleanValue()) {
            return m55917h(0);
        }
        this.f56687d.m46006b(1003);
        return jf4.m51318a(rx3.RESULT_NOOP_LOCAL_PROGRAM_STILL_VALID);
    }

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ cs3 m55913d(cs3 cs3Var) {
        int iM47925n0 = cs3Var.m47925n0() - 1;
        if (iM47925n0 == 1 || iM47925n0 == 2) {
            return cs3Var;
        }
        if (iM47925n0 == 3) {
            a34 a34Var = this.f56687d;
            int iM47925n1 = cs3Var.m47925n0() - 1;
            StringBuilder sb2 = new StringBuilder(String.valueOf(iM47925n1).length());
            sb2.append(iM47925n1);
            a34Var.m46007c(1004, sb2.toString());
            throw new fx3(cs3Var.m47925n0() - 1);
        }
        a34 a34Var2 = this.f56687d;
        if (iM47925n0 != 12) {
            int iM47925n2 = cs3Var.m47925n0() - 1;
            StringBuilder sb3 = new StringBuilder(String.valueOf(iM47925n2).length());
            sb3.append(iM47925n2);
            a34Var2.m46007c(1005, sb3.toString());
            throw new ex3(cs3Var.m47925n0() - 1);
        }
        int iM47925n3 = cs3Var.m47925n0() - 1;
        StringBuilder sb4 = new StringBuilder(String.valueOf(iM47925n3).length());
        sb4.append(iM47925n3);
        a34Var2.m46007c(1005, sb4.toString());
        throw new dx3(cs3Var.m47925n0() - 1);
    }

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceFutureC16850n m55914e(cs3 cs3Var) {
        if (cs3Var.m47925n0() == 2) {
            return this.f56686c.mo50138b(cs3Var.m47919f0(), cs3Var.m47920g0().m47695e());
        }
        if (cs3Var.m47925n0() == 3) {
            return this.f56686c.mo50137a(cs3Var.m47919f0(), cs3Var.m47921h0().m47695e(), cs3Var.m47920g0().m47695e());
        }
        C18227h.m88594a("Unreachable");
        return null;
    }

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ rx3 m55915f(final int i10, dx3 dx3Var) {
        if (this.f56689f && i10 < this.f56690g) {
            this.f56688e.mo46496a(new Runnable() { // from class: com.google.android.gms.internal.ads.px3
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f54696a.m55916g(i10);
                }
            }, this.f56691h * ((long) Math.pow(2.0d, i10)));
        }
        return rx3.RESULT_FAILURE_FETCHER_HTTP_RUNTIME_EXCEPTION;
    }

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ void m55916g(int i10) {
        m55917h(i10 + 1);
    }

    /* JADX INFO: renamed from: h */
    public final InterfaceFutureC16850n m55917h(final int i10) {
        ze4 ze4Var = (ze4) jf4.m51324g((ze4) jf4.m51324g((ze4) jf4.m51324g((ze4) jf4.m51328k((ze4) jf4.m51327j((ze4) jf4.m51328k(ze4.m58686C(this.f56685b.mo47456k()), new x54() { // from class: com.google.android.gms.internal.ads.jx3
            @Override // com.google.android.gms.internal.ads.x54
            public final /* synthetic */ Object apply(Object obj) {
                cs3 cs3Var = (cs3) obj;
                this.f51026a.m55913d(cs3Var);
                return cs3Var;
            }
        }, ag4.m46226a()), new pe4() { // from class: com.google.android.gms.internal.ads.kx3
            @Override // com.google.android.gms.internal.ads.pe4
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceFutureC16850n mo46697a(Object obj) {
                return this.f51720a.m55914e((cs3) obj);
            }
        }, ag4.m46226a()), new x54() { // from class: com.google.android.gms.internal.ads.lx3
            @Override // com.google.android.gms.internal.ads.x54
            public final /* synthetic */ Object apply(Object obj) {
                return rx3.RESULT_UPDATED;
            }
        }, ag4.m46226a()), ex3.class, new x54() { // from class: com.google.android.gms.internal.ads.mx3
            @Override // com.google.android.gms.internal.ads.x54
            public final /* synthetic */ Object apply(Object obj) {
                return rx3.RESULT_FAILURE_INVALID_RESPONSE;
            }
        }, ag4.m46226a()), fx3.class, new x54() { // from class: com.google.android.gms.internal.ads.nx3
            @Override // com.google.android.gms.internal.ads.x54
            public final /* synthetic */ Object apply(Object obj) {
                return rx3.RESULT_NOOP_NO_NEW_PROGRAM;
            }
        }, ag4.m46226a()), dx3.class, new x54() { // from class: com.google.android.gms.internal.ads.ox3
            @Override // com.google.android.gms.internal.ads.x54
            public final /* synthetic */ Object apply(Object obj) {
                return this.f54107a.m55915f(i10, (dx3) obj);
            }
        }, ag4.m46226a());
        this.f56687d.m46009e(1002, ze4Var);
        return ze4Var;
    }
}
