package p330fc;

import p456ld.C15703m0;

/* JADX INFO: renamed from: fc.d */
/* JADX INFO: loaded from: classes3.dex */
public final class C13641d {

    /* JADX INFO: renamed from: fc.d$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final long[] f76229a;

        /* JADX INFO: renamed from: b */
        public final int[] f76230b;

        /* JADX INFO: renamed from: c */
        public final int f76231c;

        /* JADX INFO: renamed from: d */
        public final long[] f76232d;

        /* JADX INFO: renamed from: e */
        public final int[] f76233e;

        /* JADX INFO: renamed from: f */
        public final long f76234f;

        public b(long[] jArr, int[] iArr, int i10, long[] jArr2, int[] iArr2, long j10) {
            this.f76229a = jArr;
            this.f76230b = iArr;
            this.f76231c = i10;
            this.f76232d = jArr2;
            this.f76233e = iArr2;
            this.f76234f = j10;
        }
    }

    /* JADX INFO: renamed from: a */
    public static b m72759a(int i10, long[] jArr, int[] iArr, long j10) {
        int i11 = 8192 / i10;
        int iM80638l = 0;
        for (int i12 : iArr) {
            iM80638l += C15703m0.m80638l(i12, i11);
        }
        long[] jArr2 = new long[iM80638l];
        int[] iArr2 = new int[iM80638l];
        long[] jArr3 = new long[iM80638l];
        int[] iArr3 = new int[iM80638l];
        int i13 = 0;
        int i14 = 0;
        int iMax = 0;
        for (int i15 = 0; i15 < iArr.length; i15++) {
            int i16 = iArr[i15];
            long j11 = jArr[i15];
            while (i16 > 0) {
                int iMin = Math.min(i11, i16);
                jArr2[i14] = j11;
                int i17 = i10 * iMin;
                iArr2[i14] = i17;
                iMax = Math.max(iMax, i17);
                jArr3[i14] = ((long) i13) * j10;
                iArr3[i14] = 1;
                j11 += (long) iArr2[i14];
                i13 += iMin;
                i16 -= iMin;
                i14++;
            }
        }
        return new b(jArr2, iArr2, iMax, jArr3, iArr3, j10 * ((long) i13));
    }
}
