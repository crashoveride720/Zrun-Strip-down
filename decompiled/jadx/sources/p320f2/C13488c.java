package p320f2;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: f2.c */
/* JADX INFO: loaded from: classes.dex */
public class C13488c {

    /* JADX INFO: renamed from: f2.c$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static Handler m72184a(Looper looper) {
            return Handler.createAsync(looper);
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ Thread m72181a(String str, Runnable runnable) {
        Thread thread = new Thread(runnable, str);
        thread.setPriority(10);
        return thread;
    }

    /* JADX INFO: renamed from: b */
    public static ThreadPoolExecutor m72182b(final String str) {
        ThreadFactory threadFactory = new ThreadFactory() { // from class: f2.a
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return C13488c.m72181a(str, runnable);
            }
        };
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), threadFactory);
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        return threadPoolExecutor;
    }

    /* JADX INFO: renamed from: c */
    public static Handler m72183c() {
        return Build.VERSION.SDK_INT >= 28 ? a.m72184a(Looper.getMainLooper()) : new Handler(Looper.getMainLooper());
    }
}
