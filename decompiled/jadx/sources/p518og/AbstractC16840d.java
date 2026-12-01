package p518og;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: renamed from: og.d */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC16840d<V> extends AbstractC16845i<V> {

    /* JADX INFO: renamed from: og.d$a */
    public static abstract class a<V> extends AbstractC16840d<V> implements AbstractC16837a.i<V> {
        @Override // p518og.AbstractC16837a, java.util.concurrent.Future
        public final boolean cancel(boolean z10) {
            return super.cancel(z10);
        }

        @Override // p518og.AbstractC16837a, p518og.InterfaceFutureC16850n
        /* JADX INFO: renamed from: e */
        public final void mo245e(Runnable runnable, Executor executor) {
            super.mo245e(runnable, executor);
        }

        @Override // p518og.AbstractC16837a, java.util.concurrent.Future
        public final V get() throws ExecutionException, InterruptedException {
            return (V) super.get();
        }

        @Override // p518og.AbstractC16837a, java.util.concurrent.Future
        public final boolean isCancelled() {
            return super.isCancelled();
        }

        @Override // p518og.AbstractC16837a, java.util.concurrent.Future
        public final boolean isDone() {
            return super.isDone();
        }

        @Override // p518og.AbstractC16837a, java.util.concurrent.Future
        public final V get(long j10, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
            return (V) super.get(j10, timeUnit);
        }
    }
}
