package com.google.android.gms.internal.ads;

import android.util.Pair;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.wa */
/* JADX INFO: loaded from: classes4.dex */
public final class C9595wa implements InterfaceC8924eb {

    /* JADX INFO: renamed from: a */
    public final long[] f58979a;

    /* JADX INFO: renamed from: b */
    public final long[] f58980b;

    /* JADX INFO: renamed from: c */
    public final long f58981c;

    public C9595wa(long[] jArr, long[] jArr2, long j10) {
        this.f58979a = jArr;
        this.f58980b = jArr2;
        this.f58981c = j10 == -9223372036854775807L ? m93.m52699T(jArr2[jArr2.length - 1]) : j10;
    }

    /* JADX INFO: renamed from: c */
    public static C9595wa m57309c(long j10, C9705z9 c9705z9, long j11) {
        int[] iArr = c9705z9.f60919e;
        int length = iArr.length;
        int i10 = length + 1;
        long[] jArr = new long[i10];
        long[] jArr2 = new long[i10];
        jArr[0] = j10;
        long j12 = 0;
        jArr2[0] = 0;
        for (int i11 = 1; i11 <= length; i11++) {
            int i12 = i11 - 1;
            j10 += (long) (c9705z9.f60917c + iArr[i12]);
            j12 += (long) (c9705z9.f60918d + c9705z9.f60920f[i12]);
            jArr[i11] = j10;
            jArr2[i11] = j12;
        }
        return new C9595wa(jArr, jArr2, j11);
    }

    /* JADX INFO: renamed from: d */
    public static Pair m57310d(long j10, long[] jArr, long[] jArr2) {
        int iM52694O = m93.m52694O(jArr, j10, true, true);
        long j11 = jArr[iM52694O];
        long j12 = jArr2[iM52694O];
        int i10 = iM52694O + 1;
        if (i10 == jArr.length) {
            return Pair.create(Long.valueOf(j11), Long.valueOf(j12));
        }
        long j13 = jArr[i10];
        return Pair.create(Long.valueOf(j10), Long.valueOf(((long) ((j13 == j11 ? 0.0d : (j10 - j11) / (j13 - j11)) * (jArr2[i10] - j12))) + j12));
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8924eb
    /* JADX INFO: renamed from: I0 */
    public final long mo48141I0() {
        return -1L;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8924eb
    /* JADX INFO: renamed from: J0 */
    public final int mo48142J0() {
        return -2147483647;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8920e7
    /* JADX INFO: renamed from: a */
    public final C8846c7 mo46908a(long j10) {
        String str = m93.f52494a;
        Pair pairM57310d = m57310d(m93.m52698S(Math.max(0L, Math.min(j10, this.f58981c))), this.f58980b, this.f58979a);
        C8958f7 c8958f7 = new C8958f7(m93.m52699T(((Long) pairM57310d.first).longValue()), ((Long) pairM57310d.second).longValue());
        return new C8846c7(c8958f7, c8958f7);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8924eb
    /* JADX INFO: renamed from: b */
    public final long mo48143b(long j10) {
        return m93.m52699T(((Long) m57310d(j10, this.f58979a, this.f58980b).second).longValue());
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8920e7
    /* JADX INFO: renamed from: k */
    public final long mo46909k() {
        return this.f58981c;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8920e7
    /* JADX INFO: renamed from: p */
    public final boolean mo46910p() {
        return true;
    }
}
