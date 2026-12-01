package com.google.android.gms.internal.ads;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p518og.InterfaceFutureC16850n;

/* JADX INFO: loaded from: classes4.dex */
public final class af4 extends ze4 {

    /* JADX INFO: renamed from: h */
    public final InterfaceFutureC16850n f42732h;

    public af4(InterfaceFutureC16850n interfaceFutureC16850n) {
        interfaceFutureC16850n.getClass();
        this.f42732h = interfaceFutureC16850n;
    }

    @Override // com.google.android.gms.internal.ads.td4, java.util.concurrent.Future
    public final boolean cancel(boolean z10) {
        return this.f42732h.cancel(z10);
    }

    @Override // com.google.android.gms.internal.ads.td4, p518og.InterfaceFutureC16850n
    /* JADX INFO: renamed from: e */
    public final void mo245e(Runnable runnable, Executor executor) {
        this.f42732h.mo245e(runnable, executor);
    }

    @Override // com.google.android.gms.internal.ads.td4, java.util.concurrent.Future
    public final Object get() throws ExecutionException, InterruptedException {
        return this.f42732h.get();
    }

    @Override // com.google.android.gms.internal.ads.td4, java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f42732h.isCancelled();
    }

    @Override // com.google.android.gms.internal.ads.td4, java.util.concurrent.Future
    public final boolean isDone() {
        return this.f42732h.isDone();
    }

    @Override // com.google.android.gms.internal.ads.td4
    public final String toString() {
        return this.f42732h.toString();
    }

    @Override // com.google.android.gms.internal.ads.td4, java.util.concurrent.Future
    public final Object get(long j10, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        return this.f42732h.get(j10, timeUnit);
    }
}
