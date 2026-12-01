package com.google.android.gms.internal.ads;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.bv */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractCallableC8834bv implements Callable {

    /* JADX INFO: renamed from: a */
    public final C9203lt f44740a;

    /* JADX INFO: renamed from: b */
    public final String f44741b;

    /* JADX INFO: renamed from: c */
    public final String f44742c;

    /* JADX INFO: renamed from: d */
    public final C9497to f44743d;

    /* JADX INFO: renamed from: e */
    public Method f44744e;

    /* JADX INFO: renamed from: f */
    public final int f44745f;

    /* JADX INFO: renamed from: g */
    public final int f44746g;

    public AbstractCallableC8834bv(C9203lt c9203lt, String str, String str2, C9497to c9497to, int i10, int i11) {
        this.f44740a = c9203lt;
        this.f44741b = str;
        this.f44742c = str2;
        this.f44743d = c9497to;
        this.f44745f = i10;
        this.f44746g = i11;
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo46576a() throws IllegalAccessException, InvocationTargetException;

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() throws Exception {
        int i10;
        try {
            long jNanoTime = System.nanoTime();
            C9203lt c9203lt = this.f44740a;
            Method methodM52456o = c9203lt.m52456o(this.f44741b, this.f44742c);
            this.f44744e = methodM52456o;
            if (methodM52456o == null) {
                return null;
            }
            mo46576a();
            C8793as c8793asM52449h = c9203lt.m52449h();
            if (c8793asM52449h == null || (i10 = this.f44745f) == Integer.MIN_VALUE) {
                return null;
            }
            c8793asM52449h.m46502a(this.f44746g, i10, (System.nanoTime() - jNanoTime) / 1000, null, null);
            return null;
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }
}
