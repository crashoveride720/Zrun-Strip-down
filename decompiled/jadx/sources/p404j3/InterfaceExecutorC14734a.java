package p404j3;

import java.util.concurrent.Executor;
import p631t2.InterfaceC18624n;

/* JADX INFO: renamed from: j3.a */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceExecutorC14734a extends Executor {

    /* JADX INFO: renamed from: j3.a$a */
    public class a implements InterfaceExecutorC14734a {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Executor f80351a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC18624n f80352b;

        public a(Executor executor, InterfaceC18624n interfaceC18624n) {
            this.f80351a = executor;
            this.f80352b = interfaceC18624n;
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            this.f80351a.execute(runnable);
        }

        @Override // p404j3.InterfaceExecutorC14734a
        public void release() {
            this.f80352b.accept(this.f80351a);
        }
    }

    /* JADX INFO: renamed from: q0 */
    static <T extends Executor> InterfaceExecutorC14734a m76459q0(T t10, InterfaceC18624n<T> interfaceC18624n) {
        return new a(t10, interfaceC18624n);
    }

    void release();
}
