package org.bouncycastle.crypto.digests;

import androidx.recyclerview.widget.C1167l;
import com.baidu.location.BDLocation;
import com.baidu.navisdk.p159ui.widget.expandlayout.BNExpandConstraintLayout;
import com.baidu.p055ar.face.algo.FAUEnum;
import com.jieli.jl_rcsp.constant.Command;
import com.umeng.commonsdk.statistics.UMErrorCode;
import okhttp3.internal.p524ws.WebSocketProtocol;
import org.bouncycastle.crypto.ExtendedDigest;
import org.bouncycastle.math.Primes;
import org.bouncycastle.util.Arrays;
import org.bouncycastle.util.Memoable;

/* JADX INFO: loaded from: classes5.dex */
public final class WhirlpoolDigest implements ExtendedDigest, Memoable {
    private static final int BITCOUNT_ARRAY_SIZE = 32;
    private static final int BYTE_LENGTH = 64;
    private static final int DIGEST_LENGTH_BYTES = 64;
    private static final short[] EIGHT;
    private static final int REDUCTION_POLYNOMIAL = 285;
    private static final int ROUNDS = 10;

    /* JADX INFO: renamed from: _K */
    private long[] f87939_K;

    /* JADX INFO: renamed from: _L */
    private long[] f87940_L;
    private short[] _bitCount;
    private long[] _block;
    private byte[] _buffer;
    private int _bufferPos;
    private long[] _hash;
    private final long[] _rc;
    private long[] _state;
    private static final int[] SBOX = {24, 35, 198, 232, 135, 184, 1, 79, 54, Command.CMD_SPORTS_INFO_STATUS_SYNC, 210, 245, UMErrorCode.E_UM_BE_EMPTY_URL_PATH, 111, 145, 82, 96, 188, 155, 142, Command.CMD_DEVICE_PUSH_SENSOR_LOG_TO_APP, 12, 123, 53, 29, 224, 215, 194, 46, 75, 254, 87, 21, 119, 55, 229, 159, 240, 74, 218, 88, 201, 41, 10, 177, 160, 107, 133, 189, 93, 16, 244, 203, 62, 5, 103, 228, 39, 65, 139, BDLocation.TypeServerError, 125, 149, Command.CMD_SET_DEVICE_STORAGE, 251, 238, 124, 102, 221, 23, 71, 158, 202, 45, 191, 7, 173, 90, 131, 51, 99, 2, 170, 113, 200, 25, 73, Command.CMD_GET_DEVICE_CONFIG_INFO, Command.CMD_NOTIFY_FILE_STRUCTURE_CHANGE, 227, 91, 136, 154, 38, 50, 176, 233, 15, Command.CMD_GET_LOW_LATENCY_SETTINGS, 128, 190, FAUEnum.PR_TRACK_FAILED, 52, 72, 255, UMErrorCode.E_UM_BE_ERROR_WORK_MODE, 144, 95, 32, 104, 26, 174, 180, 84, 147, 34, 100, Command.CMD_PHONE_NUMBER_PLAY_MODE, 115, 18, 64, 8, 195, 236, 219, 161, 141, 61, 151, 0, FAUEnum.PR_TRACK_NO_RESULT, 43, 118, 130, Command.CMD_GET_EXTERNAL_FLASH_MSG, 27, 181, 175, 106, 80, 69, 243, 48, 239, 63, 85, 162, 234, 101, 186, 47, 192, 222, 28, 253, 77, 146, 117, 6, 138, 178, 230, 14, 31, 98, 212, 168, BNExpandConstraintLayout.MIN_DISTANCE, 249, 197, 37, 89, 132, 114, 57, 76, 94, UMErrorCode.E_UM_BE_NOT_MAINPROCESS, 56, 140, 209, Command.CMD_HEALTH_SETTING, 226, 97, 179, 33, 156, 30, 67, 199, 252, 4, 81, 153, 109, 13, C1167l.e.DEFAULT_SWIPE_ANIMATION_DURATION, 223, WebSocketProtocol.PAYLOAD_SHORT, 36, 59, 171, FAUEnum.PR_TRACK_ERROR, 17, 143, 78, 183, 235, 60, 129, 148, 247, 185, 19, 44, Primes.SMALL_FACTOR_LIMIT, 231, 110, 196, 3, 86, 68, 127, 169, 42, 187, Command.CMD_ADV_GET_INFO, 83, 220, 11, 157, 108, 49, 116, 246, 70, 172, 137, 20, 225, 22, 58, 105, 9, 112, 182, 208, 237, 204, 66, 152, Command.CMD_NFC_OPERATION, 40, 92, 248, 134};

    /* JADX INFO: renamed from: C0 */
    private static final long[] f87931C0 = new long[256];

    /* JADX INFO: renamed from: C1 */
    private static final long[] f87932C1 = new long[256];

    /* JADX INFO: renamed from: C2 */
    private static final long[] f87933C2 = new long[256];

    /* JADX INFO: renamed from: C3 */
    private static final long[] f87934C3 = new long[256];

    /* JADX INFO: renamed from: C4 */
    private static final long[] f87935C4 = new long[256];

    /* JADX INFO: renamed from: C5 */
    private static final long[] f87936C5 = new long[256];

    /* JADX INFO: renamed from: C6 */
    private static final long[] f87937C6 = new long[256];

    /* JADX INFO: renamed from: C7 */
    private static final long[] f87938C7 = new long[256];

    static {
        short[] sArr = new short[32];
        EIGHT = sArr;
        sArr[31] = 8;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, org.bouncycastle.crypto.digests.WhirlpoolDigest] */
    public WhirlpoolDigest() {
        ?? obj = new Object();
        obj._rc = new long[11];
        obj._buffer = new byte[64];
        obj._bufferPos = 0;
        obj._bitCount = new short[32];
        obj._hash = new long[8];
        obj.f87939_K = new long[8];
        obj.f87940_L = new long[8];
        obj._block = new long[8];
        obj._state = new long[8];
        int i10 = 0;
        WhirlpoolDigest whirlpoolDigest = obj;
        while (i10 < 256) {
            int i11 = SBOX[i10];
            int iMaskWithReductionPolynomial = whirlpoolDigest.maskWithReductionPolynomial(i11 << 1);
            int iMaskWithReductionPolynomial2 = whirlpoolDigest.maskWithReductionPolynomial(iMaskWithReductionPolynomial << 1);
            int i12 = iMaskWithReductionPolynomial2 ^ i11;
            int iMaskWithReductionPolynomial3 = whirlpoolDigest.maskWithReductionPolynomial(iMaskWithReductionPolynomial2 << 1);
            int i13 = iMaskWithReductionPolynomial3 ^ i11;
            f87931C0[i10] = whirlpoolDigest.packIntoLong(i11, i11, iMaskWithReductionPolynomial2, i11, iMaskWithReductionPolynomial3, i12, iMaskWithReductionPolynomial, i13);
            f87932C1[i10] = packIntoLong(i13, i11, i11, iMaskWithReductionPolynomial2, i11, iMaskWithReductionPolynomial3, i12, iMaskWithReductionPolynomial);
            f87933C2[i10] = packIntoLong(iMaskWithReductionPolynomial, i13, i11, i11, iMaskWithReductionPolynomial2, i11, iMaskWithReductionPolynomial3, i12);
            f87934C3[i10] = packIntoLong(i12, iMaskWithReductionPolynomial, i13, i11, i11, iMaskWithReductionPolynomial2, i11, iMaskWithReductionPolynomial3);
            f87935C4[i10] = packIntoLong(iMaskWithReductionPolynomial3, i12, iMaskWithReductionPolynomial, i13, i11, i11, iMaskWithReductionPolynomial2, i11);
            f87936C5[i10] = packIntoLong(i11, iMaskWithReductionPolynomial3, i12, iMaskWithReductionPolynomial, i13, i11, i11, iMaskWithReductionPolynomial2);
            f87937C6[i10] = packIntoLong(iMaskWithReductionPolynomial2, i11, iMaskWithReductionPolynomial3, i12, iMaskWithReductionPolynomial, i13, i11, i11);
            WhirlpoolDigest whirlpoolDigest2 = this;
            f87938C7[i10] = whirlpoolDigest2.packIntoLong(i11, iMaskWithReductionPolynomial2, i11, iMaskWithReductionPolynomial3, i12, iMaskWithReductionPolynomial, i13, i11);
            i10++;
            whirlpoolDigest = whirlpoolDigest2;
        }
        whirlpoolDigest._rc[0] = 0;
        for (int i14 = 1; i14 <= 10; i14++) {
            int i15 = (i14 - 1) * 8;
            whirlpoolDigest._rc[i14] = (((((((f87931C0[i15] & (-72057594037927936L)) ^ (f87932C1[i15 + 1] & 71776119061217280L)) ^ (f87933C2[i15 + 2] & 280375465082880L)) ^ (f87934C3[i15 + 3] & 1095216660480L)) ^ (f87935C4[i15 + 4] & 4278190080L)) ^ (f87936C5[i15 + 5] & 16711680)) ^ (f87937C6[i15 + 6] & 65280)) ^ (f87938C7[i15 + 7] & 255);
        }
    }

    private long bytesToLongFromBuffer(byte[] bArr, int i10) {
        return (((long) bArr[i10 + 7]) & 255) | ((((long) bArr[i10]) & 255) << 56) | ((((long) bArr[i10 + 1]) & 255) << 48) | ((((long) bArr[i10 + 2]) & 255) << 40) | ((((long) bArr[i10 + 3]) & 255) << 32) | ((((long) bArr[i10 + 4]) & 255) << 24) | ((((long) bArr[i10 + 5]) & 255) << 16) | ((((long) bArr[i10 + 6]) & 255) << 8);
    }

    private void convertLongToByteArray(long j10, byte[] bArr, int i10) {
        for (int i11 = 0; i11 < 8; i11++) {
            bArr[i10 + i11] = (byte) ((j10 >> (56 - (i11 * 8))) & 255);
        }
    }

    private byte[] copyBitLength() {
        byte[] bArr = new byte[32];
        for (int i10 = 0; i10 < 32; i10++) {
            bArr[i10] = (byte) (this._bitCount[i10] & 255);
        }
        return bArr;
    }

    private void finish() {
        byte[] bArrCopyBitLength = copyBitLength();
        byte[] bArr = this._buffer;
        int i10 = this._bufferPos;
        int i11 = i10 + 1;
        this._bufferPos = i11;
        bArr[i10] = (byte) (bArr[i10] | 128);
        if (i11 == bArr.length) {
            processFilledBuffer(bArr, 0);
        }
        if (this._bufferPos > 32) {
            while (this._bufferPos != 0) {
                update((byte) 0);
            }
        }
        while (this._bufferPos <= 32) {
            update((byte) 0);
        }
        System.arraycopy(bArrCopyBitLength, 0, this._buffer, 32, bArrCopyBitLength.length);
        processFilledBuffer(this._buffer, 0);
    }

    private void increment() {
        int i10 = 0;
        for (int length = this._bitCount.length - 1; length >= 0; length--) {
            short[] sArr = this._bitCount;
            int i11 = (sArr[length] & 255) + EIGHT[length] + i10;
            i10 = i11 >>> 8;
            sArr[length] = (short) (i11 & 255);
        }
    }

    private int maskWithReductionPolynomial(int i10) {
        return ((long) i10) >= 256 ? i10 ^ REDUCTION_POLYNOMIAL : i10;
    }

    private long packIntoLong(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        return (((((((((long) i11) << 48) ^ (((long) i10) << 56)) ^ (((long) i12) << 40)) ^ (((long) i13) << 32)) ^ (((long) i14) << 24)) ^ (((long) i15) << 16)) ^ (((long) i16) << 8)) ^ ((long) i17);
    }

    private void processFilledBuffer(byte[] bArr, int i10) {
        for (int i11 = 0; i11 < this._state.length; i11++) {
            this._block[i11] = bytesToLongFromBuffer(this._buffer, i11 * 8);
        }
        processBlock();
        this._bufferPos = 0;
        Arrays.fill(this._buffer, (byte) 0);
    }

    @Override // org.bouncycastle.util.Memoable
    public Memoable copy() {
        return new WhirlpoolDigest(this);
    }

    @Override // org.bouncycastle.crypto.Digest
    public int doFinal(byte[] bArr, int i10) {
        finish();
        for (int i11 = 0; i11 < 8; i11++) {
            convertLongToByteArray(this._hash[i11], bArr, (i11 * 8) + i10);
        }
        reset();
        return getDigestSize();
    }

    @Override // org.bouncycastle.crypto.Digest
    public String getAlgorithmName() {
        return "Whirlpool";
    }

    @Override // org.bouncycastle.crypto.ExtendedDigest
    public int getByteLength() {
        return 64;
    }

    @Override // org.bouncycastle.crypto.Digest
    public int getDigestSize() {
        return 64;
    }

    public void processBlock() {
        long[] jArr;
        long[] jArr2;
        for (int i10 = 0; i10 < 8; i10++) {
            long[] jArr3 = this._state;
            long j10 = this._block[i10];
            long[] jArr4 = this.f87939_K;
            long j11 = this._hash[i10];
            jArr4[i10] = j11;
            jArr3[i10] = j10 ^ j11;
        }
        for (int i11 = 1; i11 <= 10; i11++) {
            int i12 = 0;
            while (true) {
                jArr = this.f87940_L;
                if (i12 >= 8) {
                    break;
                }
                jArr[i12] = 0;
                long[] jArr5 = f87931C0;
                long[] jArr6 = this.f87939_K;
                long j12 = jArr5[((int) (jArr6[i12 & 7] >>> 56)) & 255];
                jArr[i12] = j12;
                long j13 = f87932C1[((int) (jArr6[(i12 - 1) & 7] >>> 48)) & 255] ^ j12;
                jArr[i12] = j13;
                long j14 = j13 ^ f87933C2[((int) (jArr6[(i12 - 2) & 7] >>> 40)) & 255];
                jArr[i12] = j14;
                long j15 = j14 ^ f87934C3[((int) (jArr6[(i12 - 3) & 7] >>> 32)) & 255];
                jArr[i12] = j15;
                long j16 = j15 ^ f87935C4[((int) (jArr6[(i12 - 4) & 7] >>> 24)) & 255];
                jArr[i12] = j16;
                long j17 = j16 ^ f87936C5[((int) (jArr6[(i12 - 5) & 7] >>> 16)) & 255];
                jArr[i12] = j17;
                long j18 = j17 ^ f87937C6[((int) (jArr6[(i12 - 6) & 7] >>> 8)) & 255];
                jArr[i12] = j18;
                jArr[i12] = j18 ^ f87938C7[((int) jArr6[(i12 - 7) & 7]) & 255];
                i12++;
            }
            long[] jArr7 = this.f87939_K;
            System.arraycopy(jArr, 0, jArr7, 0, jArr7.length);
            long[] jArr8 = this.f87939_K;
            jArr8[0] = jArr8[0] ^ this._rc[i11];
            int i13 = 0;
            while (true) {
                jArr2 = this.f87940_L;
                if (i13 < 8) {
                    long j19 = this.f87939_K[i13];
                    jArr2[i13] = j19;
                    long[] jArr9 = f87931C0;
                    long[] jArr10 = this._state;
                    long j20 = j19 ^ jArr9[((int) (jArr10[i13 & 7] >>> 56)) & 255];
                    jArr2[i13] = j20;
                    long j21 = j20 ^ f87932C1[((int) (jArr10[(i13 - 1) & 7] >>> 48)) & 255];
                    jArr2[i13] = j21;
                    long j22 = j21 ^ f87933C2[((int) (jArr10[(i13 - 2) & 7] >>> 40)) & 255];
                    jArr2[i13] = j22;
                    long j23 = j22 ^ f87934C3[((int) (jArr10[(i13 - 3) & 7] >>> 32)) & 255];
                    jArr2[i13] = j23;
                    long j24 = j23 ^ f87935C4[((int) (jArr10[(i13 - 4) & 7] >>> 24)) & 255];
                    jArr2[i13] = j24;
                    long j25 = j24 ^ f87936C5[((int) (jArr10[(i13 - 5) & 7] >>> 16)) & 255];
                    jArr2[i13] = j25;
                    long j26 = j25 ^ f87937C6[((int) (jArr10[(i13 - 6) & 7] >>> 8)) & 255];
                    jArr2[i13] = j26;
                    jArr2[i13] = j26 ^ f87938C7[((int) jArr10[(i13 - 7) & 7]) & 255];
                    i13++;
                }
            }
            long[] jArr11 = this._state;
            System.arraycopy(jArr2, 0, jArr11, 0, jArr11.length);
        }
        for (int i14 = 0; i14 < 8; i14++) {
            long[] jArr12 = this._hash;
            jArr12[i14] = jArr12[i14] ^ (this._state[i14] ^ this._block[i14]);
        }
    }

    @Override // org.bouncycastle.util.Memoable
    public void reset(Memoable memoable) {
        WhirlpoolDigest whirlpoolDigest = (WhirlpoolDigest) memoable;
        long[] jArr = whirlpoolDigest._rc;
        long[] jArr2 = this._rc;
        System.arraycopy(jArr, 0, jArr2, 0, jArr2.length);
        byte[] bArr = whirlpoolDigest._buffer;
        byte[] bArr2 = this._buffer;
        System.arraycopy(bArr, 0, bArr2, 0, bArr2.length);
        this._bufferPos = whirlpoolDigest._bufferPos;
        short[] sArr = whirlpoolDigest._bitCount;
        short[] sArr2 = this._bitCount;
        System.arraycopy(sArr, 0, sArr2, 0, sArr2.length);
        long[] jArr3 = whirlpoolDigest._hash;
        long[] jArr4 = this._hash;
        System.arraycopy(jArr3, 0, jArr4, 0, jArr4.length);
        long[] jArr5 = whirlpoolDigest.f87939_K;
        long[] jArr6 = this.f87939_K;
        System.arraycopy(jArr5, 0, jArr6, 0, jArr6.length);
        long[] jArr7 = whirlpoolDigest.f87940_L;
        long[] jArr8 = this.f87940_L;
        System.arraycopy(jArr7, 0, jArr8, 0, jArr8.length);
        long[] jArr9 = whirlpoolDigest._block;
        long[] jArr10 = this._block;
        System.arraycopy(jArr9, 0, jArr10, 0, jArr10.length);
        long[] jArr11 = whirlpoolDigest._state;
        long[] jArr12 = this._state;
        System.arraycopy(jArr11, 0, jArr12, 0, jArr12.length);
    }

    @Override // org.bouncycastle.crypto.Digest
    public void update(byte b10) {
        byte[] bArr = this._buffer;
        int i10 = this._bufferPos;
        bArr[i10] = b10;
        int i11 = i10 + 1;
        this._bufferPos = i11;
        if (i11 == bArr.length) {
            processFilledBuffer(bArr, 0);
        }
        increment();
    }

    @Override // org.bouncycastle.crypto.Digest
    public void update(byte[] bArr, int i10, int i11) {
        while (i11 > 0) {
            update(bArr[i10]);
            i10++;
            i11--;
        }
    }

    @Override // org.bouncycastle.crypto.Digest
    public void reset() {
        this._bufferPos = 0;
        Arrays.fill(this._bitCount, (short) 0);
        Arrays.fill(this._buffer, (byte) 0);
        Arrays.fill(this._hash, 0L);
        Arrays.fill(this.f87939_K, 0L);
        Arrays.fill(this.f87940_L, 0L);
        Arrays.fill(this._block, 0L);
        Arrays.fill(this._state, 0L);
    }

    public WhirlpoolDigest(WhirlpoolDigest whirlpoolDigest) {
        this._rc = new long[11];
        this._buffer = new byte[64];
        this._bufferPos = 0;
        this._bitCount = new short[32];
        this._hash = new long[8];
        this.f87939_K = new long[8];
        this.f87940_L = new long[8];
        this._block = new long[8];
        this._state = new long[8];
        reset(whirlpoolDigest);
    }
}
