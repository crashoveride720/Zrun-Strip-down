package p270d0;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import p630t1.C18595i;

/* JADX INFO: renamed from: d0.h */
/* JADX INFO: loaded from: classes.dex */
public final class ExecutorC12943h implements Executor {

    /* JADX INFO: renamed from: b */
    public final Executor f73252b;

    /* JADX INFO: renamed from: a */
    public final Deque<Runnable> f73251a = new ArrayDeque();

    /* JADX INFO: renamed from: c */
    public final b f73253c = new b();

    /* JADX INFO: renamed from: d */
    public c f73254d = c.IDLE;

    /* JADX INFO: renamed from: e */
    public long f73255e = 0;

    /* JADX INFO: renamed from: d0.h$a */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Runnable f73256a;

        public a(Runnable runnable) {
            this.f73256a = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f73256a.run();
        }
    }

    /* JADX INFO: renamed from: d0.h$b */
    public final class b implements Runnable {
        public b() {
        }

        /* JADX WARN: Code duplicated, block: B:41:0x0034 A[SYNTHETIC] */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x003b, code lost:
        
            if (r1 == false) goto L46;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x0044, code lost:
        
            r1 = r1 | java.lang.Thread.interrupted();
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x0045, code lost:
        
            r3.run();
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x004b, code lost:
        
            r2 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x004c, code lost:
        
            p742y.C20303h1.m95787d("SequentialExecutor", "Exception while executing runnable " + r3, r2);
         */
        /* JADX WARN: Code restructure failed: missing block: B:46:?, code lost:
        
            return;
         */
        /* JADX INFO: renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void m69839a() {
            Runnable runnablePoll;
            boolean z10 = false;
            boolean zInterrupted = false;
            while (true) {
                try {
                    synchronized (ExecutorC12943h.this.f73251a) {
                        if (z10) {
                            runnablePoll = ExecutorC12943h.this.f73251a.poll();
                            if (runnablePoll == null) {
                                ExecutorC12943h.this.f73254d = c.IDLE;
                            }
                        } else {
                            ExecutorC12943h executorC12943h = ExecutorC12943h.this;
                            c cVar = executorC12943h.f73254d;
                            c cVar2 = c.RUNNING;
                            if (cVar != cVar2) {
                                executorC12943h.f73255e++;
                                executorC12943h.f73254d = cVar2;
                                z10 = true;
                                runnablePoll = ExecutorC12943h.this.f73251a.poll();
                                if (runnablePoll == null) {
                                    ExecutorC12943h.this.f73254d = c.IDLE;
                                }
                            }
                        }
                    }
                    if (zInterrupted) {
                        break;
                    } else {
                        return;
                    }
                } catch (Throwable th2) {
                    if (zInterrupted) {
                        Thread.currentThread().interrupt();
                    }
                    throw th2;
                }
            }
            Thread.currentThread().interrupt();
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                m69839a();
            } catch (Error e10) {
                synchronized (ExecutorC12943h.this.f73251a) {
                    ExecutorC12943h.this.f73254d = c.IDLE;
                    throw e10;
                }
            }
        }
    }

    /* JADX INFO: renamed from: d0.h$c */
    public enum c {
        IDLE,
        QUEUING,
        QUEUED,
        RUNNING
    }

    public ExecutorC12943h(Executor executor) {
        this.f73252b = (Executor) C18595i.m90007g(executor);
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0061  */
    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        c cVar;
        boolean z10;
        C18595i.m90007g(runnable);
        synchronized (this.f73251a) {
            c cVar2 = this.f73254d;
            if (cVar2 != c.RUNNING && cVar2 != (cVar = c.QUEUED)) {
                long j10 = this.f73255e;
                a aVar = new a(runnable);
                this.f73251a.add(aVar);
                c cVar3 = c.QUEUING;
                this.f73254d = cVar3;
                try {
                    this.f73252b.execute(this.f73253c);
                    if (this.f73254d != cVar3) {
                        return;
                    }
                    synchronized (this.f73251a) {
                        try {
                            if (this.f73255e == j10 && this.f73254d == cVar3) {
                                this.f73254d = cVar;
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    return;
                } catch (Error | RuntimeException e10) {
                    synchronized (this.f73251a) {
                        try {
                            c cVar4 = this.f73254d;
                            if (cVar4 != c.IDLE && cVar4 != c.QUEUING) {
                                z10 = false;
                            } else if (this.f73251a.removeLastOccurrence(aVar)) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            if (!(e10 instanceof RejectedExecutionException) || z10) {
                                throw e10;
                            }
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                    return;
                }
            }
            this.f73251a.add(runnable);
        }
    }
}
