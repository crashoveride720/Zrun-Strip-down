package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.q2 */
/* JADX INFO: loaded from: classes4.dex */
public final class C9363q2 {

    /* JADX INFO: renamed from: a */
    public long f54754a;

    /* JADX INFO: renamed from: b */
    public long f54755b;

    /* JADX INFO: renamed from: c */
    public long f54756c;

    /* JADX INFO: renamed from: d */
    public long f54757d;

    /* JADX INFO: renamed from: e */
    public long f54758e;

    /* JADX INFO: renamed from: f */
    public long f54759f;

    /* JADX INFO: renamed from: g */
    public final boolean[] f54760g = new boolean[15];

    /* JADX INFO: renamed from: h */
    public int f54761h;

    /* JADX INFO: renamed from: a */
    public final void m54525a() {
        this.f54757d = 0L;
        this.f54758e = 0L;
        this.f54759f = 0L;
        this.f54761h = 0;
        Arrays.fill(this.f54760g, false);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m54526b() {
        return this.f54757d > 15 && this.f54761h == 0;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m54527c() {
        long j10 = this.f54757d;
        if (j10 == 0) {
            return false;
        }
        return this.f54760g[(int) ((j10 - 1) % 15)];
    }

    /* JADX INFO: renamed from: d */
    public final long m54528d() {
        return this.f54759f;
    }

    /* JADX INFO: renamed from: e */
    public final long m54529e() {
        long j10 = this.f54758e;
        if (j10 == 0) {
            return 0L;
        }
        return this.f54759f / j10;
    }

    /* JADX INFO: renamed from: f */
    public final void m54530f(long j10) {
        long j11 = this.f54757d;
        if (j11 == 0) {
            this.f54754a = j10;
        } else if (j11 == 1) {
            long j12 = j10 - this.f54754a;
            this.f54755b = j12;
            this.f54759f = j12;
            this.f54758e = 1L;
        } else {
            long j13 = j10 - this.f54756c;
            int i10 = (int) (j11 % 15);
            if (Math.abs(j13 - this.f54755b) <= 1000000) {
                this.f54758e++;
                this.f54759f += j13;
                boolean[] zArr = this.f54760g;
                if (zArr[i10]) {
                    zArr[i10] = false;
                    this.f54761h--;
                }
            } else {
                boolean[] zArr2 = this.f54760g;
                if (!zArr2[i10]) {
                    zArr2[i10] = true;
                    this.f54761h++;
                }
            }
        }
        this.f54757d++;
        this.f54756c = j10;
    }
}
