package com.google.android.gms.internal.ads;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.r5 */
/* JADX INFO: loaded from: classes4.dex */
public class C9403r5 implements InterfaceC8920e7 {

    /* JADX INFO: renamed from: a */
    public final long f55362a;

    /* JADX INFO: renamed from: b */
    public final long f55363b;

    /* JADX INFO: renamed from: c */
    public final int f55364c;

    /* JADX INFO: renamed from: d */
    public final long f55365d;

    /* JADX INFO: renamed from: e */
    public final int f55366e;

    /* JADX INFO: renamed from: f */
    public final long f55367f;

    /* JADX INFO: renamed from: g */
    public final boolean f55368g;

    public C9403r5(long j10, long j11, int i10, int i11, boolean z10, boolean z11) {
        long jM54963g;
        this.f55362a = j10;
        this.f55363b = j11;
        this.f55364c = i11 == -1 ? 1 : i11;
        this.f55366e = i10;
        this.f55368g = z11;
        if (j10 == -1) {
            this.f55365d = -1L;
            jM54963g = -9223372036854775807L;
        } else {
            this.f55365d = j10 - j11;
            jM54963g = m54963g(j10, j11, i10);
        }
        this.f55367f = jM54963g;
    }

    /* JADX INFO: renamed from: g */
    public static long m54963g(long j10, long j11, int i10) {
        return (Math.max(0L, j10 - j11) * 8000000) / ((long) i10);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8920e7
    /* JADX INFO: renamed from: M0 */
    public final boolean mo48575M0() {
        return this.f55368g;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8920e7
    /* JADX INFO: renamed from: a */
    public C8846c7 mo46908a(long j10) {
        long j11 = this.f55365d;
        if (j11 == -1) {
            C8958f7 c8958f7 = new C8958f7(0L, this.f55363b);
            return new C8846c7(c8958f7, c8958f7);
        }
        long j12 = ((long) this.f55366e) * j10;
        long j13 = this.f55364c;
        long jMin = ((j12 / 8000000) / j13) * j13;
        if (j11 != -1) {
            jMin = Math.min(jMin, j11 - j13);
        }
        long jMax = this.f55363b + Math.max(jMin, 0L);
        long jM54964c = m54964c(jMax);
        C8958f7 c8958f8 = new C8958f7(jM54964c, jMax);
        if (j11 != -1 && jM54964c < j10) {
            long j14 = jMax + j13;
            if (j14 < this.f55362a) {
                return new C8846c7(c8958f8, new C8958f7(m54964c(j14), j14));
            }
        }
        return new C8846c7(c8958f8, c8958f8);
    }

    /* JADX INFO: renamed from: c */
    public final long m54964c(long j10) {
        return m54963g(j10, this.f55363b, this.f55366e);
    }

    /* JADX INFO: renamed from: d */
    public final long m54965d() {
        return this.f55363b;
    }

    /* JADX INFO: renamed from: e */
    public final int m54966e() {
        return this.f55364c;
    }

    /* JADX INFO: renamed from: f */
    public final int m54967f() {
        return this.f55366e;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8920e7
    /* JADX INFO: renamed from: k */
    public long mo46909k() {
        return this.f55367f;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8920e7
    /* JADX INFO: renamed from: p */
    public final boolean mo46910p() {
        return this.f55365d != -1;
    }
}
