package com.google.android.gms.internal.ads;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p518og.InterfaceFutureC16850n;
import p657ud.C19070s;

/* JADX INFO: loaded from: classes4.dex */
public class qq0 implements InterfaceFutureC16850n {

    /* JADX INFO: renamed from: a */
    public final gg4 f55105a = gg4.m49718C();

    /* JADX INFO: renamed from: b */
    public static final boolean m54790b(boolean z10) {
        if (!z10) {
            C19070s.m92446l().m57512m(new IllegalStateException("Provided SettableFuture with multiple values."), "SettableFuture");
        }
        return z10;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m54791c(Object obj) {
        boolean zMo49719k = this.f55105a.mo49719k(obj);
        m54790b(zMo49719k);
        return zMo49719k;
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z10) {
        return this.f55105a.cancel(z10);
    }

    /* JADX INFO: renamed from: d */
    public final boolean m54792d(Throwable th2) {
        boolean zMo49720l = this.f55105a.mo49720l(th2);
        m54790b(zMo49720l);
        return zMo49720l;
    }

    @Override // p518og.InterfaceFutureC16850n
    /* JADX INFO: renamed from: e */
    public final void mo245e(Runnable runnable, Executor executor) {
        this.f55105a.mo245e(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws ExecutionException, InterruptedException {
        return this.f55105a.get();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f55105a.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f55105a.isDone();
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j10, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        return this.f55105a.get(j10, timeUnit);
    }
}
