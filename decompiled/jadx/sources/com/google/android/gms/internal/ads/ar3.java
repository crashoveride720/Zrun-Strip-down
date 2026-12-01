package com.google.android.gms.internal.ads;

import android.os.SystemClock;
import java.util.Iterator;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class ar3 implements yq3 {

    /* JADX INFO: renamed from: a */
    public final Executor f42938a;

    /* JADX INFO: renamed from: b */
    public final Queue f42939b = new PriorityQueue();

    public ar3(Executor executor, vo3 vo3Var) {
        this.f42938a = executor;
    }

    @Override // com.google.android.gms.internal.ads.yq3
    /* JADX INFO: renamed from: a */
    public final void mo46496a(Runnable runnable, long j10) {
        if (j10 <= 0) {
            this.f42938a.execute(runnable);
            return;
        }
        cr3 cr3Var = new cr3(runnable, SystemClock.elapsedRealtime() + j10);
        Queue queue = this.f42939b;
        synchronized (queue) {
            queue.add(cr3Var);
        }
    }

    @Override // com.google.android.gms.internal.ads.yq3
    /* JADX INFO: renamed from: p */
    public final void mo46497p() {
        Queue queue = this.f42939b;
        synchronized (queue) {
            try {
                if (queue.isEmpty()) {
                    return;
                }
                PriorityQueue priorityQueue = new PriorityQueue();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                for (cr3 cr3Var = (cr3) queue.peek(); cr3Var != null && cr3Var.f45468b <= jElapsedRealtime; cr3Var = (cr3) queue.peek()) {
                    priorityQueue.add(cr3Var);
                }
                Iterator it = priorityQueue.iterator();
                while (it.hasNext()) {
                    try {
                        this.f42938a.execute(((cr3) it.next()).f45467a);
                    } catch (RuntimeException unused) {
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
