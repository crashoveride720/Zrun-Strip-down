package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.client.zze;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import p680vd.C19327a0;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class ed1 implements re1, km1, yj1, hf1, InterfaceC9356pw {

    /* JADX INFO: renamed from: a */
    public final jf1 f46885a;

    /* JADX INFO: renamed from: b */
    public final mh1 f46886b;

    /* JADX INFO: renamed from: c */
    public final z43 f46887c;

    /* JADX INFO: renamed from: d */
    public final ScheduledExecutorService f46888d;

    /* JADX INFO: renamed from: e */
    public final Executor f46889e;

    /* JADX INFO: renamed from: g */
    public ScheduledFuture f46891g;

    /* JADX INFO: renamed from: i */
    public final String f46893i;

    /* JADX INFO: renamed from: f */
    public final gg4 f46890f = gg4.m49718C();

    /* JADX INFO: renamed from: h */
    public final AtomicBoolean f46892h = new AtomicBoolean();

    public ed1(jf1 jf1Var, z43 z43Var, ScheduledExecutorService scheduledExecutorService, Executor executor, String str, mh1 mh1Var) {
        this.f46885a = jf1Var;
        this.f46887c = z43Var;
        this.f46888d = scheduledExecutorService;
        this.f46889e = executor;
        this.f46893i = str;
        this.f46886b = mh1Var;
    }

    /* JADX INFO: renamed from: j */
    private final boolean m48663j() {
        return this.f46893i.equals("com.google.ads.mediation.admob.AdMobAdapter");
    }

    @Override // com.google.android.gms.internal.ads.yj1
    /* JADX INFO: renamed from: E */
    public final synchronized void mo48664E() {
        if (this.f46887c.f60749e == 4) {
            this.f46885a.m51305k();
            return;
        }
        gg4 gg4Var = this.f46890f;
        if (gg4Var.isDone()) {
            return;
        }
        ScheduledFuture scheduledFuture = this.f46891g;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
        }
        gg4Var.mo49719k(Boolean.TRUE);
    }

    @Override // com.google.android.gms.internal.ads.re1
    /* JADX INFO: renamed from: G0 */
    public final void mo47614G0() {
    }

    @Override // com.google.android.gms.internal.ads.re1
    /* JADX INFO: renamed from: H */
    public final void mo47615H(mm0 mm0Var, String str, String str2) {
    }

    @Override // com.google.android.gms.internal.ads.km1
    /* JADX INFO: renamed from: H0 */
    public final void mo48665H0() {
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9356pw
    /* JADX INFO: renamed from: V */
    public final void mo46348V(C9318ow c9318ow) {
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f44111rd)).booleanValue() && m48663j() && c9318ow.f54092j && this.f46892h.compareAndSet(false, true) && this.f46887c.f60749e != 3) {
            C21183m1.m98902k("Full screen 1px impression occurred");
            this.f46885a.m51305k();
        }
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ void m48666a() {
        synchronized (this) {
            try {
                gg4 gg4Var = this.f46890f;
                if (gg4Var.isDone()) {
                    return;
                }
                gg4Var.mo49719k(Boolean.TRUE);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.km1
    /* JADX INFO: renamed from: e */
    public final void mo48667e() {
        z43 z43Var = this.f46887c;
        int i10 = z43Var.f60749e;
        if (i10 == 3) {
            return;
        }
        if (i10 == 4) {
            this.f46886b.m52832k();
            return;
        }
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f44064p2)).booleanValue() && z43Var.f60739Y == 2) {
            int i11 = z43Var.f60773q;
            if (i11 == 0) {
                this.f46885a.m51305k();
            } else {
                jf4.m51336s(this.f46890f, new cd1(this), this.f46889e);
                this.f46891g = this.f46888d.schedule(new Runnable() { // from class: com.google.android.gms.internal.ads.dd1
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        this.f45896a.m48666a();
                    }
                }, i11, TimeUnit.MILLISECONDS);
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ jf1 m48668g() {
        return this.f46885a;
    }

    @Override // com.google.android.gms.internal.ads.hf1
    /* JADX INFO: renamed from: h */
    public final synchronized void mo47624h(zze zzeVar) {
        try {
            gg4 gg4Var = this.f46890f;
            if (gg4Var.isDone()) {
                return;
            }
            ScheduledFuture scheduledFuture = this.f46891g;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(true);
            }
            gg4Var.mo49720l(new Exception());
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.google.android.gms.internal.ads.re1
    /* JADX INFO: renamed from: i */
    public final void mo47625i() {
    }

    @Override // com.google.android.gms.internal.ads.re1
    /* JADX INFO: renamed from: k */
    public final void mo47627k() {
    }

    @Override // com.google.android.gms.internal.ads.yj1
    /* JADX INFO: renamed from: n */
    public final void mo48669n() {
    }

    @Override // com.google.android.gms.internal.ads.re1
    /* JADX INFO: renamed from: o */
    public final void mo47629o() {
        z43 z43Var = this.f46887c;
        if (z43Var.f60749e == 3) {
            return;
        }
        int i10 = z43Var.f60739Y;
        if (i10 == 0 || i10 == 1) {
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f44111rd)).booleanValue() && m48663j()) {
                return;
            }
            this.f46885a.m51305k();
        }
    }

    @Override // com.google.android.gms.internal.ads.re1
    /* JADX INFO: renamed from: t */
    public final void mo47631t() {
    }
}
