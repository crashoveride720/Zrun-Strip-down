package org.bouncycastle.crypto.fpe;

import com.baidu.p055ar.C3091e0;
import java.math.BigInteger;
import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.util.Arrays;
import org.bouncycastle.util.BigIntegers;
import org.bouncycastle.util.Pack;
import p490n6.C16412h0;
import p614rp.C18246q0;
import p614rp.C18248r0;

/* JADX INFO: loaded from: classes5.dex */
class SP80038G {
    protected static final int BLOCK_SIZE = 16;
    static final String FF1_DISABLED = "org.bouncycastle.fpe.disable_ff1";
    static final String FPE_DISABLED = "org.bouncycastle.fpe.disable";
    protected static final double LOG2 = Math.log(2.0d);
    protected static final double TWO_TO_96 = Math.pow(2.0d, 96.0d);

    public static BigInteger[] calculateModUV(BigInteger bigInteger, int i10, int i11) {
        BigInteger bigIntegerPow = bigInteger.pow(i10);
        BigInteger[] bigIntegerArr = {bigIntegerPow, bigIntegerPow};
        if (i11 != i10) {
            bigIntegerArr[1] = bigIntegerPow.multiply(bigInteger);
        }
        return bigIntegerArr;
    }

    public static byte[] calculateP_FF1(int i10, byte b10, int i11, int i12) {
        byte[] bArr = {1, 2, 1, 0, (byte) (i10 >> 8), (byte) i10, 10, b10, 0, 0, 0, 0, 0, 0, 0, 0};
        Pack.intToBigEndian(i11, bArr, 8);
        Pack.intToBigEndian(i12, bArr, 12);
        return bArr;
    }

    public static byte[] calculateTweak64_FF3_1(byte[] bArr) {
        byte b10 = bArr[0];
        byte b11 = bArr[1];
        byte b12 = bArr[2];
        byte b13 = bArr[3];
        return new byte[]{b10, b11, b12, (byte) (b13 & 240), bArr[4], bArr[5], bArr[6], (byte) (b13 << 4)};
    }

    public static BigInteger calculateY_FF1(BlockCipher blockCipher, BigInteger bigInteger, byte[] bArr, int i10, int i11, int i12, byte[] bArr2, short[] sArr) {
        int length = bArr.length;
        byte[] bArrAsUnsignedByteArray = BigIntegers.asUnsignedByteArray(num(bigInteger, sArr));
        int i13 = ((-(length + i10 + 1)) & 15) + length;
        int i14 = i13 + 1 + i10;
        byte[] bArr3 = new byte[i14];
        System.arraycopy(bArr, 0, bArr3, 0, length);
        bArr3[i13] = (byte) i12;
        System.arraycopy(bArrAsUnsignedByteArray, 0, bArr3, i14 - bArrAsUnsignedByteArray.length, bArrAsUnsignedByteArray.length);
        byte[] bArrPrf = prf(blockCipher, Arrays.concatenate(bArr2, bArr3));
        if (i11 > 16) {
            int i15 = (i11 + 15) / 16;
            byte[] bArr4 = new byte[i15 * 16];
            System.arraycopy(bArrPrf, 0, bArr4, 0, 16);
            byte[] bArr5 = new byte[4];
            for (int i16 = 1; i16 < i15; i16++) {
                int i17 = i16 * 16;
                System.arraycopy(bArrPrf, 0, bArr4, i17, 16);
                Pack.intToBigEndian(i16, bArr5, 0);
                xor(bArr5, 0, bArr4, i17 + 12, 4);
                blockCipher.processBlock(bArr4, i17, bArr4, i17);
            }
            bArrPrf = bArr4;
        }
        return num(bArrPrf, 0, i11);
    }

    public static BigInteger calculateY_FF3(BlockCipher blockCipher, BigInteger bigInteger, byte[] bArr, int i10, int i11, short[] sArr) {
        byte[] bArr2 = new byte[16];
        Pack.intToBigEndian(i11, bArr2, 0);
        xor(bArr, i10, bArr2, 0, 4);
        byte[] bArrAsUnsignedByteArray = BigIntegers.asUnsignedByteArray(num(bigInteger, sArr));
        if (16 - bArrAsUnsignedByteArray.length < 4) {
            C18248r0.m88772a("input out of range");
            return null;
        }
        System.arraycopy(bArrAsUnsignedByteArray, 0, bArr2, 16 - bArrAsUnsignedByteArray.length, bArrAsUnsignedByteArray.length);
        rev(bArr2);
        blockCipher.processBlock(bArr2, 0, bArr2, 0);
        rev(bArr2);
        return num(bArr2, 0, 16);
    }

    public static void checkArgs(BlockCipher blockCipher, boolean z10, int i10, byte[] bArr, int i11, int i12) {
        checkCipher(blockCipher);
        if (i10 < 2 || i10 > 256) {
            C18246q0.m88765a();
        } else {
            checkData(z10, i10, bArr, i11, i12);
        }
    }

    public static void checkCipher(BlockCipher blockCipher) {
        if (16 == blockCipher.getBlockSize()) {
            return;
        }
        C18246q0.m88765a();
    }

    public static void checkData(boolean z10, int i10, short[] sArr, int i11, int i12) {
        checkLength(z10, i10, i12);
        for (int i13 = 0; i13 < i12; i13++) {
            if ((sArr[i11 + i13] & 65535) >= i10) {
                C16412h0.m82600a("input data outside of radix");
                return;
            }
        }
    }

    private static void checkLength(boolean z10, int i10, int i11) {
        int iFloor;
        if (i11 >= 2) {
            double d10 = i10;
            if (Math.pow(d10, i11) >= 1000000.0d) {
                if (z10 || i11 <= (iFloor = ((int) Math.floor(Math.log(TWO_TO_96) / Math.log(d10))) * 2)) {
                    return;
                }
                C3091e0.m13616a("maximum input length is ", iFloor);
                return;
            }
        }
        C16412h0.m82600a("input too short");
    }

    public static short[] decFF1(BlockCipher blockCipher, int i10, byte[] bArr, int i11, int i12, int i13, short[] sArr, short[] sArr2) {
        int length = bArr.length;
        int iCeil = (((int) Math.ceil((Math.log(i10) * ((double) i13)) / LOG2)) + 7) / 8;
        int i14 = (((iCeil + 3) / 4) * 4) + 4;
        byte[] bArrCalculateP_FF1 = calculateP_FF1(i10, (byte) i12, i11, length);
        BigInteger bigIntegerValueOf = BigInteger.valueOf(i10);
        BigInteger[] bigIntegerArrCalculateModUV = calculateModUV(bigIntegerValueOf, i12, i13);
        int i15 = 9;
        short[] sArr3 = sArr;
        short[] sArr4 = sArr2;
        int i16 = i12;
        while (i15 >= 0) {
            int i17 = iCeil;
            int i18 = i14;
            int i19 = i15;
            BigInteger bigInteger = bigIntegerValueOf;
            i16 = i11 - i16;
            str(bigInteger, num(bigInteger, sArr4).subtract(calculateY_FF1(blockCipher, bigInteger, bArr, i17, i18, i19, bArrCalculateP_FF1, sArr3)).mod(bigIntegerArrCalculateModUV[i19 & 1]), i16, sArr4, 0);
            i15 = i19 - 1;
            bigIntegerValueOf = bigInteger;
            short[] sArr5 = sArr4;
            sArr4 = sArr3;
            sArr3 = sArr5;
            i14 = i18;
            iCeil = i17;
        }
        return Arrays.concatenate(sArr3, sArr4);
    }

    private static short[] decFF3_1(BlockCipher blockCipher, int i10, byte[] bArr, int i11, int i12, int i13, short[] sArr, short[] sArr2) {
        BigInteger bigIntegerValueOf = BigInteger.valueOf(i10);
        BigInteger[] bigIntegerArrCalculateModUV = calculateModUV(bigIntegerValueOf, i12, i13);
        rev(sArr);
        rev(sArr2);
        int i14 = 7;
        short[] sArr3 = sArr;
        short[] sArr4 = sArr2;
        while (i14 >= 0) {
            i13 = i11 - i13;
            int i15 = i14 & 1;
            BlockCipher blockCipher2 = blockCipher;
            byte[] bArr2 = bArr;
            str(bigIntegerValueOf, num(bigIntegerValueOf, sArr4).subtract(calculateY_FF3(blockCipher2, bigIntegerValueOf, bArr2, 4 - (i15 * 4), i14, sArr3)).mod(bigIntegerArrCalculateModUV[1 - i15]), i13, sArr4, 0);
            i14--;
            short[] sArr5 = sArr3;
            sArr3 = sArr4;
            sArr4 = sArr5;
            blockCipher = blockCipher2;
            bArr = bArr2;
        }
        rev(sArr3);
        rev(sArr4);
        return Arrays.concatenate(sArr3, sArr4);
    }

    public static byte[] decryptFF1(BlockCipher blockCipher, int i10, byte[] bArr, byte[] bArr2, int i11, int i12) {
        checkArgs(blockCipher, true, i10, bArr2, i11, i12);
        int i13 = i12 / 2;
        int i14 = i12 - i13;
        return toByte(decFF1(blockCipher, i10, bArr, i12, i13, i14, toShort(bArr2, i11, i13), toShort(bArr2, i11 + i13, i14)));
    }

    public static short[] decryptFF1w(BlockCipher blockCipher, int i10, byte[] bArr, short[] sArr, int i11, int i12) {
        checkArgs(blockCipher, true, i10, sArr, i11, i12);
        int i13 = i12 / 2;
        int i14 = i12 - i13;
        short[] sArr2 = new short[i13];
        short[] sArr3 = new short[i14];
        System.arraycopy(sArr, i11, sArr2, 0, i13);
        System.arraycopy(sArr, i11 + i13, sArr3, 0, i14);
        return decFF1(blockCipher, i10, bArr, i12, i13, i14, sArr2, sArr3);
    }

    public static byte[] decryptFF3(BlockCipher blockCipher, int i10, byte[] bArr, byte[] bArr2, int i11, int i12) {
        checkArgs(blockCipher, false, i10, bArr2, i11, i12);
        if (bArr.length == 8) {
            return implDecryptFF3(blockCipher, i10, bArr, bArr2, i11, i12);
        }
        C18246q0.m88765a();
        return null;
    }

    public static byte[] decryptFF3_1(BlockCipher blockCipher, int i10, byte[] bArr, byte[] bArr2, int i11, int i12) {
        checkArgs(blockCipher, false, i10, bArr2, i11, i12);
        if (bArr.length == 7) {
            return implDecryptFF3(blockCipher, i10, calculateTweak64_FF3_1(bArr), bArr2, i11, i12);
        }
        C16412h0.m82600a("tweak should be 56 bits");
        return null;
    }

    public static short[] decryptFF3_1w(BlockCipher blockCipher, int i10, byte[] bArr, short[] sArr, int i11, int i12) {
        checkArgs(blockCipher, false, i10, sArr, i11, i12);
        if (bArr.length == 7) {
            return implDecryptFF3w(blockCipher, i10, calculateTweak64_FF3_1(bArr), sArr, i11, i12);
        }
        C16412h0.m82600a("tweak should be 56 bits");
        return null;
    }

    private static short[] encFF1(BlockCipher blockCipher, int i10, byte[] bArr, int i11, int i12, int i13, short[] sArr, short[] sArr2) {
        int length = bArr.length;
        int iCeil = (((int) Math.ceil((Math.log(i10) * ((double) i13)) / LOG2)) + 7) / 8;
        int i14 = (((iCeil + 3) / 4) * 4) + 4;
        byte[] bArrCalculateP_FF1 = calculateP_FF1(i10, (byte) i12, i11, length);
        BigInteger bigIntegerValueOf = BigInteger.valueOf(i10);
        BigInteger[] bigIntegerArrCalculateModUV = calculateModUV(bigIntegerValueOf, i12, i13);
        short[] sArr3 = sArr;
        short[] sArr4 = sArr2;
        int i15 = i13;
        int i16 = 0;
        while (i16 < 10) {
            BigInteger bigInteger = bigIntegerValueOf;
            i15 = i11 - i15;
            str(bigInteger, num(bigInteger, sArr3).add(calculateY_FF1(blockCipher, bigInteger, bArr, iCeil, i14, i16, bArrCalculateP_FF1, sArr4)).mod(bigIntegerArrCalculateModUV[i16 & 1]), i15, sArr3, 0);
            i16++;
            short[] sArr5 = sArr3;
            sArr3 = sArr4;
            sArr4 = sArr5;
            bigIntegerValueOf = bigInteger;
        }
        return Arrays.concatenate(sArr3, sArr4);
    }

    private static short[] encFF3_1(BlockCipher blockCipher, int i10, byte[] bArr, int i11, int i12, int i13, short[] sArr, short[] sArr2) {
        BigInteger bigIntegerValueOf = BigInteger.valueOf(i10);
        BigInteger[] bigIntegerArrCalculateModUV = calculateModUV(bigIntegerValueOf, i12, i13);
        rev(sArr);
        rev(sArr2);
        int i14 = 0;
        short[] sArr3 = sArr2;
        while (i14 < 8) {
            i12 = i11 - i12;
            int i15 = i14 & 1;
            BlockCipher blockCipher2 = blockCipher;
            byte[] bArr2 = bArr;
            str(bigIntegerValueOf, num(bigIntegerValueOf, sArr).add(calculateY_FF3(blockCipher2, bigIntegerValueOf, bArr2, 4 - (i15 * 4), i14, sArr3)).mod(bigIntegerArrCalculateModUV[1 - i15]), i12, sArr, 0);
            i14++;
            short[] sArr4 = sArr3;
            sArr3 = sArr;
            sArr = sArr4;
            blockCipher = blockCipher2;
            bArr = bArr2;
        }
        rev(sArr);
        rev(sArr3);
        return Arrays.concatenate(sArr, sArr3);
    }

    public static byte[] encryptFF1(BlockCipher blockCipher, int i10, byte[] bArr, byte[] bArr2, int i11, int i12) {
        checkArgs(blockCipher, true, i10, bArr2, i11, i12);
        int i13 = i12 / 2;
        int i14 = i12 - i13;
        return toByte(encFF1(blockCipher, i10, bArr, i12, i13, i14, toShort(bArr2, i11, i13), toShort(bArr2, i11 + i13, i14)));
    }

    public static short[] encryptFF1w(BlockCipher blockCipher, int i10, byte[] bArr, short[] sArr, int i11, int i12) {
        checkArgs(blockCipher, true, i10, sArr, i11, i12);
        int i13 = i12 / 2;
        int i14 = i12 - i13;
        short[] sArr2 = new short[i13];
        short[] sArr3 = new short[i14];
        System.arraycopy(sArr, i11, sArr2, 0, i13);
        System.arraycopy(sArr, i11 + i13, sArr3, 0, i14);
        return encFF1(blockCipher, i10, bArr, i12, i13, i14, sArr2, sArr3);
    }

    public static byte[] encryptFF3(BlockCipher blockCipher, int i10, byte[] bArr, byte[] bArr2, int i11, int i12) {
        checkArgs(blockCipher, false, i10, bArr2, i11, i12);
        if (bArr.length == 8) {
            return implEncryptFF3(blockCipher, i10, bArr, bArr2, i11, i12);
        }
        C18246q0.m88765a();
        return null;
    }

    public static byte[] encryptFF3_1(BlockCipher blockCipher, int i10, byte[] bArr, byte[] bArr2, int i11, int i12) {
        checkArgs(blockCipher, false, i10, bArr2, i11, i12);
        if (bArr.length == 7) {
            return encryptFF3(blockCipher, i10, calculateTweak64_FF3_1(bArr), bArr2, i11, i12);
        }
        C16412h0.m82600a("tweak should be 56 bits");
        return null;
    }

    public static short[] encryptFF3_1w(BlockCipher blockCipher, int i10, byte[] bArr, short[] sArr, int i11, int i12) {
        checkArgs(blockCipher, false, i10, sArr, i11, i12);
        if (bArr.length == 7) {
            return encryptFF3w(blockCipher, i10, calculateTweak64_FF3_1(bArr), sArr, i11, i12);
        }
        C16412h0.m82600a("tweak should be 56 bits");
        return null;
    }

    public static short[] encryptFF3w(BlockCipher blockCipher, int i10, byte[] bArr, short[] sArr, int i11, int i12) {
        checkArgs(blockCipher, false, i10, sArr, i11, i12);
        if (bArr.length == 8) {
            return implEncryptFF3w(blockCipher, i10, bArr, sArr, i11, i12);
        }
        C18246q0.m88765a();
        return null;
    }

    public static byte[] implDecryptFF3(BlockCipher blockCipher, int i10, byte[] bArr, byte[] bArr2, int i11, int i12) {
        int i13 = i12 / 2;
        int i14 = i12 - i13;
        return toByte(decFF3_1(blockCipher, i10, bArr, i12, i13, i14, toShort(bArr2, i11, i14), toShort(bArr2, i11 + i14, i13)));
    }

    public static short[] implDecryptFF3w(BlockCipher blockCipher, int i10, byte[] bArr, short[] sArr, int i11, int i12) {
        int i13 = i12 / 2;
        int i14 = i12 - i13;
        short[] sArr2 = new short[i14];
        short[] sArr3 = new short[i13];
        System.arraycopy(sArr, i11, sArr2, 0, i14);
        System.arraycopy(sArr, i11 + i14, sArr3, 0, i13);
        return decFF3_1(blockCipher, i10, bArr, i12, i13, i14, sArr2, sArr3);
    }

    public static byte[] implEncryptFF3(BlockCipher blockCipher, int i10, byte[] bArr, byte[] bArr2, int i11, int i12) {
        int i13 = i12 / 2;
        int i14 = i12 - i13;
        return toByte(encFF3_1(blockCipher, i10, bArr, i12, i13, i14, toShort(bArr2, i11, i14), toShort(bArr2, i11 + i14, i13)));
    }

    public static short[] implEncryptFF3w(BlockCipher blockCipher, int i10, byte[] bArr, short[] sArr, int i11, int i12) {
        int i13 = i12 / 2;
        int i14 = i12 - i13;
        short[] sArr2 = new short[i14];
        short[] sArr3 = new short[i13];
        System.arraycopy(sArr, i11, sArr2, 0, i14);
        System.arraycopy(sArr, i11 + i14, sArr3, 0, i13);
        return encFF3_1(blockCipher, i10, bArr, i12, i13, i14, sArr2, sArr3);
    }

    public static BigInteger num(BigInteger bigInteger, short[] sArr) {
        BigInteger bigIntegerAdd = BigIntegers.ZERO;
        for (short s10 : sArr) {
            bigIntegerAdd = bigIntegerAdd.multiply(bigInteger).add(BigInteger.valueOf(s10 & 65535));
        }
        return bigIntegerAdd;
    }

    public static byte[] prf(BlockCipher blockCipher, byte[] bArr) {
        if (bArr.length % 16 != 0) {
            C18246q0.m88765a();
            return null;
        }
        int length = bArr.length / 16;
        byte[] bArr2 = new byte[16];
        for (int i10 = 0; i10 < length; i10++) {
            xor(bArr, i10 * 16, bArr2, 0, 16);
            blockCipher.processBlock(bArr2, 0, bArr2, 0);
        }
        return bArr2;
    }

    public static void rev(byte[] bArr) {
        int length = bArr.length / 2;
        int length2 = bArr.length - 1;
        for (int i10 = 0; i10 < length; i10++) {
            byte b10 = bArr[i10];
            int i11 = length2 - i10;
            bArr[i10] = bArr[i11];
            bArr[i11] = b10;
        }
    }

    public static void str(BigInteger bigInteger, BigInteger bigInteger2, int i10, short[] sArr, int i11) {
        if (bigInteger2.signum() < 0) {
            C18246q0.m88765a();
            return;
        }
        for (int i12 = 1; i12 <= i10; i12++) {
            BigInteger[] bigIntegerArrDivideAndRemainder = bigInteger2.divideAndRemainder(bigInteger);
            sArr[(i11 + i10) - i12] = (short) bigIntegerArrDivideAndRemainder[1].intValue();
            bigInteger2 = bigIntegerArrDivideAndRemainder[0];
        }
        if (bigInteger2.signum() == 0) {
            return;
        }
        C18246q0.m88765a();
    }

    private static byte[] toByte(short[] sArr) {
        int length = sArr.length;
        byte[] bArr = new byte[length];
        for (int i10 = 0; i10 != length; i10++) {
            bArr[i10] = (byte) sArr[i10];
        }
        return bArr;
    }

    private static short[] toShort(byte[] bArr, int i10, int i11) {
        short[] sArr = new short[i11];
        for (int i12 = 0; i12 != i11; i12++) {
            sArr[i12] = (short) (bArr[i10 + i12] & 255);
        }
        return sArr;
    }

    public static void xor(byte[] bArr, int i10, byte[] bArr2, int i11, int i12) {
        for (int i13 = 0; i13 < i12; i13++) {
            int i14 = i11 + i13;
            bArr2[i14] = (byte) (bArr2[i14] ^ bArr[i10 + i13]);
        }
    }

    public static void checkArgs(BlockCipher blockCipher, boolean z10, int i10, short[] sArr, int i11, int i12) {
        checkCipher(blockCipher);
        if (i10 < 2 || i10 > 65536) {
            C18246q0.m88765a();
        } else {
            checkData(z10, i10, sArr, i11, i12);
        }
    }

    public static void rev(short[] sArr) {
        int length = sArr.length / 2;
        int length2 = sArr.length - 1;
        for (int i10 = 0; i10 < length; i10++) {
            short s10 = sArr[i10];
            int i11 = length2 - i10;
            sArr[i10] = sArr[i11];
            sArr[i11] = s10;
        }
    }

    public static void checkData(boolean z10, int i10, byte[] bArr, int i11, int i12) {
        checkLength(z10, i10, i12);
        for (int i13 = 0; i13 < i12; i13++) {
            if ((bArr[i11 + i13] & 255) >= i10) {
                C16412h0.m82600a("input data outside of radix");
                return;
            }
        }
    }

    public static BigInteger num(byte[] bArr, int i10, int i11) {
        return new BigInteger(1, Arrays.copyOfRange(bArr, i10, i11 + i10));
    }
}
