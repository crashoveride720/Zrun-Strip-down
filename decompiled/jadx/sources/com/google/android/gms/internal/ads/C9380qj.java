package com.google.android.gms.internal.ads;

import android.os.Process;
import java.util.concurrent.BlockingQueue;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.qj */
/* JADX INFO: loaded from: classes4.dex */
public final class C9380qj extends Thread {

    /* JADX INFO: renamed from: g */
    public static final boolean f55013g = C9418rk.f55661b;

    /* JADX INFO: renamed from: a */
    public final BlockingQueue f55014a;

    /* JADX INFO: renamed from: b */
    public final BlockingQueue f55015b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC9305oj f55016c;

    /* JADX INFO: renamed from: d */
    public volatile boolean f55017d = false;

    /* JADX INFO: renamed from: e */
    public final C9455sk f55018e;

    /* JADX INFO: renamed from: f */
    public final C9566vj f55019f;

    public C9380qj(BlockingQueue blockingQueue, BlockingQueue blockingQueue2, InterfaceC9305oj interfaceC9305oj, C9566vj c9566vj) {
        this.f55014a = blockingQueue;
        this.f55015b = blockingQueue2;
        this.f55016c = interfaceC9305oj;
        this.f55019f = c9566vj;
        this.f55018e = new C9455sk(this, blockingQueue2, c9566vj);
    }

    /* JADX INFO: renamed from: a */
    public final void m54714a() {
        this.f55017d = true;
        interrupt();
    }

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ BlockingQueue m54715b() {
        return this.f55015b;
    }

    /* JADX INFO: renamed from: c */
    public final void m54716c() throws InterruptedException {
        AbstractC8971fk abstractC8971fk = (AbstractC8971fk) this.f55014a.take();
        abstractC8971fk.m49303b("cache-queue-take");
        abstractC8971fk.m49305d(1);
        try {
            abstractC8971fk.m49313n();
            InterfaceC9305oj interfaceC9305oj = this.f55016c;
            C9268nj c9268njMo47055h = interfaceC9305oj.mo47055h(abstractC8971fk.m49309h());
            if (c9268njMo47055h == null) {
                abstractC8971fk.m49303b("cache-miss");
                if (!this.f55018e.m55733c(abstractC8971fk)) {
                    this.f55015b.put(abstractC8971fk);
                }
            } else {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (c9268njMo47055h.m53487a(jCurrentTimeMillis)) {
                    abstractC8971fk.m49303b("cache-hit-expired");
                    abstractC8971fk.m49311l(c9268njMo47055h);
                    if (!this.f55018e.m55733c(abstractC8971fk)) {
                        this.f55015b.put(abstractC8971fk);
                    }
                } else {
                    abstractC8971fk.m49303b("cache-hit");
                    C9194lk c9194lkMo49319u = abstractC8971fk.mo49319u(new C8785ak(200, c9268njMo47055h.f53356a, c9268njMo47055h.f53362g, false, 0L));
                    abstractC8971fk.m49303b("cache-hit-parsed");
                    if (!c9194lkMo49319u.m52327c()) {
                        abstractC8971fk.m49303b("cache-parsing-failed");
                        interfaceC9305oj.mo47052b(abstractC8971fk.m49309h(), true);
                        abstractC8971fk.m49311l(null);
                        if (!this.f55018e.m55733c(abstractC8971fk)) {
                            this.f55015b.put(abstractC8971fk);
                        }
                    } else if (c9268njMo47055h.f53361f < jCurrentTimeMillis) {
                        abstractC8971fk.m49303b("cache-hit-refresh-needed");
                        abstractC8971fk.m49311l(c9268njMo47055h);
                        c9194lkMo49319u.f52049d = true;
                        boolean zM55733c = this.f55018e.m55733c(abstractC8971fk);
                        C9566vj c9566vj = this.f55019f;
                        if (zM55733c) {
                            c9566vj.m56988a(abstractC8971fk, c9194lkMo49319u, null);
                        } else {
                            c9566vj.m56988a(abstractC8971fk, c9194lkMo49319u, new RunnableC9343pj(this, abstractC8971fk));
                        }
                    } else {
                        this.f55019f.m56988a(abstractC8971fk, c9194lkMo49319u, null);
                    }
                }
            }
        } finally {
            abstractC8971fk.m49305d(2);
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        if (f55013g) {
            C9418rk.m55136a("start new dispatcher", new Object[0]);
        }
        Process.setThreadPriority(10);
        this.f55016c.zzc();
        while (true) {
            try {
                m54716c();
            } catch (InterruptedException unused) {
                if (this.f55017d) {
                    Thread.currentThread().interrupt();
                    return;
                }
                C9418rk.m55138c("Ignoring spurious interrupt of CacheDispatcher thread; use quit() to terminate it", new Object[0]);
            }
        }
    }
}
