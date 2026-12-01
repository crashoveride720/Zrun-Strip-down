package com.baidu.location.p070b;

import java.util.concurrent.ExecutorService;

/* JADX INFO: renamed from: com.baidu.location.b.x */
/* JADX INFO: loaded from: classes2.dex */
public class C3671x {

    /* JADX INFO: renamed from: a */
    private ExecutorService f17347a;

    /* JADX INFO: renamed from: b */
    private ExecutorService f17348b;

    /* JADX INFO: renamed from: com.baidu.location.b.x$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        private static C3671x f17349a = new C3671x();
    }

    private C3671x() {
        this.f17347a = null;
        this.f17348b = null;
    }

    /* JADX INFO: renamed from: a */
    public static C3671x m16081a() {
        return a.f17349a;
    }

    /* JADX INFO: renamed from: b */
    public synchronized ExecutorService m16082b() {
        return this.f17347a;
    }

    /* JADX INFO: renamed from: c */
    public synchronized ExecutorService m16083c() {
        return this.f17348b;
    }

    /* JADX INFO: renamed from: d */
    public void m16084d() {
        ExecutorService executorService = this.f17347a;
        if (executorService != null) {
            executorService.shutdown();
        }
        ExecutorService executorService2 = this.f17348b;
        if (executorService2 != null) {
            executorService2.shutdown();
        }
    }
}
