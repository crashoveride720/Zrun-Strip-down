package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.SystemClock;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.q4 */
/* JADX INFO: loaded from: classes4.dex */
public final class C9365q4 {

    /* JADX INFO: renamed from: a */
    public final Handler f54793a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC9402r4 f54794b;

    public C9365q4(Handler handler, InterfaceC9402r4 interfaceC9402r4) {
        if (interfaceC9402r4 != null) {
            handler.getClass();
        } else {
            handler = null;
        }
        this.f54793a = handler;
        this.f54794b = interfaceC9402r4;
    }

    /* JADX INFO: renamed from: a */
    public final void m54559a(final cj5 cj5Var) {
        Handler handler = this.f54793a;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.google.android.gms.internal.ads.p4
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f54202a.m54570l(cj5Var);
                }
            });
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m54560b(final String str, final long j10, final long j11) {
        Handler handler = this.f54793a;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.google.android.gms.internal.ads.e4
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f46712a.m54571m(str, j10, j11);
                }
            });
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m54561c(final lv5 lv5Var, final dj5 dj5Var) {
        Handler handler = this.f54793a;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.google.android.gms.internal.ads.f4
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f47316a.m54572n(lv5Var, dj5Var);
                }
            });
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m54562d(final int i10, final long j10) {
        Handler handler = this.f54793a;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.google.android.gms.internal.ads.g4
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f48113a.m54573o(i10, j10);
                }
            });
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m54563e(final long j10, final int i10) {
        Handler handler = this.f54793a;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.google.android.gms.internal.ads.h4
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f49081a.m54574p(j10, i10);
                }
            });
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m54564f(final df0 df0Var) {
        Handler handler = this.f54793a;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.google.android.gms.internal.ads.i4
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f49741a.m54575q(df0Var);
                }
            });
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m54565g(final Object obj) {
        Handler handler = this.f54793a;
        if (handler != null) {
            final long jElapsedRealtime = SystemClock.elapsedRealtime();
            handler.post(new Runnable() { // from class: com.google.android.gms.internal.ads.j4
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f50615a.m54576r(obj, jElapsedRealtime);
                }
            });
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m54566h(final String str) {
        Handler handler = this.f54793a;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.google.android.gms.internal.ads.k4
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f51122a.m54577s(str);
                }
            });
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m54567i(final cj5 cj5Var) {
        cj5Var.m47814a();
        Handler handler = this.f54793a;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.google.android.gms.internal.ads.m4
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f52417a.m54578t(cj5Var);
                }
            });
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m54568j(final Exception exc) {
        Handler handler = this.f54793a;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.google.android.gms.internal.ads.n4
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f53102a.m54579u(exc);
                }
            });
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m54569k(final aj5 aj5Var) {
        Handler handler = this.f54793a;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.google.android.gms.internal.ads.o4
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f53655a.m54580v(aj5Var);
                }
            });
        }
    }

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ void m54570l(cj5 cj5Var) {
        String str = m93.f52494a;
        this.f54794b.mo49345M(cj5Var);
    }

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ void m54571m(String str, long j10, long j11) {
        String str2 = m93.f52494a;
        this.f54794b.mo49349Q(str, j10, j11);
    }

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ void m54572n(lv5 lv5Var, dj5 dj5Var) {
        String str = m93.f52494a;
        this.f54794b.mo49347O(lv5Var, dj5Var);
    }

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ void m54573o(int i10, long j10) {
        String str = m93.f52494a;
        this.f54794b.mo49346N(i10, j10);
    }

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ void m54574p(long j10, int i10) {
        String str = m93.f52494a;
        this.f54794b.mo49348P(j10, i10);
    }

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ void m54575q(df0 df0Var) {
        String str = m93.f52494a;
        this.f54794b.mo49350R(df0Var);
    }

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ void m54576r(Object obj, long j10) {
        String str = m93.f52494a;
        this.f54794b.mo49343K(obj, j10);
    }

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ void m54577s(String str) {
        String str2 = m93.f52494a;
        this.f54794b.mo49340H(str);
    }

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ void m54578t(cj5 cj5Var) {
        cj5Var.m47814a();
        String str = m93.f52494a;
        this.f54794b.mo49344L(cj5Var);
    }

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ void m54579u(Exception exc) {
        String str = m93.f52494a;
        this.f54794b.mo49342J(exc);
    }

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ void m54580v(aj5 aj5Var) {
        String str = m93.f52494a;
        this.f54794b.mo49341I(aj5Var);
    }
}
