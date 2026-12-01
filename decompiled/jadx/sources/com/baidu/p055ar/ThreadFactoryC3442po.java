package com.baidu.p055ar;

import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.baidu.ar.po */
/* JADX INFO: loaded from: classes.dex */
public class ThreadFactoryC3442po implements ThreadFactory {

    /* JADX INFO: renamed from: JR */
    private final ThreadFactory f15966JR = Executors.defaultThreadFactory();

    /* JADX INFO: renamed from: JS */
    private final AtomicInteger f15967JS = new AtomicInteger(1);

    /* JADX INFO: renamed from: JT */
    private final String f15968JT;

    public ThreadFactoryC3442po(String str) {
        this.f15968JT = str;
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        Thread threadNewThread = this.f15966JR.newThread(runnable);
        threadNewThread.setName(this.f15968JT + "-" + this.f15967JS);
        return threadNewThread;
    }
}
