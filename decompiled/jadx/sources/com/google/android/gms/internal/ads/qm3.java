package com.google.android.gms.internal.ads;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public final class qm3 implements pm3 {
    public /* synthetic */ qm3(byte[] bArr) {
    }

    @Override // com.google.android.gms.internal.ads.pm3
    /* JADX INFO: renamed from: a */
    public final ExecutorService mo54327a(int i10) {
        return Executors.unconfigurableExecutorService(Executors.newCachedThreadPool(new rm3(null)));
    }

    @Override // com.google.android.gms.internal.ads.pm3
    /* JADX INFO: renamed from: b */
    public final ExecutorService mo54328b(ThreadFactory threadFactory, int i10) {
        return mo54330d(1, threadFactory, 1);
    }

    @Override // com.google.android.gms.internal.ads.pm3
    /* JADX INFO: renamed from: c */
    public final ExecutorService mo54329c(int i10) {
        return mo54330d(1, new rm3(null), 2);
    }

    @Override // com.google.android.gms.internal.ads.pm3
    /* JADX INFO: renamed from: d */
    public final ExecutorService mo54330d(int i10, ThreadFactory threadFactory, int i11) {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(i10, i10, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), threadFactory);
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        return Executors.unconfigurableExecutorService(threadPoolExecutor);
    }
}
