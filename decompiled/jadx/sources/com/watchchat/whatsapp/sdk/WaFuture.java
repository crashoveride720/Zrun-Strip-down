package com.watchchat.whatsapp.sdk;

import com.baidu.p057b.C3582i;
import com.watchchat.whatsapp.sdk.WaFuture;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes5.dex */
public final class WaFuture<T> implements Future<T> {

    /* JADX INFO: renamed from: a */
    public final Object f68863a = new Object();

    /* JADX INFO: renamed from: b */
    public final ArrayList f68864b = new ArrayList();

    /* JADX INFO: renamed from: c */
    public boolean f68865c;

    /* JADX INFO: renamed from: d */
    public boolean f68866d;

    /* JADX INFO: renamed from: e */
    public Object f68867e;

    /* JADX INFO: renamed from: f */
    public Throwable f68868f;

    public interface Combiner<A, B, R> {
        R apply(A a10, B b10);
    }

    public interface Completion<V> {
        void accept(V v10, Throwable th2);
    }

    public interface Mapper<I, O> {
        O apply(I i10);
    }

    public static final class WaFutureException extends RuntimeException {
        public WaFutureException(Throwable th2) {
            super(th2);
        }
    }

    public static <V> WaFuture<V> completedFuture(V v10) {
        WaFuture<V> waFuture = new WaFuture<>();
        waFuture.complete(v10);
        return waFuture;
    }

    public static <V> WaFuture<V> failedFuture(Throwable th2) {
        WaFuture<V> waFuture = new WaFuture<>();
        waFuture.completeExceptionally(th2);
        return waFuture;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m66206a(Object obj, Throwable th2, boolean z10) {
        synchronized (this.f68863a) {
            try {
                if (this.f68865c) {
                    return false;
                }
                this.f68865c = true;
                this.f68866d = z10;
                this.f68867e = obj;
                this.f68868f = th2;
                ArrayList arrayList = new ArrayList(this.f68864b);
                this.f68864b.clear();
                this.f68863a.notifyAll();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((Runnable) it.next()).run();
                }
                return true;
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ void m66207b(final WaFuture waFuture, Mapper mapper) {
        Throwable th2 = this.f68868f;
        if (th2 != null) {
            waFuture.completeExceptionally(th2);
            return;
        }
        try {
            WaFuture waFuture2 = (WaFuture) mapper.apply(this.f68867e);
            if (waFuture2 == null) {
                throw new NullPointerException("composed future");
            }
            waFuture2.whenComplete(new Completion() { // from class: ak.f0
                @Override // com.watchchat.whatsapp.sdk.WaFuture.Completion
                public final void accept(Object obj, Throwable th3) {
                    WaFuture.m66202a(this.f1029a, obj, th3);
                }
            });
        } catch (Throwable th3) {
            waFuture.completeExceptionally(th3);
        }
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z10) {
        return m66206a((Object) null, (Throwable) new CancellationException(), true);
    }

    public boolean complete(T t10) {
        return m66206a((Object) t10, (Throwable) null, false);
    }

    public boolean completeExceptionally(Throwable th2) {
        if (th2 != null) {
            return m66206a((Object) null, th2, false);
        }
        C3582i.m15514a("failure");
        return false;
    }

    @Override // java.util.concurrent.Future
    public T get(long j10, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        boolean z10;
        T t10;
        if (timeUnit == null) {
            C3582i.m15514a("unit");
            return null;
        }
        long nanos = timeUnit.toNanos(j10);
        long jNanoTime = System.nanoTime() + nanos;
        synchronized (this.f68863a) {
            while (true) {
                try {
                    z10 = this.f68865c;
                    if (z10 || nanos <= 0) {
                        break;
                    }
                    TimeUnit.NANOSECONDS.timedWait(this.f68863a, nanos);
                    nanos = jNanoTime - System.nanoTime();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (!z10) {
                throw new TimeoutException();
            }
            if (this.f68866d) {
                throw new CancellationException();
            }
            Throwable th3 = this.f68868f;
            if (th3 != null) {
                throw new ExecutionException(th3);
            }
            t10 = (T) this.f68867e;
        }
        return t10;
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        boolean z10;
        synchronized (this.f68863a) {
            z10 = this.f68866d;
        }
        return z10;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        boolean z10;
        synchronized (this.f68863a) {
            z10 = this.f68865c;
        }
        return z10;
    }

    public T join() {
        try {
            return get();
        } catch (InterruptedException e10) {
            Thread.currentThread().interrupt();
            throw new WaFutureException(e10);
        } catch (ExecutionException e11) {
            throw new WaFutureException(e11.getCause());
        }
    }

    public <U> WaFuture<U> thenApply(final Mapper<? super T, ? extends U> mapper) {
        if (mapper == null) {
            C3582i.m15514a("mapper");
            return null;
        }
        final WaFuture<U> waFuture = new WaFuture<>();
        m66205a(new Runnable() { // from class: ak.b0
            @Override // java.lang.Runnable
            public final void run() {
                this.f1007a.m66204a(waFuture, mapper);
            }
        });
        return waFuture;
    }

    public <U, R> WaFuture<R> thenCombine(final WaFuture<U> waFuture, final Combiner<? super T, ? super U, ? extends R> combiner) {
        if (waFuture == null) {
            C3582i.m15514a("other");
            return null;
        }
        if (combiner != null) {
            return thenCompose(new Mapper() { // from class: ak.e0
                @Override // com.watchchat.whatsapp.sdk.WaFuture.Mapper
                public final Object apply(Object obj) {
                    return this.f1024a.thenApply(new WaFuture.Mapper() { // from class: ak.c0
                        @Override // com.watchchat.whatsapp.sdk.WaFuture.Mapper
                        public final Object apply(Object obj2) {
                            return combiner.apply(obj, obj2);
                        }
                    });
                }
            });
        }
        C3582i.m15514a("combiner");
        return null;
    }

    public <U> WaFuture<U> thenCompose(final Mapper<? super T, WaFuture<U>> mapper) {
        if (mapper == null) {
            C3582i.m15514a("mapper");
            return null;
        }
        final WaFuture<U> waFuture = new WaFuture<>();
        m66205a(new Runnable() { // from class: ak.d0
            @Override // java.lang.Runnable
            public final void run() {
                this.f1017a.m66207b(waFuture, mapper);
            }
        });
        return waFuture;
    }

    public WaFuture<T> toCompletableFuture() {
        return this;
    }

    public WaFuture<T> whenComplete(final Completion<? super T> completion) {
        if (completion == null) {
            C3582i.m15514a("callback");
            return null;
        }
        final WaFuture<T> waFuture = new WaFuture<>();
        m66205a(new Runnable() { // from class: ak.g0
            @Override // java.lang.Runnable
            public final void run() {
                this.f1034a.m66203a(completion, waFuture);
            }
        });
        return waFuture;
    }

    /* JADX INFO: renamed from: a */
    public final void m66205a(Runnable runnable) {
        boolean z10;
        synchronized (this.f68863a) {
            try {
                z10 = this.f68865c;
                if (!z10) {
                    this.f68864b.add(runnable);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (z10) {
            runnable.run();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public final /* synthetic */ void m66204a(WaFuture waFuture, Mapper mapper) {
        Throwable th2 = this.f68868f;
        if (th2 != null) {
            waFuture.completeExceptionally(th2);
            return;
        }
        try {
            waFuture.complete(mapper.apply(this.f68867e));
        } catch (Throwable th3) {
            waFuture.completeExceptionally(th3);
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m66202a(WaFuture waFuture, Object obj, Throwable th2) {
        if (th2 == null) {
            waFuture.complete(obj);
        } else {
            waFuture.completeExceptionally(th2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public final /* synthetic */ void m66203a(Completion completion, WaFuture waFuture) {
        try {
            completion.accept(this.f68867e, this.f68868f);
            Throwable th2 = this.f68868f;
            if (th2 == null) {
                waFuture.complete(this.f68867e);
            } else {
                waFuture.completeExceptionally(th2);
            }
        } catch (Throwable th3) {
            th = th3;
            Throwable th4 = this.f68868f;
            if (th4 != null && th != th4) {
                th4.addSuppressed(th);
            }
            Throwable th5 = this.f68868f;
            if (th5 != null) {
                th = th5;
            }
            waFuture.completeExceptionally(th);
        }
    }

    @Override // java.util.concurrent.Future
    public T get() throws ExecutionException, InterruptedException {
        T t10;
        synchronized (this.f68863a) {
            while (!this.f68865c) {
                try {
                    this.f68863a.wait();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (this.f68866d) {
                throw new CancellationException();
            }
            Throwable th3 = this.f68868f;
            if (th3 != null) {
                throw new ExecutionException(th3);
            }
            t10 = (T) this.f68867e;
        }
        return t10;
    }
}
