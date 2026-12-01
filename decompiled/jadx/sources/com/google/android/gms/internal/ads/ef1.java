package com.google.android.gms.internal.ads;

import ae.C0195o;
import com.google.android.gms.ads.internal.client.zze;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import p680vd.C19327a0;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class ef1 extends vk1 implements ve1 {

    /* JADX INFO: renamed from: b */
    public final ScheduledExecutorService f46930b;

    /* JADX INFO: renamed from: c */
    public ScheduledFuture f46931c;

    /* JADX INFO: renamed from: d */
    public boolean f46932d;

    public ef1(af1 af1Var, Set set, Executor executor, ScheduledExecutorService scheduledExecutorService) {
        super(set);
        this.f46932d = false;
        this.f46930b = scheduledExecutorService;
        super.m56994E0(af1Var, executor);
    }

    /* JADX INFO: renamed from: G0 */
    public final /* synthetic */ void m48720G0() {
        synchronized (this) {
            int i10 = C21183m1.f102850b;
            C0195o.m904c("Timeout waiting for show call succeed to be called.");
            mo46216O(new xp1("Timeout for show call succeed."));
            this.f46932d = true;
        }
    }

    @Override // com.google.android.gms.internal.ads.ve1
    /* JADX INFO: renamed from: O */
    public final void mo46216O(final xp1 xp1Var) {
        if (this.f46932d) {
            return;
        }
        ScheduledFuture scheduledFuture = this.f46931c;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
        }
        m56996O0(new tk1() { // from class: com.google.android.gms.internal.ads.bf1
            @Override // com.google.android.gms.internal.ads.tk1
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46264a(Object obj) {
                ((ve1) obj).mo46216O(xp1Var);
            }
        });
    }

    /* JADX INFO: renamed from: R0 */
    public final void m48721R0() {
        this.f46931c = this.f46930b.schedule(new Runnable() { // from class: com.google.android.gms.internal.ads.cf1
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f45284a.m48720G0();
            }
        }, ((Integer) C19327a0.m93451c().m58502d(b40.f44218xc)).intValue(), TimeUnit.MILLISECONDS);
    }

    @Override // com.google.android.gms.internal.ads.ve1
    /* JADX INFO: renamed from: Z */
    public final void mo46217Z(final zze zzeVar) {
        m56996O0(new tk1() { // from class: com.google.android.gms.internal.ads.df1
            @Override // com.google.android.gms.internal.ads.tk1
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46264a(Object obj) {
                ((ve1) obj).mo46217Z(zzeVar);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.ve1
    /* JADX INFO: renamed from: i */
    public final void mo46218i() {
        m56996O0(new tk1() { // from class: com.google.android.gms.internal.ads.we1
            @Override // com.google.android.gms.internal.ads.tk1
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46264a(Object obj) {
                ((ve1) obj).mo46218i();
            }
        });
    }

    /* JADX INFO: renamed from: k */
    public final synchronized void m48722k() {
        ScheduledFuture scheduledFuture = this.f46931c;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
        }
    }
}
