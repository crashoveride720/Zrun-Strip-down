package com.google.android.gms.internal.ads;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public class vf4 extends de4 {

    /* JADX INFO: renamed from: a */
    public final ExecutorService f58455a;

    public vf4(ExecutorService executorService) {
        executorService.getClass();
        this.f58455a = executorService;
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean awaitTermination(long j10, TimeUnit timeUnit) throws InterruptedException {
        return this.f58455a.awaitTermination(j10, timeUnit);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f58455a.execute(runnable);
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean isShutdown() {
        return this.f58455a.isShutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean isTerminated() {
        return this.f58455a.isTerminated();
    }

    @Override // java.util.concurrent.ExecutorService
    public final void shutdown() {
        this.f58455a.shutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public final List shutdownNow() {
        return this.f58455a.shutdownNow();
    }

    public final String toString() {
        ExecutorService executorService = this.f58455a;
        String string = super.toString();
        String strValueOf = String.valueOf(executorService);
        StringBuilder sb2 = new StringBuilder(String.valueOf(string).length() + 1 + strValueOf.length() + 1);
        sb2.append(string);
        sb2.append("[");
        sb2.append(strValueOf);
        sb2.append("]");
        return sb2.toString();
    }
}
