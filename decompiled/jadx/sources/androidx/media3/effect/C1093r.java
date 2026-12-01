package androidx.media3.effect;

import androidx.media3.effect.C1093r;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p567q2.C17581q0;
import p631t2.C18598a;
import p631t2.C18632r;

/* JADX INFO: renamed from: androidx.media3.effect.r */
/* JADX INFO: loaded from: classes.dex */
public final class C1093r {

    /* JADX INFO: renamed from: a */
    public final boolean f5013a;

    /* JADX INFO: renamed from: b */
    public final ExecutorService f5014b;

    /* JADX INFO: renamed from: c */
    public final Future<Thread> f5015c;

    /* JADX INFO: renamed from: d */
    public final a f5016d;

    /* JADX INFO: renamed from: e */
    public final Object f5017e = new Object();

    /* JADX INFO: renamed from: f */
    public final Queue<b> f5018f = new ArrayDeque();

    /* JADX INFO: renamed from: g */
    public boolean f5019g;

    /* JADX INFO: renamed from: androidx.media3.effect.r$a */
    public interface a {
        /* JADX INFO: renamed from: b */
        void mo5769b(C17581q0 c17581q0);
    }

    /* JADX INFO: renamed from: androidx.media3.effect.r$b */
    public interface b {
        void run() throws C17581q0, C18632r.a;
    }

    public C1093r(ExecutorService executorService, boolean z10, a aVar) {
        this.f5014b = executorService;
        this.f5015c = executorService.submit(new Callable() { // from class: x2.a3
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return Thread.currentThread();
            }
        });
        this.f5013a = z10;
        this.f5016d = aVar;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m5755a() {
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m5756b(C1093r c1093r, b bVar) {
        c1093r.getClass();
        try {
            bVar.run();
        } catch (Exception e10) {
            c1093r.m5760f(e10);
        }
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m5757c(C1093r c1093r, boolean z10, b bVar) {
        b bVarPoll;
        c1093r.getClass();
        try {
            synchronized (c1093r.f5017e) {
                try {
                    if (c1093r.f5019g && z10) {
                        return;
                    }
                    while (true) {
                        synchronized (c1093r.f5017e) {
                            bVarPoll = c1093r.f5018f.poll();
                        }
                        if (bVarPoll == null) {
                            bVar.run();
                            return;
                        }
                        bVarPoll.run();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (Exception e10) {
            c1093r.m5760f(e10);
        }
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m5758d(C1093r c1093r, CountDownLatch countDownLatch) {
        synchronized (c1093r.f5017e) {
            c1093r.f5019g = false;
        }
        countDownLatch.countDown();
    }

    /* JADX INFO: renamed from: e */
    public void m5759e() throws InterruptedException {
        synchronized (this.f5017e) {
            this.f5019g = true;
            this.f5018f.clear();
        }
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        m5768n(new b() { // from class: x2.e3
            @Override // androidx.media3.effect.C1093r.b
            public final void run() {
                C1093r.m5758d(this.f98672a, countDownLatch);
            }
        }, false);
        countDownLatch.await();
    }

    /* JADX INFO: renamed from: f */
    public final void m5760f(Exception exc) {
        synchronized (this.f5017e) {
            try {
                if (this.f5019g) {
                    return;
                }
                this.f5019g = true;
                this.f5016d.mo5769b(C17581q0.m85838a(exc));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public void m5761g(final b bVar) throws InterruptedException {
        if (m5762h()) {
            try {
                bVar.run();
                return;
            } catch (Exception e10) {
                m5760f(e10);
                return;
            }
        }
        try {
            this.f5014b.submit(new Runnable() { // from class: x2.d3
                @Override // java.lang.Runnable
                public final void run() {
                    C1093r.m5756b(this.f98664a, bVar);
                }
            }).get(500L, TimeUnit.MILLISECONDS);
        } catch (RuntimeException | ExecutionException | TimeoutException e11) {
            m5760f(e11);
        }
    }

    /* JADX INFO: renamed from: h */
    public final boolean m5762h() throws InterruptedException {
        try {
            return Thread.currentThread() == this.f5015c.get(500L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e10) {
            throw e10;
        } catch (Exception e11) {
            m5760f(e11);
            return false;
        }
    }

    /* JADX INFO: renamed from: i */
    public void m5763i(b bVar) throws InterruptedException {
        C18598a.m90018g(!m5762h());
        synchronized (this.f5017e) {
            this.f5019g = true;
            this.f5018f.clear();
        }
        m5768n(bVar, false);
        if (this.f5013a) {
            this.f5014b.shutdown();
            if (this.f5014b.awaitTermination(500L, TimeUnit.MILLISECONDS)) {
                return;
            }
            this.f5016d.mo5769b(new C17581q0("Release timed out. OpenGL resources may not be cleaned up properly."));
        }
    }

    /* JADX INFO: renamed from: j */
    public void m5764j(b bVar) {
        m5765k(bVar, true);
    }

    /* JADX INFO: renamed from: k */
    public void m5765k(b bVar, boolean z10) {
        synchronized (this.f5017e) {
            if (this.f5019g && z10) {
                return;
            }
            try {
                m5768n(bVar, z10);
                e = null;
            } catch (RejectedExecutionException e10) {
                e = e10;
            }
            if (e != null) {
                m5760f(e);
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public void m5766l(b bVar) {
        synchronized (this.f5017e) {
            try {
                if (this.f5019g) {
                    return;
                }
                this.f5018f.add(bVar);
                m5764j(new b() { // from class: x2.c3
                    @Override // androidx.media3.effect.C1093r.b
                    public final void run() {
                        C1093r.m5755a();
                    }
                });
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public void m5767m() {
        try {
            C18598a.m90018g(m5762h());
        } catch (InterruptedException e10) {
            Thread.currentThread().interrupt();
            m5760f(e10);
        }
    }

    /* JADX INFO: renamed from: n */
    public final Future<?> m5768n(final b bVar, final boolean z10) {
        return this.f5014b.submit(new Runnable() { // from class: x2.b3
            @Override // java.lang.Runnable
            public final void run() {
                C1093r.m5757c(this.f98650a, z10, bVar);
            }
        });
    }
}
