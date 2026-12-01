package p345g4;

import p631t2.C18643w0;

/* JADX INFO: renamed from: g4.d */
/* JADX INFO: loaded from: classes.dex */
public final class C13830d {

    /* JADX INFO: renamed from: g4.d$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final long[] f76861a;

        /* JADX INFO: renamed from: b */
        public final int[] f76862b;

        /* JADX INFO: renamed from: c */
        public final int f76863c;

        /* JADX INFO: renamed from: d */
        public final long[] f76864d;

        /* JADX INFO: renamed from: e */
        public final int[] f76865e;

        /* JADX INFO: renamed from: f */
        public final long f76866f;

        /* JADX INFO: renamed from: g */
        public final long f76867g;

        public b(long[] jArr, int[] iArr, int i10, long[] jArr2, int[] iArr2, long j10, long j11) {
            this.f76861a = jArr;
            this.f76862b = iArr;
            this.f76863c = i10;
            this.f76864d = jArr2;
            this.f76865e = iArr2;
            this.f76866f = j10;
            this.f76867g = j11;
        }
    }

    /* JADX INFO: renamed from: a */
    public static b m73409a(int i10, long[] jArr, int[] iArr, long j10) {
        int[] iArr2 = iArr;
        int i11 = 8192 / i10;
        int i12 = 0;
        int iM90428j = 0;
        for (int i13 : iArr2) {
            iM90428j += C18643w0.m90428j(i13, i11);
        }
        long[] jArr2 = new long[iM90428j];
        int[] iArr3 = new int[iM90428j];
        long[] jArr3 = new long[iM90428j];
        int[] iArr4 = new int[iM90428j];
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        int iMax = 0;
        while (i12 < iArr2.length) {
            int i17 = iArr2[i12];
            long j11 = jArr[i12];
            while (i17 > 0) {
                int iMin = Math.min(i11, i17);
                jArr2[i16] = j11;
                int i18 = i10 * iMin;
                iArr3[i16] = i18;
                i15 += i18;
                iMax = Math.max(iMax, i18);
                jArr3[i16] = ((long) i14) * j10;
                iArr4[i16] = 1;
                j11 += (long) iArr3[i16];
                i14 += iMin;
                i17 -= iMin;
                i16++;
                i11 = i11;
            }
            i12++;
            iArr2 = iArr;
        }
        return new b(jArr2, iArr3, iMax, jArr3, iArr4, j10 * ((long) i14), i15);
    }
}
