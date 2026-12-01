package com.google.android.gms.internal.ads;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p518og.InterfaceFutureC16850n;

/* JADX INFO: loaded from: classes4.dex */
public final class p93 implements InterfaceFutureC16850n {

    /* JADX INFO: renamed from: a */
    public final Object f54296a;

    /* JADX INFO: renamed from: b */
    public final String f54297b;

    /* JADX INFO: renamed from: c */
    public final InterfaceFutureC16850n f54298c;

    public p93(Object obj, String str, InterfaceFutureC16850n interfaceFutureC16850n) {
        this.f54296a = obj;
        this.f54297b = str;
        this.f54298c = interfaceFutureC16850n;
    }

    /* JADX INFO: renamed from: a */
    public final Object m54184a() {
        return this.f54296a;
    }

    /* JADX INFO: renamed from: b */
    public final String m54185b() {
        return this.f54297b;
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z10) {
        return this.f54298c.cancel(z10);
    }

    @Override // p518og.InterfaceFutureC16850n
    /* JADX INFO: renamed from: e */
    public final void mo245e(Runnable runnable, Executor executor) {
        this.f54298c.mo245e(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws ExecutionException, InterruptedException {
        return this.f54298c.get();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f54298c.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f54298c.isDone();
    }

    public final String toString() {
        int iIdentityHashCode = System.identityHashCode(this);
        String str = this.f54297b;
        StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 1 + String.valueOf(iIdentityHashCode).length());
        sb2.append(str);
        sb2.append("@");
        sb2.append(iIdentityHashCode);
        return sb2.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j10, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        return this.f54298c.get(j10, timeUnit);
    }
}
