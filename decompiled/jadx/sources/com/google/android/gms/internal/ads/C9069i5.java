package com.google.android.gms.internal.ads;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.i5 */
/* JADX INFO: loaded from: classes4.dex */
public final class C9069i5 {

    /* JADX INFO: renamed from: a */
    public final long f49752a;

    /* JADX INFO: renamed from: b */
    public final long f49753b;

    /* JADX INFO: renamed from: c */
    public final long f49754c;

    /* JADX INFO: renamed from: d */
    public long f49755d = 0;

    /* JADX INFO: renamed from: e */
    public long f49756e;

    /* JADX INFO: renamed from: f */
    public long f49757f;

    /* JADX INFO: renamed from: g */
    public long f49758g;

    /* JADX INFO: renamed from: h */
    public long f49759h;

    public C9069i5(long j10, long j11, long j12, long j13, long j14, long j15, long j16) {
        this.f49752a = j10;
        this.f49753b = j11;
        this.f49756e = j13;
        this.f49757f = j14;
        this.f49758g = j15;
        this.f49754c = j16;
        this.f49759h = m50598a(j11, 0L, j13, j14, j15, j16);
    }

    /* JADX INFO: renamed from: a */
    public static long m50598a(long j10, long j11, long j12, long j13, long j14, long j15) {
        if (j13 + 1 >= j14 || 1 + j11 >= j12) {
            return j13;
        }
        long j16 = (long) ((j10 - j11) * ((j14 - j13) / (j12 - j11)));
        String str = m93.f52494a;
        return Math.max(j13, Math.min(((j13 + j16) - j15) - (j16 / 20), j14 - 1));
    }

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ long m50599b() {
        return this.f49757f;
    }

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ long m50600c() {
        return this.f49758g;
    }

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ long m50601d() {
        return this.f49753b;
    }

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ long m50602e() {
        return this.f49752a;
    }

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ void m50603f(long j10, long j11) {
        this.f49755d = j10;
        this.f49757f = j11;
        m50606i();
    }

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ void m50604g(long j10, long j11) {
        this.f49756e = j10;
        this.f49758g = j11;
        m50606i();
    }

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ long m50605h() {
        return this.f49759h;
    }

    /* JADX INFO: renamed from: i */
    public final void m50606i() {
        this.f49759h = m50598a(this.f49753b, this.f49755d, this.f49756e, this.f49757f, this.f49758g, this.f49754c);
    }
}
