package p766yo;

import p290dp.C13185e0;
import p290dp.C13205o0;

/* JADX INFO: renamed from: yo.b3 */
/* JADX INFO: loaded from: classes5.dex */
public final class C20821b3 {

    /* JADX INFO: renamed from: a */
    public static final C20821b3 f102026a = new C20821b3();

    /* JADX INFO: renamed from: b */
    public static final ThreadLocal<AbstractC20864k1> f102027b = C13205o0.m70906a(new C13185e0("ThreadLocalEventLoop"));

    /* JADX INFO: renamed from: a */
    public final AbstractC20864k1 m97779a() {
        return f102027b.get();
    }

    /* JADX INFO: renamed from: b */
    public final AbstractC20864k1 m97780b() {
        ThreadLocal<AbstractC20864k1> threadLocal = f102027b;
        AbstractC20864k1 abstractC20864k1 = threadLocal.get();
        if (abstractC20864k1 != null) {
            return abstractC20864k1;
        }
        AbstractC20864k1 abstractC20864k1M98016a = C20878n1.m98016a();
        threadLocal.set(abstractC20864k1M98016a);
        return abstractC20864k1M98016a;
    }

    /* JADX INFO: renamed from: c */
    public final void m97781c() {
        f102027b.set(null);
    }

    /* JADX INFO: renamed from: d */
    public final void m97782d(AbstractC20864k1 abstractC20864k1) {
        f102027b.set(abstractC20864k1);
    }
}
