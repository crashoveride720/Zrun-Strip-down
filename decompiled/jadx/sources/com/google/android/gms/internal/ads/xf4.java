package com.google.android.gms.internal.ads;

import java.util.concurrent.Delayed;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import p518og.InterfaceFutureC16850n;

/* JADX INFO: loaded from: classes4.dex */
public final class xf4 extends df4 implements sf4 {

    /* JADX INFO: renamed from: b */
    public final ScheduledFuture f59714b;

    public xf4(InterfaceFutureC16850n interfaceFutureC16850n, ScheduledFuture scheduledFuture) {
        super(interfaceFutureC16850n);
        this.f59714b = scheduledFuture;
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z10) {
        boolean zCancel = mo47774q().cancel(z10);
        if (zCancel) {
            this.f59714b.cancel(z10);
        }
        return zCancel;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Delayed delayed) {
        return this.f59714b.compareTo(delayed);
    }

    @Override // java.util.concurrent.Delayed
    public final long getDelay(TimeUnit timeUnit) {
        return this.f59714b.getDelay(timeUnit);
    }
}
