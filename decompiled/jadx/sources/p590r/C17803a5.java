package p590r;

import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import p742y.C20303h1;

/* JADX INFO: renamed from: r.a5 */
/* JADX INFO: loaded from: classes.dex */
public final class C17803a5 {

    /* JADX INFO: renamed from: a */
    public final Executor f91622a;

    /* JADX INFO: renamed from: b */
    public final AtomicInteger f91623b;

    public C17803a5(Executor executor) {
        executor.getClass();
        this.f91622a = executor;
        this.f91623b = new AtomicInteger(0);
    }

    /* JADX INFO: renamed from: a */
    public final int m87077a() {
        return this.f91623b.get();
    }

    /* JADX INFO: renamed from: b */
    public final void m87078b() {
        this.f91623b.set(0);
        C20303h1.m95784a("VideoUsageControl", "resetDirectly: mVideoUsage reset!");
    }
}
