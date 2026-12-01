package p599r8;

import android.os.Process;
import android.os.StrictMode;
import android.text.TextUtils;
import android.util.Log;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;
import p270d0.C12938c;
import p278d8.C13026c;
import p614rp.C18229i;

/* JADX INFO: renamed from: r8.a */
/* JADX INFO: loaded from: classes3.dex */
public final class ExecutorServiceC18022a implements ExecutorService, AutoCloseable {

    /* JADX INFO: renamed from: b */
    public static final long f92579b = 10000;

    /* JADX INFO: renamed from: c */
    public static volatile int f92580c;

    /* JADX INFO: renamed from: a */
    public final ExecutorService f92581a;

    /* JADX INFO: renamed from: r8.a$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final boolean f92582a;

        /* JADX INFO: renamed from: b */
        public int f92583b;

        /* JADX INFO: renamed from: c */
        public int f92584c;

        /* JADX INFO: renamed from: d */
        public ThreadFactory f92585d = new c();

        /* JADX INFO: renamed from: e */
        public e f92586e = e.f92600d;

        /* JADX INFO: renamed from: f */
        public String f92587f;

        /* JADX INFO: renamed from: g */
        public long f92588g;

        public b(boolean z10) {
            this.f92582a = z10;
        }

        /* JADX INFO: renamed from: a */
        public ExecutorServiceC18022a m87889a() {
            if (TextUtils.isEmpty(this.f92587f)) {
                C18229i.m88596a("Name must be non-null and non-empty, but given: ", this.f92587f);
                return null;
            }
            ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(this.f92583b, this.f92584c, this.f92588g, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new d(this.f92585d, this.f92587f, this.f92586e, this.f92582a));
            if (this.f92588g != 0) {
                threadPoolExecutor.allowCoreThreadTimeOut(true);
            }
            return new ExecutorServiceC18022a(threadPoolExecutor);
        }

        /* JADX INFO: renamed from: b */
        public b m87890b(String str) {
            this.f92587f = str;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public b m87891c(int i10) {
            this.f92583b = i10;
            this.f92584c = i10;
            return this;
        }
    }

    /* JADX INFO: renamed from: r8.a$c */
    public static final class c implements ThreadFactory {

        /* JADX INFO: renamed from: r8.a$c$a */
        public class a extends Thread {
            public a(Runnable runnable) {
                super(runnable);
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                Process.setThreadPriority(9);
                super.run();
            }
        }

        public c() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new a(runnable);
        }
    }

    /* JADX INFO: renamed from: r8.a$d */
    public static final class d implements ThreadFactory {

        /* JADX INFO: renamed from: a */
        public final ThreadFactory f92590a;

        /* JADX INFO: renamed from: b */
        public final String f92591b;

        /* JADX INFO: renamed from: c */
        public final e f92592c;

        /* JADX INFO: renamed from: d */
        public final boolean f92593d;

        /* JADX INFO: renamed from: e */
        public final AtomicInteger f92594e = new AtomicInteger();

        /* JADX INFO: renamed from: r8.a$d$a */
        public class a implements Runnable {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ Runnable f92595a;

            public a(Runnable runnable) {
                this.f92595a = runnable;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (d.this.f92593d) {
                    StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder().detectNetwork().penaltyDeath().build());
                }
                try {
                    this.f92595a.run();
                } catch (Throwable th2) {
                    d.this.f92592c.mo87892a(th2);
                }
            }
        }

        public d(ThreadFactory threadFactory, String str, e eVar, boolean z10) {
            this.f92590a = threadFactory;
            this.f92591b = str;
            this.f92592c = eVar;
            this.f92593d = z10;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread threadNewThread = this.f92590a.newThread(new a(runnable));
            threadNewThread.setName("glide-" + this.f92591b + "-thread-" + this.f92594e.getAndIncrement());
            return threadNewThread;
        }
    }

    /* JADX INFO: renamed from: r8.a$e */
    public interface e {

        /* JADX INFO: renamed from: a */
        public static final e f92597a = new a();

        /* JADX INFO: renamed from: b */
        public static final e f92598b;

        /* JADX INFO: renamed from: c */
        public static final e f92599c;

        /* JADX INFO: renamed from: d */
        public static final e f92600d;

        /* JADX INFO: renamed from: r8.a$e$a */
        public class a implements e {
            @Override // p599r8.ExecutorServiceC18022a.e
            /* JADX INFO: renamed from: a */
            public void mo87892a(Throwable th2) {
            }
        }

        /* JADX INFO: renamed from: r8.a$e$b */
        public class b implements e {
            @Override // p599r8.ExecutorServiceC18022a.e
            /* JADX INFO: renamed from: a */
            public void mo87892a(Throwable th2) {
                if (th2 == null || !Log.isLoggable("GlideExecutor", 6)) {
                    return;
                }
                Log.e("GlideExecutor", "Request threw uncaught throwable", th2);
            }
        }

        /* JADX INFO: renamed from: r8.a$e$c */
        public class c implements e {
            @Override // p599r8.ExecutorServiceC18022a.e
            /* JADX INFO: renamed from: a */
            public void mo87892a(Throwable th2) {
                if (th2 == null) {
                    return;
                }
                C13026c.m70180a("Request threw uncaught throwable", th2);
            }
        }

        static {
            b bVar = new b();
            f92598b = bVar;
            f92599c = new c();
            f92600d = bVar;
        }

        /* JADX INFO: renamed from: a */
        void mo87892a(Throwable th2);
    }

    public ExecutorServiceC18022a(ExecutorService executorService) {
        this.f92581a = executorService;
    }

    /* JADX INFO: renamed from: D */
    public static b m87880D() {
        return new b(true).m87891c(1).m87890b("disk-cache");
    }

    /* JADX INFO: renamed from: F */
    public static ExecutorServiceC18022a m87881F() {
        return m87880D().m87889a();
    }

    /* JADX INFO: renamed from: P */
    public static b m87882P() {
        return new b(false).m87891c(m87886j()).m87890b("source");
    }

    /* JADX INFO: renamed from: W */
    public static ExecutorServiceC18022a m87883W() {
        return m87882P().m87889a();
    }

    /* JADX INFO: renamed from: a0 */
    public static ExecutorServiceC18022a m87884a0() {
        return new ExecutorServiceC18022a(new ThreadPoolExecutor(0, Integer.MAX_VALUE, f92579b, TimeUnit.MILLISECONDS, new SynchronousQueue(), new d(new c(), "source-unlimited", e.f92600d, false)));
    }

    /* JADX INFO: renamed from: g */
    public static int m87885g() {
        return m87886j() >= 4 ? 2 : 1;
    }

    /* JADX INFO: renamed from: j */
    public static int m87886j() {
        if (f92580c == 0) {
            f92580c = Math.min(4, C18023b.m87893a());
        }
        return f92580c;
    }

    /* JADX INFO: renamed from: m */
    public static b m87887m() {
        return new b(true).m87891c(m87885g()).m87890b("animation");
    }

    /* JADX INFO: renamed from: n */
    public static ExecutorServiceC18022a m87888n() {
        return m87887m().m87889a();
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean awaitTermination(long j10, TimeUnit timeUnit) throws InterruptedException {
        return this.f92581a.awaitTermination(j10, timeUnit);
    }

    @Override // java.lang.AutoCloseable
    public /* synthetic */ void close() {
        C12938c.m69831a(this);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f92581a.execute(runnable);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> collection) throws InterruptedException {
        return this.f92581a.invokeAll(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> T invokeAny(Collection<? extends Callable<T>> collection) throws ExecutionException, InterruptedException {
        return (T) this.f92581a.invokeAny(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isShutdown() {
        return this.f92581a.isShutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isTerminated() {
        return this.f92581a.isTerminated();
    }

    @Override // java.util.concurrent.ExecutorService
    public void shutdown() {
        this.f92581a.shutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public List<Runnable> shutdownNow() {
        return this.f92581a.shutdownNow();
    }

    @Override // java.util.concurrent.ExecutorService
    public Future<?> submit(Runnable runnable) {
        return this.f92581a.submit(runnable);
    }

    public String toString() {
        return this.f92581a.toString();
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> collection, long j10, TimeUnit timeUnit) throws InterruptedException {
        return this.f92581a.invokeAll(collection, j10, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> T invokeAny(Collection<? extends Callable<T>> collection, long j10, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        return (T) this.f92581a.invokeAny(collection, j10, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> Future<T> submit(Runnable runnable, T t10) {
        return this.f92581a.submit(runnable, t10);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> Future<T> submit(Callable<T> callable) {
        return this.f92581a.submit(callable);
    }
}
