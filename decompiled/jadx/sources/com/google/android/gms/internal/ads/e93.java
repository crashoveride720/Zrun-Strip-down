package com.google.android.gms.internal.ads;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes4.dex */
public final class e93 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f46840a;

    public e93(bi5 bi5Var) {
        this.f46840a = bi5Var;
    }

    /* JADX INFO: renamed from: a */
    public static e93 m48637a(bi5 bi5Var) {
        return new e93(bi5Var);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        ThreadFactory threadFactory = (ThreadFactory) this.f46840a.mo45900p();
        sm3.m55744a();
        ScheduledExecutorService scheduledExecutorServiceUnconfigurableScheduledExecutorService = Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1, threadFactory));
        ai5.m46273b(scheduledExecutorServiceUnconfigurableScheduledExecutorService);
        return scheduledExecutorServiceUnconfigurableScheduledExecutorService;
    }
}
