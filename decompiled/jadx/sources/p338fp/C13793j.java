package p338fp;

import java.util.concurrent.TimeUnit;
import p290dp.C13187f0;
import p290dp.C13191h0;
import to.C18912h;

/* JADX INFO: renamed from: fp.j */
/* JADX INFO: loaded from: classes5.dex */
public final class C13793j {

    /* JADX INFO: renamed from: a */
    public static final String f76736a = C13187f0.m70851e("kotlinx.coroutines.scheduler.default.name", "DefaultDispatcher");

    /* JADX INFO: renamed from: b */
    public static final long f76737b = C13191h0.m70863f("kotlinx.coroutines.scheduler.resolution.ns", 100000, 0, 0, 12, null);

    /* JADX INFO: renamed from: c */
    public static final int f76738c = C13191h0.m70862e("kotlinx.coroutines.scheduler.core.pool.size", C18912h.m91892d(C13187f0.m70847a(), 2), 1, 0, 8, null);

    /* JADX INFO: renamed from: d */
    public static final int f76739d = C13191h0.m70862e("kotlinx.coroutines.scheduler.max.pool.size", 2097150, 0, 2097150, 4, null);

    /* JADX INFO: renamed from: e */
    public static final long f76740e = TimeUnit.SECONDS.toNanos(C13191h0.m70863f("kotlinx.coroutines.scheduler.keep.alive.sec", 60, 0, 0, 12, null));

    /* JADX INFO: renamed from: f */
    public static AbstractC13790g f76741f = C13788e.f76727a;

    /* JADX INFO: renamed from: b */
    public static final AbstractRunnableC13791h m73224b(Runnable runnable, long j10, boolean z10) {
        return new C13792i(runnable, j10, z10);
    }

    /* JADX INFO: renamed from: c */
    public static final String m73225c(boolean z10) {
        return z10 ? "Blocking" : "Non-blocking";
    }
}
