package p038c0;

import android.os.Handler;
import android.os.Looper;
import p630t1.C18595i;

/* JADX INFO: renamed from: c0.p */
/* JADX INFO: loaded from: classes.dex */
public final class C2082p {
    /* JADX INFO: renamed from: a */
    public static void m8933a() {
        C18595i.m90010j(m8935c(), "Not in application's main thread");
    }

    /* JADX INFO: renamed from: b */
    public static Handler m8934b() {
        return new Handler(Looper.getMainLooper());
    }

    /* JADX INFO: renamed from: c */
    public static boolean m8935c() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    /* JADX INFO: renamed from: d */
    public static void m8936d(Runnable runnable) {
        if (m8935c()) {
            runnable.run();
        } else {
            C18595i.m90010j(m8934b().post(runnable), "Unable to post to main thread");
        }
    }
}
