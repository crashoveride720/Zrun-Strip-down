package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import p270d0.C12938c;

/* JADX INFO: loaded from: classes4.dex */
public interface uf4 extends ScheduledExecutorService, tf4, AutoCloseable {
    @Override // java.util.concurrent.ScheduledExecutorService
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    sf4 schedule(Runnable runnable, long j10, TimeUnit timeUnit);

    @Override // java.util.concurrent.ScheduledExecutorService
    /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
    sf4 scheduleWithFixedDelay(Runnable runnable, long j10, long j11, TimeUnit timeUnit);

    @Override // java.util.concurrent.ScheduledExecutorService
    /* JADX INFO: renamed from: U0, reason: merged with bridge method [inline-methods] */
    sf4 schedule(Callable callable, long j10, TimeUnit timeUnit);

    @Override // java.util.concurrent.ScheduledExecutorService
    /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
    sf4 scheduleAtFixedRate(Runnable runnable, long j10, long j11, TimeUnit timeUnit);

    @Override // com.google.android.gms.internal.ads.tf4, java.lang.AutoCloseable
    /* synthetic */ default void close() {
        C12938c.m69831a(this);
    }
}
