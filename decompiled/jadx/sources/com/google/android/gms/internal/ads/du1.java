package com.google.android.gms.internal.ads;

import android.os.SystemClock;

/* JADX INFO: loaded from: classes4.dex */
public final class du1 {

    /* JADX INFO: renamed from: a */
    public boolean f46189a;

    public du1(zp1 zp1Var) {
    }

    /* JADX INFO: renamed from: a */
    public final synchronized boolean m48363a() {
        if (this.f46189a) {
            return false;
        }
        this.f46189a = true;
        notifyAll();
        return true;
    }

    /* JADX INFO: renamed from: b */
    public final synchronized boolean m48364b() {
        boolean z10;
        z10 = this.f46189a;
        this.f46189a = false;
        return z10;
    }

    /* JADX INFO: renamed from: c */
    public final synchronized void m48365c() throws InterruptedException {
        while (!this.f46189a) {
            wait();
        }
    }

    /* JADX INFO: renamed from: d */
    public final synchronized void m48366d() {
        boolean z10 = false;
        while (!this.f46189a) {
            try {
                wait();
            } catch (InterruptedException unused) {
                z10 = true;
            }
        }
        if (z10) {
            Thread.currentThread().interrupt();
        }
    }

    /* JADX INFO: renamed from: e */
    public final synchronized boolean m48367e(long j10) {
        if (j10 > 0) {
            try {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                long j11 = j10 + jElapsedRealtime;
                if (j11 < jElapsedRealtime) {
                    m48366d();
                } else {
                    boolean z10 = false;
                    while (!this.f46189a && jElapsedRealtime < j11) {
                        try {
                            wait(j11 - jElapsedRealtime);
                        } catch (InterruptedException unused) {
                            z10 = true;
                        }
                        jElapsedRealtime = SystemClock.elapsedRealtime();
                    }
                    if (z10) {
                        Thread.currentThread().interrupt();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return this.f46189a;
    }

    /* JADX INFO: renamed from: f */
    public final synchronized boolean m48368f() {
        return this.f46189a;
    }

    public du1() {
        throw null;
    }
}
