package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import p270d0.C12938c;
import p518og.InterfaceFutureC16850n;

/* JADX INFO: loaded from: classes4.dex */
public interface tf4 extends ExecutorService, AutoCloseable {
    @Override // java.lang.AutoCloseable
    /* synthetic */ default void close() {
        C12938c.m69831a(this);
    }

    @Override // java.util.concurrent.ExecutorService, com.google.android.gms.internal.ads.tf4
    /* JADX INFO: renamed from: l1, reason: merged with bridge method [inline-methods] */
    InterfaceFutureC16850n submit(Runnable runnable, Object obj);

    @Override // java.util.concurrent.ExecutorService, com.google.android.gms.internal.ads.tf4
    /* JADX INFO: renamed from: m0, reason: merged with bridge method [inline-methods] */
    InterfaceFutureC16850n submit(Callable callable);

    @Override // java.util.concurrent.ExecutorService, com.google.android.gms.internal.ads.tf4
    /* JADX INFO: renamed from: t0, reason: merged with bridge method [inline-methods] */
    InterfaceFutureC16850n submit(Runnable runnable);
}
