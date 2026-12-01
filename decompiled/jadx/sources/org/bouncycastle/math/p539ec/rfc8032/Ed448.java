package org.bouncycastle.math.p539ec.rfc8032;

import com.baidu.p057b.C3582i;
import com.qix.library.command.CommandCode;
import com.qix.library.sdk.BTConstants;
import com.umeng.analytics.pro.C11759a0;
import java.security.SecureRandom;
import org.bouncycastle.crypto.Xof;
import org.bouncycastle.crypto.digests.SHAKEDigest;
import org.bouncycastle.math.p539ec.rfc7748.X448;
import org.bouncycastle.math.p539ec.rfc7748.X448Field;
import org.bouncycastle.math.raw.Nat;
import org.bouncycastle.util.Arrays;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes5.dex */
public abstract class Ed448 {
    private static final int COORD_INTS = 14;
    private static final int C_d = -39081;
    private static final int L4_0 = 43969588;
    private static final int L4_1 = 30366549;
    private static final int L4_2 = 163752818;
    private static final int L4_3 = 258169998;
    private static final int L4_4 = 96434764;
    private static final int L4_5 = 227822194;
    private static final int L4_6 = 149865618;
    private static final int L4_7 = 550336261;
    private static final int L_0 = 78101261;
    private static final int L_1 = 141809365;
    private static final int L_2 = 175155932;
    private static final int L_3 = 64542499;
    private static final int L_4 = 158326419;
    private static final int L_5 = 191173276;
    private static final int L_6 = 104575268;
    private static final int L_7 = 137584065;
    private static final long M26L = 67108863;
    private static final long M28L = 268435455;
    private static final long M32L = 4294967295L;
    private static final int POINT_BYTES = 57;
    private static final int PRECOMP_BLOCKS = 5;
    private static final int PRECOMP_MASK = 15;
    private static final int PRECOMP_POINTS = 16;
    private static final int PRECOMP_SPACING = 18;
    private static final int PRECOMP_TEETH = 5;
    public static final int PREHASH_SIZE = 64;
    public static final int PUBLIC_KEY_SIZE = 57;
    private static final int SCALAR_BYTES = 57;
    private static final int SCALAR_INTS = 14;
    public static final int SECRET_KEY_SIZE = 57;
    public static final int SIGNATURE_SIZE = 114;
    private static final int WNAF_WIDTH_BASE = 7;
    private static final byte[] DOM4_PREFIX = {CommandCode.COMMAND_SHAVE_SWITCH, 105, 103, CommandCode.COMMAND_SEND_STOCK_CONTENT, 100, CommandCode.COMMAND_SET_ALIPAY_INFO, CommandCode.COMMAND_SET_ALIPAY_INFO, CommandCode.COMMAND_RET_BF_DATA};

    /* JADX INFO: renamed from: P */
    private static final int[] f88449P = {-1, -1, -1, -1, -1, -1, -1, -2, -1, -1, -1, -1, -1, -1};

    /* JADX INFO: renamed from: L */
    private static final int[] f88448L = {-1420278541, 595116690, -1916432555, 560775794, -1361693040, -1001465015, 2093622249, -1, -1, -1, -1, -1, -1, 1073741823};
    private static final int[] B_x = {118276190, 40534716, 9670182, 135141552, 85017403, 259173222, 68333082, 171784774, 174973732, 15824510, 73756743, 57518561, 94773951, 248652241, 107736333, 82941708};
    private static final int[] B_y = {36764180, 8885695, 130592152, 20104429, 163904957, 30304195, 121295871, 5901357, 125344798, 171541512, 175338348, 209069246, 3626697, 38307682, 24032956, 110359655};
    private static final Object precompLock = new Object();
    private static PointExt[] precompBaseTable = null;
    private static int[] precompBase = null;

    public static final class Algorithm {
        public static final int Ed448 = 0;
        public static final int Ed448ph = 1;
    }

    /* JADX INFO: renamed from: org.bouncycastle.math.ec.rfc8032.Ed448$F */
    public static class C17333F extends X448Field {
        private C17333F() {
        }
    }

    public static class PointExt {

        /* JADX INFO: renamed from: x */
        int[] f88450x;

        /* JADX INFO: renamed from: y */
        int[] f88451y;

        /* JADX INFO: renamed from: z */
        int[] f88452z;

        private PointExt() {
            this.f88450x = X448Field.create();
            this.f88451y = X448Field.create();
            this.f88452z = X448Field.create();
        }
    }

    public static class PointPrecomp {

        /* JADX INFO: renamed from: x */
        int[] f88453x;

        /* JADX INFO: renamed from: y */
        int[] f88454y;

        private PointPrecomp() {
            this.f88453x = X448Field.create();
            this.f88454y = X448Field.create();
        }
    }

    private static byte[] calculateS(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        int[] iArr = new int[28];
        decodeScalar(bArr, 0, iArr);
        int[] iArr2 = new int[14];
        decodeScalar(bArr2, 0, iArr2);
        int[] iArr3 = new int[14];
        decodeScalar(bArr3, 0, iArr3);
        Nat.mulAddTo(14, iArr2, iArr3, iArr);
        byte[] bArr4 = new byte[114];
        for (int i10 = 0; i10 < 28; i10++) {
            encode32(iArr[i10], bArr4, i10 * 4);
        }
        return reduceScalar(bArr4);
    }

    private static boolean checkContextVar(byte[] bArr) {
        return bArr != null && bArr.length < 256;
    }

    private static int checkPoint(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] iArrCreate = X448Field.create();
        int[] iArrCreate2 = X448Field.create();
        int[] iArrCreate3 = X448Field.create();
        int[] iArrCreate4 = X448Field.create();
        X448Field.sqr(iArr, iArrCreate2);
        X448Field.sqr(iArr2, iArrCreate3);
        X448Field.sqr(iArr3, iArrCreate4);
        X448Field.mul(iArrCreate2, iArrCreate3, iArrCreate);
        X448Field.add(iArrCreate2, iArrCreate3, iArrCreate2);
        X448Field.mul(iArrCreate2, iArrCreate4, iArrCreate2);
        X448Field.sqr(iArrCreate4, iArrCreate4);
        X448Field.mul(iArrCreate, 39081, iArrCreate);
        X448Field.sub(iArrCreate, iArrCreate4, iArrCreate);
        X448Field.add(iArrCreate, iArrCreate2, iArrCreate);
        X448Field.normalize(iArrCreate);
        return X448Field.isZero(iArrCreate);
    }

    private static boolean checkPointVar(byte[] bArr) {
        if ((bArr[56] & 127) != 0) {
            return false;
        }
        int[] iArr = new int[14];
        decode32(bArr, 0, iArr, 0, 14);
        return !Nat.gte(14, iArr, f88449P);
    }

    private static boolean checkScalarVar(byte[] bArr, int[] iArr) {
        if (bArr[56] != 0) {
            return false;
        }
        decodeScalar(bArr, 0, iArr);
        return !Nat.gte(14, iArr, f88448L);
    }

    private static byte[] copy(byte[] bArr, int i10, int i11) {
        byte[] bArr2 = new byte[i11];
        System.arraycopy(bArr, i10, bArr2, 0, i11);
        return bArr2;
    }

    public static Xof createPrehash() {
        return createXof();
    }

    private static Xof createXof() {
        return new SHAKEDigest(256);
    }

    private static int decode16(byte[] bArr, int i10) {
        return ((bArr[i10 + 1] & 255) << 8) | (bArr[i10] & 255);
    }

    private static int decode24(byte[] bArr, int i10) {
        return ((bArr[i10 + 2] & 255) << 16) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8);
    }

    private static int decode32(byte[] bArr, int i10) {
        return (bArr[i10 + 3] << BTConstants.NOTIFY_TYPE_MEITUAN) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
    }

    private static boolean decodePointVar(byte[] bArr, int i10, boolean z10, PointExt pointExt) {
        byte[] bArrCopy = copy(bArr, i10, 57);
        if (!checkPointVar(bArrCopy)) {
            return false;
        }
        byte b10 = bArrCopy[56];
        int i11 = (b10 & 128) >>> 7;
        bArrCopy[56] = (byte) (b10 & 127);
        X448Field.decode(bArrCopy, 0, pointExt.f88451y);
        int[] iArrCreate = X448Field.create();
        int[] iArrCreate2 = X448Field.create();
        X448Field.sqr(pointExt.f88451y, iArrCreate);
        X448Field.mul(iArrCreate, 39081, iArrCreate2);
        X448Field.negate(iArrCreate, iArrCreate);
        X448Field.addOne(iArrCreate);
        X448Field.addOne(iArrCreate2);
        if (!X448Field.sqrtRatioVar(iArrCreate, iArrCreate2, pointExt.f88450x)) {
            return false;
        }
        X448Field.normalize(pointExt.f88450x);
        if (i11 == 1 && X448Field.isZeroVar(pointExt.f88450x)) {
            return false;
        }
        int[] iArr = pointExt.f88450x;
        if (z10 ^ (i11 != (iArr[0] & 1))) {
            X448Field.negate(iArr, iArr);
        }
        pointExtendXY(pointExt);
        return true;
    }

    private static void decodeScalar(byte[] bArr, int i10, int[] iArr) {
        decode32(bArr, i10, iArr, 0, 14);
    }

    private static void dom4(Xof xof, byte b10, byte[] bArr) {
        byte[] bArr2 = DOM4_PREFIX;
        int length = bArr2.length;
        int i10 = length + 2;
        int length2 = bArr.length + i10;
        byte[] bArr3 = new byte[length2];
        System.arraycopy(bArr2, 0, bArr3, 0, length);
        bArr3[length] = b10;
        bArr3[length + 1] = (byte) bArr.length;
        System.arraycopy(bArr, 0, bArr3, i10, bArr.length);
        xof.update(bArr3, 0, length2);
    }

    private static void encode24(int i10, byte[] bArr, int i11) {
        bArr[i11] = (byte) i10;
        bArr[i11 + 1] = (byte) (i10 >>> 8);
        bArr[i11 + 2] = (byte) (i10 >>> 16);
    }

    private static void encode32(int i10, byte[] bArr, int i11) {
        bArr[i11] = (byte) i10;
        bArr[i11 + 1] = (byte) (i10 >>> 8);
        bArr[i11 + 2] = (byte) (i10 >>> 16);
        bArr[i11 + 3] = (byte) (i10 >>> 24);
    }

    private static void encode56(long j10, byte[] bArr, int i10) {
        encode32((int) j10, bArr, i10);
        encode24((int) (j10 >>> 32), bArr, i10 + 4);
    }

    private static int encodePoint(PointExt pointExt, byte[] bArr, int i10) {
        int[] iArrCreate = X448Field.create();
        int[] iArrCreate2 = X448Field.create();
        X448Field.inv(pointExt.f88452z, iArrCreate2);
        X448Field.mul(pointExt.f88450x, iArrCreate2, iArrCreate);
        X448Field.mul(pointExt.f88451y, iArrCreate2, iArrCreate2);
        X448Field.normalize(iArrCreate);
        X448Field.normalize(iArrCreate2);
        int iCheckPoint = checkPoint(iArrCreate, iArrCreate2);
        X448Field.encode(iArrCreate2, bArr, i10);
        bArr[i10 + 56] = (byte) ((iArrCreate[0] & 1) << 7);
        return iCheckPoint;
    }

    public static void generatePrivateKey(SecureRandom secureRandom, byte[] bArr) {
        secureRandom.nextBytes(bArr);
    }

    public static void generatePublicKey(byte[] bArr, int i10, byte[] bArr2, int i11) {
        Xof xofCreateXof = createXof();
        byte[] bArr3 = new byte[114];
        xofCreateXof.update(bArr, i10, 57);
        xofCreateXof.doFinal(bArr3, 0, 114);
        byte[] bArr4 = new byte[57];
        pruneScalar(bArr3, 0, bArr4);
        scalarMultBaseEncoded(bArr4, bArr2, i11);
    }

    private static int getWindow4(int[] iArr, int i10) {
        return (iArr[i10 >>> 3] >>> ((i10 & 7) << 2)) & 15;
    }

    private static byte[] getWnafVar(int[] iArr, int i10) {
        int[] iArr2 = new int[28];
        int i11 = 0;
        int i12 = 14;
        int i13 = 28;
        int i14 = 0;
        while (true) {
            i12--;
            if (i12 < 0) {
                break;
            }
            int i15 = iArr[i12];
            iArr2[i13 - 1] = (i14 << 16) | (i15 >>> 16);
            i13 -= 2;
            iArr2[i13] = i15;
            i14 = i15;
        }
        byte[] bArr = new byte[447];
        int i16 = 32 - i10;
        int i17 = 0;
        int i18 = 0;
        while (i11 < 28) {
            int i19 = iArr2[i11];
            while (i17 < 16) {
                int i20 = i19 >>> i17;
                if ((i20 & 1) == i18) {
                    i17++;
                } else {
                    int i21 = (i20 | 1) << i16;
                    bArr[(i11 << 4) + i17] = (byte) (i21 >> i16);
                    i17 += i10;
                    i18 = i21 >>> 31;
                }
            }
            i11++;
            i17 -= 16;
        }
        return bArr;
    }

    private static void implSign(byte[] bArr, int i10, byte[] bArr2, byte b10, byte[] bArr3, int i11, int i12, byte[] bArr4, int i13) {
        if (!checkContextVar(bArr2)) {
            C16412h0.m82600a("ctx");
            return;
        }
        Xof xofCreateXof = createXof();
        byte[] bArr5 = new byte[114];
        xofCreateXof.update(bArr, i10, 57);
        xofCreateXof.doFinal(bArr5, 0, 114);
        byte[] bArr6 = new byte[57];
        pruneScalar(bArr5, 0, bArr6);
        byte[] bArr7 = new byte[57];
        scalarMultBaseEncoded(bArr6, bArr7, 0);
        implSign(xofCreateXof, bArr5, bArr6, bArr7, 0, bArr2, b10, bArr3, i11, i12, bArr4, i13);
    }

    private static boolean implVerify(byte[] bArr, int i10, byte[] bArr2, int i11, byte[] bArr3, byte b10, byte[] bArr4, int i12, int i13) {
        if (!checkContextVar(bArr3)) {
            C16412h0.m82600a("ctx");
            return false;
        }
        byte[] bArrCopy = copy(bArr, i10, 57);
        byte[] bArrCopy2 = copy(bArr, i10 + 57, 57);
        if (!checkPointVar(bArrCopy)) {
            return false;
        }
        int[] iArr = new int[14];
        if (!checkScalarVar(bArrCopy2, iArr)) {
            return false;
        }
        PointExt pointExt = new PointExt();
        if (!decodePointVar(bArr2, i11, true, pointExt)) {
            return false;
        }
        Xof xofCreateXof = createXof();
        byte[] bArr5 = new byte[114];
        dom4(xofCreateXof, b10, bArr3);
        xofCreateXof.update(bArrCopy, 0, 57);
        xofCreateXof.update(bArr2, i11, 57);
        xofCreateXof.update(bArr4, i12, i13);
        xofCreateXof.doFinal(bArr5, 0, 114);
        int[] iArr2 = new int[14];
        decodeScalar(reduceScalar(bArr5), 0, iArr2);
        PointExt pointExt2 = new PointExt();
        scalarMultStrausVar(iArr, iArr2, pointExt, pointExt2);
        byte[] bArr6 = new byte[57];
        return encodePoint(pointExt2, bArr6, 0) != 0 && Arrays.areEqual(bArr6, bArrCopy);
    }

    private static boolean isNeutralElementVar(int[] iArr, int[] iArr2, int[] iArr3) {
        return X448Field.isZeroVar(iArr) && X448Field.areEqualVar(iArr2, iArr3);
    }

    private static void pointAdd(PointExt pointExt, PointExt pointExt2) {
        int[] iArrCreate = X448Field.create();
        int[] iArrCreate2 = X448Field.create();
        int[] iArrCreate3 = X448Field.create();
        int[] iArrCreate4 = X448Field.create();
        int[] iArrCreate5 = X448Field.create();
        int[] iArrCreate6 = X448Field.create();
        int[] iArrCreate7 = X448Field.create();
        int[] iArrCreate8 = X448Field.create();
        X448Field.mul(pointExt.f88452z, pointExt2.f88452z, iArrCreate);
        X448Field.sqr(iArrCreate, iArrCreate2);
        X448Field.mul(pointExt.f88450x, pointExt2.f88450x, iArrCreate3);
        X448Field.mul(pointExt.f88451y, pointExt2.f88451y, iArrCreate4);
        X448Field.mul(iArrCreate3, iArrCreate4, iArrCreate5);
        X448Field.mul(iArrCreate5, 39081, iArrCreate5);
        X448Field.add(iArrCreate2, iArrCreate5, iArrCreate6);
        X448Field.sub(iArrCreate2, iArrCreate5, iArrCreate7);
        X448Field.add(pointExt.f88450x, pointExt.f88451y, iArrCreate2);
        X448Field.add(pointExt2.f88450x, pointExt2.f88451y, iArrCreate5);
        X448Field.mul(iArrCreate2, iArrCreate5, iArrCreate8);
        X448Field.add(iArrCreate4, iArrCreate3, iArrCreate2);
        X448Field.sub(iArrCreate4, iArrCreate3, iArrCreate5);
        X448Field.carry(iArrCreate2);
        X448Field.sub(iArrCreate8, iArrCreate2, iArrCreate8);
        X448Field.mul(iArrCreate8, iArrCreate, iArrCreate8);
        X448Field.mul(iArrCreate5, iArrCreate, iArrCreate5);
        X448Field.mul(iArrCreate6, iArrCreate8, pointExt2.f88450x);
        X448Field.mul(iArrCreate5, iArrCreate7, pointExt2.f88451y);
        X448Field.mul(iArrCreate6, iArrCreate7, pointExt2.f88452z);
    }

    private static void pointAddPrecomp(PointPrecomp pointPrecomp, PointExt pointExt) {
        int[] iArrCreate = X448Field.create();
        int[] iArrCreate2 = X448Field.create();
        int[] iArrCreate3 = X448Field.create();
        int[] iArrCreate4 = X448Field.create();
        int[] iArrCreate5 = X448Field.create();
        int[] iArrCreate6 = X448Field.create();
        int[] iArrCreate7 = X448Field.create();
        X448Field.sqr(pointExt.f88452z, iArrCreate);
        X448Field.mul(pointPrecomp.f88453x, pointExt.f88450x, iArrCreate2);
        X448Field.mul(pointPrecomp.f88454y, pointExt.f88451y, iArrCreate3);
        X448Field.mul(iArrCreate2, iArrCreate3, iArrCreate4);
        X448Field.mul(iArrCreate4, 39081, iArrCreate4);
        X448Field.add(iArrCreate, iArrCreate4, iArrCreate5);
        X448Field.sub(iArrCreate, iArrCreate4, iArrCreate6);
        X448Field.add(pointPrecomp.f88453x, pointPrecomp.f88454y, iArrCreate);
        X448Field.add(pointExt.f88450x, pointExt.f88451y, iArrCreate4);
        X448Field.mul(iArrCreate, iArrCreate4, iArrCreate7);
        X448Field.add(iArrCreate3, iArrCreate2, iArrCreate);
        X448Field.sub(iArrCreate3, iArrCreate2, iArrCreate4);
        X448Field.carry(iArrCreate);
        X448Field.sub(iArrCreate7, iArrCreate, iArrCreate7);
        X448Field.mul(iArrCreate7, pointExt.f88452z, iArrCreate7);
        X448Field.mul(iArrCreate4, pointExt.f88452z, iArrCreate4);
        X448Field.mul(iArrCreate5, iArrCreate7, pointExt.f88450x);
        X448Field.mul(iArrCreate4, iArrCreate6, pointExt.f88451y);
        X448Field.mul(iArrCreate5, iArrCreate6, pointExt.f88452z);
    }

    private static void pointAddVar(boolean z10, PointExt pointExt, PointExt pointExt2) {
        int[] iArr;
        int[] iArr2;
        int[] iArr3;
        int[] iArr4;
        int[] iArrCreate = X448Field.create();
        int[] iArrCreate2 = X448Field.create();
        int[] iArrCreate3 = X448Field.create();
        int[] iArrCreate4 = X448Field.create();
        int[] iArrCreate5 = X448Field.create();
        int[] iArrCreate6 = X448Field.create();
        int[] iArrCreate7 = X448Field.create();
        int[] iArrCreate8 = X448Field.create();
        if (z10) {
            X448Field.sub(pointExt.f88451y, pointExt.f88450x, iArrCreate8);
            iArr2 = iArrCreate2;
            iArr = iArrCreate5;
            iArr4 = iArrCreate6;
            iArr3 = iArrCreate7;
        } else {
            X448Field.add(pointExt.f88451y, pointExt.f88450x, iArrCreate8);
            iArr = iArrCreate2;
            iArr2 = iArrCreate5;
            iArr3 = iArrCreate6;
            iArr4 = iArrCreate7;
        }
        X448Field.mul(pointExt.f88452z, pointExt2.f88452z, iArrCreate);
        X448Field.sqr(iArrCreate, iArrCreate2);
        X448Field.mul(pointExt.f88450x, pointExt2.f88450x, iArrCreate3);
        X448Field.mul(pointExt.f88451y, pointExt2.f88451y, iArrCreate4);
        X448Field.mul(iArrCreate3, iArrCreate4, iArrCreate5);
        X448Field.mul(iArrCreate5, 39081, iArrCreate5);
        X448Field.add(iArrCreate2, iArrCreate5, iArr3);
        X448Field.sub(iArrCreate2, iArrCreate5, iArr4);
        X448Field.add(pointExt2.f88450x, pointExt2.f88451y, iArrCreate5);
        X448Field.mul(iArrCreate8, iArrCreate5, iArrCreate8);
        X448Field.add(iArrCreate4, iArrCreate3, iArr);
        X448Field.sub(iArrCreate4, iArrCreate3, iArr2);
        X448Field.carry(iArr);
        X448Field.sub(iArrCreate8, iArrCreate2, iArrCreate8);
        X448Field.mul(iArrCreate8, iArrCreate, iArrCreate8);
        X448Field.mul(iArrCreate5, iArrCreate, iArrCreate5);
        X448Field.mul(iArrCreate6, iArrCreate8, pointExt2.f88450x);
        X448Field.mul(iArrCreate5, iArrCreate7, pointExt2.f88451y);
        X448Field.mul(iArrCreate6, iArrCreate7, pointExt2.f88452z);
    }

    private static void pointCopy(PointExt pointExt, PointExt pointExt2) {
        X448Field.copy(pointExt.f88450x, 0, pointExt2.f88450x, 0);
        X448Field.copy(pointExt.f88451y, 0, pointExt2.f88451y, 0);
        X448Field.copy(pointExt.f88452z, 0, pointExt2.f88452z, 0);
    }

    private static void pointDouble(PointExt pointExt) {
        int[] iArrCreate = X448Field.create();
        int[] iArrCreate2 = X448Field.create();
        int[] iArrCreate3 = X448Field.create();
        int[] iArrCreate4 = X448Field.create();
        int[] iArrCreate5 = X448Field.create();
        int[] iArrCreate6 = X448Field.create();
        X448Field.add(pointExt.f88450x, pointExt.f88451y, iArrCreate);
        X448Field.sqr(iArrCreate, iArrCreate);
        X448Field.sqr(pointExt.f88450x, iArrCreate2);
        X448Field.sqr(pointExt.f88451y, iArrCreate3);
        X448Field.add(iArrCreate2, iArrCreate3, iArrCreate4);
        X448Field.carry(iArrCreate4);
        X448Field.sqr(pointExt.f88452z, iArrCreate5);
        X448Field.add(iArrCreate5, iArrCreate5, iArrCreate5);
        X448Field.carry(iArrCreate5);
        X448Field.sub(iArrCreate4, iArrCreate5, iArrCreate6);
        X448Field.sub(iArrCreate, iArrCreate4, iArrCreate);
        X448Field.sub(iArrCreate2, iArrCreate3, iArrCreate2);
        X448Field.mul(iArrCreate, iArrCreate6, pointExt.f88450x);
        X448Field.mul(iArrCreate4, iArrCreate2, pointExt.f88451y);
        X448Field.mul(iArrCreate4, iArrCreate6, pointExt.f88452z);
    }

    private static void pointExtendXY(PointExt pointExt) {
        X448Field.one(pointExt.f88452z);
    }

    private static void pointLookup(int[] iArr, int i10, int[] iArr2, PointExt pointExt) {
        int window4 = getWindow4(iArr, i10);
        int i11 = (window4 >>> 3) ^ 1;
        int i12 = (window4 ^ (-i11)) & 7;
        int i13 = 0;
        for (int i14 = 0; i14 < 8; i14++) {
            int i15 = ((i14 ^ i12) - 1) >> 31;
            X448Field.cmov(i15, iArr2, i13, pointExt.f88450x, 0);
            X448Field.cmov(i15, iArr2, i13 + 16, pointExt.f88451y, 0);
            X448Field.cmov(i15, iArr2, i13 + 32, pointExt.f88452z, 0);
            i13 += 48;
        }
        X448Field.cnegate(i11, pointExt.f88450x);
    }

    private static int[] pointPrecompute(PointExt pointExt, int i10) {
        PointExt pointExtPointCopy = pointCopy(pointExt);
        PointExt pointExtPointCopy2 = pointCopy(pointExtPointCopy);
        pointDouble(pointExtPointCopy2);
        int[] iArrCreateTable = X448Field.createTable(i10 * 3);
        int i11 = 0;
        int i12 = 0;
        while (true) {
            X448Field.copy(pointExtPointCopy.f88450x, 0, iArrCreateTable, i11);
            X448Field.copy(pointExtPointCopy.f88451y, 0, iArrCreateTable, i11 + 16);
            X448Field.copy(pointExtPointCopy.f88452z, 0, iArrCreateTable, i11 + 32);
            i11 += 48;
            i12++;
            if (i12 == i10) {
                return iArrCreateTable;
            }
            pointAdd(pointExtPointCopy2, pointExtPointCopy);
        }
    }

    private static PointExt[] pointPrecomputeVar(PointExt pointExt, int i10) {
        PointExt pointExtPointCopy = pointCopy(pointExt);
        pointDouble(pointExtPointCopy);
        PointExt[] pointExtArr = new PointExt[i10];
        pointExtArr[0] = pointCopy(pointExt);
        for (int i11 = 1; i11 < i10; i11++) {
            PointExt pointExtPointCopy2 = pointCopy(pointExtArr[i11 - 1]);
            pointExtArr[i11] = pointExtPointCopy2;
            pointAddVar(false, pointExtPointCopy, pointExtPointCopy2);
        }
        return pointExtArr;
    }

    private static void pointSetNeutral(PointExt pointExt) {
        X448Field.zero(pointExt.f88450x);
        X448Field.one(pointExt.f88451y);
        X448Field.one(pointExt.f88452z);
    }

    public static void precompute() {
        synchronized (precompLock) {
            try {
                if (precompBase == null) {
                    PointExt pointExt = new PointExt();
                    X448Field.copy(B_x, 0, pointExt.f88450x, 0);
                    X448Field.copy(B_y, 0, pointExt.f88451y, 0);
                    pointExtendXY(pointExt);
                    precompBaseTable = pointPrecomputeVar(pointExt, 32);
                    precompBase = X448Field.createTable(160);
                    int i10 = 0;
                    for (int i11 = 0; i11 < 5; i11++) {
                        PointExt[] pointExtArr = new PointExt[5];
                        PointExt pointExt2 = new PointExt();
                        pointSetNeutral(pointExt2);
                        int i12 = 0;
                        while (true) {
                            if (i12 >= 5) {
                                break;
                            }
                            pointAddVar(true, pointExt, pointExt2);
                            pointDouble(pointExt);
                            pointExtArr[i12] = pointCopy(pointExt);
                            if (i11 + i12 != 8) {
                                for (int i13 = 1; i13 < 18; i13++) {
                                    pointDouble(pointExt);
                                }
                            }
                            i12++;
                        }
                        PointExt[] pointExtArr2 = new PointExt[16];
                        pointExtArr2[0] = pointExt2;
                        int i14 = 1;
                        for (int i15 = 0; i15 < 4; i15++) {
                            int i16 = 1 << i15;
                            int i17 = 0;
                            while (i17 < i16) {
                                PointExt pointExtPointCopy = pointCopy(pointExtArr2[i14 - i16]);
                                pointExtArr2[i14] = pointExtPointCopy;
                                pointAddVar(false, pointExtArr[i15], pointExtPointCopy);
                                i17++;
                                i14++;
                            }
                        }
                        int[] iArrCreateTable = X448Field.createTable(16);
                        int[] iArrCreate = X448Field.create();
                        X448Field.copy(pointExtArr2[0].f88452z, 0, iArrCreate, 0);
                        X448Field.copy(iArrCreate, 0, iArrCreateTable, 0);
                        int i18 = 0;
                        while (true) {
                            int i19 = i18 + 1;
                            if (i19 >= 16) {
                                break;
                            }
                            X448Field.mul(iArrCreate, pointExtArr2[i19].f88452z, iArrCreate);
                            X448Field.copy(iArrCreate, 0, iArrCreateTable, i19 * 16);
                            i18 = i19;
                        }
                        X448Field.invVar(iArrCreate, iArrCreate);
                        int[] iArrCreate2 = X448Field.create();
                        while (i18 > 0) {
                            int i20 = i18 - 1;
                            X448Field.copy(iArrCreateTable, i20 * 16, iArrCreate2, 0);
                            X448Field.mul(iArrCreate2, iArrCreate, iArrCreate2);
                            X448Field.copy(iArrCreate2, 0, iArrCreateTable, i18 * 16);
                            X448Field.mul(iArrCreate, pointExtArr2[i18].f88452z, iArrCreate);
                            i18 = i20;
                        }
                        X448Field.copy(iArrCreate, 0, iArrCreateTable, 0);
                        for (int i21 = 0; i21 < 16; i21++) {
                            PointExt pointExt3 = pointExtArr2[i21];
                            X448Field.copy(iArrCreateTable, i21 * 16, pointExt3.f88452z, 0);
                            int[] iArr = pointExt3.f88450x;
                            X448Field.mul(iArr, pointExt3.f88452z, iArr);
                            int[] iArr2 = pointExt3.f88451y;
                            X448Field.mul(iArr2, pointExt3.f88452z, iArr2);
                            X448Field.copy(pointExt3.f88450x, 0, precompBase, i10);
                            X448Field.copy(pointExt3.f88451y, 0, precompBase, i10 + 16);
                            i10 += 32;
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private static void pruneScalar(byte[] bArr, int i10, byte[] bArr2) {
        System.arraycopy(bArr, i10, bArr2, 0, 56);
        bArr2[0] = (byte) (bArr2[0] & 252);
        bArr2[55] = (byte) (bArr2[55] | 128);
        bArr2[56] = 0;
    }

    private static byte[] reduceScalar(byte[] bArr) {
        long jDecode32 = ((long) decode32(bArr, 0)) & M32L;
        long jDecode24 = ((long) (decode24(bArr, 4) << 4)) & M32L;
        long jDecode33 = ((long) decode32(bArr, 7)) & M32L;
        long jDecode25 = ((long) (decode24(bArr, 11) << 4)) & M32L;
        long jDecode34 = ((long) decode32(bArr, 14)) & M32L;
        long jDecode26 = ((long) (decode24(bArr, 18) << 4)) & M32L;
        long jDecode35 = ((long) decode32(bArr, 21)) & M32L;
        long jDecode27 = ((long) (decode24(bArr, 25) << 4)) & M32L;
        long jDecode36 = ((long) decode32(bArr, 28)) & M32L;
        long jDecode28 = ((long) (decode24(bArr, 32) << 4)) & M32L;
        long jDecode37 = ((long) decode32(bArr, 35)) & M32L;
        long jDecode29 = ((long) (decode24(bArr, 39) << 4)) & M32L;
        long jDecode38 = ((long) decode32(bArr, 42)) & M32L;
        long jDecode210 = ((long) (decode24(bArr, 46) << 4)) & M32L;
        long jDecode39 = ((long) decode32(bArr, 49)) & M32L;
        long jDecode211 = ((long) (decode24(bArr, 53) << 4)) & M32L;
        long jDecode310 = ((long) decode32(bArr, 56)) & M32L;
        long jDecode212 = ((long) (decode24(bArr, 60) << 4)) & M32L;
        long jDecode311 = ((long) decode32(bArr, 63)) & M32L;
        long jDecode213 = ((long) (decode24(bArr, 67) << 4)) & M32L;
        long jDecode312 = ((long) decode32(bArr, 70)) & M32L;
        long jDecode214 = ((long) (decode24(bArr, 74) << 4)) & M32L;
        long jDecode313 = ((long) decode32(bArr, 77)) & M32L;
        long jDecode215 = ((long) (decode24(bArr, 81) << 4)) & M32L;
        long jDecode314 = decode32(bArr, 84);
        long j10 = jDecode314 & M32L;
        long jDecode216 = ((long) (decode24(bArr, 88) << 4)) & M32L;
        long jDecode315 = decode32(bArr, 91);
        long j11 = jDecode315 & M32L;
        long jDecode217 = ((long) (decode24(bArr, 95) << 4)) & M32L;
        long jDecode316 = decode32(bArr, 98);
        long j12 = jDecode316 & M32L;
        long jDecode218 = ((long) (decode24(bArr, 102) << 4)) & M32L;
        long jDecode317 = decode32(bArr, 105);
        long j13 = jDecode317 & M32L;
        long jDecode219 = ((long) (decode24(bArr, 109) << 4)) & M32L;
        long jDecode16 = ((long) decode16(bArr, 112)) & M32L;
        long j14 = jDecode219 + (j13 >>> 28);
        long j15 = jDecode317 & M28L;
        long j16 = jDecode214 + (jDecode16 * 227822194) + (j14 * 149865618);
        long j17 = jDecode313 + (jDecode16 * 149865618) + (j14 * 550336261);
        long j18 = jDecode211 + (j14 * 43969588) + (j15 * 30366549);
        long j19 = jDecode310 + (jDecode16 * 43969588) + (j14 * 30366549) + (j15 * 163752818);
        long j20 = jDecode212 + (jDecode16 * 30366549) + (j14 * 163752818) + (j15 * 258169998);
        long j21 = jDecode311 + (jDecode16 * 163752818) + (j14 * 258169998) + (j15 * 96434764);
        long j22 = jDecode213 + (jDecode16 * 258169998) + (j14 * 96434764) + (j15 * 227822194);
        long j23 = jDecode312 + (jDecode16 * 96434764) + (j14 * 227822194) + (j15 * 149865618);
        long j24 = jDecode218 + (j12 >>> 28);
        long j25 = jDecode316 & M28L;
        long j26 = j22 + (j24 * 149865618);
        long j27 = j23 + (j24 * 550336261);
        long j28 = jDecode210 + (j24 * 43969588) + (j25 * 30366549);
        long j29 = jDecode39 + (j15 * 43969588) + (j24 * 30366549) + (j25 * 163752818);
        long j30 = j18 + (j24 * 163752818) + (j25 * 258169998);
        long j31 = j19 + (j24 * 258169998) + (j25 * 96434764);
        long j32 = j20 + (j24 * 96434764) + (j25 * 227822194);
        long j33 = j21 + (j24 * 227822194) + (j25 * 149865618);
        long j34 = jDecode217 + (j11 >>> 28);
        long j35 = jDecode315 & M28L;
        long j36 = j33 + (j34 * 550336261);
        long j37 = jDecode29 + (j34 * 43969588) + (j35 * 30366549);
        long j38 = jDecode38 + (j25 * 43969588) + (j34 * 30366549) + (j35 * 163752818);
        long j39 = j28 + (j34 * 163752818) + (j35 * 258169998);
        long j40 = j29 + (j34 * 258169998) + (j35 * 96434764);
        long j41 = j30 + (j34 * 96434764) + (j35 * 227822194);
        long j42 = j31 + (j34 * 227822194) + (j35 * 149865618);
        long j43 = j32 + (j34 * 149865618) + (j35 * 550336261);
        long j44 = jDecode216 + (j10 >>> 28);
        long j45 = jDecode314 & M28L;
        long j46 = j16 + (j15 * 550336261) + (j27 >>> 28);
        long j47 = j27 & M28L;
        long j48 = j17 + (j46 >>> 28);
        long j49 = j46 & M28L;
        long j50 = jDecode215 + (jDecode16 * 550336261) + (j48 >>> 28);
        long j51 = j48 & M28L;
        long j52 = j45 + (j50 >>> 28);
        long j53 = j50 & M28L;
        long j54 = j39 + (j44 * 96434764) + (j52 * 227822194) + (j53 * 149865618);
        long j55 = j40 + (j44 * 227822194) + (j52 * 149865618) + (j53 * 550336261);
        long j56 = jDecode27 + (j53 * 43969588) + (j51 * 30366549);
        long j57 = jDecode36 + (j52 * 43969588) + (j53 * 30366549) + (j51 * 163752818);
        long j58 = jDecode28 + (j44 * 43969588) + (j52 * 30366549) + (j53 * 163752818) + (j51 * 258169998);
        long j59 = jDecode37 + (j35 * 43969588) + (j44 * 30366549) + (j52 * 163752818) + (j53 * 258169998) + (j51 * 96434764);
        long j60 = j37 + (j44 * 163752818) + (j52 * 258169998) + (j53 * 96434764) + (j51 * 227822194);
        long j61 = j38 + (j44 * 258169998) + (j52 * 96434764) + (j53 * 227822194) + (j51 * 149865618);
        long j62 = j36 + (j43 >>> 28);
        long j63 = j43 & M28L;
        long j64 = j26 + (j25 * 550336261) + (j62 >>> 28);
        long j65 = j62 & M28L;
        long j66 = j47 + (j64 >>> 28);
        long j67 = j64 & M28L;
        long j68 = j49 + (j66 >>> 28);
        long j69 = j66 & M28L;
        long j70 = jDecode25 + (j67 * 43969588);
        long j71 = jDecode34 + (j69 * 43969588) + (j67 * 30366549);
        long j72 = jDecode26 + (j68 * 43969588) + (j69 * 30366549) + (j67 * 163752818);
        long j73 = jDecode35 + (j51 * 43969588) + (j68 * 30366549) + (j69 * 163752818) + (j67 * 258169998);
        long j74 = j56 + (j68 * 163752818) + (j69 * 258169998) + (j67 * 96434764);
        long j75 = j57 + (j68 * 258169998) + (j69 * 96434764) + (j67 * 227822194);
        long j76 = j58 + (j68 * 96434764) + (j69 * 227822194) + (j67 * 149865618);
        long j77 = j59 + (j68 * 227822194) + (j69 * 149865618) + (j67 * 550336261);
        long j78 = j41 + (j44 * 149865618) + (j52 * 550336261) + (j55 >>> 28);
        long j79 = j55 & M28L;
        long j80 = j42 + (j44 * 550336261) + (j78 >>> 28);
        long j81 = j78 & M28L;
        long j82 = j63 + (j80 >>> 28);
        long j83 = j80 & M28L;
        long j84 = j65 + (j82 >>> 28);
        long j85 = j82 & M28L;
        long j86 = j78 & M26L;
        long j87 = (j83 * 4) + (j81 >>> 26) + 1;
        long j88 = jDecode32 + (78101261 * j87);
        long j89 = jDecode33 + (j84 * 43969588) + (30366549 * j85) + (175155932 * j87);
        long j90 = j70 + (j84 * 30366549) + (163752818 * j85) + (64542499 * j87);
        long j91 = j71 + (j84 * 163752818) + (258169998 * j85) + (158326419 * j87);
        long j92 = j72 + (j84 * 258169998) + (96434764 * j85) + (191173276 * j87);
        long j93 = j73 + (j84 * 96434764) + (227822194 * j85) + (104575268 * j87);
        long j94 = j74 + (j84 * 227822194) + (149865618 * j85) + (j87 * 137584065);
        long j95 = jDecode24 + (43969588 * j85) + (141809365 * j87) + (j88 >>> 28);
        long j96 = j88 & M28L;
        long j97 = j89 + (j95 >>> 28);
        long j98 = j95 & M28L;
        long j99 = j90 + (j97 >>> 28);
        long j100 = j97 & M28L;
        long j101 = j91 + (j99 >>> 28);
        long j102 = j99 & M28L;
        long j103 = j92 + (j101 >>> 28);
        long j104 = j101 & M28L;
        long j105 = j93 + (j103 >>> 28);
        long j106 = j103 & M28L;
        long j107 = j94 + (j105 >>> 28);
        long j108 = j105 & M28L;
        long j109 = j75 + (j84 * 149865618) + (j85 * 550336261) + (j107 >>> 28);
        long j110 = j107 & M28L;
        long j111 = j76 + (j84 * 550336261) + (j109 >>> 28);
        long j112 = j109 & M28L;
        long j113 = j77 + (j111 >>> 28);
        long j114 = j111 & M28L;
        long j115 = j60 + (j68 * 149865618) + (j69 * 550336261) + (j113 >>> 28);
        long j116 = j113 & M28L;
        long j117 = j61 + (j68 * 550336261) + (j115 >>> 28);
        long j118 = j115 & M28L;
        long j119 = j54 + (j51 * 550336261) + (j117 >>> 28);
        long j120 = j117 & M28L;
        long j121 = j79 + (j119 >>> 28);
        long j122 = j119 & M28L;
        long j123 = j86 + (j121 >>> 28);
        long j124 = j121 & M28L;
        long j125 = j123 & M26L;
        long j126 = (j123 >>> 26) - 1;
        long j127 = j96 - (j126 & 78101261);
        long j128 = (j98 - (j126 & 141809365)) + (j127 >> 28);
        long j129 = j127 & M28L;
        long j130 = (j100 - (j126 & 175155932)) + (j128 >> 28);
        long j131 = j128 & M28L;
        long j132 = (j102 - (j126 & 64542499)) + (j130 >> 28);
        long j133 = j130 & M28L;
        long j134 = (j104 - (j126 & 158326419)) + (j132 >> 28);
        long j135 = j132 & M28L;
        long j136 = (j106 - (j126 & 191173276)) + (j134 >> 28);
        long j137 = j134 & M28L;
        long j138 = (j108 - (j126 & 104575268)) + (j136 >> 28);
        long j139 = j136 & M28L;
        long j140 = (j110 - (j126 & 137584065)) + (j138 >> 28);
        long j141 = j138 & M28L;
        long j142 = j112 + (j140 >> 28);
        long j143 = j140 & M28L;
        long j144 = j114 + (j142 >> 28);
        long j145 = j142 & M28L;
        long j146 = j116 + (j144 >> 28);
        long j147 = j144 & M28L;
        long j148 = j118 + (j146 >> 28);
        long j149 = j146 & M28L;
        long j150 = j120 + (j148 >> 28);
        long j151 = j148 & M28L;
        long j152 = j122 + (j150 >> 28);
        long j153 = j150 & M28L;
        long j154 = j124 + (j152 >> 28);
        long j155 = j152 & M28L;
        long j156 = j125 + (j154 >> 28);
        long j157 = j154 & M28L;
        byte[] bArr2 = new byte[57];
        encode56(j129 | (j131 << 28), bArr2, 0);
        encode56(j133 | (j135 << 28), bArr2, 7);
        encode56((j139 << 28) | j137, bArr2, 14);
        encode56((j143 << 28) | j141, bArr2, 21);
        encode56((j147 << 28) | j145, bArr2, 28);
        encode56(j149 | (j151 << 28), bArr2, 35);
        encode56(j153 | (j155 << 28), bArr2, 42);
        encode56(j157 | (j156 << 28), bArr2, 49);
        return bArr2;
    }

    private static void scalarMult(byte[] bArr, PointExt pointExt, PointExt pointExt2) {
        int[] iArr = new int[14];
        decodeScalar(bArr, 0, iArr);
        Nat.shiftDownBits(14, iArr, 2, 0);
        Nat.cadd(14, (~iArr[0]) & 1, iArr, f88448L, iArr);
        Nat.shiftDownBit(14, iArr, 1);
        int[] iArrPointPrecompute = pointPrecompute(pointExt, 8);
        PointExt pointExt3 = new PointExt();
        pointLookup(iArr, 111, iArrPointPrecompute, pointExt2);
        for (int i10 = 110; i10 >= 0; i10--) {
            for (int i11 = 0; i11 < 4; i11++) {
                pointDouble(pointExt2);
            }
            pointLookup(iArr, i10, iArrPointPrecompute, pointExt3);
            pointAdd(pointExt3, pointExt2);
        }
        for (int i12 = 0; i12 < 2; i12++) {
            pointDouble(pointExt2);
        }
    }

    private static void scalarMultBase(byte[] bArr, PointExt pointExt) {
        precompute();
        int[] iArr = new int[15];
        decodeScalar(bArr, 0, iArr);
        iArr[14] = Nat.cadd(14, (~iArr[0]) & 1, iArr, f88448L, iArr) + 4;
        Nat.shiftDownBit(15, iArr, 0);
        PointPrecomp pointPrecomp = new PointPrecomp();
        pointSetNeutral(pointExt);
        int i10 = 17;
        while (true) {
            int i11 = i10;
            for (int i12 = 0; i12 < 5; i12++) {
                int i13 = 0;
                for (int i14 = 0; i14 < 5; i14++) {
                    i13 = (i13 & (~(1 << i14))) ^ ((iArr[i11 >>> 5] >>> (i11 & 31)) << i14);
                    i11 += 18;
                }
                int i15 = (i13 >>> 4) & 1;
                pointLookup(i12, ((-i15) ^ i13) & 15, pointPrecomp);
                X448Field.cnegate(i15, pointPrecomp.f88453x);
                pointAddPrecomp(pointPrecomp, pointExt);
            }
            i10--;
            if (i10 < 0) {
                return;
            } else {
                pointDouble(pointExt);
            }
        }
    }

    private static void scalarMultBaseEncoded(byte[] bArr, byte[] bArr2, int i10) {
        PointExt pointExt = new PointExt();
        scalarMultBase(bArr, pointExt);
        if (encodePoint(pointExt, bArr2, i10) != 0) {
            return;
        }
        C11759a0.m64510a();
    }

    public static void scalarMultBaseXY(X448.Friend friend, byte[] bArr, int i10, int[] iArr, int[] iArr2) {
        if (friend == null) {
            C3582i.m15514a("This method is only for use by X448");
            return;
        }
        byte[] bArr2 = new byte[57];
        pruneScalar(bArr, i10, bArr2);
        PointExt pointExt = new PointExt();
        scalarMultBase(bArr2, pointExt);
        if (checkPoint(pointExt.f88450x, pointExt.f88451y, pointExt.f88452z) == 0) {
            C11759a0.m64510a();
        } else {
            X448Field.copy(pointExt.f88450x, 0, iArr, 0);
            X448Field.copy(pointExt.f88451y, 0, iArr2, 0);
        }
    }

    private static void scalarMultOrderVar(PointExt pointExt, PointExt pointExt2) {
        byte[] wnafVar = getWnafVar(f88448L, 5);
        PointExt[] pointExtArrPointPrecomputeVar = pointPrecomputeVar(pointExt, 8);
        pointSetNeutral(pointExt2);
        int i10 = 446;
        while (true) {
            byte b10 = wnafVar[i10];
            if (b10 != 0) {
                int i11 = b10 >> BTConstants.NOTIFY_TYPE_OTHER;
                pointAddVar(i11 != 0, pointExtArrPointPrecomputeVar[(b10 ^ i11) >>> 1], pointExt2);
            }
            i10--;
            if (i10 < 0) {
                return;
            } else {
                pointDouble(pointExt2);
            }
        }
    }

    private static void scalarMultStrausVar(int[] iArr, int[] iArr2, PointExt pointExt, PointExt pointExt2) {
        precompute();
        byte[] wnafVar = getWnafVar(iArr, 7);
        byte[] wnafVar2 = getWnafVar(iArr2, 5);
        PointExt[] pointExtArrPointPrecomputeVar = pointPrecomputeVar(pointExt, 8);
        pointSetNeutral(pointExt2);
        int i10 = 446;
        while (true) {
            byte b10 = wnafVar[i10];
            if (b10 != 0) {
                int i11 = b10 >> BTConstants.NOTIFY_TYPE_OTHER;
                pointAddVar(i11 != 0, precompBaseTable[(b10 ^ i11) >>> 1], pointExt2);
            }
            byte b11 = wnafVar2[i10];
            if (b11 != 0) {
                int i12 = b11 >> BTConstants.NOTIFY_TYPE_OTHER;
                pointAddVar(i12 != 0, pointExtArrPointPrecomputeVar[(b11 ^ i12) >>> 1], pointExt2);
            }
            i10--;
            if (i10 < 0) {
                return;
            } else {
                pointDouble(pointExt2);
            }
        }
    }

    public static void sign(byte[] bArr, int i10, byte[] bArr2, int i11, byte[] bArr3, byte[] bArr4, int i12, int i13, byte[] bArr5, int i14) {
        implSign(bArr, i10, bArr2, i11, bArr3, (byte) 0, bArr4, i12, i13, bArr5, i14);
    }

    public static void signPrehash(byte[] bArr, int i10, byte[] bArr2, int i11, byte[] bArr3, Xof xof, byte[] bArr4, int i12) {
        byte[] bArr5 = new byte[64];
        if (64 == xof.doFinal(bArr5, 0, 64)) {
            implSign(bArr, i10, bArr2, i11, bArr3, (byte) 1, bArr5, 0, 64, bArr4, i12);
        } else {
            C16412h0.m82600a("ph");
        }
    }

    public static boolean validatePublicKeyFull(byte[] bArr, int i10) {
        PointExt pointExt = new PointExt();
        if (!decodePointVar(bArr, i10, false, pointExt)) {
            return false;
        }
        X448Field.normalize(pointExt.f88450x);
        X448Field.normalize(pointExt.f88451y);
        X448Field.normalize(pointExt.f88452z);
        if (isNeutralElementVar(pointExt.f88450x, pointExt.f88451y, pointExt.f88452z)) {
            return false;
        }
        PointExt pointExt2 = new PointExt();
        scalarMultOrderVar(pointExt, pointExt2);
        X448Field.normalize(pointExt2.f88450x);
        X448Field.normalize(pointExt2.f88451y);
        X448Field.normalize(pointExt2.f88452z);
        return isNeutralElementVar(pointExt2.f88450x, pointExt2.f88451y, pointExt2.f88452z);
    }

    public static boolean validatePublicKeyPartial(byte[] bArr, int i10) {
        return decodePointVar(bArr, i10, false, new PointExt());
    }

    public static boolean verify(byte[] bArr, int i10, byte[] bArr2, int i11, byte[] bArr3, byte[] bArr4, int i12, int i13) {
        return implVerify(bArr, i10, bArr2, i11, bArr3, (byte) 0, bArr4, i12, i13);
    }

    public static boolean verifyPrehash(byte[] bArr, int i10, byte[] bArr2, int i11, byte[] bArr3, Xof xof) {
        byte[] bArr4 = new byte[64];
        if (64 == xof.doFinal(bArr4, 0, 64)) {
            return implVerify(bArr, i10, bArr2, i11, bArr3, (byte) 1, bArr4, 0, 64);
        }
        C16412h0.m82600a("ph");
        return false;
    }

    public static void sign(byte[] bArr, int i10, byte[] bArr2, byte[] bArr3, int i11, int i12, byte[] bArr4, int i13) {
        implSign(bArr, i10, bArr2, (byte) 0, bArr3, i11, i12, bArr4, i13);
    }

    private static PointExt pointCopy(PointExt pointExt) {
        PointExt pointExt2 = new PointExt();
        pointCopy(pointExt, pointExt2);
        return pointExt2;
    }

    private static void decode32(byte[] bArr, int i10, int[] iArr, int i11, int i12) {
        for (int i13 = 0; i13 < i12; i13++) {
            iArr[i11 + i13] = decode32(bArr, (i13 * 4) + i10);
        }
    }

    public static boolean verifyPrehash(byte[] bArr, int i10, byte[] bArr2, int i11, byte[] bArr3, byte[] bArr4, int i12) {
        return implVerify(bArr, i10, bArr2, i11, bArr3, (byte) 1, bArr4, i12, 64);
    }

    public static void signPrehash(byte[] bArr, int i10, byte[] bArr2, int i11, byte[] bArr3, byte[] bArr4, int i12, byte[] bArr5, int i13) {
        implSign(bArr, i10, bArr2, i11, bArr3, (byte) 1, bArr4, i12, 64, bArr5, i13);
    }

    public static void signPrehash(byte[] bArr, int i10, byte[] bArr2, Xof xof, byte[] bArr3, int i11) {
        byte[] bArr4 = new byte[64];
        if (64 == xof.doFinal(bArr4, 0, 64)) {
            implSign(bArr, i10, bArr2, (byte) 1, bArr4, 0, 64, bArr3, i11);
        } else {
            C16412h0.m82600a("ph");
        }
    }

    public static void signPrehash(byte[] bArr, int i10, byte[] bArr2, byte[] bArr3, int i11, byte[] bArr4, int i12) {
        implSign(bArr, i10, bArr2, (byte) 1, bArr3, i11, 64, bArr4, i12);
    }

    private static void pointLookup(int i10, int i11, PointPrecomp pointPrecomp) {
        int i12 = i10 * 512;
        for (int i13 = 0; i13 < 16; i13++) {
            int i14 = ((i13 ^ i11) - 1) >> 31;
            X448Field.cmov(i14, precompBase, i12, pointPrecomp.f88453x, 0);
            X448Field.cmov(i14, precompBase, i12 + 16, pointPrecomp.f88454y, 0);
            i12 += 32;
        }
    }

    private static int checkPoint(int[] iArr, int[] iArr2) {
        int[] iArrCreate = X448Field.create();
        int[] iArrCreate2 = X448Field.create();
        int[] iArrCreate3 = X448Field.create();
        X448Field.sqr(iArr, iArrCreate2);
        X448Field.sqr(iArr2, iArrCreate3);
        X448Field.mul(iArrCreate2, iArrCreate3, iArrCreate);
        X448Field.add(iArrCreate2, iArrCreate3, iArrCreate2);
        X448Field.mul(iArrCreate, 39081, iArrCreate);
        X448Field.subOne(iArrCreate);
        X448Field.add(iArrCreate, iArrCreate2, iArrCreate);
        X448Field.normalize(iArrCreate);
        return X448Field.isZero(iArrCreate);
    }

    private static void implSign(Xof xof, byte[] bArr, byte[] bArr2, byte[] bArr3, int i10, byte[] bArr4, byte b10, byte[] bArr5, int i11, int i12, byte[] bArr6, int i13) {
        dom4(xof, b10, bArr4);
        xof.update(bArr, 57, 57);
        xof.update(bArr5, i11, i12);
        xof.doFinal(bArr, 0, bArr.length);
        byte[] bArrReduceScalar = reduceScalar(bArr);
        byte[] bArr7 = new byte[57];
        scalarMultBaseEncoded(bArrReduceScalar, bArr7, 0);
        dom4(xof, b10, bArr4);
        xof.update(bArr7, 0, 57);
        xof.update(bArr3, i10, 57);
        xof.update(bArr5, i11, i12);
        xof.doFinal(bArr, 0, bArr.length);
        byte[] bArrCalculateS = calculateS(bArrReduceScalar, reduceScalar(bArr), bArr2);
        System.arraycopy(bArr7, 0, bArr6, i13, 57);
        System.arraycopy(bArrCalculateS, 0, bArr6, i13 + 57, 57);
    }

    private static void implSign(byte[] bArr, int i10, byte[] bArr2, int i11, byte[] bArr3, byte b10, byte[] bArr4, int i12, int i13, byte[] bArr5, int i14) {
        if (!checkContextVar(bArr3)) {
            C16412h0.m82600a("ctx");
            return;
        }
        Xof xofCreateXof = createXof();
        byte[] bArr6 = new byte[114];
        xofCreateXof.update(bArr, i10, 57);
        xofCreateXof.doFinal(bArr6, 0, 114);
        byte[] bArr7 = new byte[57];
        pruneScalar(bArr6, 0, bArr7);
        implSign(xofCreateXof, bArr6, bArr7, bArr2, i11, bArr3, b10, bArr4, i12, i13, bArr5, i14);
    }
}
