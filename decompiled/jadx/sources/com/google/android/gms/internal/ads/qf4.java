package com.google.android.gms.internal.ads;

import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: loaded from: classes4.dex */
public abstract class qf4 extends AtomicReference implements Runnable {

    /* JADX INFO: renamed from: a */
    public static final Runnable f54964a = new pf4(null);

    /* JADX INFO: renamed from: b */
    public static final Runnable f54965b = new pf4(null);

    /* JADX INFO: renamed from: a */
    public abstract Object mo51796a() throws Exception;

    /* JADX INFO: renamed from: b */
    public final void m54687b(Thread thread) {
        Runnable runnable = (Runnable) get();
        of4 of4Var = null;
        boolean z10 = false;
        int i10 = 0;
        while (true) {
            if (!(runnable instanceof of4)) {
                if (runnable != f54965b) {
                    break;
                }
            } else {
                of4Var = (of4) runnable;
            }
            i10++;
            if (i10 > 1000) {
                Runnable runnable2 = f54965b;
                if (runnable == runnable2 || compareAndSet(runnable, runnable2)) {
                    z10 = Thread.interrupted() || z10;
                    LockSupport.park(of4Var);
                }
            } else {
                Thread.yield();
            }
            runnable = (Runnable) get();
        }
        if (z10) {
            thread.interrupt();
        }
    }

    /* JADX INFO: renamed from: c */
    public abstract String mo51797c();

    /* JADX INFO: renamed from: d */
    public abstract boolean mo51798d();

    /* JADX INFO: renamed from: e */
    public abstract void mo51799e(Object obj);

    /* JADX INFO: renamed from: f */
    public abstract void mo51800f(Throwable th2);

    /* JADX INFO: renamed from: g */
    public final void m54688g() {
        Runnable runnable = (Runnable) get();
        if (runnable instanceof Thread) {
            of4 of4Var = new of4(this, null);
            of4Var.m53877a(Thread.currentThread());
            if (compareAndSet(runnable, of4Var)) {
                try {
                    ((Thread) runnable).interrupt();
                    if (((Runnable) getAndSet(f54964a)) == f54965b) {
                    }
                } finally {
                    if (((Runnable) getAndSet(f54964a)) == f54965b) {
                        LockSupport.unpark((Thread) runnable);
                    }
                }
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        Thread threadCurrentThread = Thread.currentThread();
        Object objMo51796a = null;
        if (compareAndSet(null, threadCurrentThread)) {
            boolean zMo51798d = mo51798d();
            if (!zMo51798d) {
                try {
                    objMo51796a = mo51796a();
                } catch (Throwable th2) {
                    try {
                        bg4.m46970a(th2);
                        if (!compareAndSet(threadCurrentThread, f54964a)) {
                            m54687b(threadCurrentThread);
                        }
                        mo51800f(th2);
                        return;
                    } catch (Throwable th3) {
                        if (!compareAndSet(threadCurrentThread, f54964a)) {
                            m54687b(threadCurrentThread);
                        }
                        mo51799e(null);
                        throw th3;
                    }
                }
            }
            if (!compareAndSet(threadCurrentThread, f54964a)) {
                m54687b(threadCurrentThread);
            }
            if (zMo51798d) {
                return;
            }
            mo51799e(objMo51796a);
        }
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public final String toString() {
        String string;
        Runnable runnable = (Runnable) get();
        if (runnable == f54964a) {
            string = "running=[DONE]";
        } else if (runnable instanceof of4) {
            string = "running=[INTERRUPTED]";
        } else if (runnable instanceof Thread) {
            String name = ((Thread) runnable).getName();
            StringBuilder sb2 = new StringBuilder(String.valueOf(name).length() + 21);
            sb2.append("running=[RUNNING ON ");
            sb2.append(name);
            sb2.append("]");
            string = sb2.toString();
        } else {
            string = "running=[NOT STARTED YET]";
        }
        String strMo51797c = mo51797c();
        StringBuilder sb3 = new StringBuilder(string.length() + 2 + String.valueOf(strMo51797c).length());
        sb3.append(string);
        sb3.append(", ");
        sb3.append(strMo51797c);
        return sb3.toString();
    }
}
