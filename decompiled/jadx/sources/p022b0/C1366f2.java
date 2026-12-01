package p022b0;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import p630t1.InterfaceC18587a;
import p742y.C20303h1;

/* JADX INFO: renamed from: b0.f2 */
/* JADX INFO: loaded from: classes.dex */
public final class C1366f2 {

    /* JADX INFO: renamed from: b */
    public static final C1361e2 f6306b = C1361e2.m7267b();

    /* JADX INFO: renamed from: c */
    public static final C1366f2 f6307c = new C1366f2();

    /* JADX INFO: renamed from: a */
    public final C1429v1<C1361e2> f6308a = C1429v1.m7605h(f6306b);

    /* JADX INFO: renamed from: b0.f2$a */
    public static class a<T> implements InterfaceC1437x1.a<T> {

        /* JADX INFO: renamed from: a */
        public final InterfaceC18587a<T> f6309a;

        public a(InterfaceC18587a<T> interfaceC18587a) {
            this.f6309a = interfaceC18587a;
        }

        @Override // p022b0.InterfaceC1437x1.a
        /* JADX INFO: renamed from: a */
        public void mo3197a(T t10) {
            this.f6309a.accept(t10);
        }

        @Override // p022b0.InterfaceC1437x1.a
        public void onError(Throwable th2) {
            C20303h1.m95787d("ObserverToConsumerAdapter", "Unexpected error in Observable", th2);
        }
    }

    /* JADX INFO: renamed from: b */
    public static C1366f2 m7287b() {
        return f6307c;
    }

    /* JADX INFO: renamed from: a */
    public C1361e2 m7288a() {
        try {
            return this.f6308a.m7564c().get();
        } catch (InterruptedException | ExecutionException e10) {
            throw new AssertionError("Unexpected error in QuirkSettings StateObservable", e10);
        }
    }

    /* JADX INFO: renamed from: c */
    public void m7289c(Executor executor, InterfaceC18587a<C1361e2> interfaceC18587a) {
        this.f6308a.mo7554a(executor, new a(interfaceC18587a));
    }

    /* JADX INFO: renamed from: d */
    public void m7290d(C1361e2 c1361e2) {
        this.f6308a.m7606g(c1361e2);
    }
}
