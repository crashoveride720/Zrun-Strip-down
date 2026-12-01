package com.google.android.gms.internal.ads;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes4.dex */
public abstract class cf4 extends c94 implements Future {
    @Override // java.util.concurrent.Future
    public final Object get() throws ExecutionException, InterruptedException {
        return mo47774q().get();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return mo47774q().isCancelled();
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return mo47774q().isDone();
    }

    /* JADX INFO: renamed from: q */
    public abstract Future mo47774q();

    @Override // java.util.concurrent.Future
    public final Object get(long j10, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        return mo47774q().get(j10, timeUnit);
    }
}
