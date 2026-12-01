package com.watchchat.whatsapp.sdk.internal.obfuscated;

import com.watchchat.whatsapp.sdk.WaDiagnostics;
import java.io.IOException;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p270d0.C12938c;

/* JADX INFO: renamed from: com.watchchat.whatsapp.sdk.internal.obfuscated.i0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C12104i0 extends ThreadPoolExecutor implements AutoCloseable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ WaDiagnostics f69116a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12104i0(WaDiagnostics waDiagnostics, TimeUnit timeUnit, ArrayBlockingQueue arrayBlockingQueue, ThreadFactory threadFactory, ThreadPoolExecutor.AbortPolicy abortPolicy) {
        super(1, 1, 0L, timeUnit, arrayBlockingQueue, threadFactory, abortPolicy);
        this.f69116a = waDiagnostics;
    }

    @Override // java.lang.AutoCloseable
    public /* synthetic */ void close() {
        C12938c.m69831a(this);
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public final void terminated() {
        synchronized (this.f69116a.f68834c) {
            try {
                this.f69116a.m66178a();
            } catch (IOException unused) {
                this.f69116a.f68839h.incrementAndGet();
            }
        }
        super.terminated();
    }
}
