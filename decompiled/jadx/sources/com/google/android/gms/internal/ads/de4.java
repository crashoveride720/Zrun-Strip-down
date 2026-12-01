package com.google.android.gms.internal.ads;

import java.util.concurrent.AbstractExecutorService;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.RunnableFuture;
import p270d0.C12938c;
import p518og.InterfaceFutureC16850n;

/* JADX INFO: loaded from: classes4.dex */
public abstract class de4 extends AbstractExecutorService implements tf4, AutoCloseable {
    @Override // com.google.android.gms.internal.ads.tf4, java.lang.AutoCloseable
    public /* synthetic */ void close() {
        C12938c.m69831a(this);
    }

    @Override // com.google.android.gms.internal.ads.tf4
    /* JADX INFO: renamed from: l1 */
    public final InterfaceFutureC16850n submit(Runnable runnable, Object obj) {
        return (InterfaceFutureC16850n) super.submit(runnable, obj);
    }

    @Override // com.google.android.gms.internal.ads.tf4
    /* JADX INFO: renamed from: m0 */
    public final InterfaceFutureC16850n submit(Callable callable) {
        return (InterfaceFutureC16850n) super.submit(callable);
    }

    @Override // java.util.concurrent.AbstractExecutorService
    public final RunnableFuture newTaskFor(Callable callable) {
        return new mg4(callable);
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService, com.google.android.gms.internal.ads.tf4
    public final /* synthetic */ Future submit(Runnable runnable) {
        return (InterfaceFutureC16850n) super.submit(runnable);
    }

    @Override // com.google.android.gms.internal.ads.tf4
    /* JADX INFO: renamed from: t0 */
    public final InterfaceFutureC16850n submit(Runnable runnable) {
        return (InterfaceFutureC16850n) super.submit(runnable);
    }

    @Override // java.util.concurrent.AbstractExecutorService
    public final RunnableFuture newTaskFor(Runnable runnable, Object obj) {
        return mg4.m52787D(runnable, obj);
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService, com.google.android.gms.internal.ads.tf4
    public final /* synthetic */ Future submit(Runnable runnable, Object obj) {
        return (InterfaceFutureC16850n) super.submit(runnable, obj);
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService, com.google.android.gms.internal.ads.tf4
    public final /* synthetic */ Future submit(Callable callable) {
        return (InterfaceFutureC16850n) super.submit(callable);
    }
}
