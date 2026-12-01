package com.google.android.gms.internal.ads;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: loaded from: classes4.dex */
public final class fg4 implements Executor {

    /* JADX INFO: renamed from: f */
    public static final rf4 f47564f = new rf4(fg4.class);

    /* JADX INFO: renamed from: a */
    public final Executor f47565a;

    /* JADX INFO: renamed from: b */
    public final Deque f47566b = new ArrayDeque();

    /* JADX INFO: renamed from: e */
    public int f47569e = 1;

    /* JADX INFO: renamed from: c */
    public long f47567c = 0;

    /* JADX INFO: renamed from: d */
    public final eg4 f47568d = new eg4(this, null);

    public fg4(Executor executor) {
        executor.getClass();
        this.f47565a = executor;
    }

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Deque m49257b() {
        return this.f47566b;
    }

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ long m49258c() {
        return this.f47567c;
    }

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ void m49259d(long j10) {
        this.f47567c = j10;
    }

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int m49260e() {
        return this.f47569e;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.getClass();
        Deque deque = this.f47566b;
        synchronized (deque) {
            int i10 = this.f47569e;
            if (i10 != 4 && i10 != 3) {
                long j10 = this.f47567c;
                dg4 dg4Var = new dg4(this, runnable);
                deque.add(dg4Var);
                this.f47569e = 2;
                try {
                    this.f47565a.execute(this.f47568d);
                    if (this.f47569e != 2) {
                        return;
                    }
                    synchronized (this.f47566b) {
                        try {
                            if (this.f47567c == j10 && this.f47569e == 2) {
                                this.f47569e = 3;
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    return;
                } catch (Throwable th3) {
                    Deque deque2 = this.f47566b;
                    synchronized (deque2) {
                        try {
                            int i11 = this.f47569e;
                            boolean z10 = false;
                            if ((i11 == 1 || i11 == 2) && deque2.removeLastOccurrence(dg4Var)) {
                                z10 = true;
                            }
                            if (!(th3 instanceof RejectedExecutionException) || z10) {
                                throw th3;
                            }
                            return;
                        } catch (Throwable th4) {
                            throw th4;
                        }
                    }
                }
            }
            deque.add(runnable);
        }
    }

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ void m49261f(int i10) {
        this.f47569e = i10;
    }

    public final String toString() {
        Executor executor = this.f47565a;
        int iIdentityHashCode = System.identityHashCode(this);
        String strValueOf = String.valueOf(executor);
        StringBuilder sb2 = new StringBuilder(String.valueOf(iIdentityHashCode).length() + 20 + strValueOf.length() + 1);
        sb2.append("SequentialExecutor@");
        sb2.append(iIdentityHashCode);
        sb2.append("{");
        sb2.append(strValueOf);
        sb2.append("}");
        return sb2.toString();
    }
}
