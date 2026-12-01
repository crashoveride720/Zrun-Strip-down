package com.baidu.mshield.p102x0.p104d.p105h;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.baidu.mshield.x0.d.h.c */
/* JADX INFO: loaded from: classes2.dex */
public class ThreadFactoryC4185c implements ThreadFactory {

    /* JADX INFO: renamed from: a */
    public static final AtomicInteger f20792a = new AtomicInteger(1);

    /* JADX INFO: renamed from: b */
    public final AtomicInteger f20793b;

    /* JADX INFO: renamed from: c */
    public String f20794c;

    /* JADX INFO: renamed from: d */
    public int f20795d;

    public ThreadFactoryC4185c(int i10) {
        this.f20793b = new AtomicInteger(1);
        this.f20794c = "sec-" + f20792a.getAndIncrement() + "-thread-";
        this.f20795d = i10;
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        Thread thread = new Thread(runnable, this.f20794c + this.f20793b.getAndIncrement());
        if (thread.isDaemon()) {
            thread.setDaemon(false);
        }
        int i10 = this.f20795d;
        if (i10 != 5) {
            thread.setPriority(i10);
            return thread;
        }
        thread.setPriority(5);
        return thread;
    }

    public ThreadFactoryC4185c() {
        this(5);
    }
}
