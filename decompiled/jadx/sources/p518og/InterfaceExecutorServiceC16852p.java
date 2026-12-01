package p518og;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;

/* JADX INFO: renamed from: og.p */
/* JADX INFO: loaded from: classes4.dex */
public interface InterfaceExecutorServiceC16852p extends ExecutorService, AutoCloseable {
    <T> InterfaceFutureC16850n<T> submit(Callable<T> callable);
}
