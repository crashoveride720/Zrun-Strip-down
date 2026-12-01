package p409j8;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.umeng.analytics.pro.C11807bt;
import java.util.HashMap;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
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

/* JADX INFO: renamed from: j8.w */
/* JADX INFO: loaded from: classes3.dex */
public final class C14801w {

    /* JADX INFO: renamed from: a */
    public static final Handler f80540a = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: b */
    public static final Map<Integer, Map<Integer, ExecutorService>> f80541b = new HashMap();

    /* JADX INFO: renamed from: c */
    public static final Map<f, ExecutorService> f80542c = new ConcurrentHashMap();

    /* JADX INFO: renamed from: d */
    public static final int f80543d = Runtime.getRuntime().availableProcessors();

    /* JADX INFO: renamed from: e */
    public static final Timer f80544e = new Timer();

    /* JADX INFO: renamed from: f */
    public static Executor f80545f;

    /* JADX INFO: renamed from: j8.w$a */
    public class a extends TimerTask {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ExecutorService f80546a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ f f80547b;

        public a(ExecutorService executorService, f fVar) {
            this.f80546a = executorService;
            this.f80547b = fVar;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            this.f80546a.execute(this.f80547b);
        }
    }

    /* JADX INFO: renamed from: j8.w$b */
    public class b extends TimerTask {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ExecutorService f80548a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ f f80549b;

        public b(ExecutorService executorService, f fVar) {
            this.f80548a = executorService;
            this.f80549b = fVar;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            this.f80548a.execute(this.f80549b);
        }
    }

    /* JADX INFO: renamed from: j8.w$c */
    public class c implements Executor {
        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            C14801w.m76714m(runnable);
        }
    }

    /* JADX INFO: renamed from: j8.w$e */
    public static abstract class e<T> extends f<T> {
        @Override // p409j8.C14801w.f
        public void onCancel() {
            Log.e("ThreadUtils", "onCancel: " + Thread.currentThread());
        }

        @Override // p409j8.C14801w.f
        public void onFail(Throwable th2) {
            Log.e("ThreadUtils", "onFail: ", th2);
        }
    }

    /* JADX INFO: renamed from: j8.w$g */
    public static final class g extends ThreadPoolExecutor implements AutoCloseable {

        /* JADX INFO: renamed from: a */
        public final AtomicInteger f80559a;

        /* JADX INFO: renamed from: b */
        public d f80560b;

        public g(int i10, int i11, long j10, TimeUnit timeUnit, d dVar, ThreadFactory threadFactory) {
            super(i10, i11, j10, timeUnit, dVar, threadFactory);
            this.f80559a = new AtomicInteger();
            dVar.f80550a = this;
            this.f80560b = dVar;
        }

        /* JADX INFO: renamed from: d */
        public static ExecutorService m76719d(int i10, int i11) {
            if (i10 == -8) {
                return new g(C14801w.f80543d + 1, (C14801w.f80543d * 2) + 1, 30L, TimeUnit.SECONDS, new d(true), new h(C11807bt.f67115w, i11));
            }
            if (i10 == -4) {
                return new g((C14801w.f80543d * 2) + 1, (C14801w.f80543d * 2) + 1, 30L, TimeUnit.SECONDS, new d(), new h("io", i11));
            }
            if (i10 == -2) {
                return new g(0, 128, 60L, TimeUnit.SECONDS, new d(true), new h("cached", i11));
            }
            if (i10 == -1) {
                return new g(1, 1, 0L, TimeUnit.MILLISECONDS, new d(), new h("single", i11));
            }
            return new g(i10, i10, 0L, TimeUnit.MILLISECONDS, new d(), new h("fixed(" + i10 + ")", i11));
        }

        @Override // java.util.concurrent.ThreadPoolExecutor
        public void afterExecute(Runnable runnable, Throwable th2) {
            this.f80559a.decrementAndGet();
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
            this.f80559a.incrementAndGet();
            try {
                super.execute(runnable);
            } catch (RejectedExecutionException unused) {
                Log.e("ThreadUtils", "This will not happen!");
                this.f80560b.offer(runnable);
            } catch (Throwable unused2) {
                this.f80559a.decrementAndGet();
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m76705d(f fVar) {
        if (fVar == null) {
            return;
        }
        fVar.cancel();
    }

    /* JADX INFO: renamed from: e */
    public static <T> void m76706e(ExecutorService executorService, f<T> fVar) {
        m76707f(executorService, fVar, 0L, 0L, null);
    }

    /* JADX INFO: renamed from: f */
    public static <T> void m76707f(ExecutorService executorService, f<T> fVar, long j10, long j11, TimeUnit timeUnit) {
        Map<f, ExecutorService> map = f80542c;
        synchronized (map) {
            try {
                if (map.get(fVar) != null) {
                    Log.e("ThreadUtils", "Task can only be executed once.");
                    return;
                }
                map.put(fVar, executorService);
                if (j11 != 0) {
                    fVar.setSchedule(true);
                    f80544e.scheduleAtFixedRate(new b(executorService, fVar), timeUnit.toMillis(j10), timeUnit.toMillis(j11));
                } else if (j10 == 0) {
                    executorService.execute(fVar);
                } else {
                    f80544e.schedule(new a(executorService, fVar), timeUnit.toMillis(j10));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public static <T> void m76708g(f<T> fVar, int i10) {
        m76706e(m76713l(-8, i10), fVar);
    }

    /* JADX INFO: renamed from: h */
    public static <T> void m76709h(f<T> fVar) {
        m76706e(m76712k(-1), fVar);
    }

    /* JADX INFO: renamed from: i */
    public static ExecutorService m76710i() {
        return m76712k(-2);
    }

    /* JADX INFO: renamed from: j */
    public static Executor m76711j() {
        if (f80545f == null) {
            f80545f = new c();
        }
        return f80545f;
    }

    /* JADX INFO: renamed from: k */
    public static ExecutorService m76712k(int i10) {
        return m76713l(i10, 5);
    }

    /* JADX INFO: renamed from: l */
    public static ExecutorService m76713l(int i10, int i11) {
        ExecutorService executorServiceM76719d;
        Map<Integer, Map<Integer, ExecutorService>> map = f80541b;
        synchronized (map) {
            try {
                Map<Integer, ExecutorService> map2 = map.get(Integer.valueOf(i10));
                if (map2 == null) {
                    ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
                    executorServiceM76719d = g.m76719d(i10, i11);
                    concurrentHashMap.put(Integer.valueOf(i11), executorServiceM76719d);
                    map.put(Integer.valueOf(i10), concurrentHashMap);
                } else {
                    executorServiceM76719d = map2.get(Integer.valueOf(i11));
                    if (executorServiceM76719d == null) {
                        executorServiceM76719d = g.m76719d(i10, i11);
                        map2.put(Integer.valueOf(i11), executorServiceM76719d);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return executorServiceM76719d;
    }

    /* JADX INFO: renamed from: m */
    public static void m76714m(Runnable runnable) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            runnable.run();
        } else {
            f80540a.post(runnable);
        }
    }

    /* JADX INFO: renamed from: n */
    public static void m76715n(Runnable runnable, long j10) {
        f80540a.postDelayed(runnable, j10);
    }

    /* JADX INFO: renamed from: j8.w$d */
    public static final class d extends LinkedBlockingQueue<Runnable> {

        /* JADX INFO: renamed from: a */
        public volatile g f80550a;

        /* JADX INFO: renamed from: b */
        public int f80551b;

        public d(boolean z10) {
            this.f80551b = Integer.MAX_VALUE;
            if (z10) {
                this.f80551b = 0;
            }
        }

        @Override // java.util.concurrent.LinkedBlockingQueue, java.util.Queue, java.util.concurrent.BlockingQueue
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public boolean offer(Runnable runnable) {
            if (this.f80551b > size() || this.f80550a == null || this.f80550a.getPoolSize() >= this.f80550a.getMaximumPoolSize()) {
                return super.offer(runnable);
            }
            return false;
        }

        public d() {
            this.f80551b = Integer.MAX_VALUE;
        }
    }

    /* JADX INFO: renamed from: j8.w$h */
    public static final class h extends AtomicLong implements ThreadFactory {

        /* JADX INFO: renamed from: d */
        public static final AtomicInteger f80561d = new AtomicInteger(1);

        /* JADX INFO: renamed from: a */
        public final String f80562a;

        /* JADX INFO: renamed from: b */
        public final int f80563b;

        /* JADX INFO: renamed from: c */
        public final boolean f80564c;

        /* JADX INFO: renamed from: j8.w$h$a */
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

        /* JADX INFO: renamed from: j8.w$h$b */
        public class b implements Thread.UncaughtExceptionHandler {
            public b() {
            }

            @Override // java.lang.Thread.UncaughtExceptionHandler
            public void uncaughtException(Thread thread, Throwable th2) {
                System.out.println(th2);
            }
        }

        public h(String str, int i10, boolean z10) {
            this.f80562a = str + "-pool-" + f80561d.getAndIncrement() + "-thread-";
            this.f80563b = i10;
            this.f80564c = z10;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            a aVar = new a(runnable, this.f80562a + getAndIncrement());
            aVar.setDaemon(this.f80564c);
            aVar.setUncaughtExceptionHandler(new b());
            aVar.setPriority(this.f80563b);
            return aVar;
        }

        public h(String str, int i10) {
            this(str, i10, false);
        }
    }

    /* JADX INFO: renamed from: j8.w$f */
    public static abstract class f<T> implements Runnable {
        private static final int CANCELLED = 4;
        private static final int COMPLETING = 3;
        private static final int EXCEPTIONAL = 2;
        private static final int INTERRUPTED = 5;
        private static final int NEW = 0;
        private static final int RUNNING = 1;
        private static final int TIMEOUT = 6;
        private Executor deliver;
        private volatile boolean isSchedule;
        private e mTimeoutListener;
        private long mTimeoutMillis;
        private Timer mTimer;
        private volatile Thread runner;
        private final AtomicInteger state = new AtomicInteger(0);

        /* JADX INFO: renamed from: j8.w$f$a */
        public class a implements Runnable {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ Object f80552a;

            public a(Object obj) {
                this.f80552a = obj;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                f.this.onSuccess(this.f80552a);
            }
        }

        /* JADX INFO: renamed from: j8.w$f$b */
        public class b implements Runnable {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ Object f80554a;

            public b(Object obj) {
                this.f80554a = obj;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                f.this.onSuccess(this.f80554a);
                f.this.onDone();
            }
        }

        /* JADX INFO: renamed from: j8.w$f$c */
        public class c implements Runnable {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ Throwable f80556a;

            public c(Throwable th2) {
                this.f80556a = th2;
            }

            @Override // java.lang.Runnable
            public void run() {
                f.this.onFail(this.f80556a);
                f.this.onDone();
            }
        }

        /* JADX INFO: renamed from: j8.w$f$d */
        public class d implements Runnable {
            public d() {
            }

            @Override // java.lang.Runnable
            public void run() {
                f.this.onCancel();
                f.this.onDone();
            }
        }

        /* JADX INFO: renamed from: j8.w$f$e */
        public interface e {
        }

        public static /* synthetic */ e access$400(f fVar) {
            fVar.getClass();
            return null;
        }

        private Executor getDeliver() {
            Executor executor = this.deliver;
            return executor == null ? C14801w.m76711j() : executor;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSchedule(boolean z10) {
            this.isSchedule = z10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void timeout() {
            synchronized (this.state) {
                try {
                    if (this.state.get() > 1) {
                        return;
                    }
                    this.state.set(6);
                    if (this.runner != null) {
                        this.runner.interrupt();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public void cancel(boolean z10) {
            synchronized (this.state) {
                try {
                    if (this.state.get() > 1) {
                        return;
                    }
                    this.state.set(4);
                    if (z10 && this.runner != null) {
                        this.runner.interrupt();
                    }
                    getDeliver().execute(new d());
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public abstract T doInBackground() throws Throwable;

        public boolean isCanceled() {
            return this.state.get() >= 4;
        }

        public boolean isDone() {
            return this.state.get() > 1;
        }

        public abstract void onCancel();

        public void onDone() {
            C14801w.f80542c.remove(this);
            Timer timer = this.mTimer;
            if (timer != null) {
                timer.cancel();
                this.mTimer = null;
            }
        }

        public abstract void onFail(Throwable th2);

        public abstract void onSuccess(T t10);

        @Override // java.lang.Runnable
        public void run() {
            if (this.isSchedule) {
                Thread thread = this.runner;
                AtomicInteger atomicInteger = this.state;
                if (thread == null) {
                    if (!atomicInteger.compareAndSet(0, 1)) {
                        return;
                    } else {
                        this.runner = Thread.currentThread();
                    }
                } else if (atomicInteger.get() != 1) {
                    return;
                }
            } else if (!this.state.compareAndSet(0, 1)) {
                return;
            } else {
                this.runner = Thread.currentThread();
            }
            try {
                T tDoInBackground = doInBackground();
                boolean z10 = this.isSchedule;
                AtomicInteger atomicInteger2 = this.state;
                if (z10) {
                    if (atomicInteger2.get() != 1) {
                        return;
                    }
                    getDeliver().execute(new a(tDoInBackground));
                } else if (atomicInteger2.compareAndSet(1, 3)) {
                    getDeliver().execute(new b(tDoInBackground));
                }
            } catch (InterruptedException unused) {
                this.state.compareAndSet(4, 5);
            } catch (Throwable th2) {
                if (this.state.compareAndSet(1, 2)) {
                    getDeliver().execute(new c(th2));
                }
            }
        }

        public f<T> setDeliver(Executor executor) {
            this.deliver = executor;
            return this;
        }

        public f<T> setTimeout(long j10, e eVar) {
            this.mTimeoutMillis = j10;
            return this;
        }

        public void cancel() {
            cancel(true);
        }
    }
}
