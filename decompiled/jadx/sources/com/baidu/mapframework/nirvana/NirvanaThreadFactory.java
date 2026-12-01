package com.baidu.mapframework.nirvana;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes2.dex */
public class NirvanaThreadFactory implements ThreadFactory {

    /* JADX INFO: renamed from: a */
    private String f20102a;

    public NirvanaThreadFactory(String str) {
        this.f20102a = "Nirvana-ThreadFactory-" + str;
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        return new NirvanaThread(runnable, this.f20102a);
    }
}
