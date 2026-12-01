package com.google.android.gms.internal.ads;

import java.lang.reflect.Method;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.av */
/* JADX INFO: loaded from: classes4.dex */
public final class C8796av {

    /* JADX INFO: renamed from: a */
    public final C9203lt f43036a;

    /* JADX INFO: renamed from: b */
    public final String f43037b;

    /* JADX INFO: renamed from: c */
    public final String f43038c;

    /* JADX INFO: renamed from: e */
    public final Class[] f43040e;

    /* JADX INFO: renamed from: d */
    public volatile Method f43039d = null;

    /* JADX INFO: renamed from: f */
    public final CountDownLatch f43041f = new CountDownLatch(1);

    public C8796av(C9203lt c9203lt, String str, String str2, Class... clsArr) {
        this.f43036a = c9203lt;
        this.f43037b = str;
        this.f43038c = str2;
        this.f43040e = clsArr;
        c9203lt.m52445d().submit(new RunnableC9726zu(this));
    }

    /* JADX INFO: renamed from: a */
    public final Method m46588a() {
        if (this.f43039d != null) {
            return this.f43039d;
        }
        try {
            if (this.f43041f.await(2L, TimeUnit.SECONDS)) {
                return this.f43039d;
            }
            return null;
        } catch (InterruptedException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ void m46589b() {
        try {
            C9203lt c9203lt = this.f43036a;
            Class<?> clsLoadClass = c9203lt.m52446e().loadClass(m46590c(c9203lt.m52448g(), this.f43037b));
            if (clsLoadClass != null) {
                this.f43039d = clsLoadClass.getMethod(m46590c(c9203lt.m52448g(), this.f43038c), this.f43040e);
            }
        } catch (C9277ns | ClassNotFoundException | NoSuchMethodException | NullPointerException unused) {
        } finally {
            this.f43041f.countDown();
        }
    }

    /* JADX INFO: renamed from: c */
    public final String m46590c(byte[] bArr, String str) throws C9277ns {
        return new String(this.f43036a.m52447f().m53988b(bArr, str), C9314os.f54030a);
    }
}
