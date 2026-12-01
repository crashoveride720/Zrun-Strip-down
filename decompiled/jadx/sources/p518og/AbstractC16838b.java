package p518og;

import java.util.concurrent.AbstractExecutorService;
import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;
import p270d0.C12938c;

/* JADX INFO: renamed from: og.b */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC16838b extends AbstractExecutorService implements InterfaceExecutorServiceC16852p, AutoCloseable {
    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceFutureC16850n<?> submit(Runnable runnable) {
        return (InterfaceFutureC16850n) super.submit(runnable);
    }

    @Override // java.lang.AutoCloseable
    public /* synthetic */ void close() {
        C12938c.m69831a(this);
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public <T> InterfaceFutureC16850n<T> submit(Runnable runnable, T t10) {
        return (InterfaceFutureC16850n) super.submit(runnable, t10);
    }

    @Override // java.util.concurrent.AbstractExecutorService
    public final <T> RunnableFuture<T> newTaskFor(Runnable runnable, T t10) {
        return RunnableFutureC16858v.m84217C(runnable, t10);
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public <T> InterfaceFutureC16850n<T> submit(Callable<T> callable) {
        return (InterfaceFutureC16850n) super.submit((Callable) callable);
    }

    @Override // java.util.concurrent.AbstractExecutorService
    public final <T> RunnableFuture<T> newTaskFor(Callable<T> callable) {
        return RunnableFutureC16858v.m84218D(callable);
    }
}
