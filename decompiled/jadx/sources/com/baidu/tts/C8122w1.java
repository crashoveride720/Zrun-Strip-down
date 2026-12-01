package com.baidu.tts;

import java.util.concurrent.Executors;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: renamed from: com.baidu.tts.w1 */
/* JADX INFO: loaded from: classes3.dex */
public class C8122w1 extends AbstractC8087q1 {
    public C8122w1(C8098s1 c8098s1) {
        super(c8098s1);
    }

    @Override // com.baidu.tts.AbstractC8087q1
    /* JADX INFO: renamed from: a */
    public C8116v1 mo43019a(C8104t1 c8104t1) {
        start();
        if (this.f39094a.f39220c != this) {
            return this.f39094a.m43028a(c8104t1);
        }
        return null;
    }

    @Override // com.baidu.tts.AbstractC8087q1, com.baidu.tts.InterfaceC8039i3
    public void destroy() {
        C8098s1 c8098s1 = this.f39094a;
        c8098s1.f39220c = c8098s1.f39221d;
    }

    @Override // com.baidu.tts.AbstractC8087q1, com.baidu.tts.InterfaceC8039i3
    public void start() {
        C8098s1 c8098s1 = this.f39094a;
        c8098s1.getClass();
        c8098s1.f39225h = (ThreadPoolExecutor) Executors.newFixedThreadPool(3, new ThreadFactoryC7983a3("bdtts-downloadPoolThread"));
        C8098s1 c8098s2 = this.f39094a;
        c8098s2.f39220c = c8098s2.f39223f;
    }
}
