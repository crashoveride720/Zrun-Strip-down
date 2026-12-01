package org.bouncycastle.math.raw;

import java.math.BigInteger;
import org.bouncycastle.util.Pack;
import p614rp.C18246q0;

/* JADX INFO: loaded from: classes5.dex */
public abstract class Nat160 {

    /* JADX INFO: renamed from: M */
    private static final long f88459M = 4294967295L;

    public static int add(int[] iArr, int[] iArr2, int[] iArr3) {
        long j10 = (((long) iArr[0]) & f88459M) + (((long) iArr2[0]) & f88459M);
        iArr3[0] = (int) j10;
        long j11 = (j10 >>> 32) + (((long) iArr[1]) & f88459M) + (((long) iArr2[1]) & f88459M);
        iArr3[1] = (int) j11;
        long j12 = (j11 >>> 32) + (((long) iArr[2]) & f88459M) + (((long) iArr2[2]) & f88459M);
        iArr3[2] = (int) j12;
        long j13 = (j12 >>> 32) + (((long) iArr[3]) & f88459M) + (((long) iArr2[3]) & f88459M);
        iArr3[3] = (int) j13;
        long j14 = (j13 >>> 32) + (((long) iArr[4]) & f88459M) + (((long) iArr2[4]) & f88459M);
        iArr3[4] = (int) j14;
        return (int) (j14 >>> 32);
    }

    public static int addBothTo(int[] iArr, int[] iArr2, int[] iArr3) {
        long j10 = (((long) iArr[0]) & f88459M) + (((long) iArr2[0]) & f88459M) + (((long) iArr3[0]) & f88459M);
        iArr3[0] = (int) j10;
        long j11 = (j10 >>> 32) + (((long) iArr[1]) & f88459M) + (((long) iArr2[1]) & f88459M) + (((long) iArr3[1]) & f88459M);
        iArr3[1] = (int) j11;
        long j12 = (j11 >>> 32) + (((long) iArr[2]) & f88459M) + (((long) iArr2[2]) & f88459M) + (((long) iArr3[2]) & f88459M);
        iArr3[2] = (int) j12;
        long j13 = (j12 >>> 32) + (((long) iArr[3]) & f88459M) + (((long) iArr2[3]) & f88459M) + (((long) iArr3[3]) & f88459M);
        iArr3[3] = (int) j13;
        long j14 = (j13 >>> 32) + (((long) iArr[4]) & f88459M) + (((long) iArr2[4]) & f88459M) + (((long) iArr3[4]) & f88459M);
        iArr3[4] = (int) j14;
        return (int) (j14 >>> 32);
    }

    public static int addTo(int[] iArr, int i10, int[] iArr2, int i11, int i12) {
        long j10 = (((long) i12) & f88459M) + (((long) iArr[i10]) & f88459M) + (((long) iArr2[i11]) & f88459M);
        iArr2[i11] = (int) j10;
        int i13 = i11 + 1;
        long j11 = (j10 >>> 32) + (((long) iArr[i10 + 1]) & f88459M) + (((long) iArr2[i13]) & f88459M);
        iArr2[i13] = (int) j11;
        int i14 = i11 + 2;
        long j12 = (j11 >>> 32) + (((long) iArr[i10 + 2]) & f88459M) + (((long) iArr2[i14]) & f88459M);
        iArr2[i14] = (int) j12;
        int i15 = i11 + 3;
        long j13 = (j12 >>> 32) + (((long) iArr[i10 + 3]) & f88459M) + (((long) iArr2[i15]) & f88459M);
        iArr2[i15] = (int) j13;
        int i16 = i11 + 4;
        long j14 = (j13 >>> 32) + (((long) iArr[i10 + 4]) & f88459M) + (f88459M & ((long) iArr2[i16]));
        iArr2[i16] = (int) j14;
        return (int) (j14 >>> 32);
    }

    public static int addToEachOther(int[] iArr, int i10, int[] iArr2, int i11) {
        long j10 = (((long) iArr[i10]) & f88459M) + (((long) iArr2[i11]) & f88459M);
        int i12 = (int) j10;
        iArr[i10] = i12;
        iArr2[i11] = i12;
        int i13 = i10 + 1;
        int i14 = i11 + 1;
        long j11 = (j10 >>> 32) + (((long) iArr[i13]) & f88459M) + (((long) iArr2[i14]) & f88459M);
        int i15 = (int) j11;
        iArr[i13] = i15;
        iArr2[i14] = i15;
        int i16 = i10 + 2;
        int i17 = i11 + 2;
        long j12 = (j11 >>> 32) + (((long) iArr[i16]) & f88459M) + (((long) iArr2[i17]) & f88459M);
        int i18 = (int) j12;
        iArr[i16] = i18;
        iArr2[i17] = i18;
        int i19 = i10 + 3;
        int i20 = i11 + 3;
        long j13 = (j12 >>> 32) + (((long) iArr[i19]) & f88459M) + (((long) iArr2[i20]) & f88459M);
        int i21 = (int) j13;
        iArr[i19] = i21;
        iArr2[i20] = i21;
        int i22 = i10 + 4;
        int i23 = i11 + 4;
        long j14 = (j13 >>> 32) + (((long) iArr[i22]) & f88459M) + (f88459M & ((long) iArr2[i23]));
        int i24 = (int) j14;
        iArr[i22] = i24;
        iArr2[i23] = i24;
        return (int) (j14 >>> 32);
    }

    public static void copy(int[] iArr, int i10, int[] iArr2, int i11) {
        iArr2[i11] = iArr[i10];
        iArr2[i11 + 1] = iArr[i10 + 1];
        iArr2[i11 + 2] = iArr[i10 + 2];
        iArr2[i11 + 3] = iArr[i10 + 3];
        iArr2[i11 + 4] = iArr[i10 + 4];
    }

    public static int[] create() {
        return new int[5];
    }

    public static int[] createExt() {
        return new int[10];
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
    public static boolean m84793eq(int[] iArr, int[] iArr2) {
        for (int i10 = 4; i10 >= 0; i10--) {
            if (iArr[i10] != iArr2[i10]) {
                return false;
            }
        }
        return true;
    }

    public static int[] fromBigInteger(BigInteger bigInteger) {
        if (bigInteger.signum() < 0 || bigInteger.bitLength() > 160) {
            C18246q0.m88765a();
            return null;
        }
        int[] iArrCreate = create();
        for (int i10 = 0; i10 < 5; i10++) {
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
            if (i12 < 0 || i12 >= 5) {
                return 0;
            }
            i11 = iArr[i12] >>> (i10 & 31);
        }
        return i11 & 1;
    }

    public static boolean gte(int[] iArr, int i10, int[] iArr2, int i11) {
        for (int i12 = 4; i12 >= 0; i12--) {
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
        for (int i10 = 1; i10 < 5; i10++) {
            if (iArr[i10] != 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean isZero(int[] iArr) {
        for (int i10 = 0; i10 < 5; i10++) {
            if (iArr[i10] != 0) {
                return false;
            }
        }
        return true;
    }

    public static void mul(int[] iArr, int i10, int[] iArr2, int i11, int[] iArr3, int i12) {
        long j10 = ((long) iArr2[i11]) & f88459M;
        long j11 = ((long) iArr2[i11 + 1]) & f88459M;
        long j12 = ((long) iArr2[i11 + 2]) & f88459M;
        long j13 = ((long) iArr2[i11 + 3]) & f88459M;
        long j14 = ((long) iArr2[i11 + 4]) & f88459M;
        long j15 = ((long) iArr[i10]) & f88459M;
        long j16 = j15 * j10;
        iArr3[i12] = (int) j16;
        long j17 = (j16 >>> 32) + (j15 * j11);
        iArr3[i12 + 1] = (int) j17;
        long j18 = (j17 >>> 32) + (j15 * j12);
        iArr3[i12 + 2] = (int) j18;
        long j19 = (j18 >>> 32) + (j15 * j13);
        iArr3[i12 + 3] = (int) j19;
        long j20 = (j19 >>> 32) + (j15 * j14);
        iArr3[i12 + 4] = (int) j20;
        iArr3[i12 + 5] = (int) (j20 >>> 32);
        int i13 = 1;
        int i14 = i12;
        while (i13 < 5) {
            int i15 = i14 + 1;
            long j21 = ((long) iArr[i10 + i13]) & f88459M;
            long j22 = j10;
            long j23 = (j21 * j10) + (((long) iArr3[i15]) & f88459M);
            iArr3[i15] = (int) j23;
            int i16 = i14 + 2;
            long j24 = (j23 >>> 32) + (j21 * j11) + (((long) iArr3[i16]) & f88459M);
            int i17 = i14;
            iArr3[i16] = (int) j24;
            int i18 = i17 + 3;
            long j25 = (j24 >>> 32) + (j21 * j12) + (((long) iArr3[i18]) & f88459M);
            iArr3[i18] = (int) j25;
            int i19 = i17 + 4;
            long j26 = (j25 >>> 32) + (j21 * j13) + (((long) iArr3[i19]) & f88459M);
            iArr3[i19] = (int) j26;
            int i20 = i17 + 5;
            long j27 = (j26 >>> 32) + (j21 * j14) + (((long) iArr3[i20]) & f88459M);
            iArr3[i20] = (int) j27;
            iArr3[i17 + 6] = (int) (j27 >>> 32);
            i13++;
            i14 = i15;
            j10 = j22;
        }
    }

    public static long mul33Add(int i10, int[] iArr, int i11, int[] iArr2, int i12, int[] iArr3, int i13) {
        long j10 = ((long) i10) & f88459M;
        long j11 = ((long) iArr[i11]) & f88459M;
        long j12 = (j10 * j11) + (((long) iArr2[i12]) & f88459M);
        iArr3[i13] = (int) j12;
        long j13 = ((long) iArr[i11 + 1]) & f88459M;
        long j14 = (j12 >>> 32) + (j10 * j13) + j11 + (((long) iArr2[i12 + 1]) & f88459M);
        iArr3[i13 + 1] = (int) j14;
        long j15 = j14 >>> 32;
        long j16 = ((long) iArr[i11 + 2]) & f88459M;
        long j17 = j15 + (j10 * j16) + j13 + (((long) iArr2[i12 + 2]) & f88459M);
        iArr3[i13 + 2] = (int) j17;
        long j18 = ((long) iArr[i11 + 3]) & f88459M;
        long j19 = (j17 >>> 32) + (j10 * j18) + j16 + (((long) iArr2[i12 + 3]) & f88459M);
        iArr3[i13 + 3] = (int) j19;
        long j20 = ((long) iArr[i11 + 4]) & f88459M;
        long j21 = (j19 >>> 32) + (j10 * j20) + j18 + (f88459M & ((long) iArr2[i12 + 4]));
        iArr3[i13 + 4] = (int) j21;
        return (j21 >>> 32) + j20;
    }

    public static int mul33DWordAdd(int i10, long j10, int[] iArr, int i11) {
        long j11 = ((long) i10) & f88459M;
        long j12 = j10 & f88459M;
        long j13 = (j11 * j12) + (((long) iArr[i11]) & f88459M);
        iArr[i11] = (int) j13;
        long j14 = j10 >>> 32;
        long j15 = (j11 * j14) + j12;
        int i12 = i11 + 1;
        long j16 = (j13 >>> 32) + j15 + (((long) iArr[i12]) & f88459M);
        iArr[i12] = (int) j16;
        int i13 = i11 + 2;
        long j17 = (j16 >>> 32) + j14 + (((long) iArr[i13]) & f88459M);
        iArr[i13] = (int) j17;
        long j18 = j17 >>> 32;
        int i14 = i11 + 3;
        long j19 = j18 + (((long) iArr[i14]) & f88459M);
        iArr[i14] = (int) j19;
        if ((j19 >>> 32) == 0) {
            return 0;
        }
        return Nat.incAt(5, iArr, i11, 4);
    }

    public static int mul33WordAdd(int i10, int i11, int[] iArr, int i12) {
        long j10 = ((long) i10) & f88459M;
        long j11 = ((long) i11) & f88459M;
        long j12 = (j10 * j11) + (((long) iArr[i12]) & f88459M);
        iArr[i12] = (int) j12;
        int i13 = i12 + 1;
        long j13 = (j12 >>> 32) + j11 + (((long) iArr[i13]) & f88459M);
        iArr[i13] = (int) j13;
        long j14 = j13 >>> 32;
        int i14 = i12 + 2;
        long j15 = j14 + (((long) iArr[i14]) & f88459M);
        iArr[i14] = (int) j15;
        if ((j15 >>> 32) == 0) {
            return 0;
        }
        return Nat.incAt(5, iArr, i12, 3);
    }

    public static int mulAddTo(int[] iArr, int i10, int[] iArr2, int i11, int[] iArr3, int i12) {
        long j10 = ((long) iArr2[i11]) & f88459M;
        long j11 = ((long) iArr2[i11 + 1]) & f88459M;
        long j12 = ((long) iArr2[i11 + 2]) & f88459M;
        long j13 = ((long) iArr2[i11 + 3]) & f88459M;
        long j14 = ((long) iArr2[i11 + 4]) & f88459M;
        int i13 = 0;
        long j15 = 0;
        int i14 = i12;
        while (i13 < 5) {
            long j16 = ((long) iArr[i10 + i13]) & f88459M;
            long j17 = j10;
            long j18 = (j16 * j10) + (((long) iArr3[i14]) & f88459M);
            iArr3[i14] = (int) j18;
            int i15 = i14 + 1;
            long j19 = (j18 >>> 32) + (j16 * j11) + (((long) iArr3[i15]) & f88459M);
            iArr3[i15] = (int) j19;
            long j20 = j16 * j12;
            int i16 = i14 + 2;
            long j21 = (j19 >>> 32) + j20 + (((long) iArr3[i16]) & f88459M);
            iArr3[i16] = (int) j21;
            long j22 = j16 * j13;
            int i17 = i14 + 3;
            long j23 = (j21 >>> 32) + j22 + (((long) iArr3[i17]) & f88459M);
            iArr3[i17] = (int) j23;
            long j24 = j16 * j14;
            int i18 = i14 + 4;
            long j25 = (j23 >>> 32) + j24 + (((long) iArr3[i18]) & f88459M);
            iArr3[i18] = (int) j25;
            int i19 = i14 + 5;
            long j26 = j15 + (j25 >>> 32) + (((long) iArr3[i19]) & f88459M);
            iArr3[i19] = (int) j26;
            j15 = j26 >>> 32;
            i13++;
            i14 = i15;
            j10 = j17;
        }
        return (int) j15;
    }

    public static int mulWord(int i10, int[] iArr, int[] iArr2, int i11) {
        long j10 = ((long) i10) & f88459M;
        long j11 = 0;
        int i12 = 0;
        do {
            long j12 = j11 + ((((long) iArr[i12]) & f88459M) * j10);
            iArr2[i11 + i12] = (int) j12;
            j11 = j12 >>> 32;
            i12++;
        } while (i12 < 5);
        return (int) j11;
    }

    public static int mulWordAddExt(int i10, int[] iArr, int i11, int[] iArr2, int i12) {
        long j10 = ((long) i10) & f88459M;
        long j11 = ((((long) iArr[i11]) & f88459M) * j10) + (((long) iArr2[i12]) & f88459M);
        iArr2[i12] = (int) j11;
        int i13 = i12 + 1;
        long j12 = (j11 >>> 32) + ((((long) iArr[i11 + 1]) & f88459M) * j10) + (((long) iArr2[i13]) & f88459M);
        iArr2[i13] = (int) j12;
        int i14 = i12 + 2;
        long j13 = (j12 >>> 32) + ((((long) iArr[i11 + 2]) & f88459M) * j10) + (((long) iArr2[i14]) & f88459M);
        iArr2[i14] = (int) j13;
        int i15 = i12 + 3;
        long j14 = (j13 >>> 32) + ((((long) iArr[i11 + 3]) & f88459M) * j10) + (((long) iArr2[i15]) & f88459M);
        iArr2[i15] = (int) j14;
        int i16 = i12 + 4;
        long j15 = (j14 >>> 32) + (j10 * (((long) iArr[i11 + 4]) & f88459M)) + (((long) iArr2[i16]) & f88459M);
        iArr2[i16] = (int) j15;
        return (int) (j15 >>> 32);
    }

    public static int mulWordDwordAdd(int i10, long j10, int[] iArr, int i11) {
        long j11 = ((long) i10) & f88459M;
        long j12 = ((j10 & f88459M) * j11) + (((long) iArr[i11]) & f88459M);
        iArr[i11] = (int) j12;
        long j13 = j11 * (j10 >>> 32);
        int i12 = i11 + 1;
        long j14 = (j12 >>> 32) + j13 + (((long) iArr[i12]) & f88459M);
        iArr[i12] = (int) j14;
        int i13 = i11 + 2;
        long j15 = (j14 >>> 32) + (((long) iArr[i13]) & f88459M);
        iArr[i13] = (int) j15;
        if ((j15 >>> 32) == 0) {
            return 0;
        }
        return Nat.incAt(5, iArr, i11, 3);
    }

    public static int mulWordsAdd(int i10, int i11, int[] iArr, int i12) {
        long j10 = ((((long) i11) & f88459M) * (((long) i10) & f88459M)) + (((long) iArr[i12]) & f88459M);
        iArr[i12] = (int) j10;
        int i13 = i12 + 1;
        long j11 = (j10 >>> 32) + (f88459M & ((long) iArr[i13]));
        iArr[i13] = (int) j11;
        if ((j11 >>> 32) == 0) {
            return 0;
        }
        return Nat.incAt(5, iArr, i12, 2);
    }

    public static void square(int[] iArr, int i10, int[] iArr2, int i11) {
        long j10 = ((long) iArr[i10]) & f88459M;
        int i12 = 0;
        int i13 = 10;
        int i14 = 4;
        while (true) {
            int i15 = i14 - 1;
            long j11 = ((long) iArr[i10 + i14]) & f88459M;
            long j12 = j11 * j11;
            iArr2[i11 + (i13 - 1)] = (i12 << 31) | ((int) (j12 >>> 33));
            i13 -= 2;
            iArr2[i11 + i13] = (int) (j12 >>> 1);
            i12 = (int) j12;
            if (i15 <= 0) {
                long j13 = j10 * j10;
                long j14 = (j13 >>> 33) | (((long) (i12 << 31)) & f88459M);
                iArr2[i11] = (int) j13;
                int i16 = ((int) (j13 >>> 32)) & 1;
                long j15 = ((long) iArr[i10 + 1]) & f88459M;
                int i17 = i11 + 2;
                long j16 = ((long) iArr2[i17]) & f88459M;
                long j17 = j14 + (j15 * j10);
                int i18 = (int) j17;
                iArr2[i11 + 1] = (i18 << 1) | i16;
                int i19 = i18 >>> 31;
                long j18 = j16 + (j17 >>> 32);
                long j19 = ((long) iArr[i10 + 2]) & f88459M;
                int i20 = i11 + 3;
                long j20 = ((long) iArr2[i20]) & f88459M;
                int i21 = i11 + 4;
                long j21 = ((long) iArr2[i21]) & f88459M;
                long j22 = j18 + (j19 * j10);
                int i22 = (int) j22;
                iArr2[i17] = (i22 << 1) | i19;
                long j23 = j20 + (j22 >>> 32) + (j19 * j15);
                long j24 = j21 + (j23 >>> 32);
                long j25 = j23 & f88459M;
                long j26 = ((long) iArr[i10 + 3]) & f88459M;
                int i23 = i11 + 5;
                long j27 = (((long) iArr2[i23]) & f88459M) + (j24 >>> 32);
                long j28 = j24 & f88459M;
                int i24 = i11 + 6;
                long j29 = (((long) iArr2[i24]) & f88459M) + (j27 >>> 32);
                long j30 = j27 & f88459M;
                long j31 = j25 + (j26 * j10);
                int i25 = (int) j31;
                iArr2[i20] = (i25 << 1) | (i22 >>> 31);
                int i26 = i25 >>> 31;
                long j32 = j28 + (j31 >>> 32) + (j26 * j15);
                long j33 = j30 + (j32 >>> 32) + (j26 * j19);
                long j34 = j32 & f88459M;
                long j35 = j29 + (j33 >>> 32);
                long j36 = j33 & f88459M;
                long j37 = ((long) iArr[i10 + 4]) & f88459M;
                int i27 = i11 + 7;
                long j38 = (((long) iArr2[i27]) & f88459M) + (j35 >>> 32);
                long j39 = j35 & f88459M;
                int i28 = i11 + 8;
                long j40 = (((long) iArr2[i28]) & f88459M) + (j38 >>> 32);
                long j41 = j38 & f88459M;
                long j42 = j34 + (j10 * j37);
                int i29 = (int) j42;
                iArr2[i21] = (i29 << 1) | i26;
                long j43 = j36 + (j42 >>> 32) + (j15 * j37);
                long j44 = j39 + (j43 >>> 32) + (j37 * j19);
                long j45 = j41 + (j44 >>> 32) + (j37 * j26);
                long j46 = j40 + (j45 >>> 32);
                int i30 = (int) j43;
                iArr2[i23] = (i29 >>> 31) | (i30 << 1);
                int i31 = (int) j44;
                iArr2[i24] = (i30 >>> 31) | (i31 << 1);
                int i32 = (int) j45;
                iArr2[i27] = (i32 << 1) | (i31 >>> 31);
                int i33 = (int) j46;
                iArr2[i28] = (i32 >>> 31) | (i33 << 1);
                int i34 = i33 >>> 31;
                int i35 = i11 + 9;
                iArr2[i35] = i34 | ((iArr2[i35] + ((int) (j46 >>> 32))) << 1);
                return;
            }
            i14 = i15;
        }
    }

    public static int sub(int[] iArr, int i10, int[] iArr2, int i11, int[] iArr3, int i12) {
        long j10 = (((long) iArr[i10]) & f88459M) - (((long) iArr2[i11]) & f88459M);
        iArr3[i12] = (int) j10;
        long j11 = (j10 >> 32) + ((((long) iArr[i10 + 1]) & f88459M) - (((long) iArr2[i11 + 1]) & f88459M));
        iArr3[i12 + 1] = (int) j11;
        long j12 = (j11 >> 32) + ((((long) iArr[i10 + 2]) & f88459M) - (((long) iArr2[i11 + 2]) & f88459M));
        iArr3[i12 + 2] = (int) j12;
        long j13 = (j12 >> 32) + ((((long) iArr[i10 + 3]) & f88459M) - (((long) iArr2[i11 + 3]) & f88459M));
        iArr3[i12 + 3] = (int) j13;
        long j14 = (j13 >> 32) + ((((long) iArr[i10 + 4]) & f88459M) - (((long) iArr2[i11 + 4]) & f88459M));
        iArr3[i12 + 4] = (int) j14;
        return (int) (j14 >> 32);
    }

    public static int subBothFrom(int[] iArr, int[] iArr2, int[] iArr3) {
        long j10 = ((((long) iArr3[0]) & f88459M) - (((long) iArr[0]) & f88459M)) - (((long) iArr2[0]) & f88459M);
        iArr3[0] = (int) j10;
        long j11 = (j10 >> 32) + (((((long) iArr3[1]) & f88459M) - (((long) iArr[1]) & f88459M)) - (((long) iArr2[1]) & f88459M));
        iArr3[1] = (int) j11;
        long j12 = (j11 >> 32) + (((((long) iArr3[2]) & f88459M) - (((long) iArr[2]) & f88459M)) - (((long) iArr2[2]) & f88459M));
        iArr3[2] = (int) j12;
        long j13 = (j12 >> 32) + (((((long) iArr3[3]) & f88459M) - (((long) iArr[3]) & f88459M)) - (((long) iArr2[3]) & f88459M));
        iArr3[3] = (int) j13;
        long j14 = (j13 >> 32) + (((((long) iArr3[4]) & f88459M) - (((long) iArr[4]) & f88459M)) - (((long) iArr2[4]) & f88459M));
        iArr3[4] = (int) j14;
        return (int) (j14 >> 32);
    }

    public static int subFrom(int[] iArr, int i10, int[] iArr2, int i11) {
        long j10 = (((long) iArr2[i11]) & f88459M) - (((long) iArr[i10]) & f88459M);
        iArr2[i11] = (int) j10;
        int i12 = i11 + 1;
        long j11 = (j10 >> 32) + ((((long) iArr2[i12]) & f88459M) - (((long) iArr[i10 + 1]) & f88459M));
        iArr2[i12] = (int) j11;
        int i13 = i11 + 2;
        long j12 = (j11 >> 32) + ((((long) iArr2[i13]) & f88459M) - (((long) iArr[i10 + 2]) & f88459M));
        iArr2[i13] = (int) j12;
        int i14 = i11 + 3;
        long j13 = (j12 >> 32) + ((((long) iArr2[i14]) & f88459M) - (((long) iArr[i10 + 3]) & f88459M));
        iArr2[i14] = (int) j13;
        int i15 = i11 + 4;
        long j14 = (j13 >> 32) + ((((long) iArr2[i15]) & f88459M) - (((long) iArr[i10 + 4]) & f88459M));
        iArr2[i15] = (int) j14;
        return (int) (j14 >> 32);
    }

    public static BigInteger toBigInteger(int[] iArr) {
        byte[] bArr = new byte[20];
        for (int i10 = 0; i10 < 5; i10++) {
            int i11 = iArr[i10];
            if (i11 != 0) {
                Pack.intToBigEndian(i11, bArr, (4 - i10) << 2);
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
    }

    public static boolean gte(int[] iArr, int[] iArr2) {
        for (int i10 = 4; i10 >= 0; i10--) {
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
    }

    public static int subFrom(int[] iArr, int[] iArr2) {
        long j10 = (((long) iArr2[0]) & f88459M) - (((long) iArr[0]) & f88459M);
        iArr2[0] = (int) j10;
        long j11 = (j10 >> 32) + ((((long) iArr2[1]) & f88459M) - (((long) iArr[1]) & f88459M));
        iArr2[1] = (int) j11;
        long j12 = (j11 >> 32) + ((((long) iArr2[2]) & f88459M) - (((long) iArr[2]) & f88459M));
        iArr2[2] = (int) j12;
        long j13 = (j12 >> 32) + ((((long) iArr2[3]) & f88459M) - (((long) iArr[3]) & f88459M));
        iArr2[3] = (int) j13;
        long j14 = (j13 >> 32) + ((((long) iArr2[4]) & f88459M) - (f88459M & ((long) iArr[4])));
        iArr2[4] = (int) j14;
        return (int) (j14 >> 32);
    }

    public static int addTo(int[] iArr, int[] iArr2) {
        long j10 = (((long) iArr[0]) & f88459M) + (((long) iArr2[0]) & f88459M);
        iArr2[0] = (int) j10;
        long j11 = (j10 >>> 32) + (((long) iArr[1]) & f88459M) + (((long) iArr2[1]) & f88459M);
        iArr2[1] = (int) j11;
        long j12 = (j11 >>> 32) + (((long) iArr[2]) & f88459M) + (((long) iArr2[2]) & f88459M);
        iArr2[2] = (int) j12;
        long j13 = (j12 >>> 32) + (((long) iArr[3]) & f88459M) + (((long) iArr2[3]) & f88459M);
        iArr2[3] = (int) j13;
        long j14 = (j13 >>> 32) + (((long) iArr[4]) & f88459M) + (f88459M & ((long) iArr2[4]));
        iArr2[4] = (int) j14;
        return (int) (j14 >>> 32);
    }

    public static int sub(int[] iArr, int[] iArr2, int[] iArr3) {
        long j10 = (((long) iArr[0]) & f88459M) - (((long) iArr2[0]) & f88459M);
        iArr3[0] = (int) j10;
        long j11 = (j10 >> 32) + ((((long) iArr[1]) & f88459M) - (((long) iArr2[1]) & f88459M));
        iArr3[1] = (int) j11;
        long j12 = (j11 >> 32) + ((((long) iArr[2]) & f88459M) - (((long) iArr2[2]) & f88459M));
        iArr3[2] = (int) j12;
        long j13 = (j12 >> 32) + ((((long) iArr[3]) & f88459M) - (((long) iArr2[3]) & f88459M));
        iArr3[3] = (int) j13;
        long j14 = (j13 >> 32) + ((((long) iArr[4]) & f88459M) - (((long) iArr2[4]) & f88459M));
        iArr3[4] = (int) j14;
        return (int) (j14 >> 32);
    }

    public static int mulAddTo(int[] iArr, int[] iArr2, int[] iArr3) {
        int i10 = 0;
        long j10 = iArr2[0];
        long j11 = f88459M;
        long j12 = j10 & f88459M;
        long j13 = ((long) iArr2[1]) & f88459M;
        long j14 = ((long) iArr2[2]) & f88459M;
        long j15 = ((long) iArr2[3]) & f88459M;
        long j16 = ((long) iArr2[4]) & f88459M;
        long j17 = 0;
        while (i10 < 5) {
            long j18 = j11;
            long j19 = ((long) iArr[i10]) & j18;
            int i11 = i10;
            long j20 = (j19 * j12) + (((long) iArr3[i10]) & j18);
            iArr3[i11] = (int) j20;
            int i12 = i11 + 1;
            long j21 = (j20 >>> 32) + (j19 * j13) + (((long) iArr3[i12]) & j18);
            iArr3[i12] = (int) j21;
            int i13 = i11 + 2;
            long j22 = (j21 >>> 32) + (j19 * j14) + (((long) iArr3[i13]) & j18);
            iArr3[i13] = (int) j22;
            int i14 = i11 + 3;
            long j23 = (j22 >>> 32) + (j19 * j15) + (((long) iArr3[i14]) & j18);
            iArr3[i14] = (int) j23;
            int i15 = i11 + 4;
            long j24 = (j23 >>> 32) + (j19 * j16) + (((long) iArr3[i15]) & j18);
            iArr3[i15] = (int) j24;
            int i16 = i11 + 5;
            long j25 = j17 + (j24 >>> 32) + (((long) iArr3[i16]) & j18);
            iArr3[i16] = (int) j25;
            j17 = j25 >>> 32;
            j11 = j18;
            j12 = j12;
            i10 = i12;
        }
        return (int) j17;
    }

    public static void mul(int[] iArr, int[] iArr2, int[] iArr3) {
        long j10 = ((long) iArr2[0]) & f88459M;
        long j11 = ((long) iArr2[1]) & f88459M;
        long j12 = ((long) iArr2[2]) & f88459M;
        long j13 = ((long) iArr2[3]) & f88459M;
        long j14 = ((long) iArr2[4]) & f88459M;
        long j15 = ((long) iArr[0]) & f88459M;
        int i10 = 1;
        long j16 = j15 * j10;
        iArr3[0] = (int) j16;
        char c10 = ' ';
        long j17 = (j16 >>> 32) + (j15 * j11);
        iArr3[1] = (int) j17;
        long j18 = (j17 >>> 32) + (j15 * j12);
        iArr3[2] = (int) j18;
        long j19 = (j18 >>> 32) + (j15 * j13);
        iArr3[3] = (int) j19;
        long j20 = (j19 >>> 32) + (j15 * j14);
        iArr3[4] = (int) j20;
        int i11 = 5;
        iArr3[5] = (int) (j20 >>> 32);
        while (true) {
            int i12 = i10;
            if (i12 >= i11) {
                return;
            }
            long j21 = ((long) iArr[i12]) & f88459M;
            long j22 = (j21 * j10) + (((long) iArr3[i12]) & f88459M);
            iArr3[i12] = (int) j22;
            i10 = i12 + 1;
            char c11 = c10;
            long j23 = (j22 >>> c10) + (j21 * j11) + (((long) iArr3[i10]) & f88459M);
            iArr3[i10] = (int) j23;
            int i13 = i12 + 2;
            long j24 = j14;
            long j25 = (j23 >>> c11) + (j21 * j12) + (((long) iArr3[i13]) & f88459M);
            iArr3[i13] = (int) j25;
            int i14 = i12 + 3;
            long j26 = (j25 >>> c11) + (j21 * j13) + (((long) iArr3[i14]) & f88459M);
            iArr3[i14] = (int) j26;
            int i15 = i12 + 4;
            long j27 = (j26 >>> c11) + (j21 * j24) + (((long) iArr3[i15]) & f88459M);
            iArr3[i15] = (int) j27;
            iArr3[i12 + 5] = (int) (j27 >>> c11);
            c10 = c11;
            j14 = j24;
            i11 = 5;
        }
    }

    public static void square(int[] iArr, int[] iArr2) {
        long j10 = ((long) iArr[0]) & f88459M;
        int i10 = 10;
        int i11 = 0;
        int i12 = 4;
        while (true) {
            int i13 = i12 - 1;
            long j11 = ((long) iArr[i12]) & f88459M;
            long j12 = j11 * j11;
            iArr2[i10 - 1] = (i11 << 31) | ((int) (j12 >>> 33));
            i10 -= 2;
            iArr2[i10] = (int) (j12 >>> 1);
            i11 = (int) j12;
            if (i13 <= 0) {
                long j13 = j10 * j10;
                long j14 = (j13 >>> 33) | (((long) (i11 << 31)) & f88459M);
                iArr2[0] = (int) j13;
                long j15 = ((long) iArr[1]) & f88459M;
                long j16 = ((long) iArr2[2]) & f88459M;
                long j17 = j14 + (j15 * j10);
                int i14 = (int) j17;
                iArr2[1] = (i14 << 1) | (((int) (j13 >>> 32)) & 1);
                long j18 = j16 + (j17 >>> 32);
                long j19 = ((long) iArr[2]) & f88459M;
                long j20 = ((long) iArr2[3]) & f88459M;
                long j21 = ((long) iArr2[4]) & f88459M;
                long j22 = j18 + (j19 * j10);
                int i15 = (int) j22;
                iArr2[2] = (i15 << 1) | (i14 >>> 31);
                long j23 = j20 + (j22 >>> 32) + (j19 * j15);
                long j24 = j21 + (j23 >>> 32);
                long j25 = j23 & f88459M;
                long j26 = ((long) iArr[3]) & f88459M;
                long j27 = (((long) iArr2[5]) & f88459M) + (j24 >>> 32);
                long j28 = j24 & f88459M;
                long j29 = (((long) iArr2[6]) & f88459M) + (j27 >>> 32);
                long j30 = j27 & f88459M;
                long j31 = j25 + (j26 * j10);
                int i16 = (int) j31;
                iArr2[3] = (i16 << 1) | (i15 >>> 31);
                int i17 = i16 >>> 31;
                long j32 = j28 + (j31 >>> 32) + (j26 * j15);
                long j33 = j30 + (j32 >>> 32) + (j26 * j19);
                long j34 = j32 & f88459M;
                long j35 = j29 + (j33 >>> 32);
                long j36 = j33 & f88459M;
                long j37 = ((long) iArr[4]) & f88459M;
                long j38 = (((long) iArr2[7]) & f88459M) + (j35 >>> 32);
                long j39 = j35 & f88459M;
                long j40 = (((long) iArr2[8]) & f88459M) + (j38 >>> 32);
                long j41 = j38 & f88459M;
                long j42 = j34 + (j10 * j37);
                int i18 = (int) j42;
                iArr2[4] = i17 | (i18 << 1);
                int i19 = i18 >>> 31;
                long j43 = j36 + (j42 >>> 32) + (j37 * j15);
                long j44 = j39 + (j43 >>> 32) + (j37 * j19);
                long j45 = j41 + (j44 >>> 32) + (j37 * j26);
                long j46 = j40 + (j45 >>> 32);
                int i20 = (int) j43;
                iArr2[5] = i19 | (i20 << 1);
                int i21 = i20 >>> 31;
                int i22 = (int) j44;
                iArr2[6] = i21 | (i22 << 1);
                int i23 = i22 >>> 31;
                int i24 = (int) j45;
                iArr2[7] = i23 | (i24 << 1);
                int i25 = i24 >>> 31;
                int i26 = (int) j46;
                iArr2[8] = i25 | (i26 << 1);
                iArr2[9] = (i26 >>> 31) | ((iArr2[9] + ((int) (j46 >>> 32))) << 1);
                return;
            }
            i12 = i13;
        }
    }
}
