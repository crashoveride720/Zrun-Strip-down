package p050cj;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import java.util.HashMap;
import java.util.Map;
import java.util.Timer;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import p270d0.C12938c;

/* JADX INFO: renamed from: cj.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C2199a {

    /* JADX INFO: renamed from: a */
    public static final Handler f9881a = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: b */
    public static final Map<Integer, Map<Integer, ExecutorService>> f9882b = new HashMap();

    /* JADX INFO: renamed from: c */
    public static final Map<d, ExecutorService> f9883c = new ConcurrentHashMap();

    /* JADX INFO: renamed from: d */
    public static final int f9884d = Runtime.getRuntime().availableProcessors();

    /* JADX INFO: renamed from: e */
    public static Executor f9885e;

    /* JADX INFO: renamed from: cj.a$a */
    public class a implements Executor {
        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            C2199a.m9320m(runnable);
        }
    }

    /* JADX INFO: renamed from: cj.a$b */
    public static final class b extends LinkedBlockingQueue<Runnable> {

        /* JADX INFO: renamed from: a */
        public volatile e f9886a;

        /* JADX INFO: renamed from: b */
        public int f9887b = Integer.MAX_VALUE;

        @Override // java.util.concurrent.LinkedBlockingQueue, java.util.Queue, java.util.concurrent.BlockingQueue
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public boolean offer(Runnable runnable) {
            if (this.f9887b > size() || this.f9886a == null || this.f9886a.getPoolSize() >= this.f9886a.getMaximumPoolSize()) {
                return super.offer(runnable);
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: cj.a$c */
    public static abstract class c<T> extends d<T> {
        @Override // p050cj.C2199a.d
        /* JADX INFO: renamed from: d */
        public void mo9323d() {
            Log.e("ThreadUtils", "onCancel: " + Thread.currentThread());
        }

        @Override // p050cj.C2199a.d
        /* JADX INFO: renamed from: f */
        public void mo9324f(Throwable th2) {
            Log.e("ThreadUtils", "onFail: ", th2);
        }
    }

    /* JADX INFO: renamed from: cj.a$d */
    public static abstract class d<T> implements Runnable {

        /* JADX INFO: renamed from: a */
        public final AtomicInteger f9888a = new AtomicInteger(0);

        /* JADX INFO: renamed from: b */
        public volatile boolean f9889b;

        /* JADX INFO: renamed from: c */
        public volatile Thread f9890c;

        /* JADX INFO: renamed from: d */
        public Timer f9891d;

        /* JADX INFO: renamed from: e */
        public Executor f9892e;

        /* JADX INFO: renamed from: cj.a$d$a */
        public class a implements Runnable {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ Object f9893a;

            public a(Object obj) {
                this.f9893a = obj;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                d.this.mo9329g(this.f9893a);
            }
        }

        /* JADX INFO: renamed from: cj.a$d$b */
        public class b implements Runnable {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ Object f9895a;

            public b(Object obj) {
                this.f9895a = obj;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                d.this.mo9329g(this.f9895a);
                d.this.m9328e();
            }
        }

        /* JADX INFO: renamed from: cj.a$d$c */
        public class c implements Runnable {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ Throwable f9897a;

            public c(Throwable th2) {
                this.f9897a = th2;
            }

            @Override // java.lang.Runnable
            public void run() {
                d.this.mo9324f(this.f9897a);
                d.this.m9328e();
            }
        }

        /* JADX INFO: renamed from: cj.a$d$d, reason: collision with other inner class name */
        public class RunnableC21453d implements Runnable {
            public RunnableC21453d() {
            }

            @Override // java.lang.Runnable
            public void run() {
                d.this.mo9323d();
                d.this.m9328e();
            }
        }

        /* JADX INFO: renamed from: a */
        public void m9325a(boolean z10) {
            synchronized (this.f9888a) {
                try {
                    if (this.f9888a.get() > 1) {
                        return;
                    }
                    this.f9888a.set(4);
                    if (z10 && this.f9890c != null) {
                        this.f9890c.interrupt();
                    }
                    m9327c().execute(new RunnableC21453d());
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        /* JADX INFO: renamed from: b */
        public abstract T mo9326b() throws Throwable;

        /* JADX INFO: renamed from: c */
        public final Executor m9327c() {
            Executor executor = this.f9892e;
            return executor == null ? C2199a.m9316i() : executor;
        }

        public void cancel() {
            m9325a(true);
        }

        /* JADX INFO: renamed from: d */
        public abstract void mo9323d();

        /* JADX INFO: renamed from: e */
        public void m9328e() {
            C2199a.f9883c.remove(this);
            Timer timer = this.f9891d;
            if (timer != null) {
                timer.cancel();
                this.f9891d = null;
            }
        }

        /* JADX INFO: renamed from: f */
        public abstract void mo9324f(Throwable th2);

        /* JADX INFO: renamed from: g */
        public abstract void mo9329g(T t10);

        @Override // java.lang.Runnable
        public void run() {
            if (this.f9889b) {
                Thread thread = this.f9890c;
                AtomicInteger atomicInteger = this.f9888a;
                if (thread == null) {
                    if (!atomicInteger.compareAndSet(0, 1)) {
                        return;
                    } else {
                        this.f9890c = Thread.currentThread();
                    }
                } else if (atomicInteger.get() != 1) {
                    return;
                }
            } else if (!this.f9888a.compareAndSet(0, 1)) {
                return;
            } else {
                this.f9890c = Thread.currentThread();
            }
            try {
                T tMo9326b = mo9326b();
                boolean z10 = this.f9889b;
                AtomicInteger atomicInteger2 = this.f9888a;
                if (z10) {
                    if (atomicInteger2.get() != 1) {
                        return;
                    }
                    m9327c().execute(new a(tMo9326b));
                } else if (atomicInteger2.compareAndSet(1, 3)) {
                    m9327c().execute(new b(tMo9326b));
                }
            } catch (InterruptedException unused) {
                this.f9888a.compareAndSet(4, 5);
            } catch (Throwable th2) {
                if (this.f9888a.compareAndSet(1, 2)) {
                    m9327c().execute(new c(th2));
                }
            }
        }
    }

    /* JADX INFO: renamed from: cj.a$e */
    public static final class e extends ThreadPoolExecutor implements AutoCloseable {

        /* JADX INFO: renamed from: a */
        public final AtomicInteger f9900a;

        /* JADX INFO: renamed from: b */
        public b f9901b;

        public e(int i10, int i11, long j10, TimeUnit timeUnit, b bVar, ThreadFactory threadFactory) {
            super(i10, i11, j10, timeUnit, bVar, threadFactory);
            this.f9900a = new AtomicInteger();
            bVar.f9886a = this;
            this.f9901b = bVar;
        }

        /* JADX INFO: renamed from: d */
        public static ExecutorService m9331d(int i10) {
            return new e((C2199a.f9884d * 2) + 1, (C2199a.f9884d * 2) + 1, 30L, TimeUnit.SECONDS, new b(), new f("io", i10));
        }

        @Override // java.util.concurrent.ThreadPoolExecutor
        public void afterExecute(Runnable runnable, Throwable th2) {
            this.f9900a.decrementAndGet();
            super.afterExecute(runnable, th2);
        }

        @Override // java.lang.AutoCloseable
        public /* synthetic */ void close() {
            C12938c.m69831a(this);
        }

        @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            if (isShutdown()) {
                return;
            }
            this.f9900a.incrementAndGet();
            try {
                super.execute(runnable);
            } catch (RejectedExecutionException unused) {
                Log.e("ThreadUtils", "This will not happen!");
                this.f9901b.offer(runnable);
            } catch (Throwable unused2) {
                this.f9900a.decrementAndGet();
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m9311d(d dVar) {
        if (dVar == null) {
            return;
        }
        dVar.cancel();
    }

    /* JADX INFO: renamed from: e */
    public static void m9312e(ExecutorService executorService) {
        if (!(executorService instanceof e)) {
            Log.e("ThreadUtils", "The executorService is not ThreadUtils's pool.");
            return;
        }
        for (Map.Entry<d, ExecutorService> entry : f9883c.entrySet()) {
            if (entry.getValue() == executorService) {
                m9311d(entry.getKey());
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public static <T> void m9313f(ExecutorService executorService, d<T> dVar) {
        m9314g(executorService, dVar, null);
    }

    /* JADX INFO: renamed from: g */
    public static <T> void m9314g(ExecutorService executorService, d<T> dVar, TimeUnit timeUnit) {
        Map<d, ExecutorService> map = f9883c;
        synchronized (map) {
            try {
                if (map.get(dVar) != null) {
                    Log.e("ThreadUtils", "Task can only be executed once.");
                } else {
                    map.put(dVar, executorService);
                    executorService.execute(dVar);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public static <T> void m9315h(d<T> dVar) {
        m9313f(m9318k(), dVar);
    }

    /* JADX INFO: renamed from: i */
    public static Executor m9316i() {
        if (f9885e == null) {
            f9885e = new a();
        }
        return f9885e;
    }

    /* JADX INFO: renamed from: j */
    public static ExecutorService m9317j() {
        return m9318k();
    }

    /* JADX INFO: renamed from: k */
    public static ExecutorService m9318k() {
        return m9319l(5);
    }

    /* JADX INFO: renamed from: l */
    public static ExecutorService m9319l(int i10) {
        ExecutorService executorServiceM9331d;
        Map<Integer, Map<Integer, ExecutorService>> map = f9882b;
        synchronized (map) {
            try {
                Map<Integer, ExecutorService> map2 = map.get(-4);
                if (map2 == null) {
                    ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
                    executorServiceM9331d = e.m9331d(i10);
                    concurrentHashMap.put(Integer.valueOf(i10), executorServiceM9331d);
                    map.put(-4, concurrentHashMap);
                } else {
                    executorServiceM9331d = map2.get(Integer.valueOf(i10));
                    if (executorServiceM9331d == null) {
                        executorServiceM9331d = e.m9331d(i10);
                        map2.put(Integer.valueOf(i10), executorServiceM9331d);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return executorServiceM9331d;
    }

    /* JADX INFO: renamed from: m */
    public static void m9320m(Runnable runnable) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            runnable.run();
        } else {
            f9881a.post(runnable);
        }
    }

    /* JADX INFO: renamed from: cj.a$f */
    public static final class f extends AtomicLong implements ThreadFactory {

        /* JADX INFO: renamed from: d */
        public static final AtomicInteger f9902d = new AtomicInteger(1);

        /* JADX INFO: renamed from: a */
        public final String f9903a;

        /* JADX INFO: renamed from: b */
        public final int f9904b;

        /* JADX INFO: renamed from: c */
        public final boolean f9905c;

        /* JADX INFO: renamed from: cj.a$f$a */
        public class a extends Thread {
            public a(Runnable runnable, String str) {
                super(runnable, str);
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                try {
                    super.run();
                } catch (Throwable th2) {
                    Log.e("ThreadUtils", "Request threw uncaught throwable", th2);
                }
            }
        }

        /* JADX INFO: renamed from: cj.a$f$b */
        public class b implements Thread.UncaughtExceptionHandler {
            public b() {
            }

            @Override // java.lang.Thread.UncaughtExceptionHandler
            public void uncaughtException(Thread thread, Throwable th2) {
                System.out.println(th2);
            }
        }

        public f(String str, int i10, boolean z10) {
            this.f9903a = str + "-pool-" + f9902d.getAndIncrement() + "-thread-";
            this.f9904b = i10;
            this.f9905c = z10;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            a aVar = new a(runnable, this.f9903a + getAndIncrement());
            aVar.setDaemon(this.f9905c);
            aVar.setUncaughtExceptionHandler(new b());
            aVar.setPriority(this.f9904b);
            return aVar;
        }

        public f(String str, int i10) {
            this(str, i10, false);
        }
    }
}
