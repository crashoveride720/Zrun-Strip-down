package p290dp;

import java.util.Collection;
import java.util.ServiceLoader;
import p666uo.C19134r;
import p666uo.C19138v;
import p766yo.InterfaceC20863k0;

/* JADX INFO: renamed from: dp.f */
/* JADX INFO: loaded from: classes5.dex */
public final class C13186f {

    /* JADX INFO: renamed from: a */
    public static final Collection<InterfaceC20863k0> f74287a = C19138v.m92601I(C19134r.m92581g(ServiceLoader.load(InterfaceC20863k0.class, InterfaceC20863k0.class.getClassLoader()).iterator()));

    /* JADX INFO: renamed from: a */
    public static final Collection<InterfaceC20863k0> m70845a() {
        return f74287a;
    }

    /* JADX INFO: renamed from: b */
    public static final void m70846b(Throwable th2) {
        Thread threadCurrentThread = Thread.currentThread();
        threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th2);
    }
}
