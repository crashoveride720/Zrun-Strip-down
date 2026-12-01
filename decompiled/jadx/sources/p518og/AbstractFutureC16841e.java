package p518og;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import kg.AbstractC15397u;

/* JADX INFO: renamed from: og.e */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractFutureC16841e<V> extends AbstractC15397u implements Future<V> {
    /* JADX INFO: renamed from: b */
    public abstract Future<? extends V> mo84190b();

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z10) {
        return mo84190b().cancel(z10);
    }

    @Override // java.util.concurrent.Future
    public V get() throws ExecutionException, InterruptedException {
        return mo84190b().get();
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return mo84190b().isCancelled();
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return mo84190b().isDone();
    }

    @Override // java.util.concurrent.Future
    public V get(long j10, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        return mo84190b().get(j10, timeUnit);
    }
}
