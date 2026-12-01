package com.google.android.gms.internal.ads;

import com.baidu.p057b.C3582i;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes4.dex */
public final class rm3 implements ThreadFactory {

    /* JADX INFO: renamed from: a */
    public final ThreadFactory f55699a = Executors.defaultThreadFactory();

    public /* synthetic */ rm3(byte[] bArr) {
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread threadNewThread = this.f55699a.newThread(runnable);
        if (threadNewThread != null) {
            threadNewThread.setName("punch".concat(String.valueOf(threadNewThread.getName())));
            return threadNewThread;
        }
        C3582i.m15514a("Default ThreadFactory returned null thread");
        return null;
    }
}
