package p592r1;

import android.os.Handler;
import android.os.Process;
import com.baidu.p057b.p065d.C3573d;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p630t1.C18595i;
import p630t1.InterfaceC18587a;

/* JADX INFO: renamed from: r1.h */
/* JADX INFO: loaded from: classes.dex */
public class C17972h {

    /* JADX INFO: renamed from: r1.h$a */
    public static class a implements ThreadFactory {

        /* JADX INFO: renamed from: a */
        public String f92234a;

        /* JADX INFO: renamed from: b */
        public int f92235b;

        /* JADX INFO: renamed from: r1.h$a$a, reason: collision with other inner class name */
        public static class C21768a extends Thread {

            /* JADX INFO: renamed from: a */
            public final int f92236a;

            public C21768a(Runnable runnable, String str, int i10) {
                super(runnable, str);
                this.f92236a = i10;
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                Process.setThreadPriority(this.f92236a);
                super.run();
            }
        }

        public a(String str, int i10) {
            this.f92234a = str;
            this.f92235b = i10;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new C21768a(runnable, this.f92234a, this.f92235b);
        }
    }

    /* JADX INFO: renamed from: r1.h$b */
    public static class b implements Executor {

        /* JADX INFO: renamed from: a */
        public final Handler f92237a;

        public b(Handler handler) {
            this.f92237a = (Handler) C18595i.m90007g(handler);
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            if (this.f92237a.post((Runnable) C18595i.m90007g(runnable))) {
                return;
            }
            throw new RejectedExecutionException(this.f92237a + " is shutting down");
        }
    }

    /* JADX INFO: renamed from: r1.h$c */
    public static class c<T> implements Runnable {

        /* JADX INFO: renamed from: a */
        public Callable<T> f92238a;

        /* JADX INFO: renamed from: b */
        public InterfaceC18587a<T> f92239b;

        /* JADX INFO: renamed from: c */
        public Handler f92240c;

        /* JADX INFO: renamed from: r1.h$c$a */
        public class a implements Runnable {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC18587a f92241a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ Object f92242b;

            public a(InterfaceC18587a interfaceC18587a, Object obj) {
                this.f92241a = interfaceC18587a;
                this.f92242b = obj;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                this.f92241a.accept(this.f92242b);
            }
        }

        public c(Handler handler, Callable<T> callable, InterfaceC18587a<T> interfaceC18587a) {
            this.f92238a = callable;
            this.f92239b = interfaceC18587a;
            this.f92240c = handler;
        }

        @Override // java.lang.Runnable
        public void run() {
            T tCall;
            try {
                tCall = this.f92238a.call();
            } catch (Exception unused) {
                tCall = null;
            }
            this.f92240c.post(new a(this.f92239b, tCall));
        }
    }

    /* JADX INFO: renamed from: a */
    public static ThreadPoolExecutor m87624a(String str, int i10, int i11) {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, i11, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), new a(str, i10));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        return threadPoolExecutor;
    }

    /* JADX INFO: renamed from: b */
    public static Executor m87625b(Handler handler) {
        return new b(handler);
    }

    /* JADX INFO: renamed from: c */
    public static <T> void m87626c(Executor executor, Callable<T> callable, InterfaceC18587a<T> interfaceC18587a) {
        executor.execute(new c(C17966b.m87582a(), callable, interfaceC18587a));
    }

    /* JADX INFO: renamed from: d */
    public static <T> T m87627d(ExecutorService executorService, Callable<T> callable, int i10) throws InterruptedException {
        try {
            return executorService.submit(callable).get(i10, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e10) {
            throw e10;
        } catch (ExecutionException e11) {
            C3573d.m15456a(e11);
            return null;
        } catch (TimeoutException unused) {
            throw new InterruptedException("timeout");
        }
    }
}
