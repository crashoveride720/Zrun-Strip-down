package com.google.android.gms.internal.ads;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public final class dr3 implements yq3 {

    /* JADX INFO: renamed from: a */
    public final ScheduledExecutorService f46141a = Executors.newSingleThreadScheduledExecutor();

    @Override // com.google.android.gms.internal.ads.yq3
    /* JADX INFO: renamed from: a */
    public final void mo46496a(Runnable runnable, long j10) {
        this.f46141a.schedule(runnable, j10, TimeUnit.MILLISECONDS);
    }

    @Override // com.google.android.gms.internal.ads.yq3
    /* JADX INFO: renamed from: p */
    public final void mo46497p() {
    }
}
