package com.baidu.mapframework.nirvana;

import java.util.Locale;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public class NirvanaThread extends Thread {

    /* JADX INFO: renamed from: a */
    static final AtomicInteger f20099a = new AtomicInteger();

    /* JADX INFO: renamed from: b */
    static final AtomicInteger f20100b = new AtomicInteger();

    /* JADX INFO: renamed from: c */
    private static volatile boolean f20101c = false;

    public NirvanaThread(Runnable runnable, String str) {
        super(runnable, str + "-" + f20099a.incrementAndGet());
    }

    public static boolean getDebug() {
        return f20101c;
    }

    public static int getThreadsAlive() {
        return f20100b.get();
    }

    public static int getThreadsCreated() {
        return f20099a.get();
    }

    public static void setDebug(boolean z10) {
        f20101c = z10;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        boolean z10 = f20101c;
        long jNanoTime = System.nanoTime();
        if (z10) {
            Utils.logi("NirvanaThread", "Created NirvanaThread " + getName() + " isDaemon:" + isDaemon());
        }
        try {
            f20100b.incrementAndGet();
            super.run();
        } finally {
            f20100b.decrementAndGet();
            if (z10) {
                Utils.logi("NirvanaThread", String.format(Locale.getDefault(), "Exiting NirvanaThread %s, duration %d ms, Created Thread Num:%d , Alive Thread Num: %d", getName(), Long.valueOf((System.nanoTime() - jNanoTime) / 1000000), Integer.valueOf(getThreadsCreated()), Integer.valueOf(getThreadsAlive())));
            }
        }
    }

    public NirvanaThread(Runnable runnable) {
        this(runnable, "NirvanaThread");
    }

    public NirvanaThread(String str) {
        this(null, str);
    }
}
