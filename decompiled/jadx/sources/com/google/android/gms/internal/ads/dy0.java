package com.google.android.gms.internal.ads;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
public final class dy0 implements ThreadFactory {

    /* JADX INFO: renamed from: a */
    public final AtomicInteger f46254a = new AtomicInteger(1);

    /* JADX INFO: renamed from: b */
    public final int f46255b;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int m48430a() {
        return this.f46255b;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        int andIncrement = this.f46254a.getAndIncrement();
        StringBuilder sb2 = new StringBuilder(String.valueOf(andIncrement).length() + 26);
        sb2.append("AdWorker(WebViewStartup) #");
        sb2.append(andIncrement);
        return new cy0(this, runnable, sb2.toString(), runnable);
    }
}
