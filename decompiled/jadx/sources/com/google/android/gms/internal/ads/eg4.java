package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class eg4 implements Runnable {

    /* JADX INFO: renamed from: a */
    public Runnable f46943a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ fg4 f46944b;

    public /* synthetic */ eg4(fg4 fg4Var, byte[] bArr) {
        Objects.requireNonNull(fg4Var);
        this.f46944b = fg4Var;
    }

    /* JADX WARN: Code duplicated, block: B:62:0x0041 A[SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0047, code lost:
    
        if (r3 == false) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0050, code lost:
    
        r3 = r3 | java.lang.Thread.interrupted();
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0052, code lost:
    
        r12.f46943a.run();
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0057, code lost:
    
        r12.f46943a = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x005d, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x005f, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0061, code lost:
    
        r5 = com.google.android.gms.internal.ads.fg4.f47564f.m55114a();
        r6 = java.util.logging.Level.SEVERE;
        r0 = java.lang.String.valueOf(r12.f46943a);
        r11 = new java.lang.StringBuilder(r0.length() + 35);
        r11.append("Exception while executing runnable ");
        r11.append(r0);
        r5.logp(r6, "com.google.common.util.concurrent.SequentialExecutor$QueueWorker", "workOnQueue", r11.toString(), (java.lang.Throwable) r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x008d, code lost:
    
        r12.f46943a = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0090, code lost:
    
        r12.f46943a = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0092, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:?, code lost:
    
        return;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        Runnable runnable;
        boolean z10 = false;
        boolean zInterrupted = false;
        while (true) {
            try {
                try {
                    fg4 fg4Var = this.f46944b;
                    synchronized (fg4Var.m49257b()) {
                        if (z10) {
                            runnable = (Runnable) fg4Var.m49257b().poll();
                            this.f46943a = runnable;
                            if (runnable == null) {
                                this.f46944b.m49261f(1);
                            }
                        } else if (fg4Var.m49260e() != 4) {
                            fg4Var.m49259d(fg4Var.m49258c() + 1);
                            fg4Var.m49261f(4);
                            runnable = (Runnable) fg4Var.m49257b().poll();
                            this.f46943a = runnable;
                            if (runnable == null) {
                                this.f46944b.m49261f(1);
                            }
                        }
                    }
                    if (zInterrupted) {
                        break;
                    } else {
                        return;
                    }
                    z10 = true;
                } catch (Error e10) {
                    fg4 fg4Var2 = this.f46944b;
                    synchronized (fg4Var2.m49257b()) {
                        fg4Var2.m49261f(1);
                        throw e10;
                    }
                }
            } catch (Throwable th2) {
                if (zInterrupted) {
                    Thread.currentThread().interrupt();
                }
                throw th2;
            }
        }
        Thread.currentThread().interrupt();
    }

    public final String toString() {
        String str;
        Runnable runnable = this.f46943a;
        if (runnable != null) {
            String string = runnable.toString();
            StringBuilder sb2 = new StringBuilder(string.length() + 34);
            sb2.append("SequentialExecutorWorker{running=");
            sb2.append(string);
            sb2.append("}");
            return sb2.toString();
        }
        int iM49260e = this.f46944b.m49260e();
        if (iM49260e == 1) {
            str = "IDLE";
        } else if (iM49260e == 2) {
            str = "QUEUING";
        } else if (iM49260e != 3) {
            str = iM49260e != 4 ? "null" : "RUNNING";
        } else {
            str = "QUEUED";
        }
        StringBuilder sb3 = new StringBuilder(str.length() + 32);
        sb3.append("SequentialExecutorWorker{state=");
        sb3.append(str);
        sb3.append("}");
        return sb3.toString();
    }
}
