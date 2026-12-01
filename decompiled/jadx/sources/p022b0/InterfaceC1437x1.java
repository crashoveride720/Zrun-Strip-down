package p022b0;

import java.util.concurrent.Executor;

/* JADX INFO: renamed from: b0.x1 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC1437x1<T> {

    /* JADX INFO: renamed from: b0.x1$a */
    public interface a<T> {
        /* JADX INFO: renamed from: a */
        void mo3197a(T t10);

        void onError(Throwable th2);
    }

    /* JADX INFO: renamed from: a */
    void mo7554a(Executor executor, a<? super T> aVar);

    /* JADX INFO: renamed from: b */
    void mo7555b(a<? super T> aVar);
}
