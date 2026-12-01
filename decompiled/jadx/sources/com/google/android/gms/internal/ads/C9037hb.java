package com.google.android.gms.internal.ads;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.hb */
/* JADX INFO: loaded from: classes4.dex */
public final class C9037hb implements InterfaceC8924eb {

    /* JADX INFO: renamed from: a */
    public final long f49182a;

    /* JADX INFO: renamed from: b */
    public final int f49183b;

    /* JADX INFO: renamed from: c */
    public final long f49184c;

    /* JADX INFO: renamed from: d */
    public final int f49185d;

    /* JADX INFO: renamed from: e */
    public final long f49186e;

    /* JADX INFO: renamed from: f */
    public final long f49187f;

    /* JADX INFO: renamed from: g */
    public final long[] f49188g;

    public C9037hb(long j10, int i10, long j11, long j12, long[] jArr) {
        this.f49182a = j10;
        this.f49183b = i10;
        this.f49184c = j11;
        this.f49185d = C8850cb.m47707a(j12 - ((long) i10), j11);
        this.f49186e = j12;
        this.f49188g = jArr;
        this.f49187f = j12 != -1 ? j10 + j12 : -1L;
    }

    /* JADX INFO: renamed from: c */
    public static C9037hb m50281c(C9000gb c9000gb, long j10, long j11) {
        long jM49669b = c9000gb.m49669b();
        if (jM49669b == -9223372036854775807L) {
            return null;
        }
        long jMin = c9000gb.f48244c;
        if (jMin != -1 && j11 != -1 && j10 + jMin != j11) {
            long j12 = j11 - j10;
            StringBuilder sb2 = new StringBuilder(String.valueOf(j12).length() + 53 + String.valueOf(jMin).length() + 23);
            sb2.append("Data size mismatch between stream (");
            sb2.append(j12);
            sb2.append(") and Xing frame (");
            sb2.append(jMin);
            sb2.append("), using smaller value.");
            t82.m56034b("XingSeeker", sb2.toString());
            jMin = Math.min(jMin, j12);
        }
        C9665y6 c9665y6 = c9000gb.f48242a;
        long[] jArr = c9000gb.f48248g;
        return new C9037hb(j10, c9665y6.f60107c, jM49669b, jMin, jArr);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8924eb
    /* JADX INFO: renamed from: I0 */
    public final long mo48141I0() {
        return this.f49187f;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8924eb
    /* JADX INFO: renamed from: J0 */
    public final int mo48142J0() {
        return this.f49185d;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8920e7
    /* JADX INFO: renamed from: a */
    public final C8846c7 mo46908a(long j10) {
        if (!mo46910p()) {
            C8958f7 c8958f7 = new C8958f7(0L, this.f49182a + ((long) this.f49183b));
            return new C8846c7(c8958f7, c8958f7);
        }
        long j11 = this.f49184c;
        String str = m93.f52494a;
        long jMax = Math.max(0L, Math.min(j10, j11));
        double d10 = (jMax * 100.0d) / j11;
        double d11 = 0.0d;
        if (d10 > 0.0d) {
            if (d10 >= 100.0d) {
                d11 = 256.0d;
            } else {
                int i10 = (int) d10;
                long[] jArr = this.f49188g;
                jArr.getClass();
                double d12 = jArr[i10];
                d11 = d12 + ((d10 - ((double) i10)) * ((i10 == 99 ? 256.0d : jArr[i10 + 1]) - d12));
            }
        }
        long j12 = this.f49186e;
        C8958f7 c8958f8 = new C8958f7(jMax, this.f49182a + Math.max(this.f49183b, Math.min(Math.round((d11 / 256.0d) * j12), j12 - 1)));
        return new C8846c7(c8958f8, c8958f8);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8924eb
    /* JADX INFO: renamed from: b */
    public final long mo48143b(long j10) {
        if (!mo46910p()) {
            return 0L;
        }
        long j11 = j10 - this.f49182a;
        if (j11 <= this.f49183b) {
            return 0L;
        }
        long[] jArr = this.f49188g;
        jArr.getClass();
        double d10 = (j11 * 256.0d) / this.f49186e;
        int iM52694O = m93.m52694O(jArr, (long) d10, true, true);
        long jM50282d = m50282d(iM52694O);
        long j12 = jArr[iM52694O];
        int i10 = iM52694O + 1;
        long jM50282d2 = m50282d(i10);
        long j13 = iM52694O == 99 ? 256L : jArr[i10];
        return jM50282d + Math.round((j12 == j13 ? 0.0d : (d10 - j12) / (j13 - j12)) * (jM50282d2 - jM50282d));
    }

    /* JADX INFO: renamed from: d */
    public final long m50282d(int i10) {
        return (this.f49184c * ((long) i10)) / 100;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8920e7
    /* JADX INFO: renamed from: k */
    public final long mo46909k() {
        return this.f49184c;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8920e7
    /* JADX INFO: renamed from: p */
    public final boolean mo46910p() {
        return this.f49188g != null;
    }
}
