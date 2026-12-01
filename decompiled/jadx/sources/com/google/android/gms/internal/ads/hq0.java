package com.google.android.gms.internal.ads;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
public final class hq0 implements ThreadFactory {

    /* JADX INFO: renamed from: a */
    public final AtomicInteger f49392a = new AtomicInteger(1);

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f49393b;

    public hq0(String str) {
        this.f49393b = str;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        int andIncrement = this.f49392a.getAndIncrement();
        int length = String.valueOf(andIncrement).length();
        String str = this.f49393b;
        StringBuilder sb2 = new StringBuilder(str.length() + 12 + length);
        sb2.append("AdWorker(");
        sb2.append(str);
        sb2.append(") #");
        sb2.append(andIncrement);
        return new Thread(runnable, sb2.toString());
    }
}
