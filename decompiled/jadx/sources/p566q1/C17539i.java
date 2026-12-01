package p566q1;

import android.os.Handler;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import p630t1.C18595i;

/* JADX INFO: renamed from: q1.i */
/* JADX INFO: loaded from: classes.dex */
public final class C17539i {

    /* JADX INFO: renamed from: q1.i$a */
    public static class a implements Executor {

        /* JADX INFO: renamed from: a */
        public final Handler f89353a;

        public a(Handler handler) {
            this.f89353a = (Handler) C18595i.m90007g(handler);
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            if (this.f89353a.post((Runnable) C18595i.m90007g(runnable))) {
                return;
            }
            throw new RejectedExecutionException(this.f89353a + " is shutting down");
        }
    }

    /* JADX INFO: renamed from: a */
    public static Executor m85578a(Handler handler) {
        return new a(handler);
    }
}
