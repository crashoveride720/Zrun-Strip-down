package org.bouncycastle.math.raw;

import java.math.BigInteger;
import org.bouncycastle.util.Pack;
import p614rp.C18246q0;

/* JADX INFO: loaded from: classes5.dex */
public abstract class Nat224 {

    /* JADX INFO: renamed from: M */
    private static final long f88461M = 4294967295L;

    public static int add(int[] iArr, int i10, int[] iArr2, int i11, int[] iArr3, int i12) {
        long j10 = (((long) iArr[i10]) & f88461M) + (((long) iArr2[i11]) & f88461M);
        iArr3[i12] = (int) j10;
        long j11 = (j10 >>> 32) + (((long) iArr[i10 + 1]) & f88461M) + (((long) iArr2[i11 + 1]) & f88461M);
        iArr3[i12 + 1] = (int) j11;
        long j12 = (j11 >>> 32) + (((long) iArr[i10 + 2]) & f88461M) + (((long) iArr2[i11 + 2]) & f88461M);
        iArr3[i12 + 2] = (int) j12;
        long j13 = (j12 >>> 32) + (((long) iArr[i10 + 3]) & f88461M) + (((long) iArr2[i11 + 3]) & f88461M);
        iArr3[i12 + 3] = (int) j13;
        long j14 = (j13 >>> 32) + (((long) iArr[i10 + 4]) & f88461M) + (((long) iArr2[i11 + 4]) & f88461M);
        iArr3[i12 + 4] = (int) j14;
        long j15 = (j14 >>> 32) + (((long) iArr[i10 + 5]) & f88461M) + (((long) iArr2[i11 + 5]) & f88461M);
        iArr3[i12 + 5] = (int) j15;
        long j16 = (j15 >>> 32) + (((long) iArr[i10 + 6]) & f88461M) + (((long) iArr2[i11 + 6]) & f88461M);
        iArr3[i12 + 6] = (int) j16;
        return (int) (j16 >>> 32);
    }

    public static int addBothTo(int[] iArr, int i10, int[] iArr2, int i11, int[] iArr3, int i12) {
        long j10 = (((long) iArr[i10]) & f88461M) + (((long) iArr2[i11]) & f88461M) + (((long) iArr3[i12]) & f88461M);
        iArr3[i12] = (int) j10;
        int i13 = i12 + 1;
        long j11 = (j10 >>> 32) + (((long) iArr[i10 + 1]) & f88461M) + (((long) iArr2[i11 + 1]) & f88461M) + (((long) iArr3[i13]) & f88461M);
        iArr3[i13] = (int) j11;
        int i14 = i12 + 2;
        long j12 = (j11 >>> 32) + (((long) iArr[i10 + 2]) & f88461M) + (((long) iArr2[i11 + 2]) & f88461M) + (((long) iArr3[i14]) & f88461M);
        iArr3[i14] = (int) j12;
        int i15 = i12 + 3;
        long j13 = (j12 >>> 32) + (((long) iArr[i10 + 3]) & f88461M) + (((long) iArr2[i11 + 3]) & f88461M) + (((long) iArr3[i15]) & f88461M);
        iArr3[i15] = (int) j13;
        int i16 = i12 + 4;
        long j14 = (j13 >>> 32) + (((long) iArr[i10 + 4]) & f88461M) + (((long) iArr2[i11 + 4]) & f88461M) + (((long) iArr3[i16]) & f88461M);
        iArr3[i16] = (int) j14;
        int i17 = i12 + 5;
        long j15 = (j14 >>> 32) + (((long) iArr[i10 + 5]) & f88461M) + (((long) iArr2[i11 + 5]) & f88461M) + (((long) iArr3[i17]) & f88461M);
        iArr3[i17] = (int) j15;
        int i18 = i12 + 6;
        long j16 = (j15 >>> 32) + (((long) iArr[i10 + 6]) & f88461M) + (((long) iArr2[i11 + 6]) & f88461M) + (((long) iArr3[i18]) & f88461M);
        iArr3[i18] = (int) j16;
        return (int) (j16 >>> 32);
    }

    public static int addTo(int[] iArr, int i10, int[] iArr2, int i11, int i12) {
        long j10 = (((long) i12) & f88461M) + (((long) iArr[i10]) & f88461M) + (((long) iArr2[i11]) & f88461M);
        iArr2[i11] = (int) j10;
        int i13 = i11 + 1;
        long j11 = (j10 >>> 32) + (((long) iArr[i10 + 1]) & f88461M) + (((long) iArr2[i13]) & f88461M);
        iArr2[i13] = (int) j11;
        int i14 = i11 + 2;
        long j12 = (j11 >>> 32) + (((long) iArr[i10 + 2]) & f88461M) + (((long) iArr2[i14]) & f88461M);
        iArr2[i14] = (int) j12;
        int i15 = i11 + 3;
        long j13 = (j12 >>> 32) + (((long) iArr[i10 + 3]) & f88461M) + (((long) iArr2[i15]) & f88461M);
        iArr2[i15] = (int) j13;
        int i16 = i11 + 4;
        long j14 = (j13 >>> 32) + (((long) iArr[i10 + 4]) & f88461M) + (((long) iArr2[i16]) & f88461M);
        iArr2[i16] = (int) j14;
        int i17 = i11 + 5;
        long j15 = (j14 >>> 32) + (((long) iArr[i10 + 5]) & f88461M) + (((long) iArr2[i17]) & f88461M);
        iArr2[i17] = (int) j15;
        int i18 = i11 + 6;
        long j16 = (j15 >>> 32) + (((long) iArr[i10 + 6]) & f88461M) + (f88461M & ((long) iArr2[i18]));
        iArr2[i18] = (int) j16;
        return (int) (j16 >>> 32);
    }

    public static int addToEachOther(int[] iArr, int i10, int[] iArr2, int i11) {
        long j10 = (((long) iArr[i10]) & f88461M) + (((long) iArr2[i11]) & f88461M);
        int i12 = (int) j10;
        iArr[i10] = i12;
        iArr2[i11] = i12;
        int i13 = i10 + 1;
        int i14 = i11 + 1;
        long j11 = (j10 >>> 32) + (((long) iArr[i13]) & f88461M) + (((long) iArr2[i14]) & f88461M);
        int i15 = (int) j11;
        iArr[i13] = i15;
        iArr2[i14] = i15;
        int i16 = i10 + 2;
        int i17 = i11 + 2;
        long j12 = (j11 >>> 32) + (((long) iArr[i16]) & f88461M) + (((long) iArr2[i17]) & f88461M);
        int i18 = (int) j12;
        iArr[i16] = i18;
        iArr2[i17] = i18;
        int i19 = i10 + 3;
        int i20 = i11 + 3;
        long j13 = (j12 >>> 32) + (((long) iArr[i19]) & f88461M) + (((long) iArr2[i20]) & f88461M);
        int i21 = (int) j13;
        iArr[i19] = i21;
        iArr2[i20] = i21;
        int i22 = i10 + 4;
        int i23 = i11 + 4;
        long j14 = (j13 >>> 32) + (((long) iArr[i22]) & f88461M) + (((long) iArr2[i23]) & f88461M);
        int i24 = (int) j14;
        iArr[i22] = i24;
        iArr2[i23] = i24;
        int i25 = i10 + 5;
        int i26 = i11 + 5;
        long j15 = (j14 >>> 32) + (((long) iArr[i25]) & f88461M) + (((long) iArr2[i26]) & f88461M);
        int i27 = (int) j15;
        iArr[i25] = i27;
        iArr2[i26] = i27;
        int i28 = i10 + 6;
        int i29 = i11 + 6;
        long j16 = (j15 >>> 32) + (((long) iArr[i28]) & f88461M) + (f88461M & ((long) iArr2[i29]));
        int i30 = (int) j16;
        iArr[i28] = i30;
        iArr2[i29] = i30;
        return (int) (j16 >>> 32);
    }

    public static void copy(int[] iArr, int i10, int[] iArr2, int i11) {
        iArr2[i11] = iArr[i10];
        iArr2[i11 + 1] = iArr[i10 + 1];
        iArr2[i11 + 2] = iArr[i10 + 2];
        iArr2[i11 + 3] = iArr[i10 + 3];
        iArr2[i11 + 4] = iArr[i10 + 4];
        iArr2[i11 + 5] = iArr[i10 + 5];
        iArr2[i11 + 6] = iArr[i10 + 6];
    }

    public static int[] create() {
        return new int[7];
    }

    public static int[] createExt() {
        return new int[14];
    }

    public static boolean diff(int[] iArr, int i10, int[] iArr2, int i11, int[] iArr3, int i12) {
        boolean zGte = gte(iArr, i10, iArr2, i11);
        if (zGte) {
            sub(iArr, i10, iArr2, i11, iArr3, i12);
            return zGte;
        }
        sub(iArr2, i11, iArr, i10, iArr3, i12);
        return zGte;
    }

    /* JADX INFO: renamed from: eq */
    public static boolean m84795eq(int[] iArr, int[] iArr2) {
        for (int i10 = 6; i10 >= 0; i10--) {
            if (iArr[i10] != iArr2[i10]) {
                return false;
            }
        }
        return true;
    }

    public static int[] fromBigInteger(BigInteger bigInteger) {
        if (bigInteger.signum() < 0 || bigInteger.bitLength() > 224) {
            C18246q0.m88765a();
            return null;
        }
        int[] iArrCreate = create();
        for (int i10 = 0; i10 < 7; i10++) {
            iArrCreate[i10] = bigInteger.intValue();
            bigInteger = bigInteger.shiftRight(32);
        }
        return iArrCreate;
    }

    public static int getBit(int[] iArr, int i10) {
        int i11;
        if (i10 == 0) {
            i11 = iArr[0];
        } else {
            int i12 = i10 >> 5;
            if (i12 < 0 || i12 >= 7) {
                return 0;
            }
            i11 = iArr[i12] >>> (i10 & 31);
        }
        return i11 & 1;
    }

    public static boolean gte(int[] iArr, int i10, int[] iArr2, int i11) {
        for (int i12 = 6; i12 >= 0; i12--) {
            int i13 = iArr[i10 + i12] ^ Integer.MIN_VALUE;
            int i14 = Integer.MIN_VALUE ^ iArr2[i11 + i12];
            if (i13 < i14) {
                return false;
            }
            if (i13 > i14) {
                return true;
            }
        }
        return true;
    }

    public static boolean isOne(int[] iArr) {
        if (iArr[0] != 1) {
            return false;
        }
        for (int i10 = 1; i10 < 7; i10++) {
            if (iArr[i10] != 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean isZero(int[] iArr) {
        for (int i10 = 0; i10 < 7; i10++) {
            if (iArr[i10] != 0) {
                return false;
            }
        }
        return true;
    }

    public static void mul(int[] iArr, int i10, int[] iArr2, int i11, int[] iArr3, int i12) {
        long j10 = ((long) iArr2[i11]) & f88461M;
        long j11 = ((long) iArr2[i11 + 1]) & f88461M;
        long j12 = ((long) iArr2[i11 + 2]) & f88461M;
        long j13 = ((long) iArr2[i11 + 3]) & f88461M;
        long j14 = ((long) iArr2[i11 + 4]) & f88461M;
        long j15 = ((long) iArr2[i11 + 5]) & f88461M;
        long j16 = ((long) iArr2[i11 + 6]) & f88461M;
        long j17 = ((long) iArr[i10]) & f88461M;
        long j18 = j17 * j10;
        iArr3[i12] = (int) j18;
        long j19 = (j18 >>> 32) + (j17 * j11);
        iArr3[i12 + 1] = (int) j19;
        long j20 = (j19 >>> 32) + (j17 * j12);
        iArr3[i12 + 2] = (int) j20;
        long j21 = (j20 >>> 32) + (j17 * j13);
        iArr3[i12 + 3] = (int) j21;
        long j22 = (j21 >>> 32) + (j17 * j14);
        iArr3[i12 + 4] = (int) j22;
        long j23 = (j22 >>> 32) + (j17 * j15);
        iArr3[i12 + 5] = (int) j23;
        long j24 = (j23 >>> 32) + (j17 * j16);
        iArr3[i12 + 6] = (int) j24;
        iArr3[i12 + 7] = (int) (j24 >>> 32);
        int i13 = 1;
        int i14 = i12;
        while (i13 < 7) {
            int i15 = i14 + 1;
            int i16 = i14;
            long j25 = ((long) iArr[i10 + i13]) & f88461M;
            long j26 = (j25 * j10) + (((long) iArr3[i15]) & f88461M);
            iArr3[i15] = (int) j26;
            int i17 = i16 + 2;
            long j27 = (j26 >>> 32) + (j25 * j11) + (((long) iArr3[i17]) & f88461M);
            iArr3[i17] = (int) j27;
            int i18 = i16 + 3;
            long j28 = (j27 >>> 32) + (j25 * j12) + (((long) iArr3[i18]) & f88461M);
            iArr3[i18] = (int) j28;
            int i19 = i16 + 4;
            long j29 = (j28 >>> 32) + (j25 * j13) + (((long) iArr3[i19]) & f88461M);
            iArr3[i19] = (int) j29;
            int i20 = i16 + 5;
            long j30 = (j29 >>> 32) + (j25 * j14) + (((long) iArr3[i20]) & f88461M);
            iArr3[i20] = (int) j30;
            int i21 = i16 + 6;
            long j31 = (j30 >>> 32) + (j25 * j15) + (((long) iArr3[i21]) & f88461M);
            iArr3[i21] = (int) j31;
            int i22 = i16 + 7;
            long j32 = (j31 >>> 32) + (j25 * j16) + (((long) iArr3[i22]) & f88461M);
            iArr3[i22] = (int) j32;
            iArr3[i16 + 8] = (int) (j32 >>> 32);
            i13++;
            i14 = i15;
        }
    }

    public static long mul33Add(int i10, int[] iArr, int i11, int[] iArr2, int i12, int[] iArr3, int i13) {
        long j10 = ((long) i10) & f88461M;
        long j11 = ((long) iArr[i11]) & f88461M;
        long j12 = (j10 * j11) + (((long) iArr2[i12]) & f88461M);
        iArr3[i13] = (int) j12;
        long j13 = ((long) iArr[i11 + 1]) & f88461M;
        long j14 = (j12 >>> 32) + (j10 * j13) + j11 + (((long) iArr2[i12 + 1]) & f88461M);
        iArr3[i13 + 1] = (int) j14;
        long j15 = j14 >>> 32;
        long j16 = ((long) iArr[i11 + 2]) & f88461M;
        long j17 = j15 + (j10 * j16) + j13 + (((long) iArr2[i12 + 2]) & f88461M);
        iArr3[i13 + 2] = (int) j17;
        long j18 = ((long) iArr[i11 + 3]) & f88461M;
        long j19 = (j17 >>> 32) + (j10 * j18) + j16 + (((long) iArr2[i12 + 3]) & f88461M);
        iArr3[i13 + 3] = (int) j19;
        long j20 = ((long) iArr[i11 + 4]) & f88461M;
        long j21 = (j19 >>> 32) + (j10 * j20) + j18 + (((long) iArr2[i12 + 4]) & f88461M);
        iArr3[i13 + 4] = (int) j21;
        long j22 = ((long) iArr[i11 + 5]) & f88461M;
        long j23 = (j21 >>> 32) + (j10 * j22) + j20 + (((long) iArr2[i12 + 5]) & f88461M);
        iArr3[i13 + 5] = (int) j23;
        long j24 = ((long) iArr[i11 + 6]) & f88461M;
        long j25 = (j23 >>> 32) + (j10 * j24) + j22 + (f88461M & ((long) iArr2[i12 + 6]));
        iArr3[i13 + 6] = (int) j25;
        return (j25 >>> 32) + j24;
    }

    public static int mul33DWordAdd(int i10, long j10, int[] iArr, int i11) {
        long j11 = ((long) i10) & f88461M;
        long j12 = j10 & f88461M;
        long j13 = (j11 * j12) + (((long) iArr[i11]) & f88461M);
        iArr[i11] = (int) j13;
        long j14 = j10 >>> 32;
        long j15 = (j11 * j14) + j12;
        int i12 = i11 + 1;
        long j16 = (j13 >>> 32) + j15 + (((long) iArr[i12]) & f88461M);
        iArr[i12] = (int) j16;
        int i13 = i11 + 2;
        long j17 = (j16 >>> 32) + j14 + (((long) iArr[i13]) & f88461M);
        iArr[i13] = (int) j17;
        long j18 = j17 >>> 32;
        int i14 = i11 + 3;
        long j19 = j18 + (((long) iArr[i14]) & f88461M);
        iArr[i14] = (int) j19;
        if ((j19 >>> 32) == 0) {
            return 0;
        }
        return Nat.incAt(7, iArr, i11, 4);
    }

    public static int mul33WordAdd(int i10, int i11, int[] iArr, int i12) {
        long j10 = ((long) i10) & f88461M;
        long j11 = ((long) i11) & f88461M;
        long j12 = (j10 * j11) + (((long) iArr[i12]) & f88461M);
        iArr[i12] = (int) j12;
        int i13 = i12 + 1;
        long j13 = (j12 >>> 32) + j11 + (((long) iArr[i13]) & f88461M);
        iArr[i13] = (int) j13;
        long j14 = j13 >>> 32;
        int i14 = i12 + 2;
        long j15 = j14 + (((long) iArr[i14]) & f88461M);
        iArr[i14] = (int) j15;
        if ((j15 >>> 32) == 0) {
            return 0;
        }
        return Nat.incAt(7, iArr, i12, 3);
    }

    public static int mulAddTo(int[] iArr, int i10, int[] iArr2, int i11, int[] iArr3, int i12) {
        long j10 = ((long) iArr2[i11]) & f88461M;
        long j11 = ((long) iArr2[i11 + 1]) & f88461M;
        long j12 = ((long) iArr2[i11 + 2]) & f88461M;
        long j13 = ((long) iArr2[i11 + 3]) & f88461M;
        long j14 = ((long) iArr2[i11 + 4]) & f88461M;
        long j15 = ((long) iArr2[i11 + 5]) & f88461M;
        long j16 = ((long) iArr2[i11 + 6]) & f88461M;
        int i13 = 0;
        int i14 = i12;
        long j17 = 0;
        while (i13 < 7) {
            int i15 = i13;
            long j18 = ((long) iArr[i10 + i13]) & f88461M;
            long j19 = (j18 * j10) + (((long) iArr3[i14]) & f88461M);
            long j20 = j11;
            iArr3[i14] = (int) j19;
            int i16 = i14 + 1;
            long j21 = (j19 >>> 32) + (j18 * j20) + (((long) iArr3[i16]) & f88461M);
            iArr3[i16] = (int) j21;
            int i17 = i14 + 2;
            long j22 = (j21 >>> 32) + (j18 * j12) + (((long) iArr3[i17]) & f88461M);
            iArr3[i17] = (int) j22;
            int i18 = i14 + 3;
            long j23 = (j22 >>> 32) + (j18 * j13) + (((long) iArr3[i18]) & f88461M);
            iArr3[i18] = (int) j23;
            int i19 = i14 + 4;
            long j24 = (j23 >>> 32) + (j18 * j14) + (((long) iArr3[i19]) & f88461M);
            iArr3[i19] = (int) j24;
            int i20 = i14 + 5;
            long j25 = (j24 >>> 32) + (j18 * j15) + (((long) iArr3[i20]) & f88461M);
            iArr3[i20] = (int) j25;
            int i21 = i14 + 6;
            long j26 = (j25 >>> 32) + (j18 * j16) + (((long) iArr3[i21]) & f88461M);
            iArr3[i21] = (int) j26;
            int i22 = i14 + 7;
            long j27 = j17 + (j26 >>> 32) + (((long) iArr3[i22]) & f88461M);
            iArr3[i22] = (int) j27;
            j17 = j27 >>> 32;
            i13 = i15 + 1;
            i14 = i16;
            j11 = j20;
        }
        return (int) j17;
    }

    public static int mulByWord(int i10, int[] iArr) {
        long j10 = ((long) i10) & f88461M;
        long j11 = (((long) iArr[0]) & f88461M) * j10;
        iArr[0] = (int) j11;
        long j12 = (j11 >>> 32) + ((((long) iArr[1]) & f88461M) * j10);
        iArr[1] = (int) j12;
        long j13 = (j12 >>> 32) + ((((long) iArr[2]) & f88461M) * j10);
        iArr[2] = (int) j13;
        long j14 = (j13 >>> 32) + ((((long) iArr[3]) & f88461M) * j10);
        iArr[3] = (int) j14;
        long j15 = (j14 >>> 32) + ((((long) iArr[4]) & f88461M) * j10);
        iArr[4] = (int) j15;
        long j16 = (j15 >>> 32) + ((((long) iArr[5]) & f88461M) * j10);
        iArr[5] = (int) j16;
        long j17 = (j16 >>> 32) + (j10 * (f88461M & ((long) iArr[6])));
        iArr[6] = (int) j17;
        return (int) (j17 >>> 32);
    }

    public static int mulByWordAddTo(int i10, int[] iArr, int[] iArr2) {
        long j10 = ((long) i10) & f88461M;
        long j11 = ((((long) iArr2[0]) & f88461M) * j10) + (((long) iArr[0]) & f88461M);
        iArr2[0] = (int) j11;
        long j12 = (j11 >>> 32) + ((((long) iArr2[1]) & f88461M) * j10) + (((long) iArr[1]) & f88461M);
        iArr2[1] = (int) j12;
        long j13 = (j12 >>> 32) + ((((long) iArr2[2]) & f88461M) * j10) + (((long) iArr[2]) & f88461M);
        iArr2[2] = (int) j13;
        long j14 = (j13 >>> 32) + ((((long) iArr2[3]) & f88461M) * j10) + (((long) iArr[3]) & f88461M);
        iArr2[3] = (int) j14;
        long j15 = (j14 >>> 32) + ((((long) iArr2[4]) & f88461M) * j10) + (((long) iArr[4]) & f88461M);
        iArr2[4] = (int) j15;
        long j16 = (j15 >>> 32) + ((((long) iArr2[5]) & f88461M) * j10) + (((long) iArr[5]) & f88461M);
        iArr2[5] = (int) j16;
        long j17 = (j16 >>> 32) + (j10 * (((long) iArr2[6]) & f88461M)) + (f88461M & ((long) iArr[6]));
        iArr2[6] = (int) j17;
        return (int) (j17 >>> 32);
    }

    public static int mulWord(int i10, int[] iArr, int[] iArr2, int i11) {
        long j10 = ((long) i10) & f88461M;
        long j11 = 0;
        int i12 = 0;
        do {
            long j12 = j11 + ((((long) iArr[i12]) & f88461M) * j10);
            iArr2[i11 + i12] = (int) j12;
            j11 = j12 >>> 32;
            i12++;
        } while (i12 < 7);
        return (int) j11;
    }

    public static int mulWordAddTo(int i10, int[] iArr, int i11, int[] iArr2, int i12) {
        long j10 = ((long) i10) & f88461M;
        long j11 = ((((long) iArr[i11]) & f88461M) * j10) + (((long) iArr2[i12]) & f88461M);
        iArr2[i12] = (int) j11;
        int i13 = i12 + 1;
        long j12 = (j11 >>> 32) + ((((long) iArr[i11 + 1]) & f88461M) * j10) + (((long) iArr2[i13]) & f88461M);
        iArr2[i13] = (int) j12;
        int i14 = i12 + 2;
        long j13 = (j12 >>> 32) + ((((long) iArr[i11 + 2]) & f88461M) * j10) + (((long) iArr2[i14]) & f88461M);
        iArr2[i14] = (int) j13;
        int i15 = i12 + 3;
        long j14 = (j13 >>> 32) + ((((long) iArr[i11 + 3]) & f88461M) * j10) + (((long) iArr2[i15]) & f88461M);
        iArr2[i15] = (int) j14;
        int i16 = i12 + 4;
        long j15 = (j14 >>> 32) + ((((long) iArr[i11 + 4]) & f88461M) * j10) + (((long) iArr2[i16]) & f88461M);
        iArr2[i16] = (int) j15;
        int i17 = i12 + 5;
        long j16 = (j15 >>> 32) + ((((long) iArr[i11 + 5]) & f88461M) * j10) + (((long) iArr2[i17]) & f88461M);
        iArr2[i17] = (int) j16;
        int i18 = i12 + 6;
        long j17 = (j16 >>> 32) + (j10 * (((long) iArr[i11 + 6]) & f88461M)) + (((long) iArr2[i18]) & f88461M);
        iArr2[i18] = (int) j17;
        return (int) (j17 >>> 32);
    }

    public static int mulWordDwordAdd(int i10, long j10, int[] iArr, int i11) {
        long j11 = ((long) i10) & f88461M;
        long j12 = ((j10 & f88461M) * j11) + (((long) iArr[i11]) & f88461M);
        iArr[i11] = (int) j12;
        long j13 = j11 * (j10 >>> 32);
        int i12 = i11 + 1;
        long j14 = (j12 >>> 32) + j13 + (((long) iArr[i12]) & f88461M);
        iArr[i12] = (int) j14;
        int i13 = i11 + 2;
        long j15 = (j14 >>> 32) + (((long) iArr[i13]) & f88461M);
        iArr[i13] = (int) j15;
        if ((j15 >>> 32) == 0) {
            return 0;
        }
        return Nat.incAt(7, iArr, i11, 3);
    }

    public static void square(int[] iArr, int i10, int[] iArr2, int i11) {
        long j10 = ((long) iArr[i10]) & f88461M;
        int i12 = 0;
        int i13 = 14;
        int i14 = 6;
        while (true) {
            int i15 = i14 - 1;
            long j11 = ((long) iArr[i10 + i14]) & f88461M;
            long j12 = j11 * j11;
            iArr2[i11 + (i13 - 1)] = (i12 << 31) | ((int) (j12 >>> 33));
            i13 -= 2;
            iArr2[i11 + i13] = (int) (j12 >>> 1);
            i12 = (int) j12;
            if (i15 <= 0) {
                long j13 = j10 * j10;
                long j14 = (j13 >>> 33) | (((long) (i12 << 31)) & f88461M);
                iArr2[i11] = (int) j13;
                int i16 = ((int) (j13 >>> 32)) & 1;
                long j15 = ((long) iArr[i10 + 1]) & f88461M;
                int i17 = i11 + 2;
                long j16 = ((long) iArr2[i17]) & f88461M;
                long j17 = j14 + (j15 * j10);
                int i18 = (int) j17;
                iArr2[i11 + 1] = (i18 << 1) | i16;
                int i19 = i18 >>> 31;
                long j18 = j16 + (j17 >>> 32);
                long j19 = ((long) iArr[i10 + 2]) & f88461M;
                int i20 = i11 + 3;
                long j20 = ((long) iArr2[i20]) & f88461M;
                int i21 = i11 + 4;
                long j21 = ((long) iArr2[i21]) & f88461M;
                long j22 = j18 + (j19 * j10);
                int i22 = (int) j22;
                iArr2[i17] = (i22 << 1) | i19;
                long j23 = j20 + (j22 >>> 32) + (j19 * j15);
                long j24 = j21 + (j23 >>> 32);
                long j25 = j23 & f88461M;
                long j26 = ((long) iArr[i10 + 3]) & f88461M;
                int i23 = i11 + 5;
                long j27 = (((long) iArr2[i23]) & f88461M) + (j24 >>> 32);
                long j28 = j24 & f88461M;
                int i24 = i11 + 6;
                long j29 = (((long) iArr2[i24]) & f88461M) + (j27 >>> 32);
                long j30 = j27 & f88461M;
                long j31 = j25 + (j26 * j10);
                int i25 = (int) j31;
                iArr2[i20] = (i25 << 1) | (i22 >>> 31);
                int i26 = i25 >>> 31;
                long j32 = j28 + (j31 >>> 32) + (j26 * j15);
                long j33 = j30 + (j32 >>> 32) + (j26 * j19);
                long j34 = j32 & f88461M;
                long j35 = j29 + (j33 >>> 32);
                long j36 = j33 & f88461M;
                long j37 = ((long) iArr[i10 + 4]) & f88461M;
                int i27 = i11 + 7;
                long j38 = (((long) iArr2[i27]) & f88461M) + (j35 >>> 32);
                long j39 = j35 & f88461M;
                int i28 = i11 + 8;
                long j40 = (((long) iArr2[i28]) & f88461M) + (j38 >>> 32);
                long j41 = j38 & f88461M;
                long j42 = j34 + (j37 * j10);
                int i29 = (int) j42;
                iArr2[i21] = (i29 << 1) | i26;
                int i30 = i29 >>> 31;
                long j43 = j36 + (j42 >>> 32) + (j37 * j15);
                long j44 = j39 + (j43 >>> 32) + (j37 * j19);
                long j45 = j43 & f88461M;
                long j46 = j41 + (j44 >>> 32) + (j37 * j26);
                long j47 = j44 & f88461M;
                long j48 = j40 + (j46 >>> 32);
                long j49 = j46 & f88461M;
                long j50 = ((long) iArr[i10 + 5]) & f88461M;
                int i31 = i11 + 9;
                long j51 = (((long) iArr2[i31]) & f88461M) + (j48 >>> 32);
                long j52 = j48 & f88461M;
                int i32 = i11 + 10;
                long j53 = (((long) iArr2[i32]) & f88461M) + (j51 >>> 32);
                long j54 = j51 & f88461M;
                long j55 = j45 + (j50 * j10);
                int i33 = (int) j55;
                iArr2[i23] = (i33 << 1) | i30;
                int i34 = i33 >>> 31;
                long j56 = j47 + (j55 >>> 32) + (j50 * j15);
                long j57 = j49 + (j56 >>> 32) + (j50 * j19);
                long j58 = j56 & f88461M;
                long j59 = j52 + (j57 >>> 32) + (j50 * j26);
                long j60 = j57 & f88461M;
                long j61 = j54 + (j59 >>> 32) + (j50 * j37);
                long j62 = j59 & f88461M;
                long j63 = j53 + (j61 >>> 32);
                long j64 = j61 & f88461M;
                long j65 = ((long) iArr[i10 + 6]) & f88461M;
                int i35 = i11 + 11;
                long j66 = (((long) iArr2[i35]) & f88461M) + (j63 >>> 32);
                long j67 = j63 & f88461M;
                int i36 = i11 + 12;
                long j68 = (((long) iArr2[i36]) & f88461M) + (j66 >>> 32);
                long j69 = j66 & f88461M;
                long j70 = j58 + (j10 * j65);
                int i37 = (int) j70;
                iArr2[i24] = (i37 << 1) | i34;
                long j71 = j60 + (j70 >>> 32) + (j65 * j15);
                long j72 = j62 + (j71 >>> 32) + (j65 * j19);
                long j73 = j64 + (j72 >>> 32) + (j65 * j26);
                long j74 = j67 + (j73 >>> 32) + (j65 * j37);
                long j75 = j69 + (j74 >>> 32) + (j65 * j50);
                long j76 = j68 + (j75 >>> 32);
                int i38 = (int) j71;
                iArr2[i27] = (i37 >>> 31) | (i38 << 1);
                int i39 = i38 >>> 31;
                int i40 = (int) j72;
                iArr2[i28] = i39 | (i40 << 1);
                int i41 = (int) j73;
                iArr2[i31] = (i41 << 1) | (i40 >>> 31);
                int i42 = (int) j74;
                iArr2[i32] = (i41 >>> 31) | (i42 << 1);
                int i43 = i42 >>> 31;
                int i44 = (int) j75;
                iArr2[i35] = i43 | (i44 << 1);
                int i45 = i44 >>> 31;
                int i46 = (int) j76;
                iArr2[i36] = i45 | (i46 << 1);
                int i47 = i46 >>> 31;
                int i48 = i11 + 13;
                iArr2[i48] = i47 | ((iArr2[i48] + ((int) (j76 >>> 32))) << 1);
                return;
            }
            i14 = i15;
        }
    }

    public static int sub(int[] iArr, int i10, int[] iArr2, int i11, int[] iArr3, int i12) {
        long j10 = (((long) iArr[i10]) & f88461M) - (((long) iArr2[i11]) & f88461M);
        iArr3[i12] = (int) j10;
        long j11 = (j10 >> 32) + ((((long) iArr[i10 + 1]) & f88461M) - (((long) iArr2[i11 + 1]) & f88461M));
        iArr3[i12 + 1] = (int) j11;
        long j12 = (j11 >> 32) + ((((long) iArr[i10 + 2]) & f88461M) - (((long) iArr2[i11 + 2]) & f88461M));
        iArr3[i12 + 2] = (int) j12;
        long j13 = (j12 >> 32) + ((((long) iArr[i10 + 3]) & f88461M) - (((long) iArr2[i11 + 3]) & f88461M));
        iArr3[i12 + 3] = (int) j13;
        long j14 = (j13 >> 32) + ((((long) iArr[i10 + 4]) & f88461M) - (((long) iArr2[i11 + 4]) & f88461M));
        iArr3[i12 + 4] = (int) j14;
        long j15 = (j14 >> 32) + ((((long) iArr[i10 + 5]) & f88461M) - (((long) iArr2[i11 + 5]) & f88461M));
        iArr3[i12 + 5] = (int) j15;
        long j16 = (j15 >> 32) + ((((long) iArr[i10 + 6]) & f88461M) - (((long) iArr2[i11 + 6]) & f88461M));
        iArr3[i12 + 6] = (int) j16;
        return (int) (j16 >> 32);
    }

    public static int subBothFrom(int[] iArr, int[] iArr2, int[] iArr3) {
        long j10 = ((((long) iArr3[0]) & f88461M) - (((long) iArr[0]) & f88461M)) - (((long) iArr2[0]) & f88461M);
        iArr3[0] = (int) j10;
        long j11 = (j10 >> 32) + (((((long) iArr3[1]) & f88461M) - (((long) iArr[1]) & f88461M)) - (((long) iArr2[1]) & f88461M));
        iArr3[1] = (int) j11;
        long j12 = (j11 >> 32) + (((((long) iArr3[2]) & f88461M) - (((long) iArr[2]) & f88461M)) - (((long) iArr2[2]) & f88461M));
        iArr3[2] = (int) j12;
        long j13 = (j12 >> 32) + (((((long) iArr3[3]) & f88461M) - (((long) iArr[3]) & f88461M)) - (((long) iArr2[3]) & f88461M));
        iArr3[3] = (int) j13;
        long j14 = (j13 >> 32) + (((((long) iArr3[4]) & f88461M) - (((long) iArr[4]) & f88461M)) - (((long) iArr2[4]) & f88461M));
        iArr3[4] = (int) j14;
        long j15 = (j14 >> 32) + (((((long) iArr3[5]) & f88461M) - (((long) iArr[5]) & f88461M)) - (((long) iArr2[5]) & f88461M));
        iArr3[5] = (int) j15;
        long j16 = (j15 >> 32) + (((((long) iArr3[6]) & f88461M) - (((long) iArr[6]) & f88461M)) - (((long) iArr2[6]) & f88461M));
        iArr3[6] = (int) j16;
        return (int) (j16 >> 32);
    }

    public static int subFrom(int[] iArr, int i10, int[] iArr2, int i11) {
        long j10 = (((long) iArr2[i11]) & f88461M) - (((long) iArr[i10]) & f88461M);
        iArr2[i11] = (int) j10;
        int i12 = i11 + 1;
        long j11 = (j10 >> 32) + ((((long) iArr2[i12]) & f88461M) - (((long) iArr[i10 + 1]) & f88461M));
        iArr2[i12] = (int) j11;
        int i13 = i11 + 2;
        long j12 = (j11 >> 32) + ((((long) iArr2[i13]) & f88461M) - (((long) iArr[i10 + 2]) & f88461M));
        iArr2[i13] = (int) j12;
        int i14 = i11 + 3;
        long j13 = (j12 >> 32) + ((((long) iArr2[i14]) & f88461M) - (((long) iArr[i10 + 3]) & f88461M));
        iArr2[i14] = (int) j13;
        int i15 = i11 + 4;
        long j14 = (j13 >> 32) + ((((long) iArr2[i15]) & f88461M) - (((long) iArr[i10 + 4]) & f88461M));
        iArr2[i15] = (int) j14;
        int i16 = i11 + 5;
        long j15 = (j14 >> 32) + ((((long) iArr2[i16]) & f88461M) - (((long) iArr[i10 + 5]) & f88461M));
        iArr2[i16] = (int) j15;
        int i17 = i11 + 6;
        long j16 = (j15 >> 32) + ((((long) iArr2[i17]) & f88461M) - (((long) iArr[i10 + 6]) & f88461M));
        iArr2[i17] = (int) j16;
        return (int) (j16 >> 32);
    }

    public static BigInteger toBigInteger(int[] iArr) {
        byte[] bArr = new byte[28];
        for (int i10 = 0; i10 < 7; i10++) {
            int i11 = iArr[i10];
            if (i11 != 0) {
                Pack.intToBigEndian(i11, bArr, (6 - i10) << 2);
            }
        }
        return new BigInteger(1, bArr);
    }

    public static void zero(int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
        iArr[2] = 0;
        iArr[3] = 0;
        iArr[4] = 0;
        iArr[5] = 0;
        iArr[6] = 0;
    }

    public static boolean gte(int[] iArr, int[] iArr2) {
        for (int i10 = 6; i10 >= 0; i10--) {
            int i11 = iArr[i10] ^ Integer.MIN_VALUE;
            int i12 = Integer.MIN_VALUE ^ iArr2[i10];
            if (i11 < i12) {
                return false;
            }
            if (i11 > i12) {
                return true;
            }
        }
        return true;
    }

    public static void copy(int[] iArr, int[] iArr2) {
        iArr2[0] = iArr[0];
        iArr2[1] = iArr[1];
        iArr2[2] = iArr[2];
        iArr2[3] = iArr[3];
        iArr2[4] = iArr[4];
        iArr2[5] = iArr[5];
        iArr2[6] = iArr[6];
    }

    public static int subFrom(int[] iArr, int[] iArr2) {
        long j10 = (((long) iArr2[0]) & f88461M) - (((long) iArr[0]) & f88461M);
        iArr2[0] = (int) j10;
        long j11 = (j10 >> 32) + ((((long) iArr2[1]) & f88461M) - (((long) iArr[1]) & f88461M));
        iArr2[1] = (int) j11;
        long j12 = (j11 >> 32) + ((((long) iArr2[2]) & f88461M) - (((long) iArr[2]) & f88461M));
        iArr2[2] = (int) j12;
        long j13 = (j12 >> 32) + ((((long) iArr2[3]) & f88461M) - (((long) iArr[3]) & f88461M));
        iArr2[3] = (int) j13;
        long j14 = (j13 >> 32) + ((((long) iArr2[4]) & f88461M) - (((long) iArr[4]) & f88461M));
        iArr2[4] = (int) j14;
        long j15 = (j14 >> 32) + ((((long) iArr2[5]) & f88461M) - (((long) iArr[5]) & f88461M));
        iArr2[5] = (int) j15;
        long j16 = (j15 >> 32) + ((((long) iArr2[6]) & f88461M) - (f88461M & ((long) iArr[6])));
        iArr2[6] = (int) j16;
        return (int) (j16 >> 32);
    }

    public static int addTo(int[] iArr, int[] iArr2) {
        long j10 = (((long) iArr[0]) & f88461M) + (((long) iArr2[0]) & f88461M);
        iArr2[0] = (int) j10;
        long j11 = (j10 >>> 32) + (((long) iArr[1]) & f88461M) + (((long) iArr2[1]) & f88461M);
        iArr2[1] = (int) j11;
        long j12 = (j11 >>> 32) + (((long) iArr[2]) & f88461M) + (((long) iArr2[2]) & f88461M);
        iArr2[2] = (int) j12;
        long j13 = (j12 >>> 32) + (((long) iArr[3]) & f88461M) + (((long) iArr2[3]) & f88461M);
        iArr2[3] = (int) j13;
        long j14 = (j13 >>> 32) + (((long) iArr[4]) & f88461M) + (((long) iArr2[4]) & f88461M);
        iArr2[4] = (int) j14;
        long j15 = (j14 >>> 32) + (((long) iArr[5]) & f88461M) + (((long) iArr2[5]) & f88461M);
        iArr2[5] = (int) j15;
        long j16 = (j15 >>> 32) + (((long) iArr[6]) & f88461M) + (f88461M & ((long) iArr2[6]));
        iArr2[6] = (int) j16;
        return (int) (j16 >>> 32);
    }

    public static int add(int[] iArr, int[] iArr2, int[] iArr3) {
        long j10 = (((long) iArr[0]) & f88461M) + (((long) iArr2[0]) & f88461M);
        iArr3[0] = (int) j10;
        long j11 = (j10 >>> 32) + (((long) iArr[1]) & f88461M) + (((long) iArr2[1]) & f88461M);
        iArr3[1] = (int) j11;
        long j12 = (j11 >>> 32) + (((long) iArr[2]) & f88461M) + (((long) iArr2[2]) & f88461M);
        iArr3[2] = (int) j12;
        long j13 = (j12 >>> 32) + (((long) iArr[3]) & f88461M) + (((long) iArr2[3]) & f88461M);
        iArr3[3] = (int) j13;
        long j14 = (j13 >>> 32) + (((long) iArr[4]) & f88461M) + (((long) iArr2[4]) & f88461M);
        iArr3[4] = (int) j14;
        long j15 = (j14 >>> 32) + (((long) iArr[5]) & f88461M) + (((long) iArr2[5]) & f88461M);
        iArr3[5] = (int) j15;
        long j16 = (j15 >>> 32) + (((long) iArr[6]) & f88461M) + (((long) iArr2[6]) & f88461M);
        iArr3[6] = (int) j16;
        return (int) (j16 >>> 32);
    }

    public static int sub(int[] iArr, int[] iArr2, int[] iArr3) {
        long j10 = (((long) iArr[0]) & f88461M) - (((long) iArr2[0]) & f88461M);
        iArr3[0] = (int) j10;
        long j11 = (j10 >> 32) + ((((long) iArr[1]) & f88461M) - (((long) iArr2[1]) & f88461M));
        iArr3[1] = (int) j11;
        long j12 = (j11 >> 32) + ((((long) iArr[2]) & f88461M) - (((long) iArr2[2]) & f88461M));
        iArr3[2] = (int) j12;
        long j13 = (j12 >> 32) + ((((long) iArr[3]) & f88461M) - (((long) iArr2[3]) & f88461M));
        iArr3[3] = (int) j13;
        long j14 = (j13 >> 32) + ((((long) iArr[4]) & f88461M) - (((long) iArr2[4]) & f88461M));
        iArr3[4] = (int) j14;
        long j15 = (j14 >> 32) + ((((long) iArr[5]) & f88461M) - (((long) iArr2[5]) & f88461M));
        iArr3[5] = (int) j15;
        long j16 = (j15 >> 32) + ((((long) iArr[6]) & f88461M) - (((long) iArr2[6]) & f88461M));
        iArr3[6] = (int) j16;
        return (int) (j16 >> 32);
    }

    public static int addBothTo(int[] iArr, int[] iArr2, int[] iArr3) {
        long j10 = (((long) iArr[0]) & f88461M) + (((long) iArr2[0]) & f88461M) + (((long) iArr3[0]) & f88461M);
        iArr3[0] = (int) j10;
        long j11 = (j10 >>> 32) + (((long) iArr[1]) & f88461M) + (((long) iArr2[1]) & f88461M) + (((long) iArr3[1]) & f88461M);
        iArr3[1] = (int) j11;
        long j12 = (j11 >>> 32) + (((long) iArr[2]) & f88461M) + (((long) iArr2[2]) & f88461M) + (((long) iArr3[2]) & f88461M);
        iArr3[2] = (int) j12;
        long j13 = (j12 >>> 32) + (((long) iArr[3]) & f88461M) + (((long) iArr2[3]) & f88461M) + (((long) iArr3[3]) & f88461M);
        iArr3[3] = (int) j13;
        long j14 = (j13 >>> 32) + (((long) iArr[4]) & f88461M) + (((long) iArr2[4]) & f88461M) + (((long) iArr3[4]) & f88461M);
        iArr3[4] = (int) j14;
        long j15 = (j14 >>> 32) + (((long) iArr[5]) & f88461M) + (((long) iArr2[5]) & f88461M) + (((long) iArr3[5]) & f88461M);
        iArr3[5] = (int) j15;
        long j16 = (j15 >>> 32) + (((long) iArr[6]) & f88461M) + (((long) iArr2[6]) & f88461M) + (((long) iArr3[6]) & f88461M);
        iArr3[6] = (int) j16;
        return (int) (j16 >>> 32);
    }

    public static int mulAddTo(int[] iArr, int[] iArr2, int[] iArr3) {
        long j10 = ((long) iArr2[0]) & f88461M;
        long j11 = ((long) iArr2[1]) & f88461M;
        long j12 = ((long) iArr2[2]) & f88461M;
        long j13 = ((long) iArr2[3]) & f88461M;
        long j14 = ((long) iArr2[4]) & f88461M;
        long j15 = ((long) iArr2[5]) & f88461M;
        long j16 = ((long) iArr2[6]) & f88461M;
        long j17 = 0;
        int i10 = 0;
        while (i10 < 7) {
            long j18 = j16;
            long j19 = ((long) iArr[i10]) & f88461M;
            long j20 = (((long) iArr3[i10]) & f88461M) + (j19 * j10);
            iArr3[i10] = (int) j20;
            int i11 = i10 + 1;
            long j21 = (j20 >>> 32) + (j19 * j11) + (((long) iArr3[i11]) & f88461M);
            iArr3[i11] = (int) j21;
            int i12 = i10 + 2;
            long j22 = (j21 >>> 32) + (j19 * j12) + (((long) iArr3[i12]) & f88461M);
            int i13 = i10;
            iArr3[i12] = (int) j22;
            int i14 = i13 + 3;
            long j23 = (j22 >>> 32) + (j19 * j13) + (((long) iArr3[i14]) & f88461M);
            iArr3[i14] = (int) j23;
            int i15 = i13 + 4;
            long j24 = (j23 >>> 32) + (j19 * j14) + (((long) iArr3[i15]) & f88461M);
            iArr3[i15] = (int) j24;
            int i16 = i13 + 5;
            long j25 = (j24 >>> 32) + (j19 * j15) + (((long) iArr3[i16]) & f88461M);
            iArr3[i16] = (int) j25;
            int i17 = i13 + 6;
            long j26 = (j25 >>> 32) + (j19 * j18) + (((long) iArr3[i17]) & f88461M);
            iArr3[i17] = (int) j26;
            int i18 = i13 + 7;
            long j27 = j17 + (j26 >>> 32) + (((long) iArr3[i18]) & f88461M);
            iArr3[i18] = (int) j27;
            j17 = j27 >>> 32;
            i10 = i11;
            j16 = j18;
        }
        return (int) j17;
    }

    public static void mul(int[] iArr, int[] iArr2, int[] iArr3) {
        long j10 = ((long) iArr2[0]) & f88461M;
        long j11 = ((long) iArr2[1]) & f88461M;
        long j12 = ((long) iArr2[2]) & f88461M;
        long j13 = ((long) iArr2[3]) & f88461M;
        long j14 = ((long) iArr2[4]) & f88461M;
        long j15 = ((long) iArr2[5]) & f88461M;
        long j16 = ((long) iArr2[6]) & f88461M;
        long j17 = ((long) iArr[0]) & f88461M;
        long j18 = j17 * j10;
        iArr3[0] = (int) j18;
        long j19 = (j18 >>> 32) + (j17 * j11);
        iArr3[1] = (int) j19;
        long j20 = (j19 >>> 32) + (j17 * j12);
        iArr3[2] = (int) j20;
        long j21 = (j20 >>> 32) + (j17 * j13);
        iArr3[3] = (int) j21;
        long j22 = (j21 >>> 32) + (j17 * j14);
        iArr3[4] = (int) j22;
        long j23 = (j22 >>> 32) + (j17 * j15);
        iArr3[5] = (int) j23;
        long j24 = (j23 >>> 32) + (j17 * j16);
        iArr3[6] = (int) j24;
        iArr3[7] = (int) (j24 >>> 32);
        int i10 = 1;
        for (int i11 = 7; i10 < i11; i11 = 7) {
            long j25 = ((long) iArr[i10]) & f88461M;
            long j26 = (j25 * j10) + (((long) iArr3[i10]) & f88461M);
            iArr3[i10] = (int) j26;
            int i12 = i10 + 1;
            long j27 = j14;
            long j28 = (j26 >>> 32) + (j25 * j11) + (((long) iArr3[i12]) & f88461M);
            iArr3[i12] = (int) j28;
            int i13 = i10 + 2;
            long j29 = (j28 >>> 32) + (j25 * j12) + (((long) iArr3[i13]) & f88461M);
            iArr3[i13] = (int) j29;
            int i14 = i10 + 3;
            long j30 = (j29 >>> 32) + (j25 * j13) + (((long) iArr3[i14]) & f88461M);
            iArr3[i14] = (int) j30;
            int i15 = i10 + 4;
            long j31 = (j30 >>> 32) + (j25 * j27) + (((long) iArr3[i15]) & f88461M);
            iArr3[i15] = (int) j31;
            int i16 = i10 + 5;
            long j32 = (j31 >>> 32) + (j25 * j15) + (((long) iArr3[i16]) & f88461M);
            iArr3[i16] = (int) j32;
            int i17 = i10 + 6;
            long j33 = (j32 >>> 32) + (j25 * j16) + (((long) iArr3[i17]) & f88461M);
            iArr3[i17] = (int) j33;
            iArr3[i10 + 7] = (int) (j33 >>> 32);
            i10 = i12;
            j14 = j27;
        }
    }

    public static void square(int[] iArr, int[] iArr2) {
        long j10 = ((long) iArr[0]) & f88461M;
        int i10 = 14;
        int i11 = 0;
        int i12 = 6;
        while (true) {
            int i13 = i12 - 1;
            long j11 = ((long) iArr[i12]) & f88461M;
            long j12 = j11 * j11;
            iArr2[i10 - 1] = (i11 << 31) | ((int) (j12 >>> 33));
            i10 -= 2;
            iArr2[i10] = (int) (j12 >>> 1);
            i11 = (int) j12;
            if (i13 <= 0) {
                long j13 = j10 * j10;
                long j14 = (j13 >>> 33) | (((long) (i11 << 31)) & f88461M);
                iArr2[0] = (int) j13;
                long j15 = ((long) iArr[1]) & f88461M;
                long j16 = ((long) iArr2[2]) & f88461M;
                long j17 = j14 + (j15 * j10);
                int i14 = (int) j17;
                iArr2[1] = (i14 << 1) | (((int) (j13 >>> 32)) & 1);
                long j18 = j16 + (j17 >>> 32);
                long j19 = ((long) iArr[2]) & f88461M;
                long j20 = ((long) iArr2[3]) & f88461M;
                long j21 = ((long) iArr2[4]) & f88461M;
                long j22 = j18 + (j19 * j10);
                int i15 = (int) j22;
                iArr2[2] = (i15 << 1) | (i14 >>> 31);
                long j23 = j20 + (j22 >>> 32) + (j19 * j15);
                long j24 = j21 + (j23 >>> 32);
                long j25 = j23 & f88461M;
                long j26 = ((long) iArr[3]) & f88461M;
                long j27 = (((long) iArr2[5]) & f88461M) + (j24 >>> 32);
                long j28 = j24 & f88461M;
                long j29 = (((long) iArr2[6]) & f88461M) + (j27 >>> 32);
                long j30 = j27 & f88461M;
                long j31 = j25 + (j26 * j10);
                int i16 = (int) j31;
                iArr2[3] = (i16 << 1) | (i15 >>> 31);
                int i17 = i16 >>> 31;
                long j32 = j28 + (j31 >>> 32) + (j26 * j15);
                long j33 = j30 + (j32 >>> 32) + (j26 * j19);
                long j34 = j32 & f88461M;
                long j35 = j29 + (j33 >>> 32);
                long j36 = j33 & f88461M;
                long j37 = ((long) iArr[4]) & f88461M;
                long j38 = (((long) iArr2[7]) & f88461M) + (j35 >>> 32);
                long j39 = j35 & f88461M;
                long j40 = (((long) iArr2[8]) & f88461M) + (j38 >>> 32);
                long j41 = j38 & f88461M;
                long j42 = j34 + (j37 * j10);
                int i18 = (int) j42;
                iArr2[4] = (i18 << 1) | i17;
                int i19 = i18 >>> 31;
                long j43 = j36 + (j42 >>> 32) + (j37 * j15);
                long j44 = j39 + (j43 >>> 32) + (j37 * j19);
                long j45 = j43 & f88461M;
                long j46 = j41 + (j44 >>> 32) + (j37 * j26);
                long j47 = j44 & f88461M;
                long j48 = j40 + (j46 >>> 32);
                long j49 = j46 & f88461M;
                long j50 = ((long) iArr[5]) & f88461M;
                long j51 = (((long) iArr2[9]) & f88461M) + (j48 >>> 32);
                long j52 = j48 & f88461M;
                long j53 = (((long) iArr2[10]) & f88461M) + (j51 >>> 32);
                long j54 = j51 & f88461M;
                long j55 = j45 + (j50 * j10);
                int i20 = (int) j55;
                iArr2[5] = (i20 << 1) | i19;
                int i21 = i20 >>> 31;
                long j56 = j47 + (j55 >>> 32) + (j50 * j15);
                long j57 = j49 + (j56 >>> 32) + (j50 * j19);
                long j58 = j56 & f88461M;
                long j59 = j52 + (j57 >>> 32) + (j50 * j26);
                long j60 = j57 & f88461M;
                long j61 = j54 + (j59 >>> 32) + (j50 * j37);
                long j62 = j59 & f88461M;
                long j63 = j53 + (j61 >>> 32);
                long j64 = j61 & f88461M;
                long j65 = ((long) iArr[6]) & f88461M;
                long j66 = (((long) iArr2[11]) & f88461M) + (j63 >>> 32);
                long j67 = j63 & f88461M;
                long j68 = (((long) iArr2[12]) & f88461M) + (j66 >>> 32);
                long j69 = j66 & f88461M;
                long j70 = j58 + (j10 * j65);
                int i22 = (int) j70;
                iArr2[6] = (i22 << 1) | i21;
                int i23 = i22 >>> 31;
                long j71 = j60 + (j70 >>> 32) + (j15 * j65);
                long j72 = j62 + (j71 >>> 32) + (j19 * j65);
                long j73 = j64 + (j72 >>> 32) + (j65 * j26);
                long j74 = j67 + (j73 >>> 32) + (j65 * j37);
                long j75 = j69 + (j74 >>> 32) + (j65 * j50);
                long j76 = j68 + (j75 >>> 32);
                int i24 = (int) j71;
                iArr2[7] = i23 | (i24 << 1);
                int i25 = i24 >>> 31;
                int i26 = (int) j72;
                iArr2[8] = i25 | (i26 << 1);
                int i27 = i26 >>> 31;
                int i28 = (int) j73;
                iArr2[9] = i27 | (i28 << 1);
                int i29 = (int) j74;
                iArr2[10] = (i28 >>> 31) | (i29 << 1);
                int i30 = i29 >>> 31;
                int i31 = (int) j75;
                iArr2[11] = i30 | (i31 << 1);
                int i32 = i31 >>> 31;
                int i33 = (int) j76;
                iArr2[12] = i32 | (i33 << 1);
                iArr2[13] = ((iArr2[13] + ((int) (j76 >>> 32))) << 1) | (i33 >>> 31);
                return;
            }
            i12 = i13;
        }
    }
}
