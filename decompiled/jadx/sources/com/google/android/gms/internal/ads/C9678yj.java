package com.google.android.gms.internal.ads;

import android.net.TrafficStats;
import android.os.Process;
import android.os.SystemClock;
import java.util.concurrent.BlockingQueue;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.yj */
/* JADX INFO: loaded from: classes4.dex */
public final class C9678yj extends Thread {

    /* JADX INFO: renamed from: a */
    public final BlockingQueue f60293a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC9641xj f60294b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC9305oj f60295c;

    /* JADX INFO: renamed from: d */
    public volatile boolean f60296d = false;

    /* JADX INFO: renamed from: e */
    public final C9566vj f60297e;

    public C9678yj(BlockingQueue blockingQueue, InterfaceC9641xj interfaceC9641xj, InterfaceC9305oj interfaceC9305oj, C9566vj c9566vj) {
        this.f60293a = blockingQueue;
        this.f60294b = interfaceC9641xj;
        this.f60295c = interfaceC9305oj;
        this.f60297e = c9566vj;
    }

    /* JADX INFO: renamed from: a */
    public final void m58258a() {
        this.f60296d = true;
        interrupt();
    }

    /* JADX INFO: renamed from: b */
    public final void m58259b() throws InterruptedException {
        AbstractC8971fk abstractC8971fk = (AbstractC8971fk) this.f60293a.take();
        SystemClock.elapsedRealtime();
        abstractC8971fk.m49305d(3);
        try {
            try {
                abstractC8971fk.m49303b("network-queue-take");
                abstractC8971fk.m49313n();
                TrafficStats.setThreadStatsTag(abstractC8971fk.m49302a());
                C8785ak c8785akMo56613a = this.f60294b.mo56613a(abstractC8971fk);
                abstractC8971fk.m49303b("network-http-complete");
                if (c8785akMo56613a.f42810e && abstractC8971fk.m49318t()) {
                    abstractC8971fk.m49304c("not-modified");
                    abstractC8971fk.m49324z();
                } else {
                    C9194lk c9194lkMo49319u = abstractC8971fk.mo49319u(c8785akMo56613a);
                    abstractC8971fk.m49303b("network-parse-complete");
                    C9268nj c9268nj = c9194lkMo49319u.f52047b;
                    if (c9268nj != null) {
                        this.f60295c.mo47051a(abstractC8971fk.m49309h(), c9268nj);
                        abstractC8971fk.m49303b("network-cache-written");
                    }
                    abstractC8971fk.m49317s();
                    this.f60297e.m56988a(abstractC8971fk, c9194lkMo49319u, null);
                    abstractC8971fk.m49323y(c9194lkMo49319u);
                }
            } catch (C9306ok e10) {
                SystemClock.elapsedRealtime();
                this.f60297e.m56989b(abstractC8971fk, e10);
                abstractC8971fk.m49324z();
            } catch (Exception e11) {
                C9418rk.m55139d(e11, "Unhandled exception %s", e11.toString());
                C9306ok c9306ok = new C9306ok(e11);
                SystemClock.elapsedRealtime();
                this.f60297e.m56989b(abstractC8971fk, c9306ok);
                abstractC8971fk.m49324z();
            }
        } finally {
            abstractC8971fk.m49305d(4);
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Process.setThreadPriority(10);
        while (true) {
            try {
                m58259b();
            } catch (InterruptedException unused) {
                if (this.f60296d) {
                    Thread.currentThread().interrupt();
                    return;
                }
                C9418rk.m55138c("Ignoring spurious interrupt of NetworkDispatcher thread; use quit() to terminate it", new Object[0]);
            }
        }
    }
}
