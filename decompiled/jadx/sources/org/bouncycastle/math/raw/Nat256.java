package org.bouncycastle.math.raw;

import java.math.BigInteger;
import org.bouncycastle.util.Pack;
import p614rp.C18246q0;

/* JADX INFO: loaded from: classes5.dex */
public abstract class Nat256 {

    /* JADX INFO: renamed from: M */
    private static final long f88462M = 4294967295L;

    public static int add(int[] iArr, int i10, int[] iArr2, int i11, int[] iArr3, int i12) {
        long j10 = (((long) iArr[i10]) & f88462M) + (((long) iArr2[i11]) & f88462M);
        iArr3[i12] = (int) j10;
        long j11 = (j10 >>> 32) + (((long) iArr[i10 + 1]) & f88462M) + (((long) iArr2[i11 + 1]) & f88462M);
        iArr3[i12 + 1] = (int) j11;
        long j12 = (j11 >>> 32) + (((long) iArr[i10 + 2]) & f88462M) + (((long) iArr2[i11 + 2]) & f88462M);
        iArr3[i12 + 2] = (int) j12;
        long j13 = (j12 >>> 32) + (((long) iArr[i10 + 3]) & f88462M) + (((long) iArr2[i11 + 3]) & f88462M);
        iArr3[i12 + 3] = (int) j13;
        long j14 = (j13 >>> 32) + (((long) iArr[i10 + 4]) & f88462M) + (((long) iArr2[i11 + 4]) & f88462M);
        iArr3[i12 + 4] = (int) j14;
        long j15 = (j14 >>> 32) + (((long) iArr[i10 + 5]) & f88462M) + (((long) iArr2[i11 + 5]) & f88462M);
        iArr3[i12 + 5] = (int) j15;
        long j16 = (j15 >>> 32) + (((long) iArr[i10 + 6]) & f88462M) + (((long) iArr2[i11 + 6]) & f88462M);
        iArr3[i12 + 6] = (int) j16;
        long j17 = (j16 >>> 32) + (((long) iArr[i10 + 7]) & f88462M) + (((long) iArr2[i11 + 7]) & f88462M);
        iArr3[i12 + 7] = (int) j17;
        return (int) (j17 >>> 32);
    }

    public static int addBothTo(int[] iArr, int i10, int[] iArr2, int i11, int[] iArr3, int i12) {
        long j10 = (((long) iArr[i10]) & f88462M) + (((long) iArr2[i11]) & f88462M) + (((long) iArr3[i12]) & f88462M);
        iArr3[i12] = (int) j10;
        int i13 = i12 + 1;
        long j11 = (j10 >>> 32) + (((long) iArr[i10 + 1]) & f88462M) + (((long) iArr2[i11 + 1]) & f88462M) + (((long) iArr3[i13]) & f88462M);
        iArr3[i13] = (int) j11;
        int i14 = i12 + 2;
        long j12 = (j11 >>> 32) + (((long) iArr[i10 + 2]) & f88462M) + (((long) iArr2[i11 + 2]) & f88462M) + (((long) iArr3[i14]) & f88462M);
        iArr3[i14] = (int) j12;
        int i15 = i12 + 3;
        long j13 = (j12 >>> 32) + (((long) iArr[i10 + 3]) & f88462M) + (((long) iArr2[i11 + 3]) & f88462M) + (((long) iArr3[i15]) & f88462M);
        iArr3[i15] = (int) j13;
        int i16 = i12 + 4;
        long j14 = (j13 >>> 32) + (((long) iArr[i10 + 4]) & f88462M) + (((long) iArr2[i11 + 4]) & f88462M) + (((long) iArr3[i16]) & f88462M);
        iArr3[i16] = (int) j14;
        int i17 = i12 + 5;
        long j15 = (j14 >>> 32) + (((long) iArr[i10 + 5]) & f88462M) + (((long) iArr2[i11 + 5]) & f88462M) + (((long) iArr3[i17]) & f88462M);
        iArr3[i17] = (int) j15;
        int i18 = i12 + 6;
        long j16 = (j15 >>> 32) + (((long) iArr[i10 + 6]) & f88462M) + (((long) iArr2[i11 + 6]) & f88462M) + (((long) iArr3[i18]) & f88462M);
        iArr3[i18] = (int) j16;
        int i19 = i12 + 7;
        long j17 = (j16 >>> 32) + (((long) iArr[i10 + 7]) & f88462M) + (((long) iArr2[i11 + 7]) & f88462M) + (((long) iArr3[i19]) & f88462M);
        iArr3[i19] = (int) j17;
        return (int) (j17 >>> 32);
    }

    public static int addTo(int[] iArr, int i10, int[] iArr2, int i11, int i12) {
        long j10 = (((long) i12) & f88462M) + (((long) iArr[i10]) & f88462M) + (((long) iArr2[i11]) & f88462M);
        iArr2[i11] = (int) j10;
        int i13 = i11 + 1;
        long j11 = (j10 >>> 32) + (((long) iArr[i10 + 1]) & f88462M) + (((long) iArr2[i13]) & f88462M);
        iArr2[i13] = (int) j11;
        int i14 = i11 + 2;
        long j12 = (j11 >>> 32) + (((long) iArr[i10 + 2]) & f88462M) + (((long) iArr2[i14]) & f88462M);
        iArr2[i14] = (int) j12;
        int i15 = i11 + 3;
        long j13 = (j12 >>> 32) + (((long) iArr[i10 + 3]) & f88462M) + (((long) iArr2[i15]) & f88462M);
        iArr2[i15] = (int) j13;
        int i16 = i11 + 4;
        long j14 = (j13 >>> 32) + (((long) iArr[i10 + 4]) & f88462M) + (((long) iArr2[i16]) & f88462M);
        iArr2[i16] = (int) j14;
        int i17 = i11 + 5;
        long j15 = (j14 >>> 32) + (((long) iArr[i10 + 5]) & f88462M) + (((long) iArr2[i17]) & f88462M);
        iArr2[i17] = (int) j15;
        int i18 = i11 + 6;
        long j16 = (j15 >>> 32) + (((long) iArr[i10 + 6]) & f88462M) + (((long) iArr2[i18]) & f88462M);
        iArr2[i18] = (int) j16;
        int i19 = i11 + 7;
        long j17 = (j16 >>> 32) + (((long) iArr[i10 + 7]) & f88462M) + (f88462M & ((long) iArr2[i19]));
        iArr2[i19] = (int) j17;
        return (int) (j17 >>> 32);
    }

    public static int addToEachOther(int[] iArr, int i10, int[] iArr2, int i11) {
        long j10 = (((long) iArr[i10]) & f88462M) + (((long) iArr2[i11]) & f88462M);
        int i12 = (int) j10;
        iArr[i10] = i12;
        iArr2[i11] = i12;
        int i13 = i10 + 1;
        int i14 = i11 + 1;
        long j11 = (j10 >>> 32) + (((long) iArr[i13]) & f88462M) + (((long) iArr2[i14]) & f88462M);
        int i15 = (int) j11;
        iArr[i13] = i15;
        iArr2[i14] = i15;
        int i16 = i10 + 2;
        int i17 = i11 + 2;
        long j12 = (j11 >>> 32) + (((long) iArr[i16]) & f88462M) + (((long) iArr2[i17]) & f88462M);
        int i18 = (int) j12;
        iArr[i16] = i18;
        iArr2[i17] = i18;
        int i19 = i10 + 3;
        int i20 = i11 + 3;
        long j13 = (j12 >>> 32) + (((long) iArr[i19]) & f88462M) + (((long) iArr2[i20]) & f88462M);
        int i21 = (int) j13;
        iArr[i19] = i21;
        iArr2[i20] = i21;
        int i22 = i10 + 4;
        int i23 = i11 + 4;
        long j14 = (j13 >>> 32) + (((long) iArr[i22]) & f88462M) + (((long) iArr2[i23]) & f88462M);
        int i24 = (int) j14;
        iArr[i22] = i24;
        iArr2[i23] = i24;
        int i25 = i10 + 5;
        int i26 = i11 + 5;
        long j15 = (j14 >>> 32) + (((long) iArr[i25]) & f88462M) + (((long) iArr2[i26]) & f88462M);
        int i27 = (int) j15;
        iArr[i25] = i27;
        iArr2[i26] = i27;
        int i28 = i10 + 6;
        int i29 = i11 + 6;
        long j16 = (j15 >>> 32) + (((long) iArr[i28]) & f88462M) + (((long) iArr2[i29]) & f88462M);
        int i30 = (int) j16;
        iArr[i28] = i30;
        iArr2[i29] = i30;
        int i31 = i10 + 7;
        int i32 = i11 + 7;
        long j17 = (j16 >>> 32) + (((long) iArr[i31]) & f88462M) + (f88462M & ((long) iArr2[i32]));
        int i33 = (int) j17;
        iArr[i31] = i33;
        iArr2[i32] = i33;
        return (int) (j17 >>> 32);
    }

    public static void copy(int[] iArr, int i10, int[] iArr2, int i11) {
        iArr2[i11] = iArr[i10];
        iArr2[i11 + 1] = iArr[i10 + 1];
        iArr2[i11 + 2] = iArr[i10 + 2];
        iArr2[i11 + 3] = iArr[i10 + 3];
        iArr2[i11 + 4] = iArr[i10 + 4];
        iArr2[i11 + 5] = iArr[i10 + 5];
        iArr2[i11 + 6] = iArr[i10 + 6];
        iArr2[i11 + 7] = iArr[i10 + 7];
    }

    public static void copy64(long[] jArr, int i10, long[] jArr2, int i11) {
        jArr2[i11] = jArr[i10];
        jArr2[i11 + 1] = jArr[i10 + 1];
        jArr2[i11 + 2] = jArr[i10 + 2];
        jArr2[i11 + 3] = jArr[i10 + 3];
    }

    public static int[] create() {
        return new int[8];
    }

    public static long[] create64() {
        return new long[4];
    }

    public static int[] createExt() {
        return new int[16];
    }

    public static long[] createExt64() {
        return new long[8];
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
    public static boolean m84796eq(int[] iArr, int[] iArr2) {
        for (int i10 = 7; i10 >= 0; i10--) {
            if (iArr[i10] != iArr2[i10]) {
                return false;
            }
        }
        return true;
    }

    public static boolean eq64(long[] jArr, long[] jArr2) {
        for (int i10 = 3; i10 >= 0; i10--) {
            if (jArr[i10] != jArr2[i10]) {
                return false;
            }
        }
        return true;
    }

    public static int[] fromBigInteger(BigInteger bigInteger) {
        if (bigInteger.signum() < 0 || bigInteger.bitLength() > 256) {
            C18246q0.m88765a();
            return null;
        }
        int[] iArrCreate = create();
        for (int i10 = 0; i10 < 8; i10++) {
            iArrCreate[i10] = bigInteger.intValue();
            bigInteger = bigInteger.shiftRight(32);
        }
        return iArrCreate;
    }

    public static long[] fromBigInteger64(BigInteger bigInteger) {
        if (bigInteger.signum() < 0 || bigInteger.bitLength() > 256) {
            C18246q0.m88765a();
            return null;
        }
        long[] jArrCreate64 = create64();
        for (int i10 = 0; i10 < 4; i10++) {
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
            if ((i10 & 255) != i10) {
                return 0;
            }
            i11 = iArr[i10 >>> 5] >>> (i10 & 31);
        }
        return i11 & 1;
    }

    public static boolean gte(int[] iArr, int i10, int[] iArr2, int i11) {
        for (int i12 = 7; i12 >= 0; i12--) {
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
        for (int i10 = 1; i10 < 8; i10++) {
            if (iArr[i10] != 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean isOne64(long[] jArr) {
        if (jArr[0] != 1) {
            return false;
        }
        for (int i10 = 1; i10 < 4; i10++) {
            if (jArr[i10] != 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean isZero(int[] iArr) {
        for (int i10 = 0; i10 < 8; i10++) {
            if (iArr[i10] != 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean isZero64(long[] jArr) {
        for (int i10 = 0; i10 < 4; i10++) {
            if (jArr[i10] != 0) {
                return false;
            }
        }
        return true;
    }

    public static void mul(int[] iArr, int i10, int[] iArr2, int i11, int[] iArr3, int i12) {
        long j10 = ((long) iArr2[i11]) & f88462M;
        long j11 = ((long) iArr2[i11 + 1]) & f88462M;
        long j12 = ((long) iArr2[i11 + 2]) & f88462M;
        long j13 = ((long) iArr2[i11 + 3]) & f88462M;
        long j14 = ((long) iArr2[i11 + 4]) & f88462M;
        long j15 = ((long) iArr2[i11 + 5]) & f88462M;
        long j16 = ((long) iArr2[i11 + 6]) & f88462M;
        long j17 = ((long) iArr2[i11 + 7]) & f88462M;
        long j18 = ((long) iArr[i10]) & f88462M;
        long j19 = j18 * j10;
        iArr3[i12] = (int) j19;
        long j20 = (j19 >>> 32) + (j18 * j11);
        iArr3[i12 + 1] = (int) j20;
        long j21 = (j20 >>> 32) + (j18 * j12);
        iArr3[i12 + 2] = (int) j21;
        long j22 = (j21 >>> 32) + (j18 * j13);
        iArr3[i12 + 3] = (int) j22;
        long j23 = (j22 >>> 32) + (j18 * j14);
        iArr3[i12 + 4] = (int) j23;
        long j24 = (j23 >>> 32) + (j18 * j15);
        iArr3[i12 + 5] = (int) j24;
        long j25 = (j24 >>> 32) + (j18 * j16);
        iArr3[i12 + 6] = (int) j25;
        long j26 = (j25 >>> 32) + (j18 * j17);
        iArr3[i12 + 7] = (int) j26;
        iArr3[i12 + 8] = (int) (j26 >>> 32);
        int i13 = 1;
        int i14 = i12;
        while (i13 < 8) {
            int i15 = i14 + 1;
            int i16 = i14;
            long j27 = ((long) iArr[i10 + i13]) & f88462M;
            long j28 = (j27 * j10) + (((long) iArr3[i15]) & f88462M);
            iArr3[i15] = (int) j28;
            int i17 = i16 + 2;
            long j29 = (j28 >>> 32) + (j27 * j11) + (((long) iArr3[i17]) & f88462M);
            iArr3[i17] = (int) j29;
            int i18 = i16 + 3;
            long j30 = (j29 >>> 32) + (j27 * j12) + (((long) iArr3[i18]) & f88462M);
            iArr3[i18] = (int) j30;
            int i19 = i16 + 4;
            long j31 = (j30 >>> 32) + (j27 * j13) + (((long) iArr3[i19]) & f88462M);
            iArr3[i19] = (int) j31;
            int i20 = i16 + 5;
            long j32 = (j31 >>> 32) + (j27 * j14) + (((long) iArr3[i20]) & f88462M);
            iArr3[i20] = (int) j32;
            int i21 = i16 + 6;
            long j33 = (j32 >>> 32) + (j27 * j15) + (((long) iArr3[i21]) & f88462M);
            iArr3[i21] = (int) j33;
            int i22 = i16 + 7;
            long j34 = (j33 >>> 32) + (j27 * j16) + (((long) iArr3[i22]) & f88462M);
            iArr3[i22] = (int) j34;
            int i23 = i16 + 8;
            long j35 = (j34 >>> 32) + (j27 * j17) + (((long) iArr3[i23]) & f88462M);
            iArr3[i23] = (int) j35;
            iArr3[i16 + 9] = (int) (j35 >>> 32);
            i13++;
            i14 = i15;
        }
    }

    public static long mul33Add(int i10, int[] iArr, int i11, int[] iArr2, int i12, int[] iArr3, int i13) {
        long j10 = ((long) i10) & f88462M;
        long j11 = ((long) iArr[i11]) & f88462M;
        long j12 = (j10 * j11) + (((long) iArr2[i12]) & f88462M);
        iArr3[i13] = (int) j12;
        long j13 = ((long) iArr[i11 + 1]) & f88462M;
        long j14 = (j12 >>> 32) + (j10 * j13) + j11 + (((long) iArr2[i12 + 1]) & f88462M);
        iArr3[i13 + 1] = (int) j14;
        long j15 = j14 >>> 32;
        long j16 = ((long) iArr[i11 + 2]) & f88462M;
        long j17 = j15 + (j10 * j16) + j13 + (((long) iArr2[i12 + 2]) & f88462M);
        iArr3[i13 + 2] = (int) j17;
        long j18 = ((long) iArr[i11 + 3]) & f88462M;
        long j19 = (j17 >>> 32) + (j10 * j18) + j16 + (((long) iArr2[i12 + 3]) & f88462M);
        iArr3[i13 + 3] = (int) j19;
        long j20 = ((long) iArr[i11 + 4]) & f88462M;
        long j21 = (j19 >>> 32) + (j10 * j20) + j18 + (((long) iArr2[i12 + 4]) & f88462M);
        iArr3[i13 + 4] = (int) j21;
        long j22 = ((long) iArr[i11 + 5]) & f88462M;
        long j23 = (j21 >>> 32) + (j10 * j22) + j20 + (((long) iArr2[i12 + 5]) & f88462M);
        iArr3[i13 + 5] = (int) j23;
        long j24 = ((long) iArr[i11 + 6]) & f88462M;
        long j25 = (j23 >>> 32) + (j10 * j24) + j22 + (((long) iArr2[i12 + 6]) & f88462M);
        iArr3[i13 + 6] = (int) j25;
        long j26 = ((long) iArr[i11 + 7]) & f88462M;
        long j27 = (j25 >>> 32) + (j10 * j26) + j24 + (f88462M & ((long) iArr2[i12 + 7]));
        iArr3[i13 + 7] = (int) j27;
        return (j27 >>> 32) + j26;
    }

    public static int mul33DWordAdd(int i10, long j10, int[] iArr, int i11) {
        long j11 = ((long) i10) & f88462M;
        long j12 = j10 & f88462M;
        long j13 = (j11 * j12) + (((long) iArr[i11]) & f88462M);
        iArr[i11] = (int) j13;
        long j14 = j10 >>> 32;
        long j15 = (j11 * j14) + j12;
        int i12 = i11 + 1;
        long j16 = (j13 >>> 32) + j15 + (((long) iArr[i12]) & f88462M);
        iArr[i12] = (int) j16;
        int i13 = i11 + 2;
        long j17 = (j16 >>> 32) + j14 + (((long) iArr[i13]) & f88462M);
        iArr[i13] = (int) j17;
        long j18 = j17 >>> 32;
        int i14 = i11 + 3;
        long j19 = j18 + (((long) iArr[i14]) & f88462M);
        iArr[i14] = (int) j19;
        if ((j19 >>> 32) == 0) {
            return 0;
        }
        return Nat.incAt(8, iArr, i11, 4);
    }

    public static int mul33WordAdd(int i10, int i11, int[] iArr, int i12) {
        long j10 = ((long) i10) & f88462M;
        long j11 = ((long) i11) & f88462M;
        long j12 = (j10 * j11) + (((long) iArr[i12]) & f88462M);
        iArr[i12] = (int) j12;
        int i13 = i12 + 1;
        long j13 = (j12 >>> 32) + j11 + (((long) iArr[i13]) & f88462M);
        iArr[i13] = (int) j13;
        long j14 = j13 >>> 32;
        int i14 = i12 + 2;
        long j15 = j14 + (((long) iArr[i14]) & f88462M);
        iArr[i14] = (int) j15;
        if ((j15 >>> 32) == 0) {
            return 0;
        }
        return Nat.incAt(8, iArr, i12, 3);
    }

    public static int mulAddTo(int[] iArr, int i10, int[] iArr2, int i11, int[] iArr3, int i12) {
        long j10 = ((long) iArr2[i11]) & f88462M;
        long j11 = ((long) iArr2[i11 + 1]) & f88462M;
        long j12 = ((long) iArr2[i11 + 2]) & f88462M;
        long j13 = ((long) iArr2[i11 + 3]) & f88462M;
        long j14 = ((long) iArr2[i11 + 4]) & f88462M;
        long j15 = ((long) iArr2[i11 + 5]) & f88462M;
        long j16 = ((long) iArr2[i11 + 6]) & f88462M;
        long j17 = ((long) iArr2[i11 + 7]) & f88462M;
        int i13 = i12;
        int i14 = 0;
        long j18 = 0;
        while (i14 < 8) {
            long j19 = j11;
            long j20 = ((long) iArr[i10 + i14]) & f88462M;
            long j21 = (j20 * j10) + (((long) iArr3[i13]) & f88462M);
            iArr3[i13] = (int) j21;
            int i15 = i13 + 1;
            long j22 = (j21 >>> 32) + (j20 * j19) + (((long) iArr3[i15]) & f88462M);
            iArr3[i15] = (int) j22;
            int i16 = i13 + 2;
            int i17 = i14;
            long j23 = (j22 >>> 32) + (j20 * j12) + (((long) iArr3[i16]) & f88462M);
            iArr3[i16] = (int) j23;
            int i18 = i13 + 3;
            long j24 = (j23 >>> 32) + (j20 * j13) + (((long) iArr3[i18]) & f88462M);
            iArr3[i18] = (int) j24;
            int i19 = i13 + 4;
            long j25 = (j24 >>> 32) + (j20 * j14) + (((long) iArr3[i19]) & f88462M);
            iArr3[i19] = (int) j25;
            int i20 = i13 + 5;
            long j26 = (j25 >>> 32) + (j20 * j15) + (((long) iArr3[i20]) & f88462M);
            iArr3[i20] = (int) j26;
            int i21 = i13 + 6;
            long j27 = (j26 >>> 32) + (j20 * j16) + (((long) iArr3[i21]) & f88462M);
            iArr3[i21] = (int) j27;
            int i22 = i13 + 7;
            long j28 = (j27 >>> 32) + (j20 * j17) + (((long) iArr3[i22]) & f88462M);
            iArr3[i22] = (int) j28;
            int i23 = i13 + 8;
            long j29 = j18 + (j28 >>> 32) + (((long) iArr3[i23]) & f88462M);
            iArr3[i23] = (int) j29;
            j18 = j29 >>> 32;
            i14 = i17 + 1;
            j11 = j19;
            i13 = i15;
        }
        return (int) j18;
    }

    public static int mulByWord(int i10, int[] iArr) {
        long j10 = ((long) i10) & f88462M;
        long j11 = (((long) iArr[0]) & f88462M) * j10;
        iArr[0] = (int) j11;
        long j12 = (j11 >>> 32) + ((((long) iArr[1]) & f88462M) * j10);
        iArr[1] = (int) j12;
        long j13 = (j12 >>> 32) + ((((long) iArr[2]) & f88462M) * j10);
        iArr[2] = (int) j13;
        long j14 = (j13 >>> 32) + ((((long) iArr[3]) & f88462M) * j10);
        iArr[3] = (int) j14;
        long j15 = (j14 >>> 32) + ((((long) iArr[4]) & f88462M) * j10);
        iArr[4] = (int) j15;
        long j16 = (j15 >>> 32) + ((((long) iArr[5]) & f88462M) * j10);
        iArr[5] = (int) j16;
        long j17 = (j16 >>> 32) + ((((long) iArr[6]) & f88462M) * j10);
        iArr[6] = (int) j17;
        long j18 = (j17 >>> 32) + (j10 * (f88462M & ((long) iArr[7])));
        iArr[7] = (int) j18;
        return (int) (j18 >>> 32);
    }

    public static int mulByWordAddTo(int i10, int[] iArr, int[] iArr2) {
        long j10 = ((long) i10) & f88462M;
        long j11 = ((((long) iArr2[0]) & f88462M) * j10) + (((long) iArr[0]) & f88462M);
        iArr2[0] = (int) j11;
        long j12 = (j11 >>> 32) + ((((long) iArr2[1]) & f88462M) * j10) + (((long) iArr[1]) & f88462M);
        iArr2[1] = (int) j12;
        long j13 = (j12 >>> 32) + ((((long) iArr2[2]) & f88462M) * j10) + (((long) iArr[2]) & f88462M);
        iArr2[2] = (int) j13;
        long j14 = (j13 >>> 32) + ((((long) iArr2[3]) & f88462M) * j10) + (((long) iArr[3]) & f88462M);
        iArr2[3] = (int) j14;
        long j15 = (j14 >>> 32) + ((((long) iArr2[4]) & f88462M) * j10) + (((long) iArr[4]) & f88462M);
        iArr2[4] = (int) j15;
        long j16 = (j15 >>> 32) + ((((long) iArr2[5]) & f88462M) * j10) + (((long) iArr[5]) & f88462M);
        iArr2[5] = (int) j16;
        long j17 = (j16 >>> 32) + ((((long) iArr2[6]) & f88462M) * j10) + (((long) iArr[6]) & f88462M);
        iArr2[6] = (int) j17;
        long j18 = (j17 >>> 32) + (j10 * (((long) iArr2[7]) & f88462M)) + (f88462M & ((long) iArr[7]));
        iArr2[7] = (int) j18;
        return (int) (j18 >>> 32);
    }

    public static int mulWord(int i10, int[] iArr, int[] iArr2, int i11) {
        long j10 = ((long) i10) & f88462M;
        long j11 = 0;
        int i12 = 0;
        do {
            long j12 = j11 + ((((long) iArr[i12]) & f88462M) * j10);
            iArr2[i11 + i12] = (int) j12;
            j11 = j12 >>> 32;
            i12++;
        } while (i12 < 8);
        return (int) j11;
    }

    public static int mulWordAddTo(int i10, int[] iArr, int i11, int[] iArr2, int i12) {
        long j10 = ((long) i10) & f88462M;
        long j11 = ((((long) iArr[i11]) & f88462M) * j10) + (((long) iArr2[i12]) & f88462M);
        iArr2[i12] = (int) j11;
        int i13 = i12 + 1;
        long j12 = (j11 >>> 32) + ((((long) iArr[i11 + 1]) & f88462M) * j10) + (((long) iArr2[i13]) & f88462M);
        iArr2[i13] = (int) j12;
        int i14 = i12 + 2;
        long j13 = (j12 >>> 32) + ((((long) iArr[i11 + 2]) & f88462M) * j10) + (((long) iArr2[i14]) & f88462M);
        iArr2[i14] = (int) j13;
        int i15 = i12 + 3;
        long j14 = (j13 >>> 32) + ((((long) iArr[i11 + 3]) & f88462M) * j10) + (((long) iArr2[i15]) & f88462M);
        iArr2[i15] = (int) j14;
        int i16 = i12 + 4;
        long j15 = (j14 >>> 32) + ((((long) iArr[i11 + 4]) & f88462M) * j10) + (((long) iArr2[i16]) & f88462M);
        iArr2[i16] = (int) j15;
        int i17 = i12 + 5;
        long j16 = (j15 >>> 32) + ((((long) iArr[i11 + 5]) & f88462M) * j10) + (((long) iArr2[i17]) & f88462M);
        iArr2[i17] = (int) j16;
        int i18 = i12 + 6;
        long j17 = (j16 >>> 32) + ((((long) iArr[i11 + 6]) & f88462M) * j10) + (((long) iArr2[i18]) & f88462M);
        iArr2[i18] = (int) j17;
        int i19 = i12 + 7;
        long j18 = (j17 >>> 32) + (j10 * (((long) iArr[i11 + 7]) & f88462M)) + (((long) iArr2[i19]) & f88462M);
        iArr2[i19] = (int) j18;
        return (int) (j18 >>> 32);
    }

    public static int mulWordDwordAdd(int i10, long j10, int[] iArr, int i11) {
        long j11 = ((long) i10) & f88462M;
        long j12 = ((j10 & f88462M) * j11) + (((long) iArr[i11]) & f88462M);
        iArr[i11] = (int) j12;
        long j13 = j11 * (j10 >>> 32);
        int i12 = i11 + 1;
        long j14 = (j12 >>> 32) + j13 + (((long) iArr[i12]) & f88462M);
        iArr[i12] = (int) j14;
        int i13 = i11 + 2;
        long j15 = (j14 >>> 32) + (((long) iArr[i13]) & f88462M);
        iArr[i13] = (int) j15;
        if ((j15 >>> 32) == 0) {
            return 0;
        }
        return Nat.incAt(8, iArr, i11, 3);
    }

    public static void square(int[] iArr, int i10, int[] iArr2, int i11) {
        long j10 = ((long) iArr[i10]) & f88462M;
        int i12 = 0;
        int i13 = 16;
        int i14 = 7;
        while (true) {
            int i15 = i14 - 1;
            long j11 = ((long) iArr[i10 + i14]) & f88462M;
            long j12 = j11 * j11;
            iArr2[i11 + (i13 - 1)] = (i12 << 31) | ((int) (j12 >>> 33));
            i13 -= 2;
            iArr2[i11 + i13] = (int) (j12 >>> 1);
            i12 = (int) j12;
            if (i15 <= 0) {
                long j13 = j10 * j10;
                long j14 = (j13 >>> 33) | (((long) (i12 << 31)) & f88462M);
                iArr2[i11] = (int) j13;
                int i16 = ((int) (j13 >>> 32)) & 1;
                long j15 = ((long) iArr[i10 + 1]) & f88462M;
                int i17 = i11 + 2;
                long j16 = ((long) iArr2[i17]) & f88462M;
                long j17 = j14 + (j15 * j10);
                int i18 = (int) j17;
                iArr2[i11 + 1] = (i18 << 1) | i16;
                int i19 = i18 >>> 31;
                long j18 = j16 + (j17 >>> 32);
                long j19 = ((long) iArr[i10 + 2]) & f88462M;
                int i20 = i11 + 3;
                long j20 = ((long) iArr2[i20]) & f88462M;
                int i21 = i11 + 4;
                long j21 = ((long) iArr2[i21]) & f88462M;
                long j22 = j18 + (j19 * j10);
                int i22 = (int) j22;
                iArr2[i17] = (i22 << 1) | i19;
                long j23 = j20 + (j22 >>> 32) + (j19 * j15);
                long j24 = j21 + (j23 >>> 32);
                long j25 = j23 & f88462M;
                long j26 = ((long) iArr[i10 + 3]) & f88462M;
                int i23 = i11 + 5;
                long j27 = (((long) iArr2[i23]) & f88462M) + (j24 >>> 32);
                long j28 = j24 & f88462M;
                int i24 = i11 + 6;
                long j29 = (((long) iArr2[i24]) & f88462M) + (j27 >>> 32);
                long j30 = j27 & f88462M;
                long j31 = j25 + (j26 * j10);
                int i25 = (int) j31;
                iArr2[i20] = (i25 << 1) | (i22 >>> 31);
                int i26 = i25 >>> 31;
                long j32 = j28 + (j31 >>> 32) + (j26 * j15);
                long j33 = j30 + (j32 >>> 32) + (j26 * j19);
                long j34 = j32 & f88462M;
                long j35 = j29 + (j33 >>> 32);
                long j36 = j33 & f88462M;
                long j37 = ((long) iArr[i10 + 4]) & f88462M;
                int i27 = i11 + 7;
                long j38 = (((long) iArr2[i27]) & f88462M) + (j35 >>> 32);
                long j39 = j35 & f88462M;
                int i28 = i11 + 8;
                long j40 = (((long) iArr2[i28]) & f88462M) + (j38 >>> 32);
                long j41 = j38 & f88462M;
                long j42 = j34 + (j37 * j10);
                int i29 = (int) j42;
                iArr2[i21] = (i29 << 1) | i26;
                int i30 = i29 >>> 31;
                long j43 = j36 + (j42 >>> 32) + (j37 * j15);
                long j44 = j39 + (j43 >>> 32) + (j37 * j19);
                long j45 = j43 & f88462M;
                long j46 = j41 + (j44 >>> 32) + (j37 * j26);
                long j47 = j44 & f88462M;
                long j48 = j40 + (j46 >>> 32);
                long j49 = j46 & f88462M;
                long j50 = ((long) iArr[i10 + 5]) & f88462M;
                int i31 = i11 + 9;
                long j51 = (((long) iArr2[i31]) & f88462M) + (j48 >>> 32);
                long j52 = j48 & f88462M;
                int i32 = i11 + 10;
                long j53 = (((long) iArr2[i32]) & f88462M) + (j51 >>> 32);
                long j54 = j51 & f88462M;
                long j55 = j45 + (j50 * j10);
                int i33 = (int) j55;
                iArr2[i23] = (i33 << 1) | i30;
                int i34 = i33 >>> 31;
                long j56 = j47 + (j55 >>> 32) + (j50 * j15);
                long j57 = j49 + (j56 >>> 32) + (j50 * j19);
                long j58 = j56 & f88462M;
                long j59 = j52 + (j57 >>> 32) + (j50 * j26);
                long j60 = j57 & f88462M;
                long j61 = j54 + (j59 >>> 32) + (j50 * j37);
                long j62 = j59 & f88462M;
                long j63 = j53 + (j61 >>> 32);
                long j64 = j61 & f88462M;
                long j65 = ((long) iArr[i10 + 6]) & f88462M;
                int i35 = i11 + 11;
                long j66 = (((long) iArr2[i35]) & f88462M) + (j63 >>> 32);
                long j67 = j63 & f88462M;
                int i36 = i11 + 12;
                long j68 = (((long) iArr2[i36]) & f88462M) + (j66 >>> 32);
                long j69 = j66 & f88462M;
                long j70 = j58 + (j65 * j10);
                int i37 = (int) j70;
                iArr2[i24] = (i37 << 1) | i34;
                int i38 = i37 >>> 31;
                long j71 = j60 + (j70 >>> 32) + (j65 * j15);
                long j72 = j62 + (j71 >>> 32) + (j65 * j19);
                long j73 = j71 & f88462M;
                long j74 = j64 + (j72 >>> 32) + (j65 * j26);
                long j75 = j72 & f88462M;
                long j76 = j67 + (j74 >>> 32) + (j65 * j37);
                long j77 = j74 & f88462M;
                long j78 = j69 + (j76 >>> 32) + (j65 * j50);
                long j79 = j76 & f88462M;
                long j80 = j68 + (j78 >>> 32);
                long j81 = j78 & f88462M;
                long j82 = ((long) iArr[i10 + 7]) & f88462M;
                int i39 = i11 + 13;
                long j83 = (((long) iArr2[i39]) & f88462M) + (j80 >>> 32);
                long j84 = j80 & f88462M;
                int i40 = i11 + 14;
                long j85 = (((long) iArr2[i40]) & f88462M) + (j83 >>> 32);
                long j86 = j83 & f88462M;
                long j87 = j73 + (j10 * j82);
                int i41 = (int) j87;
                iArr2[i27] = (i41 << 1) | i38;
                long j88 = j75 + (j87 >>> 32) + (j15 * j82);
                long j89 = j77 + (j88 >>> 32) + (j82 * j19);
                long j90 = j79 + (j89 >>> 32) + (j82 * j26);
                long j91 = j81 + (j90 >>> 32) + (j82 * j37);
                long j92 = j84 + (j91 >>> 32) + (j82 * j50);
                long j93 = j86 + (j92 >>> 32) + (j82 * j65);
                long j94 = j85 + (j93 >>> 32);
                int i42 = (int) j88;
                iArr2[i28] = (i41 >>> 31) | (i42 << 1);
                int i43 = i42 >>> 31;
                int i44 = (int) j89;
                iArr2[i31] = i43 | (i44 << 1);
                int i45 = (int) j90;
                iArr2[i32] = (i45 << 1) | (i44 >>> 31);
                int i46 = (int) j91;
                iArr2[i35] = (i45 >>> 31) | (i46 << 1);
                int i47 = i46 >>> 31;
                int i48 = (int) j92;
                iArr2[i36] = i47 | (i48 << 1);
                int i49 = i48 >>> 31;
                int i50 = (int) j93;
                iArr2[i39] = i49 | (i50 << 1);
                int i51 = i50 >>> 31;
                int i52 = (int) j94;
                iArr2[i40] = i51 | (i52 << 1);
                int i53 = i52 >>> 31;
                int i54 = i11 + 15;
                iArr2[i54] = i53 | ((iArr2[i54] + ((int) (j94 >>> 32))) << 1);
                return;
            }
            i14 = i15;
        }
    }

    public static int sub(int[] iArr, int i10, int[] iArr2, int i11, int[] iArr3, int i12) {
        long j10 = (((long) iArr[i10]) & f88462M) - (((long) iArr2[i11]) & f88462M);
        iArr3[i12] = (int) j10;
        long j11 = (j10 >> 32) + ((((long) iArr[i10 + 1]) & f88462M) - (((long) iArr2[i11 + 1]) & f88462M));
        iArr3[i12 + 1] = (int) j11;
        long j12 = (j11 >> 32) + ((((long) iArr[i10 + 2]) & f88462M) - (((long) iArr2[i11 + 2]) & f88462M));
        iArr3[i12 + 2] = (int) j12;
        long j13 = (j12 >> 32) + ((((long) iArr[i10 + 3]) & f88462M) - (((long) iArr2[i11 + 3]) & f88462M));
        iArr3[i12 + 3] = (int) j13;
        long j14 = (j13 >> 32) + ((((long) iArr[i10 + 4]) & f88462M) - (((long) iArr2[i11 + 4]) & f88462M));
        iArr3[i12 + 4] = (int) j14;
        long j15 = (j14 >> 32) + ((((long) iArr[i10 + 5]) & f88462M) - (((long) iArr2[i11 + 5]) & f88462M));
        iArr3[i12 + 5] = (int) j15;
        long j16 = (j15 >> 32) + ((((long) iArr[i10 + 6]) & f88462M) - (((long) iArr2[i11 + 6]) & f88462M));
        iArr3[i12 + 6] = (int) j16;
        long j17 = (j16 >> 32) + ((((long) iArr[i10 + 7]) & f88462M) - (((long) iArr2[i11 + 7]) & f88462M));
        iArr3[i12 + 7] = (int) j17;
        return (int) (j17 >> 32);
    }

    public static int subBothFrom(int[] iArr, int[] iArr2, int[] iArr3) {
        long j10 = ((((long) iArr3[0]) & f88462M) - (((long) iArr[0]) & f88462M)) - (((long) iArr2[0]) & f88462M);
        iArr3[0] = (int) j10;
        long j11 = (j10 >> 32) + (((((long) iArr3[1]) & f88462M) - (((long) iArr[1]) & f88462M)) - (((long) iArr2[1]) & f88462M));
        iArr3[1] = (int) j11;
        long j12 = (j11 >> 32) + (((((long) iArr3[2]) & f88462M) - (((long) iArr[2]) & f88462M)) - (((long) iArr2[2]) & f88462M));
        iArr3[2] = (int) j12;
        long j13 = (j12 >> 32) + (((((long) iArr3[3]) & f88462M) - (((long) iArr[3]) & f88462M)) - (((long) iArr2[3]) & f88462M));
        iArr3[3] = (int) j13;
        long j14 = (j13 >> 32) + (((((long) iArr3[4]) & f88462M) - (((long) iArr[4]) & f88462M)) - (((long) iArr2[4]) & f88462M));
        iArr3[4] = (int) j14;
        long j15 = (j14 >> 32) + (((((long) iArr3[5]) & f88462M) - (((long) iArr[5]) & f88462M)) - (((long) iArr2[5]) & f88462M));
        iArr3[5] = (int) j15;
        long j16 = (j15 >> 32) + (((((long) iArr3[6]) & f88462M) - (((long) iArr[6]) & f88462M)) - (((long) iArr2[6]) & f88462M));
        iArr3[6] = (int) j16;
        long j17 = (j16 >> 32) + (((((long) iArr3[7]) & f88462M) - (((long) iArr[7]) & f88462M)) - (((long) iArr2[7]) & f88462M));
        iArr3[7] = (int) j17;
        return (int) (j17 >> 32);
    }

    public static int subFrom(int[] iArr, int i10, int[] iArr2, int i11) {
        long j10 = (((long) iArr2[i11]) & f88462M) - (((long) iArr[i10]) & f88462M);
        iArr2[i11] = (int) j10;
        int i12 = i11 + 1;
        long j11 = (j10 >> 32) + ((((long) iArr2[i12]) & f88462M) - (((long) iArr[i10 + 1]) & f88462M));
        iArr2[i12] = (int) j11;
        int i13 = i11 + 2;
        long j12 = (j11 >> 32) + ((((long) iArr2[i13]) & f88462M) - (((long) iArr[i10 + 2]) & f88462M));
        iArr2[i13] = (int) j12;
        int i14 = i11 + 3;
        long j13 = (j12 >> 32) + ((((long) iArr2[i14]) & f88462M) - (((long) iArr[i10 + 3]) & f88462M));
        iArr2[i14] = (int) j13;
        int i15 = i11 + 4;
        long j14 = (j13 >> 32) + ((((long) iArr2[i15]) & f88462M) - (((long) iArr[i10 + 4]) & f88462M));
        iArr2[i15] = (int) j14;
        int i16 = i11 + 5;
        long j15 = (j14 >> 32) + ((((long) iArr2[i16]) & f88462M) - (((long) iArr[i10 + 5]) & f88462M));
        iArr2[i16] = (int) j15;
        int i17 = i11 + 6;
        long j16 = (j15 >> 32) + ((((long) iArr2[i17]) & f88462M) - (((long) iArr[i10 + 6]) & f88462M));
        iArr2[i17] = (int) j16;
        int i18 = i11 + 7;
        long j17 = (j16 >> 32) + ((((long) iArr2[i18]) & f88462M) - (((long) iArr[i10 + 7]) & f88462M));
        iArr2[i18] = (int) j17;
        return (int) (j17 >> 32);
    }

    public static BigInteger toBigInteger(int[] iArr) {
        byte[] bArr = new byte[32];
        for (int i10 = 0; i10 < 8; i10++) {
            int i11 = iArr[i10];
            if (i11 != 0) {
                Pack.intToBigEndian(i11, bArr, (7 - i10) << 2);
            }
        }
        return new BigInteger(1, bArr);
    }

    public static BigInteger toBigInteger64(long[] jArr) {
        byte[] bArr = new byte[32];
        for (int i10 = 0; i10 < 4; i10++) {
            long j10 = jArr[i10];
            if (j10 != 0) {
                Pack.longToBigEndian(j10, bArr, (3 - i10) << 3);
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
        iArr[7] = 0;
    }

    public static boolean gte(int[] iArr, int[] iArr2) {
        for (int i10 = 7; i10 >= 0; i10--) {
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

    public static void copy64(long[] jArr, long[] jArr2) {
        jArr2[0] = jArr[0];
        jArr2[1] = jArr[1];
        jArr2[2] = jArr[2];
        jArr2[3] = jArr[3];
    }

    public static void copy(int[] iArr, int[] iArr2) {
        iArr2[0] = iArr[0];
        iArr2[1] = iArr[1];
        iArr2[2] = iArr[2];
        iArr2[3] = iArr[3];
        iArr2[4] = iArr[4];
        iArr2[5] = iArr[5];
        iArr2[6] = iArr[6];
        iArr2[7] = iArr[7];
    }

    public static int subFrom(int[] iArr, int[] iArr2) {
        long j10 = (((long) iArr2[0]) & f88462M) - (((long) iArr[0]) & f88462M);
        iArr2[0] = (int) j10;
        long j11 = (j10 >> 32) + ((((long) iArr2[1]) & f88462M) - (((long) iArr[1]) & f88462M));
        iArr2[1] = (int) j11;
        long j12 = (j11 >> 32) + ((((long) iArr2[2]) & f88462M) - (((long) iArr[2]) & f88462M));
        iArr2[2] = (int) j12;
        long j13 = (j12 >> 32) + ((((long) iArr2[3]) & f88462M) - (((long) iArr[3]) & f88462M));
        iArr2[3] = (int) j13;
        long j14 = (j13 >> 32) + ((((long) iArr2[4]) & f88462M) - (((long) iArr[4]) & f88462M));
        iArr2[4] = (int) j14;
        long j15 = (j14 >> 32) + ((((long) iArr2[5]) & f88462M) - (((long) iArr[5]) & f88462M));
        iArr2[5] = (int) j15;
        long j16 = (j15 >> 32) + ((((long) iArr2[6]) & f88462M) - (((long) iArr[6]) & f88462M));
        iArr2[6] = (int) j16;
        long j17 = (j16 >> 32) + ((((long) iArr2[7]) & f88462M) - (f88462M & ((long) iArr[7])));
        iArr2[7] = (int) j17;
        return (int) (j17 >> 32);
    }

    public static int addTo(int[] iArr, int[] iArr2) {
        long j10 = (((long) iArr[0]) & f88462M) + (((long) iArr2[0]) & f88462M);
        iArr2[0] = (int) j10;
        long j11 = (j10 >>> 32) + (((long) iArr[1]) & f88462M) + (((long) iArr2[1]) & f88462M);
        iArr2[1] = (int) j11;
        long j12 = (j11 >>> 32) + (((long) iArr[2]) & f88462M) + (((long) iArr2[2]) & f88462M);
        iArr2[2] = (int) j12;
        long j13 = (j12 >>> 32) + (((long) iArr[3]) & f88462M) + (((long) iArr2[3]) & f88462M);
        iArr2[3] = (int) j13;
        long j14 = (j13 >>> 32) + (((long) iArr[4]) & f88462M) + (((long) iArr2[4]) & f88462M);
        iArr2[4] = (int) j14;
        long j15 = (j14 >>> 32) + (((long) iArr[5]) & f88462M) + (((long) iArr2[5]) & f88462M);
        iArr2[5] = (int) j15;
        long j16 = (j15 >>> 32) + (((long) iArr[6]) & f88462M) + (((long) iArr2[6]) & f88462M);
        iArr2[6] = (int) j16;
        long j17 = (j16 >>> 32) + (((long) iArr[7]) & f88462M) + (f88462M & ((long) iArr2[7]));
        iArr2[7] = (int) j17;
        return (int) (j17 >>> 32);
    }

    public static int add(int[] iArr, int[] iArr2, int[] iArr3) {
        long j10 = (((long) iArr[0]) & f88462M) + (((long) iArr2[0]) & f88462M);
        iArr3[0] = (int) j10;
        long j11 = (j10 >>> 32) + (((long) iArr[1]) & f88462M) + (((long) iArr2[1]) & f88462M);
        iArr3[1] = (int) j11;
        long j12 = (j11 >>> 32) + (((long) iArr[2]) & f88462M) + (((long) iArr2[2]) & f88462M);
        iArr3[2] = (int) j12;
        long j13 = (j12 >>> 32) + (((long) iArr[3]) & f88462M) + (((long) iArr2[3]) & f88462M);
        iArr3[3] = (int) j13;
        long j14 = (j13 >>> 32) + (((long) iArr[4]) & f88462M) + (((long) iArr2[4]) & f88462M);
        iArr3[4] = (int) j14;
        long j15 = (j14 >>> 32) + (((long) iArr[5]) & f88462M) + (((long) iArr2[5]) & f88462M);
        iArr3[5] = (int) j15;
        long j16 = (j15 >>> 32) + (((long) iArr[6]) & f88462M) + (((long) iArr2[6]) & f88462M);
        iArr3[6] = (int) j16;
        long j17 = (j16 >>> 32) + (((long) iArr[7]) & f88462M) + (((long) iArr2[7]) & f88462M);
        iArr3[7] = (int) j17;
        return (int) (j17 >>> 32);
    }

    public static int sub(int[] iArr, int[] iArr2, int[] iArr3) {
        long j10 = (((long) iArr[0]) & f88462M) - (((long) iArr2[0]) & f88462M);
        iArr3[0] = (int) j10;
        long j11 = (j10 >> 32) + ((((long) iArr[1]) & f88462M) - (((long) iArr2[1]) & f88462M));
        iArr3[1] = (int) j11;
        long j12 = (j11 >> 32) + ((((long) iArr[2]) & f88462M) - (((long) iArr2[2]) & f88462M));
        iArr3[2] = (int) j12;
        long j13 = (j12 >> 32) + ((((long) iArr[3]) & f88462M) - (((long) iArr2[3]) & f88462M));
        iArr3[3] = (int) j13;
        long j14 = (j13 >> 32) + ((((long) iArr[4]) & f88462M) - (((long) iArr2[4]) & f88462M));
        iArr3[4] = (int) j14;
        long j15 = (j14 >> 32) + ((((long) iArr[5]) & f88462M) - (((long) iArr2[5]) & f88462M));
        iArr3[5] = (int) j15;
        long j16 = (j15 >> 32) + ((((long) iArr[6]) & f88462M) - (((long) iArr2[6]) & f88462M));
        iArr3[6] = (int) j16;
        long j17 = (j16 >> 32) + ((((long) iArr[7]) & f88462M) - (((long) iArr2[7]) & f88462M));
        iArr3[7] = (int) j17;
        return (int) (j17 >> 32);
    }

    public static int addBothTo(int[] iArr, int[] iArr2, int[] iArr3) {
        long j10 = (((long) iArr[0]) & f88462M) + (((long) iArr2[0]) & f88462M) + (((long) iArr3[0]) & f88462M);
        iArr3[0] = (int) j10;
        long j11 = (j10 >>> 32) + (((long) iArr[1]) & f88462M) + (((long) iArr2[1]) & f88462M) + (((long) iArr3[1]) & f88462M);
        iArr3[1] = (int) j11;
        long j12 = (j11 >>> 32) + (((long) iArr[2]) & f88462M) + (((long) iArr2[2]) & f88462M) + (((long) iArr3[2]) & f88462M);
        iArr3[2] = (int) j12;
        long j13 = (j12 >>> 32) + (((long) iArr[3]) & f88462M) + (((long) iArr2[3]) & f88462M) + (((long) iArr3[3]) & f88462M);
        iArr3[3] = (int) j13;
        long j14 = (j13 >>> 32) + (((long) iArr[4]) & f88462M) + (((long) iArr2[4]) & f88462M) + (((long) iArr3[4]) & f88462M);
        iArr3[4] = (int) j14;
        long j15 = (j14 >>> 32) + (((long) iArr[5]) & f88462M) + (((long) iArr2[5]) & f88462M) + (((long) iArr3[5]) & f88462M);
        iArr3[5] = (int) j15;
        long j16 = (j15 >>> 32) + (((long) iArr[6]) & f88462M) + (((long) iArr2[6]) & f88462M) + (((long) iArr3[6]) & f88462M);
        iArr3[6] = (int) j16;
        long j17 = (j16 >>> 32) + (((long) iArr[7]) & f88462M) + (((long) iArr2[7]) & f88462M) + (((long) iArr3[7]) & f88462M);
        iArr3[7] = (int) j17;
        return (int) (j17 >>> 32);
    }

    public static int mulAddTo(int[] iArr, int[] iArr2, int[] iArr3) {
        long j10 = ((long) iArr2[0]) & f88462M;
        long j11 = ((long) iArr2[1]) & f88462M;
        long j12 = ((long) iArr2[2]) & f88462M;
        long j13 = ((long) iArr2[3]) & f88462M;
        long j14 = ((long) iArr2[4]) & f88462M;
        long j15 = ((long) iArr2[5]) & f88462M;
        long j16 = ((long) iArr2[6]) & f88462M;
        long j17 = ((long) iArr2[7]) & f88462M;
        long j18 = 0;
        int i10 = 0;
        while (i10 < 8) {
            long j19 = ((long) iArr[i10]) & f88462M;
            long j20 = (j19 * j10) + (((long) iArr3[i10]) & f88462M);
            int i11 = i10;
            iArr3[i11] = (int) j20;
            int i12 = i11 + 1;
            long j21 = (j20 >>> 32) + (j19 * j11) + (((long) iArr3[i12]) & f88462M);
            iArr3[i12] = (int) j21;
            int i13 = i11 + 2;
            long j22 = (j21 >>> 32) + (j19 * j12) + (((long) iArr3[i13]) & f88462M);
            iArr3[i13] = (int) j22;
            int i14 = i11 + 3;
            long j23 = (j22 >>> 32) + (j19 * j13) + (((long) iArr3[i14]) & f88462M);
            iArr3[i14] = (int) j23;
            int i15 = i11 + 4;
            long j24 = (j23 >>> 32) + (j19 * j14) + (((long) iArr3[i15]) & f88462M);
            iArr3[i15] = (int) j24;
            int i16 = i11 + 5;
            long j25 = (j24 >>> 32) + (j19 * j15) + (((long) iArr3[i16]) & f88462M);
            iArr3[i16] = (int) j25;
            int i17 = i11 + 6;
            long j26 = (j25 >>> 32) + (j19 * j16) + (((long) iArr3[i17]) & f88462M);
            iArr3[i17] = (int) j26;
            int i18 = i11 + 7;
            long j27 = (j26 >>> 32) + (j19 * j17) + (((long) iArr3[i18]) & f88462M);
            iArr3[i18] = (int) j27;
            int i19 = i11 + 8;
            long j28 = j18 + (j27 >>> 32) + (((long) iArr3[i19]) & f88462M);
            iArr3[i19] = (int) j28;
            j18 = j28 >>> 32;
            i10 = i12;
        }
        return (int) j18;
    }

    public static void mul(int[] iArr, int[] iArr2, int[] iArr3) {
        long j10 = ((long) iArr2[0]) & f88462M;
        long j11 = ((long) iArr2[1]) & f88462M;
        long j12 = ((long) iArr2[2]) & f88462M;
        long j13 = ((long) iArr2[3]) & f88462M;
        long j14 = ((long) iArr2[4]) & f88462M;
        long j15 = ((long) iArr2[5]) & f88462M;
        long j16 = ((long) iArr2[6]) & f88462M;
        long j17 = ((long) iArr2[7]) & f88462M;
        long j18 = ((long) iArr[0]) & f88462M;
        long j19 = j18 * j10;
        iArr3[0] = (int) j19;
        long j20 = (j19 >>> 32) + (j18 * j11);
        iArr3[1] = (int) j20;
        long j21 = (j20 >>> 32) + (j18 * j12);
        iArr3[2] = (int) j21;
        long j22 = (j21 >>> 32) + (j18 * j13);
        iArr3[3] = (int) j22;
        long j23 = (j22 >>> 32) + (j18 * j14);
        iArr3[4] = (int) j23;
        long j24 = (j23 >>> 32) + (j18 * j15);
        iArr3[5] = (int) j24;
        long j25 = (j24 >>> 32) + (j18 * j16);
        iArr3[6] = (int) j25;
        long j26 = (j25 >>> 32) + (j18 * j17);
        iArr3[7] = (int) j26;
        iArr3[8] = (int) (j26 >>> 32);
        int i10 = 1;
        for (int i11 = 8; i10 < i11; i11 = 8) {
            long j27 = ((long) iArr[i10]) & f88462M;
            long j28 = j14;
            long j29 = (j27 * j10) + (((long) iArr3[i10]) & f88462M);
            iArr3[i10] = (int) j29;
            int i12 = i10 + 1;
            long j30 = (j29 >>> 32) + (j27 * j11) + (((long) iArr3[i12]) & f88462M);
            iArr3[i12] = (int) j30;
            int i13 = i10 + 2;
            long j31 = (j30 >>> 32) + (j27 * j12) + (((long) iArr3[i13]) & f88462M);
            iArr3[i13] = (int) j31;
            int i14 = i10 + 3;
            long j32 = (j31 >>> 32) + (j27 * j13) + (((long) iArr3[i14]) & f88462M);
            iArr3[i14] = (int) j32;
            int i15 = i10 + 4;
            long j33 = (j32 >>> 32) + (j27 * j28) + (((long) iArr3[i15]) & f88462M);
            iArr3[i15] = (int) j33;
            int i16 = i10 + 5;
            long j34 = (j33 >>> 32) + (j27 * j15) + (((long) iArr3[i16]) & f88462M);
            iArr3[i16] = (int) j34;
            int i17 = i10 + 6;
            long j35 = (j34 >>> 32) + (j27 * j16) + (((long) iArr3[i17]) & f88462M);
            iArr3[i17] = (int) j35;
            int i18 = i10 + 7;
            long j36 = (j35 >>> 32) + (j27 * j17) + (((long) iArr3[i18]) & f88462M);
            iArr3[i18] = (int) j36;
            iArr3[i10 + 8] = (int) (j36 >>> 32);
            i10 = i12;
            j14 = j28;
        }
    }

    public static void square(int[] iArr, int[] iArr2) {
        long j10 = ((long) iArr[0]) & f88462M;
        int i10 = 16;
        int i11 = 0;
        int i12 = 7;
        while (true) {
            int i13 = i12 - 1;
            long j11 = ((long) iArr[i12]) & f88462M;
            long j12 = j11 * j11;
            iArr2[i10 - 1] = (i11 << 31) | ((int) (j12 >>> 33));
            i10 -= 2;
            iArr2[i10] = (int) (j12 >>> 1);
            i11 = (int) j12;
            if (i13 <= 0) {
                long j13 = j10 * j10;
                long j14 = (j13 >>> 33) | (((long) (i11 << 31)) & f88462M);
                iArr2[0] = (int) j13;
                long j15 = ((long) iArr[1]) & f88462M;
                long j16 = ((long) iArr2[2]) & f88462M;
                long j17 = j14 + (j15 * j10);
                int i14 = (int) j17;
                iArr2[1] = (i14 << 1) | (((int) (j13 >>> 32)) & 1);
                long j18 = j16 + (j17 >>> 32);
                long j19 = ((long) iArr[2]) & f88462M;
                long j20 = ((long) iArr2[3]) & f88462M;
                long j21 = ((long) iArr2[4]) & f88462M;
                long j22 = j18 + (j19 * j10);
                int i15 = (int) j22;
                iArr2[2] = (i15 << 1) | (i14 >>> 31);
                long j23 = j20 + (j22 >>> 32) + (j19 * j15);
                long j24 = j21 + (j23 >>> 32);
                long j25 = j23 & f88462M;
                long j26 = ((long) iArr[3]) & f88462M;
                long j27 = (((long) iArr2[5]) & f88462M) + (j24 >>> 32);
                long j28 = j24 & f88462M;
                long j29 = (((long) iArr2[6]) & f88462M) + (j27 >>> 32);
                long j30 = j27 & f88462M;
                long j31 = j25 + (j26 * j10);
                int i16 = (int) j31;
                iArr2[3] = (i16 << 1) | (i15 >>> 31);
                int i17 = i16 >>> 31;
                long j32 = j28 + (j31 >>> 32) + (j26 * j15);
                long j33 = j30 + (j32 >>> 32) + (j26 * j19);
                long j34 = j32 & f88462M;
                long j35 = j29 + (j33 >>> 32);
                long j36 = j33 & f88462M;
                long j37 = ((long) iArr[4]) & f88462M;
                long j38 = (((long) iArr2[7]) & f88462M) + (j35 >>> 32);
                long j39 = j35 & f88462M;
                long j40 = (((long) iArr2[8]) & f88462M) + (j38 >>> 32);
                long j41 = j38 & f88462M;
                long j42 = j34 + (j37 * j10);
                int i18 = (int) j42;
                iArr2[4] = (i18 << 1) | i17;
                int i19 = i18 >>> 31;
                long j43 = j36 + (j42 >>> 32) + (j37 * j15);
                long j44 = j39 + (j43 >>> 32) + (j37 * j19);
                long j45 = j43 & f88462M;
                long j46 = j41 + (j44 >>> 32) + (j37 * j26);
                long j47 = j44 & f88462M;
                long j48 = j40 + (j46 >>> 32);
                long j49 = j46 & f88462M;
                long j50 = ((long) iArr[5]) & f88462M;
                long j51 = (((long) iArr2[9]) & f88462M) + (j48 >>> 32);
                long j52 = j48 & f88462M;
                long j53 = (((long) iArr2[10]) & f88462M) + (j51 >>> 32);
                long j54 = j51 & f88462M;
                long j55 = j45 + (j50 * j10);
                int i20 = (int) j55;
                iArr2[5] = (i20 << 1) | i19;
                int i21 = i20 >>> 31;
                long j56 = j47 + (j55 >>> 32) + (j50 * j15);
                long j57 = j49 + (j56 >>> 32) + (j50 * j19);
                long j58 = j56 & f88462M;
                long j59 = j52 + (j57 >>> 32) + (j50 * j26);
                long j60 = j57 & f88462M;
                long j61 = j54 + (j59 >>> 32) + (j50 * j37);
                long j62 = j59 & f88462M;
                long j63 = j53 + (j61 >>> 32);
                long j64 = j61 & f88462M;
                long j65 = ((long) iArr[6]) & f88462M;
                long j66 = (((long) iArr2[11]) & f88462M) + (j63 >>> 32);
                long j67 = j63 & f88462M;
                long j68 = (((long) iArr2[12]) & f88462M) + (j66 >>> 32);
                long j69 = j66 & f88462M;
                long j70 = j58 + (j65 * j10);
                int i22 = (int) j70;
                iArr2[6] = (i22 << 1) | i21;
                int i23 = i22 >>> 31;
                long j71 = j60 + (j70 >>> 32) + (j65 * j15);
                long j72 = j62 + (j71 >>> 32) + (j65 * j19);
                long j73 = j71 & f88462M;
                long j74 = j64 + (j72 >>> 32) + (j65 * j26);
                long j75 = j72 & f88462M;
                long j76 = j67 + (j74 >>> 32) + (j65 * j37);
                long j77 = j74 & f88462M;
                long j78 = j69 + (j76 >>> 32) + (j65 * j50);
                long j79 = j76 & f88462M;
                long j80 = j68 + (j78 >>> 32);
                long j81 = j78 & f88462M;
                long j82 = ((long) iArr[7]) & f88462M;
                long j83 = (((long) iArr2[13]) & f88462M) + (j80 >>> 32);
                long j84 = j80 & f88462M;
                long j85 = (((long) iArr2[14]) & f88462M) + (j83 >>> 32);
                long j86 = j83 & f88462M;
                long j87 = j73 + (j10 * j82);
                int i24 = (int) j87;
                iArr2[7] = (i24 << 1) | i23;
                int i25 = i24 >>> 31;
                long j88 = j75 + (j87 >>> 32) + (j82 * j15);
                long j89 = j77 + (j88 >>> 32) + (j82 * j19);
                long j90 = j79 + (j89 >>> 32) + (j82 * j26);
                long j91 = j81 + (j90 >>> 32) + (j82 * j37);
                long j92 = j84 + (j91 >>> 32) + (j50 * j82);
                long j93 = j86 + (j92 >>> 32) + (j82 * j65);
                long j94 = j85 + (j93 >>> 32);
                int i26 = (int) j88;
                iArr2[8] = i25 | (i26 << 1);
                int i27 = i26 >>> 31;
                int i28 = (int) j89;
                iArr2[9] = i27 | (i28 << 1);
                int i29 = (int) j90;
                iArr2[10] = (i28 >>> 31) | (i29 << 1);
                int i30 = i29 >>> 31;
                int i31 = (int) j91;
                iArr2[11] = i30 | (i31 << 1);
                int i32 = i31 >>> 31;
                int i33 = (int) j92;
                iArr2[12] = i32 | (i33 << 1);
                int i34 = i33 >>> 31;
                int i35 = (int) j93;
                iArr2[13] = i34 | (i35 << 1);
                int i36 = i35 >>> 31;
                int i37 = (int) j94;
                iArr2[14] = i36 | (i37 << 1);
                iArr2[15] = ((iArr2[15] + ((int) (j94 >>> 32))) << 1) | (i37 >>> 31);
                return;
            }
            i12 = i13;
        }
    }
}
