package org.bouncycastle.math.p539ec.custom.sec;

import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.math.raw.Mod;
import org.bouncycastle.math.raw.Nat;
import org.bouncycastle.math.raw.Nat512;
import org.bouncycastle.util.Pack;

/* JADX INFO: loaded from: classes5.dex */
public class SecP521R1Field {

    /* JADX INFO: renamed from: P */
    static final int[] f88415P = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 511};
    private static final int P16 = 511;

    public static void add(int[] iArr, int[] iArr2, int[] iArr3) {
        int iAdd = Nat.add(16, iArr, iArr2, iArr3) + iArr[16] + iArr2[16];
        if (iAdd > 511 || (iAdd == 511 && Nat.m84791eq(16, iArr3, f88415P))) {
            iAdd = (iAdd + Nat.inc(16, iArr3)) & 511;
        }
        iArr3[16] = iAdd;
    }

    public static void addOne(int[] iArr, int[] iArr2) {
        int iInc = Nat.inc(16, iArr, iArr2) + iArr[16];
        if (iInc > 511 || (iInc == 511 && Nat.m84791eq(16, iArr2, f88415P))) {
            iInc = (iInc + Nat.inc(16, iArr2)) & 511;
        }
        iArr2[16] = iInc;
    }

    public static int[] fromBigInteger(BigInteger bigInteger) {
        int[] iArrFromBigInteger = Nat.fromBigInteger(521, bigInteger);
        if (Nat.m84791eq(17, iArrFromBigInteger, f88415P)) {
            Nat.zero(17, iArrFromBigInteger);
        }
        return iArrFromBigInteger;
    }

    public static void half(int[] iArr, int[] iArr2) {
        int i10 = iArr[16];
        iArr2[16] = (Nat.shiftDownBit(16, iArr, i10, iArr2) >>> 23) | (i10 >>> 1);
    }

    public static void implMultiply(int[] iArr, int[] iArr2, int[] iArr3) {
        Nat512.mul(iArr, iArr2, iArr3);
        int i10 = iArr[16];
        int i11 = iArr2[16];
        iArr3[32] = Nat.mul31BothAdd(16, i10, iArr2, i11, iArr, iArr3, 16) + (i10 * i11);
    }

    public static void implSquare(int[] iArr, int[] iArr2) {
        Nat512.square(iArr, iArr2);
        int i10 = iArr[16];
        iArr2[32] = Nat.mulWordAddTo(16, i10 << 1, iArr, 0, iArr2, 16) + (i10 * i10);
    }

    public static void inv(int[] iArr, int[] iArr2) {
        Mod.checkedModOddInverse(f88415P, iArr, iArr2);
    }

    public static int isZero(int[] iArr) {
        int i10 = 0;
        for (int i11 = 0; i11 < 17; i11++) {
            i10 |= iArr[i11];
        }
        return (((i10 >>> 1) | (i10 & 1)) - 1) >> 31;
    }

    public static void multiply(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] iArrCreate = Nat.create(33);
        implMultiply(iArr, iArr2, iArrCreate);
        reduce(iArrCreate, iArr3);
    }

    public static void negate(int[] iArr, int[] iArr2) {
        if (isZero(iArr) == 0) {
            Nat.sub(17, f88415P, iArr, iArr2);
        } else {
            int[] iArr3 = f88415P;
            Nat.sub(17, iArr3, iArr3, iArr2);
        }
    }

    public static void random(SecureRandom secureRandom, int[] iArr) {
        byte[] bArr = new byte[68];
        do {
            secureRandom.nextBytes(bArr);
            Pack.littleEndianToInt(bArr, 0, iArr, 0, 17);
            iArr[16] = iArr[16] & 511;
        } while (Nat.lessThan(17, iArr, f88415P) == 0);
    }

    public static void randomMult(SecureRandom secureRandom, int[] iArr) {
        do {
            random(secureRandom, iArr);
        } while (isZero(iArr) != 0);
    }

    public static void reduce(int[] iArr, int[] iArr2) {
        int i10 = iArr[32];
        int iShiftDownBits = (Nat.shiftDownBits(16, iArr, 16, 9, i10, iArr2, 0) >>> 23) + (i10 >>> 9) + Nat.addTo(16, iArr, iArr2);
        if (iShiftDownBits > 511 || (iShiftDownBits == 511 && Nat.m84791eq(16, iArr2, f88415P))) {
            iShiftDownBits = (iShiftDownBits + Nat.inc(16, iArr2)) & 511;
        }
        iArr2[16] = iShiftDownBits;
    }

    public static void reduce23(int[] iArr) {
        int i10 = iArr[16];
        int iAddWordTo = Nat.addWordTo(16, i10 >>> 9, iArr) + (i10 & 511);
        if (iAddWordTo > 511 || (iAddWordTo == 511 && Nat.m84791eq(16, iArr, f88415P))) {
            iAddWordTo = (iAddWordTo + Nat.inc(16, iArr)) & 511;
        }
        iArr[16] = iAddWordTo;
    }

    public static void square(int[] iArr, int[] iArr2) {
        int[] iArrCreate = Nat.create(33);
        implSquare(iArr, iArrCreate);
        reduce(iArrCreate, iArr2);
    }

    public static void squareN(int[] iArr, int i10, int[] iArr2) {
        int[] iArrCreate = Nat.create(33);
        implSquare(iArr, iArrCreate);
        while (true) {
            reduce(iArrCreate, iArr2);
            i10--;
            if (i10 <= 0) {
                return;
            } else {
                implSquare(iArr2, iArrCreate);
            }
        }
    }

    public static void subtract(int[] iArr, int[] iArr2, int[] iArr3) {
        int iSub = (Nat.sub(16, iArr, iArr2, iArr3) + iArr[16]) - iArr2[16];
        if (iSub < 0) {
            iSub = (iSub + Nat.dec(16, iArr3)) & 511;
        }
        iArr3[16] = iSub;
    }

    public static void twice(int[] iArr, int[] iArr2) {
        int i10 = iArr[16];
        iArr2[16] = (Nat.shiftUpBit(16, iArr, i10 << 23, iArr2) | (i10 << 1)) & 511;
    }
}
