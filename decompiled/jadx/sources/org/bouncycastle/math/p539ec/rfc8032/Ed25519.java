package org.bouncycastle.math.p539ec.rfc8032;

import com.baidu.p057b.C3582i;
import com.qix.library.command.CommandCode;
import com.qix.library.sdk.BTConstants;
import com.umeng.analytics.pro.C11759a0;
import java.security.SecureRandom;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.digests.SHA512Digest;
import org.bouncycastle.math.p539ec.rfc7748.X25519;
import org.bouncycastle.math.p539ec.rfc7748.X25519Field;
import org.bouncycastle.math.raw.Interleave;
import org.bouncycastle.math.raw.Nat;
import org.bouncycastle.math.raw.Nat256;
import org.bouncycastle.util.Arrays;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes5.dex */
public abstract class Ed25519 {
    private static final int COORD_INTS = 8;

    /* JADX INFO: renamed from: L0 */
    private static final int f88431L0 = -50998291;

    /* JADX INFO: renamed from: L1 */
    private static final int f88432L1 = 19280294;

    /* JADX INFO: renamed from: L2 */
    private static final int f88433L2 = 127719000;

    /* JADX INFO: renamed from: L3 */
    private static final int f88434L3 = -6428113;

    /* JADX INFO: renamed from: L4 */
    private static final int f88435L4 = 5343;
    private static final long M08L = 255;
    private static final long M28L = 268435455;
    private static final long M32L = 4294967295L;
    private static final int POINT_BYTES = 32;
    private static final int PRECOMP_BLOCKS = 8;
    private static final int PRECOMP_MASK = 7;
    private static final int PRECOMP_POINTS = 8;
    private static final int PRECOMP_SPACING = 8;
    private static final int PRECOMP_TEETH = 4;
    public static final int PREHASH_SIZE = 64;
    public static final int PUBLIC_KEY_SIZE = 32;
    private static final int SCALAR_BYTES = 32;
    private static final int SCALAR_INTS = 8;
    public static final int SECRET_KEY_SIZE = 32;
    public static final int SIGNATURE_SIZE = 64;
    private static final int WNAF_WIDTH_BASE = 7;
    private static final byte[] DOM2_PREFIX = {CommandCode.COMMAND_SHAVE_SWITCH, 105, 103, CommandCode.COMMAND_SEND_STOCK_CONTENT, 100, 50, CommandCode.COMMAND_SET_PAYMENT_INFO, CommandCode.COMMAND_SET_PAYMENT_INFO, 49, 57, CommandCode.COMMAND_SET_REAL_SYNCH, 110, 111, CommandCode.COMMAND_SET_REAL_SYNCH, CommandCode.COMMAND_SEND_STOCK_CONTENT, 100, 50, CommandCode.COMMAND_SET_PAYMENT_INFO, CommandCode.COMMAND_SET_PAYMENT_INFO, 49, 57, CommandCode.COMMAND_SET_REAL_SYNCH, 99, 111, 108, 108, 105, CommandCode.COMMAND_WECHAT_MSG_DEVICE_SEND_INFO, 105, 111, 110, CommandCode.COMMAND_WECHAT_MSG_DEVICE_SEND_INFO};

    /* JADX INFO: renamed from: P */
    private static final int[] f88436P = {-19, -1, -1, -1, -1, -1, -1, Integer.MAX_VALUE};

    /* JADX INFO: renamed from: L */
    private static final int[] f88430L = {1559614445, 1477600026, -1560830762, 350157278, 0, 0, 0, 268435456};
    private static final int[] B_x = {52811034, 25909283, 8072341, 50637101, 13785486, 30858332, 20483199, 20966410, 43936626, 4379245};
    private static final int[] B_y = {40265304, 26843545, 6710886, 53687091, 13421772, 40265318, 26843545, 6710886, 53687091, 13421772};
    private static final int[] C_d = {56195235, 47411844, 25868126, 40503822, 57364, 58321048, 30416477, 31930572, 57760639, 10749657};
    private static final int[] C_d2 = {45281625, 27714825, 18181821, 13898781, 114729, 49533232, 60832955, 30306712, 48412415, 4722099};
    private static final int[] C_d4 = {23454386, 55429651, 2809210, 27797563, 229458, 31957600, 54557047, 27058993, 29715967, 9444199};
    private static final Object precompLock = new Object();
    private static PointExt[] precompBaseTable = null;
    private static int[] precompBase = null;

    public static final class Algorithm {
        public static final int Ed25519 = 0;
        public static final int Ed25519ctx = 1;
        public static final int Ed25519ph = 2;
    }

    /* JADX INFO: renamed from: org.bouncycastle.math.ec.rfc8032.Ed25519$F */
    public static class C17331F extends X25519Field {
        private C17331F() {
        }
    }

    public static class PointAccum {

        /* JADX INFO: renamed from: u */
        int[] f88437u;

        /* JADX INFO: renamed from: v */
        int[] f88438v;

        /* JADX INFO: renamed from: x */
        int[] f88439x;

        /* JADX INFO: renamed from: y */
        int[] f88440y;

        /* JADX INFO: renamed from: z */
        int[] f88441z;

        private PointAccum() {
            this.f88439x = X25519Field.create();
            this.f88440y = X25519Field.create();
            this.f88441z = X25519Field.create();
            this.f88437u = X25519Field.create();
            this.f88438v = X25519Field.create();
        }
    }

    public static class PointAffine {

        /* JADX INFO: renamed from: x */
        int[] f88442x;

        /* JADX INFO: renamed from: y */
        int[] f88443y;

        private PointAffine() {
            this.f88442x = X25519Field.create();
            this.f88443y = X25519Field.create();
        }
    }

    public static class PointExt {

        /* JADX INFO: renamed from: t */
        int[] f88444t;

        /* JADX INFO: renamed from: x */
        int[] f88445x;

        /* JADX INFO: renamed from: y */
        int[] f88446y;

        /* JADX INFO: renamed from: z */
        int[] f88447z;

        private PointExt() {
            this.f88445x = X25519Field.create();
            this.f88446y = X25519Field.create();
            this.f88447z = X25519Field.create();
            this.f88444t = X25519Field.create();
        }
    }

    public static class PointPrecomp {
        int[] xyd;
        int[] ymx_h;
        int[] ypx_h;

        private PointPrecomp() {
            this.ypx_h = X25519Field.create();
            this.ymx_h = X25519Field.create();
            this.xyd = X25519Field.create();
        }
    }

    private static byte[] calculateS(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        int[] iArr = new int[16];
        decodeScalar(bArr, 0, iArr);
        int[] iArr2 = new int[8];
        decodeScalar(bArr2, 0, iArr2);
        int[] iArr3 = new int[8];
        decodeScalar(bArr3, 0, iArr3);
        Nat256.mulAddTo(iArr2, iArr3, iArr);
        byte[] bArr4 = new byte[64];
        for (int i10 = 0; i10 < 16; i10++) {
            encode32(iArr[i10], bArr4, i10 * 4);
        }
        return reduceScalar(bArr4);
    }

    private static boolean checkContextVar(byte[] bArr, byte b10) {
        if (bArr == null && b10 == 0) {
            return true;
        }
        return bArr != null && bArr.length < 256;
    }

    private static int checkPoint(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] iArrCreate = X25519Field.create();
        int[] iArrCreate2 = X25519Field.create();
        int[] iArrCreate3 = X25519Field.create();
        int[] iArrCreate4 = X25519Field.create();
        X25519Field.sqr(iArr, iArrCreate2);
        X25519Field.sqr(iArr2, iArrCreate3);
        X25519Field.sqr(iArr3, iArrCreate4);
        X25519Field.mul(iArrCreate2, iArrCreate3, iArrCreate);
        X25519Field.sub(iArrCreate3, iArrCreate2, iArrCreate3);
        X25519Field.mul(iArrCreate3, iArrCreate4, iArrCreate3);
        X25519Field.sqr(iArrCreate4, iArrCreate4);
        X25519Field.mul(iArrCreate, C_d, iArrCreate);
        X25519Field.add(iArrCreate, iArrCreate4, iArrCreate);
        X25519Field.sub(iArrCreate, iArrCreate3, iArrCreate);
        X25519Field.normalize(iArrCreate);
        return X25519Field.isZero(iArrCreate);
    }

    private static boolean checkPointVar(byte[] bArr) {
        int[] iArr = new int[8];
        decode32(bArr, 0, iArr, 0, 8);
        iArr[7] = iArr[7] & Integer.MAX_VALUE;
        return !Nat256.gte(iArr, f88436P);
    }

    private static boolean checkScalarVar(byte[] bArr, int[] iArr) {
        decodeScalar(bArr, 0, iArr);
        return !Nat256.gte(iArr, f88430L);
    }

    private static byte[] copy(byte[] bArr, int i10, int i11) {
        byte[] bArr2 = new byte[i11];
        System.arraycopy(bArr, i10, bArr2, 0, i11);
        return bArr2;
    }

    private static Digest createDigest() {
        return new SHA512Digest();
    }

    public static Digest createPrehash() {
        return createDigest();
    }

    private static int decode24(byte[] bArr, int i10) {
        return ((bArr[i10 + 2] & 255) << 16) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8);
    }

    private static int decode32(byte[] bArr, int i10) {
        return (bArr[i10 + 3] << BTConstants.NOTIFY_TYPE_MEITUAN) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
    }

    private static boolean decodePointVar(byte[] bArr, int i10, boolean z10, PointAffine pointAffine) {
        byte[] bArrCopy = copy(bArr, i10, 32);
        if (!checkPointVar(bArrCopy)) {
            return false;
        }
        byte b10 = bArrCopy[31];
        int i11 = (b10 & 128) >>> 7;
        bArrCopy[31] = (byte) (b10 & 127);
        X25519Field.decode(bArrCopy, 0, pointAffine.f88443y);
        int[] iArrCreate = X25519Field.create();
        int[] iArrCreate2 = X25519Field.create();
        X25519Field.sqr(pointAffine.f88443y, iArrCreate);
        X25519Field.mul(C_d, iArrCreate, iArrCreate2);
        X25519Field.subOne(iArrCreate);
        X25519Field.addOne(iArrCreate2);
        if (!X25519Field.sqrtRatioVar(iArrCreate, iArrCreate2, pointAffine.f88442x)) {
            return false;
        }
        X25519Field.normalize(pointAffine.f88442x);
        if (i11 == 1 && X25519Field.isZeroVar(pointAffine.f88442x)) {
            return false;
        }
        int[] iArr = pointAffine.f88442x;
        if (z10 ^ (i11 != (iArr[0] & 1))) {
            X25519Field.negate(iArr, iArr);
        }
        return true;
    }

    private static void decodeScalar(byte[] bArr, int i10, int[] iArr) {
        decode32(bArr, i10, iArr, 0, 8);
    }

    private static void dom2(Digest digest, byte b10, byte[] bArr) {
        if (bArr != null) {
            byte[] bArr2 = DOM2_PREFIX;
            int length = bArr2.length;
            int i10 = length + 2;
            int length2 = bArr.length + i10;
            byte[] bArr3 = new byte[length2];
            System.arraycopy(bArr2, 0, bArr3, 0, length);
            bArr3[length] = b10;
            bArr3[length + 1] = (byte) bArr.length;
            System.arraycopy(bArr, 0, bArr3, i10, bArr.length);
            digest.update(bArr3, 0, length2);
        }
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

    private static int encodePoint(PointAccum pointAccum, byte[] bArr, int i10) {
        int[] iArrCreate = X25519Field.create();
        int[] iArrCreate2 = X25519Field.create();
        X25519Field.inv(pointAccum.f88441z, iArrCreate2);
        X25519Field.mul(pointAccum.f88439x, iArrCreate2, iArrCreate);
        X25519Field.mul(pointAccum.f88440y, iArrCreate2, iArrCreate2);
        X25519Field.normalize(iArrCreate);
        X25519Field.normalize(iArrCreate2);
        int iCheckPoint = checkPoint(iArrCreate, iArrCreate2);
        X25519Field.encode(iArrCreate2, bArr, i10);
        int i11 = i10 + 31;
        bArr[i11] = (byte) (((iArrCreate[0] & 1) << 7) | bArr[i11]);
        return iCheckPoint;
    }

    public static void generatePrivateKey(SecureRandom secureRandom, byte[] bArr) {
        secureRandom.nextBytes(bArr);
    }

    public static void generatePublicKey(byte[] bArr, int i10, byte[] bArr2, int i11) {
        Digest digestCreateDigest = createDigest();
        byte[] bArr3 = new byte[digestCreateDigest.getDigestSize()];
        digestCreateDigest.update(bArr, i10, 32);
        digestCreateDigest.doFinal(bArr3, 0);
        byte[] bArr4 = new byte[32];
        pruneScalar(bArr3, 0, bArr4);
        scalarMultBaseEncoded(bArr4, bArr2, i11);
    }

    private static int getWindow4(int[] iArr, int i10) {
        return (iArr[i10 >>> 3] >>> ((i10 & 7) << 2)) & 15;
    }

    private static byte[] getWnafVar(int[] iArr, int i10) {
        int[] iArr2 = new int[16];
        int i11 = 0;
        int i12 = 8;
        int i13 = 16;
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
        byte[] bArr = new byte[253];
        int i16 = 32 - i10;
        int i17 = 0;
        int i18 = 0;
        while (i11 < 16) {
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
        if (!checkContextVar(bArr2, b10)) {
            C16412h0.m82600a("ctx");
            return;
        }
        Digest digestCreateDigest = createDigest();
        byte[] bArr5 = new byte[digestCreateDigest.getDigestSize()];
        digestCreateDigest.update(bArr, i10, 32);
        digestCreateDigest.doFinal(bArr5, 0);
        byte[] bArr6 = new byte[32];
        pruneScalar(bArr5, 0, bArr6);
        byte[] bArr7 = new byte[32];
        scalarMultBaseEncoded(bArr6, bArr7, 0);
        implSign(digestCreateDigest, bArr5, bArr6, bArr7, 0, bArr2, b10, bArr3, i11, i12, bArr4, i13);
    }

    private static boolean implVerify(byte[] bArr, int i10, byte[] bArr2, int i11, byte[] bArr3, byte b10, byte[] bArr4, int i12, int i13) {
        if (!checkContextVar(bArr3, b10)) {
            C16412h0.m82600a("ctx");
            return false;
        }
        byte[] bArrCopy = copy(bArr, i10, 32);
        byte[] bArrCopy2 = copy(bArr, i10 + 32, 32);
        if (!checkPointVar(bArrCopy)) {
            return false;
        }
        int[] iArr = new int[8];
        if (!checkScalarVar(bArrCopy2, iArr)) {
            return false;
        }
        PointAffine pointAffine = new PointAffine();
        if (!decodePointVar(bArr2, i11, true, pointAffine)) {
            return false;
        }
        Digest digestCreateDigest = createDigest();
        byte[] bArr5 = new byte[digestCreateDigest.getDigestSize()];
        dom2(digestCreateDigest, b10, bArr3);
        digestCreateDigest.update(bArrCopy, 0, 32);
        digestCreateDigest.update(bArr2, i11, 32);
        digestCreateDigest.update(bArr4, i12, i13);
        digestCreateDigest.doFinal(bArr5, 0);
        int[] iArr2 = new int[8];
        decodeScalar(reduceScalar(bArr5), 0, iArr2);
        PointAccum pointAccum = new PointAccum();
        scalarMultStrausVar(iArr, iArr2, pointAffine, pointAccum);
        byte[] bArr6 = new byte[32];
        return encodePoint(pointAccum, bArr6, 0) != 0 && Arrays.areEqual(bArr6, bArrCopy);
    }

    private static boolean isNeutralElementVar(int[] iArr, int[] iArr2) {
        return X25519Field.isZeroVar(iArr) && X25519Field.isOneVar(iArr2);
    }

    private static void pointAdd(PointExt pointExt, PointExt pointExt2) {
        int[] iArrCreate = X25519Field.create();
        int[] iArrCreate2 = X25519Field.create();
        int[] iArrCreate3 = X25519Field.create();
        int[] iArrCreate4 = X25519Field.create();
        int[] iArrCreate5 = X25519Field.create();
        int[] iArrCreate6 = X25519Field.create();
        int[] iArrCreate7 = X25519Field.create();
        int[] iArrCreate8 = X25519Field.create();
        X25519Field.apm(pointExt.f88446y, pointExt.f88445x, iArrCreate2, iArrCreate);
        X25519Field.apm(pointExt2.f88446y, pointExt2.f88445x, iArrCreate4, iArrCreate3);
        X25519Field.mul(iArrCreate, iArrCreate3, iArrCreate);
        X25519Field.mul(iArrCreate2, iArrCreate4, iArrCreate2);
        X25519Field.mul(pointExt.f88444t, pointExt2.f88444t, iArrCreate3);
        X25519Field.mul(iArrCreate3, C_d2, iArrCreate3);
        X25519Field.mul(pointExt.f88447z, pointExt2.f88447z, iArrCreate4);
        X25519Field.add(iArrCreate4, iArrCreate4, iArrCreate4);
        X25519Field.apm(iArrCreate2, iArrCreate, iArrCreate8, iArrCreate5);
        X25519Field.apm(iArrCreate4, iArrCreate3, iArrCreate7, iArrCreate6);
        X25519Field.carry(iArrCreate7);
        X25519Field.mul(iArrCreate5, iArrCreate6, pointExt2.f88445x);
        X25519Field.mul(iArrCreate7, iArrCreate8, pointExt2.f88446y);
        X25519Field.mul(iArrCreate6, iArrCreate7, pointExt2.f88447z);
        X25519Field.mul(iArrCreate5, iArrCreate8, pointExt2.f88444t);
    }

    private static void pointAddPrecomp(PointPrecomp pointPrecomp, PointAccum pointAccum) {
        int[] iArrCreate = X25519Field.create();
        int[] iArrCreate2 = X25519Field.create();
        int[] iArrCreate3 = X25519Field.create();
        int[] iArr = pointAccum.f88437u;
        int[] iArrCreate4 = X25519Field.create();
        int[] iArrCreate5 = X25519Field.create();
        int[] iArr2 = pointAccum.f88438v;
        X25519Field.apm(pointAccum.f88440y, pointAccum.f88439x, iArrCreate2, iArrCreate);
        X25519Field.mul(iArrCreate, pointPrecomp.ymx_h, iArrCreate);
        X25519Field.mul(iArrCreate2, pointPrecomp.ypx_h, iArrCreate2);
        X25519Field.mul(pointAccum.f88437u, pointAccum.f88438v, iArrCreate3);
        X25519Field.mul(iArrCreate3, pointPrecomp.xyd, iArrCreate3);
        X25519Field.apm(iArrCreate2, iArrCreate, iArr2, iArr);
        X25519Field.apm(pointAccum.f88441z, iArrCreate3, iArrCreate5, iArrCreate4);
        X25519Field.carry(iArrCreate5);
        X25519Field.mul(iArr, iArrCreate4, pointAccum.f88439x);
        X25519Field.mul(iArrCreate5, iArr2, pointAccum.f88440y);
        X25519Field.mul(iArrCreate4, iArrCreate5, pointAccum.f88441z);
    }

    private static void pointAddVar(boolean z10, PointExt pointExt, PointExt pointExt2, PointExt pointExt3) {
        int[] iArr;
        int[] iArr2;
        int[] iArr3;
        int[] iArr4;
        int[] iArrCreate = X25519Field.create();
        int[] iArrCreate2 = X25519Field.create();
        int[] iArrCreate3 = X25519Field.create();
        int[] iArrCreate4 = X25519Field.create();
        int[] iArrCreate5 = X25519Field.create();
        int[] iArrCreate6 = X25519Field.create();
        int[] iArrCreate7 = X25519Field.create();
        int[] iArrCreate8 = X25519Field.create();
        if (z10) {
            iArr2 = iArrCreate3;
            iArr = iArrCreate4;
            iArr4 = iArrCreate6;
            iArr3 = iArrCreate7;
        } else {
            iArr = iArrCreate3;
            iArr2 = iArrCreate4;
            iArr3 = iArrCreate6;
            iArr4 = iArrCreate7;
        }
        X25519Field.apm(pointExt.f88446y, pointExt.f88445x, iArrCreate2, iArrCreate);
        X25519Field.apm(pointExt2.f88446y, pointExt2.f88445x, iArr2, iArr);
        X25519Field.mul(iArrCreate, iArrCreate3, iArrCreate);
        X25519Field.mul(iArrCreate2, iArrCreate4, iArrCreate2);
        X25519Field.mul(pointExt.f88444t, pointExt2.f88444t, iArrCreate3);
        X25519Field.mul(iArrCreate3, C_d2, iArrCreate3);
        X25519Field.mul(pointExt.f88447z, pointExt2.f88447z, iArrCreate4);
        X25519Field.add(iArrCreate4, iArrCreate4, iArrCreate4);
        X25519Field.apm(iArrCreate2, iArrCreate, iArrCreate8, iArrCreate5);
        X25519Field.apm(iArrCreate4, iArrCreate3, iArr4, iArr3);
        X25519Field.carry(iArr4);
        X25519Field.mul(iArrCreate5, iArrCreate6, pointExt3.f88445x);
        X25519Field.mul(iArrCreate7, iArrCreate8, pointExt3.f88446y);
        X25519Field.mul(iArrCreate6, iArrCreate7, pointExt3.f88447z);
        X25519Field.mul(iArrCreate5, iArrCreate8, pointExt3.f88444t);
    }

    private static PointExt pointCopy(PointAccum pointAccum) {
        PointExt pointExt = new PointExt();
        X25519Field.copy(pointAccum.f88439x, 0, pointExt.f88445x, 0);
        X25519Field.copy(pointAccum.f88440y, 0, pointExt.f88446y, 0);
        X25519Field.copy(pointAccum.f88441z, 0, pointExt.f88447z, 0);
        X25519Field.mul(pointAccum.f88437u, pointAccum.f88438v, pointExt.f88444t);
        return pointExt;
    }

    private static void pointDouble(PointAccum pointAccum) {
        int[] iArrCreate = X25519Field.create();
        int[] iArrCreate2 = X25519Field.create();
        int[] iArrCreate3 = X25519Field.create();
        int[] iArr = pointAccum.f88437u;
        int[] iArrCreate4 = X25519Field.create();
        int[] iArrCreate5 = X25519Field.create();
        int[] iArr2 = pointAccum.f88438v;
        X25519Field.sqr(pointAccum.f88439x, iArrCreate);
        X25519Field.sqr(pointAccum.f88440y, iArrCreate2);
        X25519Field.sqr(pointAccum.f88441z, iArrCreate3);
        X25519Field.add(iArrCreate3, iArrCreate3, iArrCreate3);
        X25519Field.apm(iArrCreate, iArrCreate2, iArr2, iArrCreate5);
        X25519Field.add(pointAccum.f88439x, pointAccum.f88440y, iArr);
        X25519Field.sqr(iArr, iArr);
        X25519Field.sub(iArr2, iArr, iArr);
        X25519Field.add(iArrCreate3, iArrCreate5, iArrCreate4);
        X25519Field.carry(iArrCreate4);
        X25519Field.mul(iArr, iArrCreate4, pointAccum.f88439x);
        X25519Field.mul(iArrCreate5, iArr2, pointAccum.f88440y);
        X25519Field.mul(iArrCreate4, iArrCreate5, pointAccum.f88441z);
    }

    private static void pointExtendXY(PointAccum pointAccum) {
        X25519Field.one(pointAccum.f88441z);
        X25519Field.copy(pointAccum.f88439x, 0, pointAccum.f88437u, 0);
        X25519Field.copy(pointAccum.f88440y, 0, pointAccum.f88438v, 0);
    }

    private static void pointLookup(int[] iArr, int i10, int[] iArr2, PointExt pointExt) {
        int window4 = getWindow4(iArr, i10);
        int i11 = (window4 >>> 3) ^ 1;
        int i12 = (window4 ^ (-i11)) & 7;
        int i13 = 0;
        for (int i14 = 0; i14 < 8; i14++) {
            int i15 = ((i14 ^ i12) - 1) >> 31;
            X25519Field.cmov(i15, iArr2, i13, pointExt.f88445x, 0);
            X25519Field.cmov(i15, iArr2, i13 + 10, pointExt.f88446y, 0);
            X25519Field.cmov(i15, iArr2, i13 + 20, pointExt.f88447z, 0);
            X25519Field.cmov(i15, iArr2, i13 + 30, pointExt.f88444t, 0);
            i13 += 40;
        }
        X25519Field.cnegate(i11, pointExt.f88445x);
        X25519Field.cnegate(i11, pointExt.f88444t);
    }

    private static int[] pointPrecompute(PointAffine pointAffine, int i10) {
        PointExt pointExtPointCopy = pointCopy(pointAffine);
        PointExt pointExtPointCopy2 = pointCopy(pointExtPointCopy);
        pointAdd(pointExtPointCopy, pointExtPointCopy2);
        int[] iArrCreateTable = X25519Field.createTable(i10 * 4);
        int i11 = 0;
        int i12 = 0;
        while (true) {
            X25519Field.copy(pointExtPointCopy.f88445x, 0, iArrCreateTable, i11);
            X25519Field.copy(pointExtPointCopy.f88446y, 0, iArrCreateTable, i11 + 10);
            X25519Field.copy(pointExtPointCopy.f88447z, 0, iArrCreateTable, i11 + 20);
            X25519Field.copy(pointExtPointCopy.f88444t, 0, iArrCreateTable, i11 + 30);
            i11 += 40;
            i12++;
            if (i12 == i10) {
                return iArrCreateTable;
            }
            pointAdd(pointExtPointCopy2, pointExtPointCopy);
        }
    }

    private static PointExt[] pointPrecomputeVar(PointExt pointExt, int i10) {
        PointExt pointExt2 = new PointExt();
        pointAddVar(false, pointExt, pointExt, pointExt2);
        PointExt[] pointExtArr = new PointExt[i10];
        pointExtArr[0] = pointCopy(pointExt);
        for (int i11 = 1; i11 < i10; i11++) {
            PointExt pointExt3 = pointExtArr[i11 - 1];
            PointExt pointExt4 = new PointExt();
            pointExtArr[i11] = pointExt4;
            pointAddVar(false, pointExt3, pointExt2, pointExt4);
        }
        return pointExtArr;
    }

    private static void pointSetNeutral(PointAccum pointAccum) {
        X25519Field.zero(pointAccum.f88439x);
        X25519Field.one(pointAccum.f88440y);
        X25519Field.one(pointAccum.f88441z);
        X25519Field.zero(pointAccum.f88437u);
        X25519Field.one(pointAccum.f88438v);
    }

    public static void precompute() {
        int i10;
        synchronized (precompLock) {
            try {
                if (precompBase == null) {
                    PointExt pointExt = new PointExt();
                    int[] iArr = B_x;
                    X25519Field.copy(iArr, 0, pointExt.f88445x, 0);
                    int[] iArr2 = B_y;
                    X25519Field.copy(iArr2, 0, pointExt.f88446y, 0);
                    pointExtendXY(pointExt);
                    precompBaseTable = pointPrecomputeVar(pointExt, 32);
                    PointAccum pointAccum = new PointAccum();
                    X25519Field.copy(iArr, 0, pointAccum.f88439x, 0);
                    X25519Field.copy(iArr2, 0, pointAccum.f88440y, 0);
                    pointExtendXY(pointAccum);
                    precompBase = X25519Field.createTable(192);
                    int i11 = 0;
                    for (int i12 = 0; i12 < 8; i12++) {
                        PointExt[] pointExtArr = new PointExt[4];
                        PointExt pointExt2 = new PointExt();
                        pointSetNeutral(pointExt2);
                        int i13 = 0;
                        while (true) {
                            i10 = 1;
                            if (i13 >= 4) {
                                break;
                            }
                            pointAddVar(true, pointExt2, pointCopy(pointAccum), pointExt2);
                            pointDouble(pointAccum);
                            pointExtArr[i13] = pointCopy(pointAccum);
                            if (i12 + i13 != 10) {
                                while (i10 < 8) {
                                    pointDouble(pointAccum);
                                    i10++;
                                }
                            }
                            i13++;
                        }
                        PointExt[] pointExtArr2 = new PointExt[8];
                        pointExtArr2[0] = pointExt2;
                        int i14 = 0;
                        int i15 = 1;
                        while (i14 < 3) {
                            int i16 = i10 << i14;
                            int i17 = 0;
                            while (i17 < i16) {
                                PointExt pointExt3 = pointExtArr2[i15 - i16];
                                PointExt pointExt4 = pointExtArr[i14];
                                PointExt pointExt5 = new PointExt();
                                pointExtArr2[i15] = pointExt5;
                                pointAddVar(false, pointExt3, pointExt4, pointExt5);
                                i17++;
                                i15++;
                            }
                            i14++;
                            i10 = 1;
                        }
                        int[] iArrCreateTable = X25519Field.createTable(8);
                        int[] iArrCreate = X25519Field.create();
                        X25519Field.copy(pointExtArr2[0].f88447z, 0, iArrCreate, 0);
                        X25519Field.copy(iArrCreate, 0, iArrCreateTable, 0);
                        int i18 = 0;
                        while (true) {
                            int i19 = i18 + 1;
                            if (i19 >= 8) {
                                break;
                            }
                            X25519Field.mul(iArrCreate, pointExtArr2[i19].f88447z, iArrCreate);
                            X25519Field.copy(iArrCreate, 0, iArrCreateTable, i19 * 10);
                            i18 = i19;
                        }
                        X25519Field.add(iArrCreate, iArrCreate, iArrCreate);
                        X25519Field.invVar(iArrCreate, iArrCreate);
                        int[] iArrCreate2 = X25519Field.create();
                        while (i18 > 0) {
                            int i20 = i18 - 1;
                            X25519Field.copy(iArrCreateTable, i20 * 10, iArrCreate2, 0);
                            X25519Field.mul(iArrCreate2, iArrCreate, iArrCreate2);
                            X25519Field.copy(iArrCreate2, 0, iArrCreateTable, i18 * 10);
                            X25519Field.mul(iArrCreate, pointExtArr2[i18].f88447z, iArrCreate);
                            i18 = i20;
                        }
                        X25519Field.copy(iArrCreate, 0, iArrCreateTable, 0);
                        for (int i21 = 0; i21 < 8; i21++) {
                            PointExt pointExt6 = pointExtArr2[i21];
                            int[] iArrCreate3 = X25519Field.create();
                            int[] iArrCreate4 = X25519Field.create();
                            X25519Field.copy(iArrCreateTable, i21 * 10, iArrCreate4, 0);
                            X25519Field.mul(pointExt6.f88445x, iArrCreate4, iArrCreate3);
                            X25519Field.mul(pointExt6.f88446y, iArrCreate4, iArrCreate4);
                            PointPrecomp pointPrecomp = new PointPrecomp();
                            X25519Field.apm(iArrCreate4, iArrCreate3, pointPrecomp.ypx_h, pointPrecomp.ymx_h);
                            X25519Field.mul(iArrCreate3, iArrCreate4, pointPrecomp.xyd);
                            int[] iArr3 = pointPrecomp.xyd;
                            X25519Field.mul(iArr3, C_d4, iArr3);
                            X25519Field.normalize(pointPrecomp.ypx_h);
                            X25519Field.normalize(pointPrecomp.ymx_h);
                            X25519Field.copy(pointPrecomp.ypx_h, 0, precompBase, i11);
                            X25519Field.copy(pointPrecomp.ymx_h, 0, precompBase, i11 + 10);
                            X25519Field.copy(pointPrecomp.xyd, 0, precompBase, i11 + 20);
                            i11 += 30;
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private static void pruneScalar(byte[] bArr, int i10, byte[] bArr2) {
        System.arraycopy(bArr, i10, bArr2, 0, 32);
        bArr2[0] = (byte) (bArr2[0] & 248);
        byte b10 = (byte) (bArr2[31] & 127);
        bArr2[31] = b10;
        bArr2[31] = (byte) (b10 | CommandCode.COMMAND_SET_NOTIFY);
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
        long jDecode39 = decode32(bArr, 49);
        long j10 = jDecode39 & M32L;
        long jDecode211 = ((long) (decode24(bArr, 53) << 4)) & M32L;
        long jDecode310 = decode32(bArr, 56);
        long j11 = jDecode310 & M32L;
        long jDecode212 = ((long) (decode24(bArr, 60) << 4)) & M32L;
        long j12 = ((long) bArr[63]) & M08L;
        long j13 = jDecode212 + (j11 >> 28);
        long j14 = jDecode310 & M28L;
        long j15 = (jDecode38 - (j12 * (-6428113))) - (j13 * 5343);
        long j16 = (jDecode36 - (j13 * (-50998291))) - (j14 * 19280294);
        long j17 = ((jDecode28 - (j12 * (-50998291))) - (j13 * 19280294)) - (j14 * 127719000);
        long j18 = ((jDecode37 - (j12 * 19280294)) - (j13 * 127719000)) - (j14 * (-6428113));
        long j19 = ((jDecode29 - (j12 * 127719000)) - (j13 * (-6428113))) - (j14 * 5343);
        long j20 = jDecode211 + (j10 >> 28);
        long j21 = jDecode39 & M28L;
        long j22 = j18 - (j20 * 5343);
        long j23 = (j17 - (j20 * (-6428113))) - (j21 * 5343);
        long j24 = (jDecode210 - (j12 * 5343)) + (j15 >> 28);
        long j25 = ((jDecode35 - (j20 * (-50998291))) - (j21 * 19280294)) - (j24 * 127719000);
        long j26 = (((jDecode27 - (j14 * (-50998291))) - (j20 * 19280294)) - (j21 * 127719000)) - (j24 * (-6428113));
        long j27 = ((j16 - (j20 * 127719000)) - (j21 * (-6428113))) - (j24 * 5343);
        long j28 = (j15 & M28L) + (j19 >> 28);
        long j29 = (jDecode34 - (j24 * (-50998291))) - (j28 * 19280294);
        long j30 = ((jDecode26 - (j21 * (-50998291))) - (j24 * 19280294)) - (j28 * 127719000);
        long j31 = j26 - (j28 * 5343);
        long j32 = (j19 & M28L) + (j22 >> 28);
        long j33 = jDecode33 - (j32 * (-50998291));
        long j34 = (jDecode25 - (j28 * (-50998291))) - (j32 * 19280294);
        long j35 = j29 - (j32 * 127719000);
        long j36 = j30 - (j32 * (-6428113));
        long j37 = (j25 - (j28 * (-6428113))) - (j32 * 5343);
        long j38 = (j22 & M28L) + (j23 >> 28);
        long j39 = j23 & M28L;
        long j40 = jDecode24 - (j38 * (-50998291));
        long j41 = j33 - (j38 * 19280294);
        long j42 = j34 - (j38 * 127719000);
        long j43 = j35 - (j38 * (-6428113));
        long j44 = j36 - (j38 * 5343);
        long j45 = j27 + (j31 >> 28);
        long j46 = j31 & M28L;
        long j47 = j39 + (j45 >> 28);
        long j48 = j45 & M28L;
        long j49 = j48 >>> 27;
        long j50 = j47 + j49;
        long j51 = jDecode32 - (j50 * (-50998291));
        long j52 = j41 - (j50 * 127719000);
        long j53 = j42 - (j50 * (-6428113));
        long j54 = j43 - (j50 * 5343);
        long j55 = (j40 - (j50 * 19280294)) + (j51 >> 28);
        long j56 = j51 & M28L;
        long j57 = j52 + (j55 >> 28);
        long j58 = j55 & M28L;
        long j59 = j53 + (j57 >> 28);
        long j60 = j57 & M28L;
        long j61 = j54 + (j59 >> 28);
        long j62 = j59 & M28L;
        long j63 = j44 + (j61 >> 28);
        long j64 = j61 & M28L;
        long j65 = j37 + (j63 >> 28);
        long j66 = j63 & M28L;
        long j67 = j46 + (j65 >> 28);
        long j68 = j65 & M28L;
        long j69 = j48 + (j67 >> 28);
        long j70 = j67 & M28L;
        long j71 = j69 >> 28;
        long j72 = j69 & M28L;
        long j73 = j71 - j49;
        long j74 = j56 + (j73 & (-50998291));
        long j75 = j58 + (j73 & 19280294) + (j74 >> 28);
        long j76 = j74 & M28L;
        long j77 = j60 + (j73 & 127719000) + (j75 >> 28);
        long j78 = j75 & M28L;
        long j79 = j62 + (j73 & (-6428113)) + (j77 >> 28);
        long j80 = j77 & M28L;
        long j81 = j64 + (j73 & 5343) + (j79 >> 28);
        long j82 = j79 & M28L;
        long j83 = j66 + (j81 >> 28);
        long j84 = j81 & M28L;
        long j85 = j68 + (j83 >> 28);
        long j86 = j83 & M28L;
        long j87 = j70 + (j85 >> 28);
        long j88 = j85 & M28L;
        long j89 = j72 + (j87 >> 28);
        long j90 = j87 & M28L;
        byte[] bArr2 = new byte[32];
        encode56(j76 | (j78 << 28), bArr2, 0);
        encode56(j80 | (j82 << 28), bArr2, 7);
        encode56((j86 << 28) | j84, bArr2, 14);
        encode56((j90 << 28) | j88, bArr2, 21);
        encode32((int) j89, bArr2, 28);
        return bArr2;
    }

    private static void scalarMult(byte[] bArr, PointAffine pointAffine, PointAccum pointAccum) {
        int[] iArr = new int[8];
        decodeScalar(bArr, 0, iArr);
        Nat.shiftDownBits(8, iArr, 3, 1);
        Nat.cadd(8, (~iArr[0]) & 1, iArr, f88430L, iArr);
        Nat.shiftDownBit(8, iArr, 0);
        int[] iArrPointPrecompute = pointPrecompute(pointAffine, 8);
        PointExt pointExt = new PointExt();
        pointCopy(pointAffine, pointAccum);
        pointLookup(iArrPointPrecompute, 7, pointExt);
        pointAdd(pointExt, pointAccum);
        int i10 = 62;
        while (true) {
            pointLookup(iArr, i10, iArrPointPrecompute, pointExt);
            pointAdd(pointExt, pointAccum);
            pointDouble(pointAccum);
            pointDouble(pointAccum);
            pointDouble(pointAccum);
            i10--;
            if (i10 < 0) {
                return;
            } else {
                pointDouble(pointAccum);
            }
        }
    }

    private static void scalarMultBase(byte[] bArr, PointAccum pointAccum) {
        precompute();
        int[] iArr = new int[8];
        decodeScalar(bArr, 0, iArr);
        Nat.cadd(8, (~iArr[0]) & 1, iArr, f88430L, iArr);
        Nat.shiftDownBit(8, iArr, 1);
        for (int i10 = 0; i10 < 8; i10++) {
            iArr[i10] = Interleave.shuffle2(iArr[i10]);
        }
        PointPrecomp pointPrecomp = new PointPrecomp();
        pointSetNeutral(pointAccum);
        int i11 = 28;
        while (true) {
            for (int i12 = 0; i12 < 8; i12++) {
                int i13 = iArr[i12] >>> i11;
                int i14 = (i13 >>> 3) & 1;
                pointLookup(i12, (i13 ^ (-i14)) & 7, pointPrecomp);
                X25519Field.cswap(i14, pointPrecomp.ypx_h, pointPrecomp.ymx_h);
                X25519Field.cnegate(i14, pointPrecomp.xyd);
                pointAddPrecomp(pointPrecomp, pointAccum);
            }
            i11 -= 4;
            if (i11 < 0) {
                return;
            } else {
                pointDouble(pointAccum);
            }
        }
    }

    private static void scalarMultBaseEncoded(byte[] bArr, byte[] bArr2, int i10) {
        PointAccum pointAccum = new PointAccum();
        scalarMultBase(bArr, pointAccum);
        if (encodePoint(pointAccum, bArr2, i10) != 0) {
            return;
        }
        C11759a0.m64510a();
    }

    public static void scalarMultBaseYZ(X25519.Friend friend, byte[] bArr, int i10, int[] iArr, int[] iArr2) {
        if (friend == null) {
            C3582i.m15514a("This method is only for use by X25519");
            return;
        }
        byte[] bArr2 = new byte[32];
        pruneScalar(bArr, i10, bArr2);
        PointAccum pointAccum = new PointAccum();
        scalarMultBase(bArr2, pointAccum);
        if (checkPoint(pointAccum.f88439x, pointAccum.f88440y, pointAccum.f88441z) == 0) {
            C11759a0.m64510a();
        } else {
            X25519Field.copy(pointAccum.f88440y, 0, iArr, 0);
            X25519Field.copy(pointAccum.f88441z, 0, iArr2, 0);
        }
    }

    private static void scalarMultOrderVar(PointAffine pointAffine, PointAccum pointAccum) {
        byte[] wnafVar = getWnafVar(f88430L, 5);
        PointExt[] pointExtArrPointPrecomputeVar = pointPrecomputeVar(pointCopy(pointAffine), 8);
        pointSetNeutral(pointAccum);
        int i10 = 252;
        while (true) {
            byte b10 = wnafVar[i10];
            if (b10 != 0) {
                int i11 = b10 >> BTConstants.NOTIFY_TYPE_OTHER;
                pointAddVar(i11 != 0, pointExtArrPointPrecomputeVar[(b10 ^ i11) >>> 1], pointAccum);
            }
            i10--;
            if (i10 < 0) {
                return;
            } else {
                pointDouble(pointAccum);
            }
        }
    }

    private static void scalarMultStrausVar(int[] iArr, int[] iArr2, PointAffine pointAffine, PointAccum pointAccum) {
        precompute();
        byte[] wnafVar = getWnafVar(iArr, 7);
        byte[] wnafVar2 = getWnafVar(iArr2, 5);
        PointExt[] pointExtArrPointPrecomputeVar = pointPrecomputeVar(pointCopy(pointAffine), 8);
        pointSetNeutral(pointAccum);
        int i10 = 252;
        while (true) {
            byte b10 = wnafVar[i10];
            if (b10 != 0) {
                int i11 = b10 >> BTConstants.NOTIFY_TYPE_OTHER;
                pointAddVar(i11 != 0, precompBaseTable[(b10 ^ i11) >>> 1], pointAccum);
            }
            byte b11 = wnafVar2[i10];
            if (b11 != 0) {
                int i12 = b11 >> BTConstants.NOTIFY_TYPE_OTHER;
                pointAddVar(i12 != 0, pointExtArrPointPrecomputeVar[(b11 ^ i12) >>> 1], pointAccum);
            }
            i10--;
            if (i10 < 0) {
                return;
            } else {
                pointDouble(pointAccum);
            }
        }
    }

    public static void sign(byte[] bArr, int i10, byte[] bArr2, int i11, byte[] bArr3, byte[] bArr4, int i12, int i13, byte[] bArr5, int i14) {
        implSign(bArr, i10, bArr2, i11, bArr3, (byte) 0, bArr4, i12, i13, bArr5, i14);
    }

    public static void signPrehash(byte[] bArr, int i10, byte[] bArr2, int i11, byte[] bArr3, Digest digest, byte[] bArr4, int i12) {
        byte[] bArr5 = new byte[64];
        if (64 == digest.doFinal(bArr5, 0)) {
            implSign(bArr, i10, bArr2, i11, bArr3, (byte) 1, bArr5, 0, 64, bArr4, i12);
        } else {
            C16412h0.m82600a("ph");
        }
    }

    public static boolean validatePublicKeyFull(byte[] bArr, int i10) {
        PointAffine pointAffine = new PointAffine();
        if (!decodePointVar(bArr, i10, false, pointAffine)) {
            return false;
        }
        X25519Field.normalize(pointAffine.f88442x);
        X25519Field.normalize(pointAffine.f88443y);
        if (isNeutralElementVar(pointAffine.f88442x, pointAffine.f88443y)) {
            return false;
        }
        PointAccum pointAccum = new PointAccum();
        scalarMultOrderVar(pointAffine, pointAccum);
        X25519Field.normalize(pointAccum.f88439x);
        X25519Field.normalize(pointAccum.f88440y);
        X25519Field.normalize(pointAccum.f88441z);
        return isNeutralElementVar(pointAccum.f88439x, pointAccum.f88440y, pointAccum.f88441z);
    }

    public static boolean validatePublicKeyPartial(byte[] bArr, int i10) {
        return decodePointVar(bArr, i10, false, new PointAffine());
    }

    public static boolean verify(byte[] bArr, int i10, byte[] bArr2, int i11, byte[] bArr3, byte[] bArr4, int i12, int i13) {
        return implVerify(bArr, i10, bArr2, i11, bArr3, (byte) 0, bArr4, i12, i13);
    }

    public static boolean verifyPrehash(byte[] bArr, int i10, byte[] bArr2, int i11, byte[] bArr3, Digest digest) {
        byte[] bArr4 = new byte[64];
        if (64 == digest.doFinal(bArr4, 0)) {
            return implVerify(bArr, i10, bArr2, i11, bArr3, (byte) 1, bArr4, 0, 64);
        }
        C16412h0.m82600a("ph");
        return false;
    }

    public static boolean verify(byte[] bArr, int i10, byte[] bArr2, int i11, byte[] bArr3, int i12, int i13) {
        return implVerify(bArr, i10, bArr2, i11, null, (byte) 0, bArr3, i12, i13);
    }

    private static boolean isNeutralElementVar(int[] iArr, int[] iArr2, int[] iArr3) {
        return X25519Field.isZeroVar(iArr) && X25519Field.areEqualVar(iArr2, iArr3);
    }

    public static void sign(byte[] bArr, int i10, byte[] bArr2, int i11, byte[] bArr3, int i12, int i13, byte[] bArr4, int i14) {
        implSign(bArr, i10, bArr2, i11, null, (byte) 0, bArr3, i12, i13, bArr4, i14);
    }

    private static void pointExtendXY(PointExt pointExt) {
        X25519Field.one(pointExt.f88447z);
        X25519Field.mul(pointExt.f88445x, pointExt.f88446y, pointExt.f88444t);
    }

    public static void sign(byte[] bArr, int i10, byte[] bArr2, int i11, int i12, byte[] bArr3, int i13) {
        implSign(bArr, i10, null, (byte) 0, bArr2, i11, i12, bArr3, i13);
    }

    public static void sign(byte[] bArr, int i10, byte[] bArr2, byte[] bArr3, int i11, int i12, byte[] bArr4, int i13) {
        implSign(bArr, i10, bArr2, (byte) 0, bArr3, i11, i12, bArr4, i13);
    }

    private static void pointSetNeutral(PointExt pointExt) {
        X25519Field.zero(pointExt.f88445x);
        X25519Field.one(pointExt.f88446y);
        X25519Field.one(pointExt.f88447z);
        X25519Field.zero(pointExt.f88444t);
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

    public static void signPrehash(byte[] bArr, int i10, byte[] bArr2, Digest digest, byte[] bArr3, int i11) {
        byte[] bArr4 = new byte[64];
        if (64 == digest.doFinal(bArr4, 0)) {
            implSign(bArr, i10, bArr2, (byte) 1, bArr4, 0, 64, bArr3, i11);
        } else {
            C16412h0.m82600a("ph");
        }
    }

    private static PointExt pointCopy(PointAffine pointAffine) {
        PointExt pointExt = new PointExt();
        X25519Field.copy(pointAffine.f88442x, 0, pointExt.f88445x, 0);
        X25519Field.copy(pointAffine.f88443y, 0, pointExt.f88446y, 0);
        pointExtendXY(pointExt);
        return pointExt;
    }

    public static void signPrehash(byte[] bArr, int i10, byte[] bArr2, byte[] bArr3, int i11, byte[] bArr4, int i12) {
        implSign(bArr, i10, bArr2, (byte) 1, bArr3, i11, 64, bArr4, i12);
    }

    private static PointExt pointCopy(PointExt pointExt) {
        PointExt pointExt2 = new PointExt();
        pointCopy(pointExt, pointExt2);
        return pointExt2;
    }

    private static void pointCopy(PointAffine pointAffine, PointAccum pointAccum) {
        X25519Field.copy(pointAffine.f88442x, 0, pointAccum.f88439x, 0);
        X25519Field.copy(pointAffine.f88443y, 0, pointAccum.f88440y, 0);
        pointExtendXY(pointAccum);
    }

    private static void pointCopy(PointExt pointExt, PointExt pointExt2) {
        X25519Field.copy(pointExt.f88445x, 0, pointExt2.f88445x, 0);
        X25519Field.copy(pointExt.f88446y, 0, pointExt2.f88446y, 0);
        X25519Field.copy(pointExt.f88447z, 0, pointExt2.f88447z, 0);
        X25519Field.copy(pointExt.f88444t, 0, pointExt2.f88444t, 0);
    }

    private static int checkPoint(int[] iArr, int[] iArr2) {
        int[] iArrCreate = X25519Field.create();
        int[] iArrCreate2 = X25519Field.create();
        int[] iArrCreate3 = X25519Field.create();
        X25519Field.sqr(iArr, iArrCreate2);
        X25519Field.sqr(iArr2, iArrCreate3);
        X25519Field.mul(iArrCreate2, iArrCreate3, iArrCreate);
        X25519Field.sub(iArrCreate3, iArrCreate2, iArrCreate3);
        X25519Field.mul(iArrCreate, C_d, iArrCreate);
        X25519Field.addOne(iArrCreate);
        X25519Field.sub(iArrCreate, iArrCreate3, iArrCreate);
        X25519Field.normalize(iArrCreate);
        return X25519Field.isZero(iArrCreate);
    }

    private static void implSign(Digest digest, byte[] bArr, byte[] bArr2, byte[] bArr3, int i10, byte[] bArr4, byte b10, byte[] bArr5, int i11, int i12, byte[] bArr6, int i13) {
        dom2(digest, b10, bArr4);
        digest.update(bArr, 32, 32);
        digest.update(bArr5, i11, i12);
        digest.doFinal(bArr, 0);
        byte[] bArrReduceScalar = reduceScalar(bArr);
        byte[] bArr7 = new byte[32];
        scalarMultBaseEncoded(bArrReduceScalar, bArr7, 0);
        dom2(digest, b10, bArr4);
        digest.update(bArr7, 0, 32);
        digest.update(bArr3, i10, 32);
        digest.update(bArr5, i11, i12);
        digest.doFinal(bArr, 0);
        byte[] bArrCalculateS = calculateS(bArrReduceScalar, reduceScalar(bArr), bArr2);
        System.arraycopy(bArr7, 0, bArr6, i13, 32);
        System.arraycopy(bArrCalculateS, 0, bArr6, i13 + 32, 32);
    }

    private static void implSign(byte[] bArr, int i10, byte[] bArr2, int i11, byte[] bArr3, byte b10, byte[] bArr4, int i12, int i13, byte[] bArr5, int i14) {
        if (!checkContextVar(bArr3, b10)) {
            C16412h0.m82600a("ctx");
            return;
        }
        Digest digestCreateDigest = createDigest();
        byte[] bArr6 = new byte[digestCreateDigest.getDigestSize()];
        digestCreateDigest.update(bArr, i10, 32);
        digestCreateDigest.doFinal(bArr6, 0);
        byte[] bArr7 = new byte[32];
        pruneScalar(bArr6, 0, bArr7);
        implSign(digestCreateDigest, bArr6, bArr7, bArr2, i11, bArr3, b10, bArr4, i12, i13, bArr5, i14);
    }

    private static void pointLookup(int[] iArr, int i10, PointExt pointExt) {
        int i11 = i10 * 40;
        X25519Field.copy(iArr, i11, pointExt.f88445x, 0);
        X25519Field.copy(iArr, i11 + 10, pointExt.f88446y, 0);
        X25519Field.copy(iArr, i11 + 20, pointExt.f88447z, 0);
        X25519Field.copy(iArr, i11 + 30, pointExt.f88444t, 0);
    }

    private static void pointLookup(int i10, int i11, PointPrecomp pointPrecomp) {
        int i12 = i10 * 240;
        for (int i13 = 0; i13 < 8; i13++) {
            int i14 = ((i13 ^ i11) - 1) >> 31;
            X25519Field.cmov(i14, precompBase, i12, pointPrecomp.ypx_h, 0);
            X25519Field.cmov(i14, precompBase, i12 + 10, pointPrecomp.ymx_h, 0);
            X25519Field.cmov(i14, precompBase, i12 + 20, pointPrecomp.xyd, 0);
            i12 += 30;
        }
    }

    private static void pointAdd(PointExt pointExt, PointAccum pointAccum) {
        int[] iArrCreate = X25519Field.create();
        int[] iArrCreate2 = X25519Field.create();
        int[] iArrCreate3 = X25519Field.create();
        int[] iArrCreate4 = X25519Field.create();
        int[] iArr = pointAccum.f88437u;
        int[] iArrCreate5 = X25519Field.create();
        int[] iArrCreate6 = X25519Field.create();
        int[] iArr2 = pointAccum.f88438v;
        X25519Field.apm(pointAccum.f88440y, pointAccum.f88439x, iArrCreate2, iArrCreate);
        X25519Field.apm(pointExt.f88446y, pointExt.f88445x, iArrCreate4, iArrCreate3);
        X25519Field.mul(iArrCreate, iArrCreate3, iArrCreate);
        X25519Field.mul(iArrCreate2, iArrCreate4, iArrCreate2);
        X25519Field.mul(pointAccum.f88437u, pointAccum.f88438v, iArrCreate3);
        X25519Field.mul(iArrCreate3, pointExt.f88444t, iArrCreate3);
        X25519Field.mul(iArrCreate3, C_d2, iArrCreate3);
        X25519Field.mul(pointAccum.f88441z, pointExt.f88447z, iArrCreate4);
        X25519Field.add(iArrCreate4, iArrCreate4, iArrCreate4);
        X25519Field.apm(iArrCreate2, iArrCreate, iArr2, iArr);
        X25519Field.apm(iArrCreate4, iArrCreate3, iArrCreate6, iArrCreate5);
        X25519Field.carry(iArrCreate6);
        X25519Field.mul(iArr, iArrCreate5, pointAccum.f88439x);
        X25519Field.mul(iArrCreate6, iArr2, pointAccum.f88440y);
        X25519Field.mul(iArrCreate5, iArrCreate6, pointAccum.f88441z);
    }

    private static void pointAddVar(boolean z10, PointExt pointExt, PointAccum pointAccum) {
        int[] iArr;
        int[] iArr2;
        int[] iArr3;
        int[] iArr4;
        int[] iArrCreate = X25519Field.create();
        int[] iArrCreate2 = X25519Field.create();
        int[] iArrCreate3 = X25519Field.create();
        int[] iArrCreate4 = X25519Field.create();
        int[] iArr5 = pointAccum.f88437u;
        int[] iArrCreate5 = X25519Field.create();
        int[] iArrCreate6 = X25519Field.create();
        int[] iArr6 = pointAccum.f88438v;
        if (z10) {
            iArr2 = iArrCreate3;
            iArr = iArrCreate4;
            iArr4 = iArrCreate5;
            iArr3 = iArrCreate6;
        } else {
            iArr = iArrCreate3;
            iArr2 = iArrCreate4;
            iArr3 = iArrCreate5;
            iArr4 = iArrCreate6;
        }
        X25519Field.apm(pointAccum.f88440y, pointAccum.f88439x, iArrCreate2, iArrCreate);
        X25519Field.apm(pointExt.f88446y, pointExt.f88445x, iArr2, iArr);
        X25519Field.mul(iArrCreate, iArrCreate3, iArrCreate);
        X25519Field.mul(iArrCreate2, iArrCreate4, iArrCreate2);
        X25519Field.mul(pointAccum.f88437u, pointAccum.f88438v, iArrCreate3);
        X25519Field.mul(iArrCreate3, pointExt.f88444t, iArrCreate3);
        X25519Field.mul(iArrCreate3, C_d2, iArrCreate3);
        X25519Field.mul(pointAccum.f88441z, pointExt.f88447z, iArrCreate4);
        X25519Field.add(iArrCreate4, iArrCreate4, iArrCreate4);
        X25519Field.apm(iArrCreate2, iArrCreate, iArr6, iArr5);
        X25519Field.apm(iArrCreate4, iArrCreate3, iArr4, iArr3);
        X25519Field.carry(iArr4);
        X25519Field.mul(iArr5, iArrCreate5, pointAccum.f88439x);
        X25519Field.mul(iArrCreate6, iArr6, pointAccum.f88440y);
        X25519Field.mul(iArrCreate5, iArrCreate6, pointAccum.f88441z);
    }
}
