package com.baidu.platform.comapi.util;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: renamed from: com.baidu.platform.comapi.util.b */
/* JADX INFO: loaded from: classes3.dex */
class ThreadFactoryC7689b implements ThreadFactory {

    /* JADX INFO: renamed from: a */
    private String f37267a;

    public ThreadFactoryC7689b(String str) {
        this.f37267a = "BaiduMapSDK-" + str;
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        return new Thread(runnable, this.f37267a);
    }
}
