package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public final class ke3 {

    /* JADX INFO: renamed from: a */
    public final zd3 f51352a;

    /* JADX INFO: renamed from: b */
    public final AtomicBoolean f51353b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c */
    public volatile ScheduledFuture f51354c;

    /* JADX INFO: renamed from: d */
    public final of3 f51355d;

    public ke3(final zd3 zd3Var, ScheduledExecutorService scheduledExecutorService, long j10, final of3 of3Var) {
        this.f51355d = of3Var;
        this.f51352a = zd3Var;
        if (j10 > 0) {
            this.f51354c = scheduledExecutorService.schedule(new Runnable() { // from class: com.google.android.gms.internal.ads.je3
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f50764a.m51787b(zd3Var, of3Var);
                }
            }, j10, TimeUnit.MILLISECONDS);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m51786a() {
        if (this.f51353b.compareAndSet(false, true)) {
            if (this.f51354c != null) {
                this.f51354c.cancel(false);
            }
            this.f51352a.m58638d(this.f51355d, false);
        }
    }

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ void m51787b(zd3 zd3Var, of3 of3Var) {
        if (this.f51353b.compareAndSet(false, true)) {
            zd3Var.m58638d(of3Var, true);
        }
    }
}
