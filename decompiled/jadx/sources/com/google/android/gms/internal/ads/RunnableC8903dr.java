package com.google.android.gms.internal.ads;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.dr */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC8903dr implements Runnable {
    public /* synthetic */ RunnableC8903dr(byte[] bArr) {
    }

    @Override // java.lang.Runnable
    public final void run() {
        CountDownLatch countDownLatch;
        try {
            C8940er.f47085c = MessageDigest.getInstance("MD5");
            countDownLatch = C8940er.f47088f;
        } catch (NoSuchAlgorithmException unused) {
            countDownLatch = C8940er.f47088f;
        } catch (Throwable th2) {
            C8940er.f47088f.countDown();
            throw th2;
        }
        countDownLatch.countDown();
    }
}
