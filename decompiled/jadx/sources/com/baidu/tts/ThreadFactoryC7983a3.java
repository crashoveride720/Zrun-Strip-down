package com.baidu.tts;

import com.baidu.tts.chainofresponsibility.logger.LoggerProxy;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: renamed from: com.baidu.tts.a3 */
/* JADX INFO: loaded from: classes3.dex */
public class ThreadFactoryC7983a3 implements ThreadFactory {

    /* JADX INFO: renamed from: a */
    public String f38510a;

    /* JADX INFO: renamed from: b */
    public int f38511b;

    public ThreadFactoryC7983a3(String str) {
        this.f38510a = str;
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        Thread thread = new Thread(runnable);
        this.f38511b++;
        String str = this.f38510a + "(" + this.f38511b + ")";
        thread.setName(str);
        LoggerProxy.m42870d("NameThreadFactory", "threadName=".concat(str));
        return thread;
    }
}
