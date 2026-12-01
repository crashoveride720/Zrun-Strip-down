package org.bouncycastle.math.raw;

import java.math.BigInteger;
import org.bouncycastle.util.Pack;
import p614rp.C18246q0;

/* JADX INFO: loaded from: classes5.dex */
public abstract class Nat128 {

    /* JADX INFO: renamed from: M */
    private static final long f88458M = 4294967295L;

    public static int add(int[] iArr, int[] iArr2, int[] iArr3) {
        long j10 = (((long) iArr[0]) & f88458M) + (((long) iArr2[0]) & f88458M);
        iArr3[0] = (int) j10;
        long j11 = (j10 >>> 32) + (((long) iArr[1]) & f88458M) + (((long) iArr2[1]) & f88458M);
        iArr3[1] = (int) j11;
        long j12 = (j11 >>> 32) + (((long) iArr[2]) & f88458M) + (((long) iArr2[2]) & f88458M);
        iArr3[2] = (int) j12;
        long j13 = (j12 >>> 32) + (((long) iArr[3]) & f88458M) + (((long) iArr2[3]) & f88458M);
        iArr3[3] = (int) j13;
        return (int) (j13 >>> 32);
    }

    public static int addBothTo(int[] iArr, int[] iArr2, int[] iArr3) {
        long j10 = (((long) iArr[0]) & f88458M) + (((long) iArr2[0]) & f88458M) + (((long) iArr3[0]) & f88458M);
        iArr3[0] = (int) j10;
        long j11 = (j10 >>> 32) + (((long) iArr[1]) & f88458M) + (((long) iArr2[1]) & f88458M) + (((long) iArr3[1]) & f88458M);
        iArr3[1] = (int) j11;
        long j12 = (j11 >>> 32) + (((long) iArr[2]) & f88458M) + (((long) iArr2[2]) & f88458M) + (((long) iArr3[2]) & f88458M);
        iArr3[2] = (int) j12;
        long j13 = (j12 >>> 32) + (((long) iArr[3]) & f88458M) + (((long) iArr2[3]) & f88458M) + (((long) iArr3[3]) & f88458M);
        iArr3[3] = (int) j13;
        return (int) (j13 >>> 32);
    }

    public static int addTo(int[] iArr, int i10, int[] iArr2, int i11, int i12) {
        long j10 = (((long) i12) & f88458M) + (((long) iArr[i10]) & f88458M) + (((long) iArr2[i11]) & f88458M);
        iArr2[i11] = (int) j10;
        int i13 = i11 + 1;
        long j11 = (j10 >>> 32) + (((long) iArr[i10 + 1]) & f88458M) + (((long) iArr2[i13]) & f88458M);
        iArr2[i13] = (int) j11;
        int i14 = i11 + 2;
        long j12 = (j11 >>> 32) + (((long) iArr[i10 + 2]) & f88458M) + (((long) iArr2[i14]) & f88458M);
        iArr2[i14] = (int) j12;
        int i15 = i11 + 3;
        long j13 = (j12 >>> 32) + (((long) iArr[i10 + 3]) & f88458M) + (f88458M & ((long) iArr2[i15]));
        iArr2[i15] = (int) j13;
        return (int) (j13 >>> 32);
    }

    public static int addToEachOther(int[] iArr, int i10, int[] iArr2, int i11) {
        long j10 = (((long) iArr[i10]) & f88458M) + (((long) iArr2[i11]) & f88458M);
        int i12 = (int) j10;
        iArr[i10] = i12;
        iArr2[i11] = i12;
        int i13 = i10 + 1;
        int i14 = i11 + 1;
        long j11 = (j10 >>> 32) + (((long) iArr[i13]) & f88458M) + (((long) iArr2[i14]) & f88458M);
        int i15 = (int) j11;
        iArr[i13] = i15;
        iArr2[i14] = i15;
        int i16 = i10 + 2;
        int i17 = i11 + 2;
        long j12 = (j11 >>> 32) + (((long) iArr[i16]) & f88458M) + (((long) iArr2[i17]) & f88458M);
        int i18 = (int) j12;
        iArr[i16] = i18;
        iArr2[i17] = i18;
        int i19 = i10 + 3;
        int i20 = i11 + 3;
        long j13 = (j12 >>> 32) + (((long) iArr[i19]) & f88458M) + (f88458M & ((long) iArr2[i20]));
        int i21 = (int) j13;
        iArr[i19] = i21;
        iArr2[i20] = i21;
        return (int) (j13 >>> 32);
    }

    public static void copy(int[] iArr, int i10, int[] iArr2, int i11) {
        iArr2[i11] = iArr[i10];
        iArr2[i11 + 1] = iArr[i10 + 1];
        iArr2[i11 + 2] = iArr[i10 + 2];
        iArr2[i11 + 3] = iArr[i10 + 3];
    }

    public static void copy64(long[] jArr, int i10, long[] jArr2, int i11) {
        jArr2[i11] = jArr[i10];
        jArr2[i11 + 1] = jArr[i10 + 1];
    }

    public static int[] create() {
        return new int[4];
    }

    public static long[] create64() {
        return new long[2];
    }

    public static int[] createExt() {
        return new int[8];
    }

    public static long[] createExt64() {
        return new long[4];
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
    public static boolean m84792eq(int[] iArr, int[] iArr2) {
        for (int i10 = 3; i10 >= 0; i10--) {
            if (iArr[i10] != iArr2[i10]) {
                return false;
            }
        }
        return true;
    }

    public static boolean eq64(long[] jArr, long[] jArr2) {
        for (int i10 = 1; i10 >= 0; i10--) {
            if (jArr[i10] != jArr2[i10]) {
                return false;
            }
        }
        return true;
    }

    public static int[] fromBigInteger(BigInteger bigInteger) {
        if (bigInteger.signum() < 0 || bigInteger.bitLength() > 128) {
            C18246q0.m88765a();
            return null;
        }
        int[] iArrCreate = create();
        for (int i10 = 0; i10 < 4; i10++) {
            iArrCreate[i10] = bigInteger.intValue();
            bigInteger = bigInteger.shiftRight(32);
        }
        return iArrCreate;
    }

    public static long[] fromBigInteger64(BigInteger bigInteger) {
        if (bigInteger.signum() < 0 || bigInteger.bitLength() > 128) {
            C18246q0.m88765a();
            return null;
        }
        long[] jArrCreate64 = create64();
        for (int i10 = 0; i10 < 2; i10++) {
            jArrCreate64[i10] = bigInteger.longValue();
            bigInteger = bigInteger.shiftRight(64);
        }
        return jArrCreate64;
    }

    public static int getBit(int[] iArr, int i10) {
        int i11;
        if (i10 == 0) {
            i11 = iArr[0];
        } else {
            int i12 = i10 >> 5;
            if (i12 < 0 || i12 >= 4) {
                return 0;
            }
            i11 = iArr[i12] >>> (i10 & 31);
        }
        return i11 & 1;
    }

    public static boolean gte(int[] iArr, int i10, int[] iArr2, int i11) {
        for (int i12 = 3; i12 >= 0; i12--) {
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
        for (int i10 = 1; i10 < 4; i10++) {
            if (iArr[i10] != 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean isOne64(long[] jArr) {
        return jArr[0] == 1 && jArr[1] == 0;
    }

    public static boolean isZero(int[] iArr) {
        for (int i10 = 0; i10 < 4; i10++) {
            if (iArr[i10] != 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean isZero64(long[] jArr) {
        for (int i10 = 0; i10 < 2; i10++) {
            if (jArr[i10] != 0) {
                return false;
            }
        }
        return true;
    }

    public static void mul(int[] iArr, int i10, int[] iArr2, int i11, int[] iArr3, int i12) {
        long j10 = ((long) iArr2[i11]) & f88458M;
        long j11 = ((long) iArr2[i11 + 1]) & f88458M;
        long j12 = ((long) iArr2[i11 + 2]) & f88458M;
        long j13 = ((long) iArr2[i11 + 3]) & f88458M;
        long j14 = ((long) iArr[i10]) & f88458M;
        long j15 = j14 * j10;
        iArr3[i12] = (int) j15;
        char c10 = ' ';
        long j16 = (j15 >>> 32) + (j14 * j11);
        iArr3[i12 + 1] = (int) j16;
        long j17 = (j16 >>> 32) + (j14 * j12);
        iArr3[i12 + 2] = (int) j17;
        long j18 = (j17 >>> 32) + (j14 * j13);
        iArr3[i12 + 3] = (int) j18;
        iArr3[i12 + 4] = (int) (j18 >>> 32);
        int i13 = 1;
        int i14 = i12;
        while (i13 < 4) {
            int i15 = i14 + 1;
            long j19 = ((long) iArr[i10 + i13]) & f88458M;
            char c11 = c10;
            long j20 = (j19 * j10) + (((long) iArr3[i15]) & f88458M);
            iArr3[i15] = (int) j20;
            int i16 = i14 + 2;
            long j21 = j10;
            long j22 = (j20 >>> c11) + (j19 * j11) + (((long) iArr3[i16]) & f88458M);
            iArr3[i16] = (int) j22;
            int i17 = i14 + 3;
            long j23 = (j22 >>> c11) + (j19 * j12) + (((long) iArr3[i17]) & f88458M);
            iArr3[i17] = (int) j23;
            int i18 = i14 + 4;
            long j24 = (j23 >>> c11) + (j19 * j13) + (((long) iArr3[i18]) & f88458M);
            iArr3[i18] = (int) j24;
            iArr3[i14 + 5] = (int) (j24 >>> c11);
            i13++;
            c10 = c11;
            i14 = i15;
            j10 = j21;
        }
    }

    public static long mul33Add(int i10, int[] iArr, int i11, int[] iArr2, int i12, int[] iArr3, int i13) {
        long j10 = ((long) i10) & f88458M;
        long j11 = ((long) iArr[i11]) & f88458M;
        long j12 = (j10 * j11) + (((long) iArr2[i12]) & f88458M);
        iArr3[i13] = (int) j12;
        long j13 = ((long) iArr[i11 + 1]) & f88458M;
        long j14 = (j12 >>> 32) + (j10 * j13) + j11 + (((long) iArr2[i12 + 1]) & f88458M);
        iArr3[i13 + 1] = (int) j14;
        long j15 = j14 >>> 32;
        long j16 = ((long) iArr[i11 + 2]) & f88458M;
        long j17 = j15 + (j10 * j16) + j13 + (((long) iArr2[i12 + 2]) & f88458M);
        iArr3[i13 + 2] = (int) j17;
        long j18 = ((long) iArr[i11 + 3]) & f88458M;
        long j19 = (j17 >>> 32) + (j10 * j18) + j16 + (f88458M & ((long) iArr2[i12 + 3]));
        iArr3[i13 + 3] = (int) j19;
        return (j19 >>> 32) + j18;
    }

    public static int mul33DWordAdd(int i10, long j10, int[] iArr, int i11) {
        long j11 = ((long) i10) & f88458M;
        long j12 = j10 & f88458M;
        long j13 = (j11 * j12) + (((long) iArr[i11]) & f88458M);
        iArr[i11] = (int) j13;
        long j14 = j10 >>> 32;
        long j15 = (j11 * j14) + j12;
        int i12 = i11 + 1;
        long j16 = (j13 >>> 32) + j15 + (((long) iArr[i12]) & f88458M);
        iArr[i12] = (int) j16;
        int i13 = i11 + 2;
        long j17 = (j16 >>> 32) + j14 + (((long) iArr[i13]) & f88458M);
        iArr[i13] = (int) j17;
        int i14 = i11 + 3;
        long j18 = (j17 >>> 32) + (((long) iArr[i14]) & f88458M);
        iArr[i14] = (int) j18;
        return (int) (j18 >>> 32);
    }

    public static int mul33WordAdd(int i10, int i11, int[] iArr, int i12) {
        long j10 = ((long) i10) & f88458M;
        long j11 = ((long) i11) & f88458M;
        long j12 = (j10 * j11) + (((long) iArr[i12]) & f88458M);
        iArr[i12] = (int) j12;
        int i13 = i12 + 1;
        long j13 = (j12 >>> 32) + j11 + (((long) iArr[i13]) & f88458M);
        iArr[i13] = (int) j13;
        long j14 = j13 >>> 32;
        int i14 = i12 + 2;
        long j15 = j14 + (((long) iArr[i14]) & f88458M);
        iArr[i14] = (int) j15;
        if ((j15 >>> 32) == 0) {
            return 0;
        }
        return Nat.incAt(4, iArr, i12, 3);
    }

    public static int mulAddTo(int[] iArr, int i10, int[] iArr2, int i11, int[] iArr3, int i12) {
        long j10 = iArr2[i11];
        long j11 = f88458M;
        long j12 = j10 & f88458M;
        long j13 = ((long) iArr2[i11 + 1]) & f88458M;
        long j14 = ((long) iArr2[i11 + 2]) & f88458M;
        long j15 = ((long) iArr2[i11 + 3]) & f88458M;
        int i13 = 0;
        long j16 = 0;
        while (true) {
            int i14 = i12;
            if (i13 >= 4) {
                return (int) j16;
            }
            long j17 = j11;
            long j18 = ((long) iArr[i10 + i13]) & j17;
            long j19 = (j18 * j12) + (((long) iArr3[i14]) & j17);
            long j20 = j12;
            iArr3[i14] = (int) j19;
            int i15 = i14 + 1;
            i12 = i15;
            long j21 = (j19 >>> 32) + (j18 * j13) + (((long) iArr3[i15]) & j17);
            iArr3[i12] = (int) j21;
            int i16 = i14 + 2;
            long j22 = (j21 >>> 32) + (j18 * j14) + (((long) iArr3[i16]) & j17);
            iArr3[i16] = (int) j22;
            int i17 = i14 + 3;
            long j23 = (j22 >>> 32) + (j18 * j15) + (((long) iArr3[i17]) & j17);
            iArr3[i17] = (int) j23;
            int i18 = i14 + 4;
            long j24 = j16 + (j23 >>> 32) + (((long) iArr3[i18]) & j17);
            iArr3[i18] = (int) j24;
            j16 = j24 >>> 32;
            i13++;
            j11 = j17;
            j12 = j20;
        }
    }

    public static int mulWord(int i10, int[] iArr, int[] iArr2, int i11) {
        long j10 = ((long) i10) & f88458M;
        long j11 = 0;
        int i12 = 0;
        do {
            long j12 = j11 + ((((long) iArr[i12]) & f88458M) * j10);
            iArr2[i11 + i12] = (int) j12;
            j11 = j12 >>> 32;
            i12++;
        } while (i12 < 4);
        return (int) j11;
    }

    public static int mulWordAddExt(int i10, int[] iArr, int i11, int[] iArr2, int i12) {
        long j10 = ((long) i10) & f88458M;
        long j11 = ((((long) iArr[i11]) & f88458M) * j10) + (((long) iArr2[i12]) & f88458M);
        iArr2[i12] = (int) j11;
        int i13 = i12 + 1;
        long j12 = (j11 >>> 32) + ((((long) iArr[i11 + 1]) & f88458M) * j10) + (((long) iArr2[i13]) & f88458M);
        iArr2[i13] = (int) j12;
        int i14 = i12 + 2;
        long j13 = (j12 >>> 32) + ((((long) iArr[i11 + 2]) & f88458M) * j10) + (((long) iArr2[i14]) & f88458M);
        iArr2[i14] = (int) j13;
        int i15 = i12 + 3;
        long j14 = (j13 >>> 32) + (j10 * (((long) iArr[i11 + 3]) & f88458M)) + (((long) iArr2[i15]) & f88458M);
        iArr2[i15] = (int) j14;
        return (int) (j14 >>> 32);
    }

    public static int mulWordDwordAdd(int i10, long j10, int[] iArr, int i11) {
        long j11 = ((long) i10) & f88458M;
        long j12 = ((j10 & f88458M) * j11) + (((long) iArr[i11]) & f88458M);
        iArr[i11] = (int) j12;
        long j13 = j11 * (j10 >>> 32);
        int i12 = i11 + 1;
        long j14 = (j12 >>> 32) + j13 + (((long) iArr[i12]) & f88458M);
        iArr[i12] = (int) j14;
        int i13 = i11 + 2;
        long j15 = (j14 >>> 32) + (((long) iArr[i13]) & f88458M);
        iArr[i13] = (int) j15;
        if ((j15 >>> 32) == 0) {
            return 0;
        }
        return Nat.incAt(4, iArr, i11, 3);
    }

    public static int mulWordsAdd(int i10, int i11, int[] iArr, int i12) {
        long j10 = ((((long) i11) & f88458M) * (((long) i10) & f88458M)) + (((long) iArr[i12]) & f88458M);
        iArr[i12] = (int) j10;
        int i13 = i12 + 1;
        long j11 = (j10 >>> 32) + (f88458M & ((long) iArr[i13]));
        iArr[i13] = (int) j11;
        if ((j11 >>> 32) == 0) {
            return 0;
        }
        return Nat.incAt(4, iArr, i12, 2);
    }

    public static void square(int[] iArr, int i10, int[] iArr2, int i11) {
        long j10 = ((long) iArr[i10]) & f88458M;
        int i12 = 0;
        int i13 = 8;
        int i14 = 3;
        while (true) {
            int i15 = i14 - 1;
            long j11 = ((long) iArr[i10 + i14]) & f88458M;
            long j12 = j11 * j11;
            iArr2[i11 + (i13 - 1)] = (i12 << 31) | ((int) (j12 >>> 33));
            i13 -= 2;
            iArr2[i11 + i13] = (int) (j12 >>> 1);
            i12 = (int) j12;
            if (i15 <= 0) {
                long j13 = j10 * j10;
                long j14 = (j13 >>> 33) | (((long) (i12 << 31)) & f88458M);
                iArr2[i11] = (int) j13;
                int i16 = ((int) (j13 >>> 32)) & 1;
                long j15 = ((long) iArr[i10 + 1]) & f88458M;
                int i17 = i11 + 2;
                long j16 = ((long) iArr2[i17]) & f88458M;
                long j17 = j14 + (j15 * j10);
                int i18 = (int) j17;
                iArr2[i11 + 1] = (i18 << 1) | i16;
                int i19 = i18 >>> 31;
                long j18 = j16 + (j17 >>> 32);
                long j19 = ((long) iArr[i10 + 2]) & f88458M;
                int i20 = i11 + 3;
                long j20 = ((long) iArr2[i20]) & f88458M;
                int i21 = i11 + 4;
                long j21 = ((long) iArr2[i21]) & f88458M;
                long j22 = j18 + (j19 * j10);
                int i22 = (int) j22;
                iArr2[i17] = (i22 << 1) | i19;
                long j23 = j20 + (j22 >>> 32) + (j19 * j15);
                long j24 = j21 + (j23 >>> 32);
                long j25 = j23 & f88458M;
                long j26 = ((long) iArr[i10 + 3]) & f88458M;
                int i23 = i11 + 5;
                long j27 = (((long) iArr2[i23]) & f88458M) + (j24 >>> 32);
                long j28 = j24 & f88458M;
                int i24 = i11 + 6;
                long j29 = (((long) iArr2[i24]) & f88458M) + (j27 >>> 32);
                long j30 = j27 & f88458M;
                long j31 = j25 + (j10 * j26);
                int i25 = (int) j31;
                iArr2[i20] = (i25 << 1) | (i22 >>> 31);
                long j32 = j28 + (j31 >>> 32) + (j15 * j26);
                long j33 = j30 + (j32 >>> 32) + (j26 * j19);
                long j34 = j29 + (j33 >>> 32);
                int i26 = (int) j32;
                iArr2[i21] = (i25 >>> 31) | (i26 << 1);
                int i27 = (int) j33;
                iArr2[i23] = (i26 >>> 31) | (i27 << 1);
                int i28 = i27 >>> 31;
                int i29 = (int) j34;
                iArr2[i24] = i28 | (i29 << 1);
                int i30 = i29 >>> 31;
                int i31 = i11 + 7;
                iArr2[i31] = i30 | ((iArr2[i31] + ((int) (j34 >>> 32))) << 1);
                return;
            }
            i14 = i15;
        }
    }

    public static int sub(int[] iArr, int i10, int[] iArr2, int i11, int[] iArr3, int i12) {
        long j10 = (((long) iArr[i10]) & f88458M) - (((long) iArr2[i11]) & f88458M);
        iArr3[i12] = (int) j10;
        long j11 = (j10 >> 32) + ((((long) iArr[i10 + 1]) & f88458M) - (((long) iArr2[i11 + 1]) & f88458M));
        iArr3[i12 + 1] = (int) j11;
        long j12 = (j11 >> 32) + ((((long) iArr[i10 + 2]) & f88458M) - (((long) iArr2[i11 + 2]) & f88458M));
        iArr3[i12 + 2] = (int) j12;
        long j13 = (j12 >> 32) + ((((long) iArr[i10 + 3]) & f88458M) - (((long) iArr2[i11 + 3]) & f88458M));
        iArr3[i12 + 3] = (int) j13;
        return (int) (j13 >> 32);
    }

    public static int subBothFrom(int[] iArr, int[] iArr2, int[] iArr3) {
        long j10 = ((((long) iArr3[0]) & f88458M) - (((long) iArr[0]) & f88458M)) - (((long) iArr2[0]) & f88458M);
        iArr3[0] = (int) j10;
        long j11 = (j10 >> 32) + (((((long) iArr3[1]) & f88458M) - (((long) iArr[1]) & f88458M)) - (((long) iArr2[1]) & f88458M));
        iArr3[1] = (int) j11;
        long j12 = (j11 >> 32) + (((((long) iArr3[2]) & f88458M) - (((long) iArr[2]) & f88458M)) - (((long) iArr2[2]) & f88458M));
        iArr3[2] = (int) j12;
        long j13 = (j12 >> 32) + (((((long) iArr3[3]) & f88458M) - (((long) iArr[3]) & f88458M)) - (((long) iArr2[3]) & f88458M));
        iArr3[3] = (int) j13;
        return (int) (j13 >> 32);
    }

    public static int subFrom(int[] iArr, int i10, int[] iArr2, int i11) {
        long j10 = (((long) iArr2[i11]) & f88458M) - (((long) iArr[i10]) & f88458M);
        iArr2[i11] = (int) j10;
        int i12 = i11 + 1;
        long j11 = (j10 >> 32) + ((((long) iArr2[i12]) & f88458M) - (((long) iArr[i10 + 1]) & f88458M));
        iArr2[i12] = (int) j11;
        int i13 = i11 + 2;
        long j12 = (j11 >> 32) + ((((long) iArr2[i13]) & f88458M) - (((long) iArr[i10 + 2]) & f88458M));
        iArr2[i13] = (int) j12;
        int i14 = i11 + 3;
        long j13 = (j12 >> 32) + ((((long) iArr2[i14]) & f88458M) - (((long) iArr[i10 + 3]) & f88458M));
        iArr2[i14] = (int) j13;
        return (int) (j13 >> 32);
    }

    public static BigInteger toBigInteger(int[] iArr) {
        byte[] bArr = new byte[16];
        for (int i10 = 0; i10 < 4; i10++) {
            int i11 = iArr[i10];
            if (i11 != 0) {
                Pack.intToBigEndian(i11, bArr, (3 - i10) << 2);
            }
        }
        return new BigInteger(1, bArr);
    }

    public static BigInteger toBigInteger64(long[] jArr) {
        byte[] bArr = new byte[16];
        for (int i10 = 0; i10 < 2; i10++) {
            long j10 = jArr[i10];
            if (j10 != 0) {
                Pack.longToBigEndian(j10, bArr, (1 - i10) << 3);
            }
        }
        return new BigInteger(1, bArr);
    }

    public static void zero(int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
        iArr[2] = 0;
        iArr[3] = 0;
    }

    public static void copy64(long[] jArr, long[] jArr2) {
        jArr2[0] = jArr[0];
        jArr2[1] = jArr[1];
    }

    public static boolean gte(int[] iArr, int[] iArr2) {
        for (int i10 = 3; i10 >= 0; i10--) {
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
    }

    public static int subFrom(int[] iArr, int[] iArr2) {
        long j10 = (((long) iArr2[0]) & f88458M) - (((long) iArr[0]) & f88458M);
        iArr2[0] = (int) j10;
        long j11 = (j10 >> 32) + ((((long) iArr2[1]) & f88458M) - (((long) iArr[1]) & f88458M));
        iArr2[1] = (int) j11;
        long j12 = (j11 >> 32) + ((((long) iArr2[2]) & f88458M) - (((long) iArr[2]) & f88458M));
        iArr2[2] = (int) j12;
        long j13 = (j12 >> 32) + ((((long) iArr2[3]) & f88458M) - (f88458M & ((long) iArr[3])));
        iArr2[3] = (int) j13;
        return (int) (j13 >> 32);
    }

    public static int addTo(int[] iArr, int[] iArr2) {
        long j10 = (((long) iArr[0]) & f88458M) + (((long) iArr2[0]) & f88458M);
        iArr2[0] = (int) j10;
        long j11 = (j10 >>> 32) + (((long) iArr[1]) & f88458M) + (((long) iArr2[1]) & f88458M);
        iArr2[1] = (int) j11;
        long j12 = (j11 >>> 32) + (((long) iArr[2]) & f88458M) + (((long) iArr2[2]) & f88458M);
        iArr2[2] = (int) j12;
        long j13 = (j12 >>> 32) + (((long) iArr[3]) & f88458M) + (f88458M & ((long) iArr2[3]));
        iArr2[3] = (int) j13;
        return (int) (j13 >>> 32);
    }

    public static int sub(int[] iArr, int[] iArr2, int[] iArr3) {
        long j10 = (((long) iArr[0]) & f88458M) - (((long) iArr2[0]) & f88458M);
        iArr3[0] = (int) j10;
        long j11 = (j10 >> 32) + ((((long) iArr[1]) & f88458M) - (((long) iArr2[1]) & f88458M));
        iArr3[1] = (int) j11;
        long j12 = (j11 >> 32) + ((((long) iArr[2]) & f88458M) - (((long) iArr2[2]) & f88458M));
        iArr3[2] = (int) j12;
        long j13 = (j12 >> 32) + ((((long) iArr[3]) & f88458M) - (((long) iArr2[3]) & f88458M));
        iArr3[3] = (int) j13;
        return (int) (j13 >> 32);
    }

    public static int mulAddTo(int[] iArr, int[] iArr2, int[] iArr3) {
        int i10 = 0;
        long j10 = iArr2[0];
        long j11 = f88458M;
        long j12 = j10 & f88458M;
        long j13 = ((long) iArr2[1]) & f88458M;
        long j14 = ((long) iArr2[2]) & f88458M;
        long j15 = ((long) iArr2[3]) & f88458M;
        long j16 = 0;
        while (i10 < 4) {
            long j17 = ((long) iArr[i10]) & j11;
            long j18 = j11;
            long j19 = (((long) iArr3[i10]) & j18) + (j17 * j12);
            iArr3[i10] = (int) j19;
            int i11 = i10 + 1;
            int i12 = i10;
            long j20 = (j19 >>> 32) + (j17 * j13) + (((long) iArr3[i11]) & j18);
            iArr3[i11] = (int) j20;
            int i13 = i12 + 2;
            long j21 = (j20 >>> 32) + (j17 * j14) + (((long) iArr3[i13]) & j18);
            iArr3[i13] = (int) j21;
            int i14 = i12 + 3;
            long j22 = (j21 >>> 32) + (j17 * j15) + (((long) iArr3[i14]) & j18);
            iArr3[i14] = (int) j22;
            int i15 = i12 + 4;
            long j23 = j16 + (j22 >>> 32) + (((long) iArr3[i15]) & j18);
            iArr3[i15] = (int) j23;
            j16 = j23 >>> 32;
            i10 = i11;
            j11 = j18;
            j12 = j12;
        }
        return (int) j16;
    }

    public static void mul(int[] iArr, int[] iArr2, int[] iArr3) {
        long j10 = iArr2[0];
        long j11 = f88458M;
        long j12 = j10 & f88458M;
        int i10 = 1;
        long j13 = ((long) iArr2[1]) & f88458M;
        long j14 = ((long) iArr2[2]) & f88458M;
        long j15 = ((long) iArr2[3]) & f88458M;
        long j16 = ((long) iArr[0]) & f88458M;
        long j17 = j16 * j12;
        iArr3[0] = (int) j17;
        long j18 = (j17 >>> 32) + (j16 * j13);
        iArr3[1] = (int) j18;
        long j19 = (j18 >>> 32) + (j16 * j14);
        iArr3[2] = (int) j19;
        long j20 = (j19 >>> 32) + (j16 * j15);
        iArr3[3] = (int) j20;
        iArr3[4] = (int) (j20 >>> 32);
        for (int i11 = 4; i10 < i11; i11 = 4) {
            long j21 = ((long) iArr[i10]) & j11;
            long j22 = (j21 * j12) + (((long) iArr3[i10]) & j11);
            iArr3[i10] = (int) j22;
            int i12 = i10 + 1;
            long j23 = j11;
            long j24 = (j22 >>> 32) + (j21 * j13) + (((long) iArr3[i12]) & j23);
            iArr3[i12] = (int) j24;
            int i13 = i10 + 2;
            long j25 = (j24 >>> 32) + (j21 * j14) + (((long) iArr3[i13]) & j23);
            iArr3[i13] = (int) j25;
            int i14 = i10 + 3;
            long j26 = (j25 >>> 32) + (j21 * j15) + (((long) iArr3[i14]) & j23);
            iArr3[i14] = (int) j26;
            iArr3[i10 + 4] = (int) (j26 >>> 32);
            i10 = i12;
            j11 = j23;
        }
    }

    public static void square(int[] iArr, int[] iArr2) {
        long j10 = ((long) iArr[0]) & f88458M;
        int i10 = 8;
        int i11 = 0;
        int i12 = 3;
        while (true) {
            int i13 = i12 - 1;
            long j11 = ((long) iArr[i12]) & f88458M;
            long j12 = j11 * j11;
            iArr2[i10 - 1] = (i11 << 31) | ((int) (j12 >>> 33));
            i10 -= 2;
            iArr2[i10] = (int) (j12 >>> 1);
            i11 = (int) j12;
            if (i13 <= 0) {
                long j13 = j10 * j10;
                long j14 = (j13 >>> 33) | (((long) (i11 << 31)) & f88458M);
                iArr2[0] = (int) j13;
                long j15 = ((long) iArr[1]) & f88458M;
                long j16 = ((long) iArr2[2]) & f88458M;
                long j17 = j14 + (j15 * j10);
                int i14 = (int) j17;
                iArr2[1] = (i14 << 1) | (((int) (j13 >>> 32)) & 1);
                long j18 = j16 + (j17 >>> 32);
                long j19 = ((long) iArr[2]) & f88458M;
                long j20 = ((long) iArr2[3]) & f88458M;
                long j21 = ((long) iArr2[4]) & f88458M;
                long j22 = j18 + (j19 * j10);
                int i15 = (int) j22;
                iArr2[2] = (i15 << 1) | (i14 >>> 31);
                long j23 = j20 + (j22 >>> 32) + (j19 * j15);
                long j24 = j21 + (j23 >>> 32);
                long j25 = j23 & f88458M;
                long j26 = ((long) iArr[3]) & f88458M;
                long j27 = (((long) iArr2[5]) & f88458M) + (j24 >>> 32);
                long j28 = j24 & f88458M;
                long j29 = (((long) iArr2[6]) & f88458M) + (j27 >>> 32);
                long j30 = j27 & f88458M;
                long j31 = j25 + (j10 * j26);
                int i16 = (int) j31;
                iArr2[3] = (i16 << 1) | (i15 >>> 31);
                long j32 = j28 + (j31 >>> 32) + (j15 * j26);
                long j33 = j30 + (j32 >>> 32) + (j26 * j19);
                long j34 = j29 + (j33 >>> 32);
                long j35 = j33 & f88458M;
                int i17 = (int) j32;
                iArr2[4] = (i17 << 1) | (i16 >>> 31);
                int i18 = (int) j35;
                iArr2[5] = (i18 << 1) | (i17 >>> 31);
                int i19 = (int) j34;
                iArr2[6] = (i18 >>> 31) | (i19 << 1);
                iArr2[7] = (i19 >>> 31) | ((iArr2[7] + ((int) (j34 >>> 32))) << 1);
                return;
            }
            i12 = i13;
        }
    }
}
