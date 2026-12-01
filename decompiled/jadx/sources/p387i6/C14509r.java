package p387i6;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import p748y5.AbstractC20542j;

/* JADX INFO: renamed from: i6.r */
/* JADX INFO: loaded from: classes.dex */
public class C14509r {

    /* JADX INFO: renamed from: f */
    public static final String f79696f = AbstractC20542j.m96938f("WorkTimer");

    /* JADX INFO: renamed from: a */
    public final ThreadFactory f79697a;

    /* JADX INFO: renamed from: b */
    public final ScheduledExecutorService f79698b;

    /* JADX INFO: renamed from: c */
    public final Map<String, c> f79699c;

    /* JADX INFO: renamed from: d */
    public final Map<String, b> f79700d;

    /* JADX INFO: renamed from: e */
    public final Object f79701e;

    /* JADX INFO: renamed from: i6.r$a */
    public class a implements ThreadFactory {

        /* JADX INFO: renamed from: a */
        public int f79702a = 0;

        public a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread threadNewThread = Executors.defaultThreadFactory().newThread(runnable);
            threadNewThread.setName("WorkManager-WorkTimer-thread-" + this.f79702a);
            this.f79702a = this.f79702a + 1;
            return threadNewThread;
        }
    }

    /* JADX INFO: renamed from: i6.r$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo6890a(String str);
    }

    /* JADX INFO: renamed from: i6.r$c */
    public static class c implements Runnable {

        /* JADX INFO: renamed from: a */
        public final C14509r f79704a;

        /* JADX INFO: renamed from: b */
        public final String f79705b;

        public c(C14509r c14509r, String str) {
            this.f79704a = c14509r;
            this.f79705b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.f79704a.f79701e) {
                try {
                    if (this.f79704a.f79699c.remove(this.f79705b) != null) {
                        b bVarRemove = this.f79704a.f79700d.remove(this.f79705b);
                        if (bVarRemove != null) {
                            bVarRemove.mo6890a(this.f79705b);
                        }
                    } else {
                        AbstractC20542j.m96936c().mo96939a("WrkTimerRunnable", String.format("Timer with %s is already marked as complete.", this.f79705b), new Throwable[0]);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public C14509r() {
        a aVar = new a();
        this.f79697a = aVar;
        this.f79699c = new HashMap();
        this.f79700d = new HashMap();
        this.f79701e = new Object();
        this.f79698b = Executors.newSingleThreadScheduledExecutor(aVar);
    }

    /* JADX INFO: renamed from: a */
    public void m75853a() {
        if (this.f79698b.isShutdown()) {
            return;
        }
        this.f79698b.shutdownNow();
    }

    /* JADX INFO: renamed from: b */
    public void m75854b(String str, long j10, b bVar) {
        synchronized (this.f79701e) {
            AbstractC20542j.m96936c().mo96939a(f79696f, String.format("Starting timer for %s", str), new Throwable[0]);
            m75855c(str);
            c cVar = new c(this, str);
            this.f79699c.put(str, cVar);
            this.f79700d.put(str, bVar);
            this.f79698b.schedule(cVar, j10, TimeUnit.MILLISECONDS);
        }
    }

    /* JADX INFO: renamed from: c */
    public void m75855c(String str) {
        synchronized (this.f79701e) {
            try {
                if (this.f79699c.remove(str) != null) {
                    AbstractC20542j.m96936c().mo96939a(f79696f, String.format("Stopping timer for %s", str), new Throwable[0]);
                    this.f79700d.remove(str);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
