package p270d0;

import android.os.Handler;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: renamed from: d0.a */
/* JADX INFO: loaded from: classes.dex */
public final class C12936a {
    /* JADX INFO: renamed from: a */
    public static Executor m69824a() {
        return ExecutorC12937b.m69830a();
    }

    /* JADX INFO: renamed from: b */
    public static Executor m69825b() {
        return ExecutorC12940e.m69836a();
    }

    /* JADX INFO: renamed from: c */
    public static Executor m69826c() {
        return ExecutorC12941f.m69837a();
    }

    /* JADX INFO: renamed from: d */
    public static ScheduledExecutorService m69827d() {
        return C12942g.m69838a();
    }

    /* JADX INFO: renamed from: e */
    public static ScheduledExecutorService m69828e(Handler handler) {
        return new ScheduledExecutorServiceC12939d(handler);
    }

    /* JADX INFO: renamed from: f */
    public static Executor m69829f(Executor executor) {
        return new ExecutorC12943h(executor);
    }
}
