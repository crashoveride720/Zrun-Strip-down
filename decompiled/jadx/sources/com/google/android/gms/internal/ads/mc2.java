package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class mc2 {

    /* JADX INFO: renamed from: a */
    public long f52547a = 0;

    /* JADX INFO: renamed from: b */
    public int f52548b = 0;

    /* JADX INFO: renamed from: c */
    public long f52549c = 0;

    /* JADX INFO: renamed from: d */
    public long f52550d = 0;

    /* JADX INFO: renamed from: e */
    public long f52551e = 0;

    /* JADX INFO: renamed from: f */
    public final Object f52552f = new Object();

    /* JADX INFO: renamed from: g */
    public final Object f52553g = new Object();

    /* JADX INFO: renamed from: h */
    public final Object f52554h = new Object();

    /* JADX INFO: renamed from: i */
    public final Object f52555i = new Object();

    /* JADX INFO: renamed from: j */
    public final Object f52556j = new Object();

    /* JADX INFO: renamed from: a */
    public final synchronized void m52767a(long j10) {
        synchronized (this.f52552f) {
            this.f52547a = j10;
        }
    }

    /* JADX INFO: renamed from: b */
    public final synchronized long m52768b() {
        long j10;
        synchronized (this.f52552f) {
            j10 = this.f52547a;
        }
        return j10;
    }

    /* JADX INFO: renamed from: c */
    public final void m52769c(int i10) {
        synchronized (this.f52553g) {
            this.f52548b = i10;
        }
    }

    /* JADX INFO: renamed from: d */
    public final int m52770d() {
        int i10;
        synchronized (this.f52553g) {
            i10 = this.f52548b;
        }
        return i10;
    }

    /* JADX INFO: renamed from: e */
    public final void m52771e(long j10) {
        synchronized (this.f52554h) {
            this.f52549c = j10;
        }
    }

    /* JADX INFO: renamed from: f */
    public final long m52772f() {
        long j10;
        synchronized (this.f52554h) {
            j10 = this.f52549c;
        }
        return j10;
    }

    /* JADX INFO: renamed from: g */
    public final synchronized void m52773g(long j10) {
        synchronized (this.f52555i) {
            this.f52550d = j10;
        }
    }

    /* JADX INFO: renamed from: h */
    public final synchronized long m52774h() {
        long j10;
        synchronized (this.f52555i) {
            j10 = this.f52550d;
        }
        return j10;
    }

    /* JADX INFO: renamed from: i */
    public final synchronized void m52775i(long j10) {
        synchronized (this.f52556j) {
            this.f52551e = j10;
        }
    }

    /* JADX INFO: renamed from: j */
    public final synchronized long m52776j() {
        long j10;
        synchronized (this.f52556j) {
            j10 = this.f52551e;
        }
        return j10;
    }
}
