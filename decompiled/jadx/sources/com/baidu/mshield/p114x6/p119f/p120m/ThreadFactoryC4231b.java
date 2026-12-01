package com.baidu.mshield.p114x6.p119f.p120m;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.baidu.mshield.x6.f.m.b */
/* JADX INFO: loaded from: classes2.dex */
public class ThreadFactoryC4231b implements ThreadFactory {

    /* JADX INFO: renamed from: a */
    public static final AtomicInteger f20923a = new AtomicInteger(1);

    /* JADX INFO: renamed from: b */
    public final AtomicInteger f20924b;

    /* JADX INFO: renamed from: c */
    public String f20925c;

    /* JADX INFO: renamed from: d */
    public int f20926d;

    public ThreadFactoryC4231b(int i10) {
        this.f20924b = new AtomicInteger(1);
        this.f20925c = "fin-" + f20923a.getAndIncrement() + "-thread-";
        this.f20926d = i10;
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        Thread thread = new Thread(runnable, this.f20925c + this.f20924b.getAndIncrement());
        if (thread.isDaemon()) {
            thread.setDaemon(false);
        }
        int i10 = this.f20926d;
        if (i10 != 5) {
            thread.setPriority(i10);
            return thread;
        }
        thread.setPriority(5);
        return thread;
    }

    public ThreadFactoryC4231b() {
        this(5);
    }
}
