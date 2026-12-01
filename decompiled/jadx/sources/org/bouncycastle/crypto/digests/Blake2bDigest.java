package org.bouncycastle.crypto.digests;

import android.R;
import com.jieli.jl_audio_decode.constant.ErrorCode;
import org.bouncycastle.crypto.ExtendedDigest;
import org.bouncycastle.util.Arrays;
import org.bouncycastle.util.Longs;
import org.bouncycastle.util.Pack;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes5.dex */
public class Blake2bDigest implements ExtendedDigest {
    private static final int BLOCK_LENGTH_BYTES = 128;
    private byte[] buffer;
    private int bufferPos;
    private long[] chainValue;
    private int digestLength;

    /* JADX INFO: renamed from: f0 */
    private long f87798f0;
    private long[] internalState;
    private byte[] key;
    private int keyLength;
    private byte[] personalization;
    private byte[] salt;

    /* JADX INFO: renamed from: t0 */
    private long f87799t0;

    /* JADX INFO: renamed from: t1 */
    private long f87800t1;
    private static final long[] blake2b_IV = {7640891576956012808L, -4942790177534073029L, 4354685564936845355L, -6534734903238641935L, 5840696475078001361L, -7276294671716946913L, 2270897969802886507L, 6620516959819538809L};
    private static final byte[][] blake2b_sigma = {new byte[]{0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15}, new byte[]{14, 10, 4, 8, 9, 15, 13, 6, 1, 12, 0, 2, 11, 7, 5, 3}, new byte[]{11, 8, 12, 0, 5, 2, 15, 13, 10, 14, 3, 6, 7, 1, 9, 4}, new byte[]{7, 9, 3, 1, 13, 12, 11, 14, 2, 6, 5, 10, 4, 0, 15, 8}, new byte[]{9, 0, 5, 7, 2, 4, 10, 15, 14, 1, 11, 12, 6, 8, 3, 13}, new byte[]{2, 12, 6, 10, 0, 11, 8, 3, 4, 13, 7, 5, 15, 14, 1, 9}, new byte[]{12, 5, 1, 15, 14, 13, 4, 10, 0, 7, 6, 3, 9, 2, 8, 11}, new byte[]{13, 11, 7, 14, 12, 1, 3, 9, 5, 0, 15, 4, 8, 6, 2, 10}, new byte[]{6, 15, 14, 9, 11, 3, 0, 8, 12, 2, 13, 7, 1, 4, 10, 5}, new byte[]{10, 2, 8, 4, 7, 6, 1, 5, 15, 11, 9, 14, 3, 12, 13, 0}, new byte[]{0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15}, new byte[]{14, 10, 4, 8, 9, 15, 13, 6, 1, 12, 0, 2, 11, 7, 5, 3}};
    private static int ROUNDS = 12;

    public Blake2bDigest(byte[] bArr, int i10, byte[] bArr2, byte[] bArr3) {
        this.digestLength = 64;
        this.keyLength = 0;
        this.salt = null;
        this.personalization = null;
        this.key = null;
        this.bufferPos = 0;
        this.internalState = new long[16];
        this.chainValue = null;
        this.f87799t0 = 0L;
        this.f87800t1 = 0L;
        this.f87798f0 = 0L;
        this.buffer = new byte[128];
        if (i10 < 1 || i10 > 64) {
            C16412h0.m82600a("Invalid digest length (required: 1 - 64)");
            throw null;
        }
        this.digestLength = i10;
        if (bArr2 != null) {
            if (bArr2.length != 16) {
                C16412h0.m82600a("salt length must be exactly 16 bytes");
                throw null;
            }
            byte[] bArr4 = new byte[16];
            this.salt = bArr4;
            System.arraycopy(bArr2, 0, bArr4, 0, bArr2.length);
        }
        if (bArr3 != null) {
            if (bArr3.length != 16) {
                C16412h0.m82600a("personalization length must be exactly 16 bytes");
                throw null;
            }
            byte[] bArr5 = new byte[16];
            this.personalization = bArr5;
            System.arraycopy(bArr3, 0, bArr5, 0, bArr3.length);
        }
        if (bArr != null) {
            byte[] bArr6 = new byte[bArr.length];
            this.key = bArr6;
            System.arraycopy(bArr, 0, bArr6, 0, bArr.length);
            if (bArr.length > 64) {
                C16412h0.m82600a("Keys > 64 are not supported");
                throw null;
            }
            this.keyLength = bArr.length;
            System.arraycopy(bArr, 0, this.buffer, 0, bArr.length);
            this.bufferPos = 128;
        }
        init();
    }

    /* JADX INFO: renamed from: G */
    private void m84665G(long j10, long j11, int i10, int i11, int i12, int i13) {
        long[] jArr = this.internalState;
        long j12 = jArr[i10] + jArr[i11] + j10;
        jArr[i10] = j12;
        jArr[i13] = Longs.rotateRight(jArr[i13] ^ j12, 32);
        long[] jArr2 = this.internalState;
        long j13 = jArr2[i12] + jArr2[i13];
        jArr2[i12] = j13;
        jArr2[i11] = Longs.rotateRight(j13 ^ jArr2[i11], 24);
        long[] jArr3 = this.internalState;
        long j14 = jArr3[i10] + jArr3[i11] + j11;
        jArr3[i10] = j14;
        jArr3[i13] = Longs.rotateRight(jArr3[i13] ^ j14, 16);
        long[] jArr4 = this.internalState;
        long j15 = jArr4[i12] + jArr4[i13];
        jArr4[i12] = j15;
        jArr4[i11] = Longs.rotateRight(j15 ^ jArr4[i11], 63);
    }

    private void compress(byte[] bArr, int i10) {
        initializeInternalState();
        long[] jArr = new long[16];
        int i11 = 0;
        for (int i12 = 0; i12 < 16; i12++) {
            jArr[i12] = Pack.littleEndianToLong(bArr, (i12 * 8) + i10);
        }
        for (int i13 = 0; i13 < ROUNDS; i13++) {
            byte[][] bArr2 = blake2b_sigma;
            byte[] bArr3 = bArr2[i13];
            m84665G(jArr[bArr3[0]], jArr[bArr3[1]], 0, 4, 8, 12);
            byte[] bArr4 = bArr2[i13];
            m84665G(jArr[bArr4[2]], jArr[bArr4[3]], 1, 5, 9, 13);
            byte[] bArr5 = bArr2[i13];
            m84665G(jArr[bArr5[4]], jArr[bArr5[5]], 2, 6, 10, 14);
            byte[] bArr6 = bArr2[i13];
            m84665G(jArr[bArr6[6]], jArr[bArr6[7]], 3, 7, 11, 15);
            byte[] bArr7 = bArr2[i13];
            m84665G(jArr[bArr7[8]], jArr[bArr7[9]], 0, 5, 10, 15);
            byte[] bArr8 = bArr2[i13];
            m84665G(jArr[bArr8[10]], jArr[bArr8[11]], 1, 6, 11, 12);
            byte[] bArr9 = bArr2[i13];
            m84665G(jArr[bArr9[12]], jArr[bArr9[13]], 2, 7, 8, 13);
            byte[] bArr10 = bArr2[i13];
            m84665G(jArr[bArr10[14]], jArr[bArr10[15]], 3, 4, 9, 14);
        }
        while (true) {
            long[] jArr2 = this.chainValue;
            if (i11 >= jArr2.length) {
                return;
            }
            long j10 = jArr2[i11];
            long[] jArr3 = this.internalState;
            jArr2[i11] = (j10 ^ jArr3[i11]) ^ jArr3[i11 + 8];
            i11++;
        }
    }

    private void init() {
        if (this.chainValue == null) {
            long[] jArr = {jArr[0] ^ ((long) ((this.digestLength | (this.keyLength << 8)) | R.attr.theme)), jArr[1], jArr[2], jArr[3], j, jArr[5], 0, 0};
            this.chainValue = jArr;
            long[] jArr2 = blake2b_IV;
            long j10 = jArr2[4];
            byte[] bArr = this.salt;
            if (bArr != null) {
                jArr[4] = j10 ^ Pack.littleEndianToLong(bArr, 0);
                long[] jArr3 = this.chainValue;
                jArr3[5] = jArr3[5] ^ Pack.littleEndianToLong(this.salt, 8);
            }
            long[] jArr4 = this.chainValue;
            long j11 = jArr2[6];
            jArr4[6] = j11;
            jArr4[7] = jArr2[7];
            byte[] bArr2 = this.personalization;
            if (bArr2 != null) {
                jArr4[6] = Pack.littleEndianToLong(bArr2, 0) ^ j11;
                long[] jArr5 = this.chainValue;
                jArr5[7] = jArr5[7] ^ Pack.littleEndianToLong(this.personalization, 8);
            }
        }
    }

    private void initializeInternalState() {
        long[] jArr = this.chainValue;
        System.arraycopy(jArr, 0, this.internalState, 0, jArr.length);
        long[] jArr2 = blake2b_IV;
        System.arraycopy(jArr2, 0, this.internalState, this.chainValue.length, 4);
        long[] jArr3 = this.internalState;
        jArr3[12] = this.f87799t0 ^ jArr2[4];
        jArr3[13] = this.f87800t1 ^ jArr2[5];
        jArr3[14] = this.f87798f0 ^ jArr2[6];
        jArr3[15] = jArr2[7];
    }

    public void clearKey() {
        byte[] bArr = this.key;
        if (bArr != null) {
            Arrays.fill(bArr, (byte) 0);
            Arrays.fill(this.buffer, (byte) 0);
        }
    }

    public void clearSalt() {
        byte[] bArr = this.salt;
        if (bArr != null) {
            Arrays.fill(bArr, (byte) 0);
        }
    }

    @Override // org.bouncycastle.crypto.Digest
    public int doFinal(byte[] bArr, int i10) {
        long[] jArr;
        int i11;
        this.f87798f0 = -1L;
        long j10 = this.f87799t0;
        int i12 = this.bufferPos;
        long j11 = j10 + ((long) i12);
        this.f87799t0 = j11;
        if (i12 > 0 && j11 == 0) {
            this.f87800t1++;
        }
        compress(this.buffer, 0);
        Arrays.fill(this.buffer, (byte) 0);
        Arrays.fill(this.internalState, 0L);
        int i13 = 0;
        while (true) {
            jArr = this.chainValue;
            if (i13 >= jArr.length || (i11 = i13 * 8) >= this.digestLength) {
                break;
            }
            byte[] bArrLongToLittleEndian = Pack.longToLittleEndian(jArr[i13]);
            int i14 = this.digestLength;
            if (i11 < i14 - 8) {
                System.arraycopy(bArrLongToLittleEndian, 0, bArr, i11 + i10, 8);
            } else {
                System.arraycopy(bArrLongToLittleEndian, 0, bArr, i10 + i11, i14 - i11);
            }
            i13++;
        }
        Arrays.fill(jArr, 0L);
        reset();
        return this.digestLength;
    }

    @Override // org.bouncycastle.crypto.Digest
    public String getAlgorithmName() {
        return "BLAKE2b";
    }

    @Override // org.bouncycastle.crypto.ExtendedDigest
    public int getByteLength() {
        return 128;
    }

    @Override // org.bouncycastle.crypto.Digest
    public int getDigestSize() {
        return this.digestLength;
    }

    @Override // org.bouncycastle.crypto.Digest
    public void reset() {
        this.bufferPos = 0;
        this.f87798f0 = 0L;
        this.f87799t0 = 0L;
        this.f87800t1 = 0L;
        this.chainValue = null;
        Arrays.fill(this.buffer, (byte) 0);
        byte[] bArr = this.key;
        if (bArr != null) {
            System.arraycopy(bArr, 0, this.buffer, 0, bArr.length);
            this.bufferPos = 128;
        }
        init();
    }

    @Override // org.bouncycastle.crypto.Digest
    public void update(byte[] bArr, int i10, int i11) {
        int i12;
        if (bArr == null || i11 == 0) {
            return;
        }
        int i13 = this.bufferPos;
        if (i13 != 0) {
            i12 = 128 - i13;
            byte[] bArr2 = this.buffer;
            if (i12 < i11) {
                System.arraycopy(bArr, i10, bArr2, i13, i12);
                long j10 = this.f87799t0 + 128;
                this.f87799t0 = j10;
                if (j10 == 0) {
                    this.f87800t1++;
                }
                compress(this.buffer, 0);
                this.bufferPos = 0;
                Arrays.fill(this.buffer, (byte) 0);
            } else {
                System.arraycopy(bArr, i10, bArr2, i13, i11);
            }
            this.bufferPos += i11;
        }
        i12 = 0;
        int i14 = i11 + i10;
        int i15 = i14 + ErrorCode.ERR_OUTPUT_EXCEPTION;
        int i16 = i10 + i12;
        while (i16 < i15) {
            long j11 = this.f87799t0 + 128;
            this.f87799t0 = j11;
            if (j11 == 0) {
                this.f87800t1++;
            }
            compress(bArr, i16);
            i16 += 128;
        }
        i11 = i14 - i16;
        System.arraycopy(bArr, i16, this.buffer, 0, i11);
        this.bufferPos += i11;
    }

    @Override // org.bouncycastle.crypto.Digest
    public void update(byte b10) {
        int i10 = this.bufferPos;
        if (128 - i10 != 0) {
            this.buffer[i10] = b10;
            this.bufferPos = i10 + 1;
            return;
        }
        long j10 = this.f87799t0 + 128;
        this.f87799t0 = j10;
        if (j10 == 0) {
            this.f87800t1++;
        }
        compress(this.buffer, 0);
        Arrays.fill(this.buffer, (byte) 0);
        this.buffer[0] = b10;
        this.bufferPos = 1;
    }

    public Blake2bDigest(int i10) {
        this.digestLength = 64;
        this.keyLength = 0;
        this.salt = null;
        this.personalization = null;
        this.key = null;
        this.buffer = null;
        this.bufferPos = 0;
        this.internalState = new long[16];
        this.chainValue = null;
        this.f87799t0 = 0L;
        this.f87800t1 = 0L;
        this.f87798f0 = 0L;
        if (i10 < 8 || i10 > 512 || i10 % 8 != 0) {
            C16412h0.m82600a("BLAKE2b digest bit length must be a multiple of 8 and not greater than 512");
            throw null;
        }
        this.buffer = new byte[128];
        this.keyLength = 0;
        this.digestLength = i10 / 8;
        init();
    }

    public Blake2bDigest(Blake2bDigest blake2bDigest) {
        this.digestLength = 64;
        this.keyLength = 0;
        this.salt = null;
        this.personalization = null;
        this.key = null;
        this.buffer = null;
        this.bufferPos = 0;
        this.internalState = new long[16];
        this.chainValue = null;
        this.f87799t0 = 0L;
        this.f87800t1 = 0L;
        this.f87798f0 = 0L;
        this.bufferPos = blake2bDigest.bufferPos;
        this.buffer = Arrays.clone(blake2bDigest.buffer);
        this.keyLength = blake2bDigest.keyLength;
        this.key = Arrays.clone(blake2bDigest.key);
        this.digestLength = blake2bDigest.digestLength;
        this.chainValue = Arrays.clone(blake2bDigest.chainValue);
        this.personalization = Arrays.clone(blake2bDigest.personalization);
        this.salt = Arrays.clone(blake2bDigest.salt);
        this.f87799t0 = blake2bDigest.f87799t0;
        this.f87800t1 = blake2bDigest.f87800t1;
        this.f87798f0 = blake2bDigest.f87798f0;
    }

    public Blake2bDigest(byte[] bArr) {
        this.digestLength = 64;
        this.keyLength = 0;
        this.salt = null;
        this.personalization = null;
        this.key = null;
        this.bufferPos = 0;
        this.internalState = new long[16];
        this.chainValue = null;
        this.f87799t0 = 0L;
        this.f87800t1 = 0L;
        this.f87798f0 = 0L;
        this.buffer = new byte[128];
        if (bArr != null) {
            byte[] bArr2 = new byte[bArr.length];
            this.key = bArr2;
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            if (bArr.length > 64) {
                C16412h0.m82600a("Keys > 64 are not supported");
                throw null;
            }
            this.keyLength = bArr.length;
            System.arraycopy(bArr, 0, this.buffer, 0, bArr.length);
            this.bufferPos = 128;
        }
        this.digestLength = 64;
        init();
    }

    public Blake2bDigest() {
        this(512);
    }
}
