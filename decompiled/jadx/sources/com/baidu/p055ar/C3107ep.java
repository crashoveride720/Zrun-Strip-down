package com.baidu.p055ar;

import com.baidu.p055ar.ihttp.HttpException;
import com.baidu.p055ar.ihttp.IProgressCallback;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.baidu.ar.ep */
/* JADX INFO: loaded from: classes.dex */
public class C3107ep {

    /* JADX INFO: renamed from: rH */
    private ExecutorService f14811rH;

    /* JADX INFO: renamed from: rI */
    private int f14812rI;

    /* JADX INFO: renamed from: rJ */
    private int f14813rJ;

    /* JADX INFO: renamed from: rK */
    private int f14814rK;

    /* JADX INFO: renamed from: rL */
    private long f14815rL;

    public C3107ep(int i10, int i11, int i12, long j10) {
        this.f14812rI = i10;
        this.f14813rJ = i11;
        this.f14814rK = i12;
        this.f14815rL = j10;
    }

    /* JADX INFO: renamed from: dK */
    private ExecutorService m13667dK() {
        if (this.f14811rH == null) {
            this.f14811rH = new ThreadPoolExecutor(this.f14812rI, this.f14813rJ, this.f14815rL, TimeUnit.SECONDS, new LinkedBlockingQueue(this.f14814rK), Executors.defaultThreadFactory(), new RejectedExecutionHandler() { // from class: com.baidu.ar.ep.1
                @Override // java.util.concurrent.RejectedExecutionHandler
                public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
                    C3264kf.m14458b("HttpRequestExecutor", "请求队列已满，请求被丢弃");
                }
            });
        }
        return this.f14811rH;
    }

    /* JADX INFO: renamed from: a */
    public InterfaceRunnableC3114ew m13668a(C3109er c3109er, InterfaceC3120fa interfaceC3120fa, IProgressCallback iProgressCallback) {
        C3105en c3105en = new C3105en(c3109er, interfaceC3120fa);
        c3105en.setProgressCallback(iProgressCallback);
        m13667dK().submit(c3105en);
        return c3105en;
    }

    public void shutdown() {
        ExecutorService executorService = this.f14811rH;
        if (executorService != null) {
            executorService.shutdown();
        }
    }

    /* JADX INFO: renamed from: a */
    public InterfaceRunnableC3114ew m13669a(C3109er c3109er, IProgressCallback iProgressCallback) throws Throwable {
        C3105en c3105en = new C3105en(c3109er);
        c3105en.setProgressCallback(iProgressCallback);
        c3105en.m13666dJ();
        return c3105en;
    }

    /* JADX INFO: renamed from: a */
    public InterfaceRunnableC3114ew m13670a(HttpException httpException, InterfaceC3120fa interfaceC3120fa) {
        C3103el c3103el = new C3103el(httpException, interfaceC3120fa);
        m13667dK().submit(c3103el);
        return c3103el;
    }
}
