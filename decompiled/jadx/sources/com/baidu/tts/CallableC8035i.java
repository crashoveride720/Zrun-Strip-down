package com.baidu.tts;

import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: renamed from: com.baidu.tts.i */
/* JADX INFO: loaded from: classes3.dex */
public class CallableC8035i implements Callable<C8061m.a> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C8095r4 f38871a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ CountDownLatch f38872b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C8042j f38873c;

    public CallableC8035i(C8042j c8042j, C8095r4 c8095r4, CountDownLatch countDownLatch) {
        this.f38873c = c8042j;
        this.f38871a = c8095r4;
        this.f38872b = countDownLatch;
    }

    @Override // java.util.concurrent.Callable
    public C8061m.a call() throws Exception {
        try {
            return this.f38873c.m42958a(this.f38871a.f39215b);
        } finally {
            this.f38872b.countDown();
        }
    }
}
