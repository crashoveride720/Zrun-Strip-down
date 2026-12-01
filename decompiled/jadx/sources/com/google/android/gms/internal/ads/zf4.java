package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public final class zf4 extends vf4 implements uf4 {

    /* JADX INFO: renamed from: b */
    public final ScheduledExecutorService f61053b;

    public zf4(ScheduledExecutorService scheduledExecutorService) {
        super(scheduledExecutorService);
        scheduledExecutorService.getClass();
        this.f61053b = scheduledExecutorService;
    }

    @Override // com.google.android.gms.internal.ads.uf4, java.util.concurrent.ScheduledExecutorService
    /* JADX INFO: renamed from: C */
    public final sf4 schedule(Runnable runnable, long j10, TimeUnit timeUnit) {
        ScheduledExecutorService scheduledExecutorService = this.f61053b;
        mg4 mg4VarM52787D = mg4.m52787D(runnable, null);
        return new xf4(mg4VarM52787D, scheduledExecutorService.schedule(mg4VarM52787D, j10, timeUnit));
    }

    @Override // com.google.android.gms.internal.ads.uf4, java.util.concurrent.ScheduledExecutorService
    /* JADX INFO: renamed from: U */
    public final sf4 scheduleWithFixedDelay(Runnable runnable, long j10, long j11, TimeUnit timeUnit) {
        yf4 yf4Var = new yf4(runnable);
        return new xf4(yf4Var, this.f61053b.scheduleWithFixedDelay(yf4Var, j10, j11, timeUnit));
    }

    @Override // com.google.android.gms.internal.ads.uf4, java.util.concurrent.ScheduledExecutorService
    /* JADX INFO: renamed from: U0 */
    public final sf4 schedule(Callable callable, long j10, TimeUnit timeUnit) {
        mg4 mg4Var = new mg4(callable);
        return new xf4(mg4Var, this.f61053b.schedule(mg4Var, j10, timeUnit));
    }

    @Override // com.google.android.gms.internal.ads.uf4, java.util.concurrent.ScheduledExecutorService
    /* JADX INFO: renamed from: b0 */
    public final sf4 scheduleAtFixedRate(Runnable runnable, long j10, long j11, TimeUnit timeUnit) {
        yf4 yf4Var = new yf4(runnable);
        return new xf4(yf4Var, this.f61053b.scheduleAtFixedRate(yf4Var, j10, j11, timeUnit));
    }
}
