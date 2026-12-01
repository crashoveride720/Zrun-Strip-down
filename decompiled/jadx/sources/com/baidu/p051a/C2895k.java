package com.baidu.p051a;

import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.baidu.a.k */
/* JADX INFO: loaded from: classes.dex */
final class C2895k {

    /* JADX INFO: renamed from: a */
    private static volatile C2895k f13674a;

    /* JADX INFO: renamed from: b */
    private final Executor f13675b = new ThreadPoolExecutor(5, 25, 20, TimeUnit.SECONDS, new LinkedBlockingDeque(50));

    private C2895k() {
    }

    /* JADX INFO: renamed from: a */
    public static C2895k m12726a() {
        if (f13674a == null) {
            synchronized (C2895k.class) {
                try {
                    if (f13674a == null) {
                        f13674a = new C2895k();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f13674a;
    }

    /* JADX INFO: renamed from: b */
    public Executor m12727b() {
        return this.f13675b;
    }
}
