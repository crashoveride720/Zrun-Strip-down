package p445l;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: l.d */
/* JADX INFO: loaded from: classes.dex */
public class C15586d extends AbstractC15587e {

    /* JADX INFO: renamed from: a */
    public final Object f83452a = new Object();

    /* JADX INFO: renamed from: b */
    public final ExecutorService f83453b = Executors.newFixedThreadPool(4, new a());

    /* JADX INFO: renamed from: c */
    public volatile Handler f83454c;

    /* JADX INFO: renamed from: l.d$a */
    public class a implements ThreadFactory {

        /* JADX INFO: renamed from: a */
        public final AtomicInteger f83455a = new AtomicInteger(0);

        public a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable);
            thread.setName("arch_disk_io_" + this.f83455a.getAndIncrement());
            return thread;
        }
    }

    /* JADX INFO: renamed from: l.d$b */
    public static class b {
        /* JADX INFO: renamed from: a */
        public static Handler m80082a(Looper looper) {
            return Handler.createAsync(looper);
        }
    }

    /* JADX INFO: renamed from: d */
    public static Handler m80081d(Looper looper) {
        if (Build.VERSION.SDK_INT >= 28) {
            return b.m80082a(looper);
        }
        try {
            return (Handler) Handler.class.getDeclaredConstructor(Looper.class, Handler.Callback.class, Boolean.TYPE).newInstance(looper, null, Boolean.TRUE);
        } catch (IllegalAccessException | InstantiationException | NoSuchMethodException unused) {
            return new Handler(looper);
        } catch (InvocationTargetException unused2) {
            return new Handler(looper);
        }
    }

    @Override // p445l.AbstractC15587e
    /* JADX INFO: renamed from: a */
    public void mo80078a(Runnable runnable) {
        this.f83453b.execute(runnable);
    }

    @Override // p445l.AbstractC15587e
    /* JADX INFO: renamed from: b */
    public boolean mo80079b() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    @Override // p445l.AbstractC15587e
    /* JADX INFO: renamed from: c */
    public void mo80080c(Runnable runnable) {
        if (this.f83454c == null) {
            synchronized (this.f83452a) {
                try {
                    if (this.f83454c == null) {
                        this.f83454c = m80081d(Looper.getMainLooper());
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        this.f83454c.post(runnable);
    }
}
