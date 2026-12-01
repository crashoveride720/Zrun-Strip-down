package com.baidu.navisdk.util.worker;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

/* JADX INFO: renamed from: com.baidu.navisdk.util.worker.a */
/* JADX INFO: loaded from: classes3.dex */
class C7416a extends AbstractC7419d {

    /* JADX INFO: renamed from: d */
    private static InterfaceC7423h f35588d;

    /* JADX INFO: renamed from: e */
    private static final Object f35589e = new Object();

    /* JADX INFO: renamed from: c */
    private ExecutorService f35590c = null;

    private C7416a() {
        m39118b();
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC7423h m39117a() {
        if (f35588d == null) {
            synchronized (f35589e) {
                try {
                    if (f35588d == null) {
                        f35588d = new C7416a();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f35588d;
    }

    /* JADX INFO: renamed from: b */
    private void m39118b() {
        this.f35590c = Executors.newFixedThreadPool(3);
    }

    @Override // com.baidu.navisdk.util.worker.AbstractC7419d, com.baidu.navisdk.util.worker.InterfaceC7423h
    /* JADX INFO: renamed from: a */
    public <K, T> void mo18732a(AbstractC7421f<K, T> abstractC7421f, C7420e c7420e) {
    }

    @Override // com.baidu.navisdk.util.worker.AbstractC7419d, com.baidu.navisdk.util.worker.InterfaceC7423h
    /* JADX INFO: renamed from: a */
    public <K, T> Future<?> mo18731a(AbstractCallableC7422g<K, T> abstractCallableC7422g, C7420e c7420e) {
        ExecutorService executorService;
        if (!m39128b(abstractCallableC7422g) || (executorService = this.f35590c) == null) {
            return null;
        }
        Future<?> futureSubmit = executorService.submit(abstractCallableC7422g);
        if (futureSubmit != null) {
            this.f35596a.put(abstractCallableC7422g, futureSubmit);
        }
        return futureSubmit;
    }
}
