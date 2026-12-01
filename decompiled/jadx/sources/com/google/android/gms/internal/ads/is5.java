package com.google.android.gms.internal.ads;

import android.os.Handler;

/* JADX INFO: loaded from: classes4.dex */
public final class is5 {

    /* JADX INFO: renamed from: a */
    public final Handler f50052a;

    /* JADX INFO: renamed from: b */
    public final js5 f50053b;

    public is5(Handler handler, js5 js5Var) {
        this.f50052a = js5Var == null ? null : handler;
        this.f50053b = js5Var;
    }

    /* JADX INFO: renamed from: A */
    public final /* synthetic */ void m50869A(ms5 ms5Var) {
        String str = m93.f52494a;
        this.f50053b.mo49357w0(ms5Var);
    }

    /* JADX INFO: renamed from: B */
    public final /* synthetic */ void m50870B(ms5 ms5Var) {
        String str = m93.f52494a;
        this.f50053b.mo49338C0(ms5Var);
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ void m50871a(int i10) {
        String str = m93.f52494a;
        this.f50053b.mo49359y0(i10);
    }

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ void m50872b(aj5 aj5Var) {
        String str = m93.f52494a;
        this.f50053b.mo49355u0(aj5Var);
    }

    /* JADX INFO: renamed from: c */
    public final void m50873c(final cj5 cj5Var) {
        Handler handler = this.f50052a;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.google.android.gms.internal.ads.hs5
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f49467a.m50887q(cj5Var);
                }
            });
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m50874d(final String str, final long j10, final long j11) {
        Handler handler = this.f50052a;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.google.android.gms.internal.ads.tr5
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f57349a.m50888r(str, j10, j11);
                }
            });
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m50875e(final lv5 lv5Var, final dj5 dj5Var) {
        Handler handler = this.f50052a;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.google.android.gms.internal.ads.xr5
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f59868a.m50889s(lv5Var, dj5Var);
                }
            });
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m50876f(final long j10) {
        Handler handler = this.f50052a;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.google.android.gms.internal.ads.yr5
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f60487a.m50890t(j10);
                }
            });
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m50877g(final int i10, final long j10, final long j11) {
        Handler handler = this.f50052a;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zr5
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f61248a.m50891u(i10, j10, j11);
                }
            });
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m50878h(final String str) {
        Handler handler = this.f50052a;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.google.android.gms.internal.ads.as5
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f42999a.m50892v(str);
                }
            });
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m50879i(final cj5 cj5Var) {
        cj5Var.m47814a();
        Handler handler = this.f50052a;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.google.android.gms.internal.ads.bs5
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f44680a.m50893w(cj5Var);
                }
            });
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m50880j(final boolean z10) {
        Handler handler = this.f50052a;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.google.android.gms.internal.ads.cs5
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f45516a.m50894x(z10);
                }
            });
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m50881k(final Exception exc) {
        Handler handler = this.f50052a;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.google.android.gms.internal.ads.ds5
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f46152a.m50895y(exc);
                }
            });
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m50882l(final Exception exc) {
        Handler handler = this.f50052a;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.google.android.gms.internal.ads.es5
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f47111a.m50896z(exc);
                }
            });
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m50883m(final ms5 ms5Var) {
        Handler handler = this.f50052a;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.google.android.gms.internal.ads.gs5
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f48554a.m50869A(ms5Var);
                }
            });
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m50884n(final ms5 ms5Var) {
        Handler handler = this.f50052a;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.google.android.gms.internal.ads.ur5
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f58059a.m50870B(ms5Var);
                }
            });
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m50885o(final int i10) {
        Handler handler = this.f50052a;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.google.android.gms.internal.ads.vr5
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f58735a.m50871a(i10);
                }
            });
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m50886p(final aj5 aj5Var) {
        Handler handler = this.f50052a;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.google.android.gms.internal.ads.wr5
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f59285a.m50872b(aj5Var);
                }
            });
        }
    }

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ void m50887q(cj5 cj5Var) {
        String str = m93.f52494a;
        this.f50053b.mo49339D0(cj5Var);
    }

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ void m50888r(String str, long j10, long j11) {
        String str2 = m93.f52494a;
        this.f50053b.mo49354t0(str, j10, j11);
    }

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ void m50889s(lv5 lv5Var, dj5 dj5Var) {
        String str = m93.f52494a;
        this.f50053b.mo49356v0(lv5Var, dj5Var);
    }

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ void m50890t(long j10) {
        String str = m93.f52494a;
        this.f50053b.mo49351X0(j10);
    }

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ void m50891u(int i10, long j10, long j11) {
        String str = m93.f52494a;
        this.f50053b.mo49360z0(i10, j10, j11);
    }

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ void m50892v(String str) {
        String str2 = m93.f52494a;
        this.f50053b.mo49353s0(str);
    }

    /* JADX INFO: renamed from: w */
    public final /* synthetic */ void m50893w(cj5 cj5Var) {
        cj5Var.m47814a();
        String str = m93.f52494a;
        this.f50053b.mo49358x0(cj5Var);
    }

    /* JADX INFO: renamed from: x */
    public final /* synthetic */ void m50894x(boolean z10) {
        String str = m93.f52494a;
        this.f50053b.mo49337C(z10);
    }

    /* JADX INFO: renamed from: y */
    public final /* synthetic */ void m50895y(Exception exc) {
        String str = m93.f52494a;
        this.f50053b.mo49336B0(exc);
    }

    /* JADX INFO: renamed from: z */
    public final /* synthetic */ void m50896z(Exception exc) {
        String str = m93.f52494a;
        this.f50053b.mo49335A0(exc);
    }
}
