package p583qj;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16556a;
import p739xn.C20221e0;

/* JADX INFO: renamed from: qj.k */
/* JADX INFO: loaded from: classes3.dex */
public final class C17712k {

    /* JADX INFO: renamed from: a */
    public static final int f90443a;

    /* JADX INFO: renamed from: b */
    public static final int f90444b;

    /* JADX INFO: renamed from: c */
    public static final int f90445c;

    /* JADX INFO: renamed from: d */
    public static final int f90446d;

    /* JADX INFO: renamed from: e */
    public static long f90447e;

    /* JADX INFO: renamed from: f */
    public static int f90448f;

    /* JADX INFO: renamed from: g */
    public static ExecutorService f90449g;

    /* JADX INFO: renamed from: h */
    public static final Handler f90450h;

    /* JADX INFO: renamed from: i */
    public static ThreadPoolExecutor f90451i;

    /* JADX INFO: renamed from: qj.k$a */
    public static final class a extends AbstractC15528u implements InterfaceC16556a<C20221e0> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ Exception f90452f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Exception exc) {
            super(0);
            this.f90452f = exc;
        }

        /* JADX INFO: renamed from: b */
        public final void m86370b() {
            this.f90452f.printStackTrace();
        }

        @Override // no.InterfaceC16556a
        public /* bridge */ /* synthetic */ C20221e0 invoke() {
            m86370b();
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: qj.k$b */
    public static final class b implements ThreadFactory {

        /* JADX INFO: renamed from: a */
        public final AtomicInteger f90453a = new AtomicInteger(1);

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ String f90454b;

        public b(String str) {
            this.f90454b = str;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            runnable.getClass();
            return new Thread(runnable, this.f90454b + " #" + this.f90453a.getAndIncrement());
        }
    }

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        f90443a = iAvailableProcessors;
        int iMax = Math.max(3, Math.min(iAvailableProcessors - 1, 6));
        f90444b = iMax;
        f90445c = iAvailableProcessors * 4;
        f90446d = iAvailableProcessors * 8;
        f90447e = 30L;
        f90448f = 10;
        f90449g = new ExecutorServiceC17702a();
        f90450h = new Handler(Looper.getMainLooper());
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(iMax, Integer.MAX_VALUE, f90447e, TimeUnit.SECONDS, new LinkedBlockingDeque(f90448f), m86369k("TheRouterLibThread"));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        f90451i = threadPoolExecutor;
    }

    /* JADX INFO: renamed from: f */
    public static final void m86364f(Runnable runnable) {
        runnable.getClass();
        try {
            f90449g.execute(runnable);
        } catch (Exception e10) {
            C17710i.m86350c("TheRouterThreadPool", "rejected execute runnable", new a(e10));
        }
    }

    /* JADX INFO: renamed from: g */
    public static final boolean m86365g(Runnable runnable) {
        runnable.getClass();
        if (!C15526s.m79938b(Thread.currentThread(), Looper.getMainLooper().getThread())) {
            return f90450h.post(runnable);
        }
        runnable.run();
        return true;
    }

    /* JADX INFO: renamed from: h */
    public static final long m86366h() {
        return f90447e;
    }

    /* JADX INFO: renamed from: i */
    public static final int m86367i() {
        return f90448f;
    }

    /* JADX INFO: renamed from: j */
    public static final String m86368j(StackTraceElement[] stackTraceElementArr) {
        StringBuilder sb2 = new StringBuilder();
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            sb2.append(stackTraceElement);
            sb2.append('\n');
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: k */
    public static final ThreadFactory m86369k(String str) {
        str.getClass();
        return new b(str);
    }
}
