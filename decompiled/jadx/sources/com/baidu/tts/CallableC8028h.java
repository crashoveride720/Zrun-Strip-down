package com.baidu.tts;

import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: renamed from: com.baidu.tts.h */
/* JADX INFO: loaded from: classes3.dex */
public class CallableC8028h implements Callable<C8073o.a> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C8095r4 f38852a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ CountDownLatch f38853b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C8042j f38854c;

    public CallableC8028h(C8042j c8042j, C8095r4 c8095r4, CountDownLatch countDownLatch) {
        this.f38854c = c8042j;
        this.f38852a = c8095r4;
        this.f38853b = countDownLatch;
    }

    @Override // java.util.concurrent.Callable
    public C8073o.a call() throws Exception {
        try {
            return this.f38854c.m42959a(this.f38852a.f39214a);
        } finally {
            this.f38853b.countDown();
        }
    }
}
