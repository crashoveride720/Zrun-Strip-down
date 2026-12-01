package org.bouncycastle.math.raw;

/* JADX INFO: loaded from: classes5.dex */
public abstract class Mont256 {

    /* JADX INFO: renamed from: M */
    private static final long f88456M = 4294967295L;

    public static int inverse32(int i10) {
        int i11 = (2 - (i10 * i10)) * i10;
        int i12 = i11 * (2 - (i10 * i11));
        int i13 = i12 * (2 - (i10 * i12));
        return i13 * (2 - (i10 * i13));
    }

    public static void multAdd(int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4, int i10) {
        char c10 = 0;
        long j10 = iArr2[0];
        long j11 = f88456M;
        long j12 = j10 & f88456M;
        int i11 = 0;
        int i12 = 0;
        while (i11 < 8) {
            long j13 = ((long) iArr3[c10]) & j11;
            long j14 = ((long) iArr[i11]) & j11;
            long j15 = j14 * j12;
            long j16 = (j15 & j11) + j13;
            char c11 = c10;
            long j17 = j11;
            long j18 = ((long) (((int) j16) * i10)) & j17;
            long j19 = (((long) iArr4[c11]) & j17) * j18;
            char c12 = ' ';
            long j20 = ((j16 + (j19 & j17)) >>> 32) + (j15 >>> 32) + (j19 >>> 32);
            int i13 = 1;
            while (i13 < 8) {
                long j21 = (((long) iArr2[i13]) & j17) * j14;
                char c13 = c12;
                long j22 = (((long) iArr4[i13]) & j17) * j18;
                long j23 = j20 + (j21 & j17) + (j22 & j17) + (((long) iArr3[i13]) & j17);
                iArr3[i13 - 1] = (int) j23;
                j20 = (j23 >>> c13) + (j21 >>> c13) + (j22 >>> c13);
                i13++;
                c12 = c13;
                j12 = j12;
                j18 = j18;
            }
            char c14 = c12;
            long j24 = j20 + (((long) i12) & j17);
            iArr3[7] = (int) j24;
            i12 = (int) (j24 >>> c14);
            i11++;
            c10 = c11;
            j11 = j17;
            j12 = j12;
        }
        if (i12 != 0 || Nat256.gte(iArr3, iArr4)) {
            Nat256.sub(iArr3, iArr4, iArr3);
        }
    }

    public static void multAddXF(int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4) {
        char c10 = 0;
        long j10 = iArr2[0];
        long j11 = f88456M;
        long j12 = j10 & f88456M;
        int i10 = 0;
        int i11 = 0;
        while (true) {
            if (i10 >= 8) {
                break;
            }
            long j13 = ((long) iArr[i10]) & j11;
            long j14 = (j13 * j12) + (((long) iArr3[c10]) & j11);
            long j15 = j14 & j11;
            long j16 = (j14 >>> 32) + j15;
            int i12 = 1;
            for (int i13 = 8; i12 < i13; i13 = 8) {
                long j17 = j11;
                long j18 = (((long) iArr2[i12]) & j17) * j13;
                int i14 = i12;
                long j19 = (((long) iArr4[i12]) & j17) * j15;
                long j20 = j16 + (j18 & j17) + (j19 & j17) + (((long) iArr3[i14]) & j17);
                iArr3[i14 - 1] = (int) j20;
                j16 = (j20 >>> 32) + (j18 >>> 32) + (j19 >>> 32);
                i12 = i14 + 1;
                j11 = j17;
                j12 = j12;
            }
            long j21 = j16 + (((long) i11) & j11);
            iArr3[7] = (int) j21;
            i11 = (int) (j21 >>> 32);
            i10++;
            j12 = j12;
            c10 = 0;
        }
        if (i11 != 0 || Nat256.gte(iArr3, iArr4)) {
            Nat256.sub(iArr3, iArr4, iArr3);
        }
    }

    public static void reduce(int[] iArr, int[] iArr2, int i10) {
        char c10 = 0;
        int i11 = 0;
        while (i11 < 8) {
            int i12 = iArr[c10];
            long j10 = ((long) (i12 * i10)) & f88456M;
            long j11 = (((((long) iArr2[c10]) & f88456M) * j10) + (((long) i12) & f88456M)) >>> 32;
            int i13 = 1;
            while (i13 < 8) {
                long j12 = j11 + ((((long) iArr2[i13]) & f88456M) * j10) + (((long) iArr[i13]) & f88456M);
                iArr[i13 - 1] = (int) j12;
                j11 = j12 >>> 32;
                i13++;
                i11 = i11;
            }
            iArr[7] = (int) j11;
            i11++;
            c10 = 0;
        }
        if (Nat256.gte(iArr, iArr2)) {
            Nat256.sub(iArr, iArr2, iArr);
        }
    }

    public static void reduceXF(int[] iArr, int[] iArr2) {
        for (int i10 = 0; i10 < 8; i10++) {
            long j10 = ((long) iArr[0]) & f88456M;
            long j11 = j10;
            for (int i11 = 1; i11 < 8; i11++) {
                long j12 = j11 + ((((long) iArr2[i11]) & f88456M) * j10) + (((long) iArr[i11]) & f88456M);
                iArr[i11 - 1] = (int) j12;
                j11 = j12 >>> 32;
            }
            iArr[7] = (int) j11;
        }
        if (Nat256.gte(iArr, iArr2)) {
            Nat256.sub(iArr, iArr2, iArr);
        }
    }
}
