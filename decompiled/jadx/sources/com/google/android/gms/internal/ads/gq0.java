package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import p270d0.C12938c;

/* JADX INFO: loaded from: classes4.dex */
public final class gq0 extends ScheduledThreadPoolExecutor implements AutoCloseable {
    public gq0(int i10, ThreadFactory threadFactory) {
        super(3, threadFactory);
    }

    @Override // java.lang.AutoCloseable
    public /* synthetic */ void close() {
        C12938c.m69831a(this);
    }
}
