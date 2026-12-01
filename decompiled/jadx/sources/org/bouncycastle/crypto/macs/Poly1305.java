package org.bouncycastle.crypto.macs;

import com.jieli.jl_bt_ota.constant.ErrorCode;
import okhttp3.internal.http2.Http2Connection;
import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.Mac;
import org.bouncycastle.crypto.fpe.C17170a;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.crypto.params.ParametersWithIV;
import org.bouncycastle.util.Pack;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes5.dex */
public class Poly1305 implements Mac {
    private static final int BLOCK_SIZE = 16;
    private final BlockCipher cipher;
    private final byte[] currentBlock;
    private int currentBlockOffset;

    /* JADX INFO: renamed from: h0 */
    private int f88084h0;

    /* JADX INFO: renamed from: h1 */
    private int f88085h1;

    /* JADX INFO: renamed from: h2 */
    private int f88086h2;

    /* JADX INFO: renamed from: h3 */
    private int f88087h3;

    /* JADX INFO: renamed from: h4 */
    private int f88088h4;

    /* JADX INFO: renamed from: k0 */
    private int f88089k0;

    /* JADX INFO: renamed from: k1 */
    private int f88090k1;

    /* JADX INFO: renamed from: k2 */
    private int f88091k2;

    /* JADX INFO: renamed from: k3 */
    private int f88092k3;

    /* JADX INFO: renamed from: r0 */
    private int f88093r0;

    /* JADX INFO: renamed from: r1 */
    private int f88094r1;

    /* JADX INFO: renamed from: r2 */
    private int f88095r2;

    /* JADX INFO: renamed from: r3 */
    private int f88096r3;

    /* JADX INFO: renamed from: r4 */
    private int f88097r4;

    /* JADX INFO: renamed from: s1 */
    private int f88098s1;

    /* JADX INFO: renamed from: s2 */
    private int f88099s2;

    /* JADX INFO: renamed from: s3 */
    private int f88100s3;

    /* JADX INFO: renamed from: s4 */
    private int f88101s4;
    private final byte[] singleByte;

    public Poly1305(BlockCipher blockCipher) {
        this.singleByte = new byte[1];
        this.currentBlock = new byte[16];
        this.currentBlockOffset = 0;
        if (blockCipher.getBlockSize() == 16) {
            this.cipher = blockCipher;
        } else {
            C16412h0.m82600a("Poly1305 requires a 128 bit block cipher.");
            throw null;
        }
    }

    private static final long mul32x32_64(int i10, int i11) {
        return (((long) i10) & 4294967295L) * ((long) i11);
    }

    private void processBlock() {
        int i10 = this.currentBlockOffset;
        if (i10 < 16) {
            this.currentBlock[i10] = 1;
            for (int i11 = i10 + 1; i11 < 16; i11++) {
                this.currentBlock[i11] = 0;
            }
        }
        long jLittleEndianToInt = Pack.littleEndianToInt(this.currentBlock, 0);
        long j10 = jLittleEndianToInt & 4294967295L;
        long jLittleEndianToInt2 = ((long) Pack.littleEndianToInt(this.currentBlock, 4)) & 4294967295L;
        long jLittleEndianToInt3 = ((long) Pack.littleEndianToInt(this.currentBlock, 8)) & 4294967295L;
        long jLittleEndianToInt4 = 4294967295L & ((long) Pack.littleEndianToInt(this.currentBlock, 12));
        int i12 = (int) (((long) this.f88084h0) + (jLittleEndianToInt & 67108863));
        this.f88084h0 = i12;
        this.f88085h1 = (int) (((long) this.f88085h1) + ((((jLittleEndianToInt2 << 32) | j10) >>> 26) & 67108863));
        this.f88086h2 = (int) (((long) this.f88086h2) + (((jLittleEndianToInt2 | (jLittleEndianToInt3 << 32)) >>> 20) & 67108863));
        this.f88087h3 = (int) (((long) this.f88087h3) + ((((jLittleEndianToInt4 << 32) | jLittleEndianToInt3) >>> 14) & 67108863));
        int i13 = (int) (((long) this.f88088h4) + (jLittleEndianToInt4 >>> 8));
        this.f88088h4 = i13;
        if (this.currentBlockOffset == 16) {
            this.f88088h4 = i13 + Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE;
        }
        long jMul32x32_64 = mul32x32_64(i12, this.f88093r0) + mul32x32_64(this.f88085h1, this.f88101s4) + mul32x32_64(this.f88086h2, this.f88100s3) + mul32x32_64(this.f88087h3, this.f88099s2) + mul32x32_64(this.f88088h4, this.f88098s1);
        long jMul32x32_65 = mul32x32_64(this.f88084h0, this.f88094r1) + mul32x32_64(this.f88085h1, this.f88093r0) + mul32x32_64(this.f88086h2, this.f88101s4) + mul32x32_64(this.f88087h3, this.f88100s3) + mul32x32_64(this.f88088h4, this.f88099s2);
        long jMul32x32_66 = mul32x32_64(this.f88084h0, this.f88095r2) + mul32x32_64(this.f88085h1, this.f88094r1) + mul32x32_64(this.f88086h2, this.f88093r0) + mul32x32_64(this.f88087h3, this.f88101s4) + mul32x32_64(this.f88088h4, this.f88100s3);
        long jMul32x32_67 = mul32x32_64(this.f88084h0, this.f88096r3) + mul32x32_64(this.f88085h1, this.f88095r2) + mul32x32_64(this.f88086h2, this.f88094r1) + mul32x32_64(this.f88087h3, this.f88093r0) + mul32x32_64(this.f88088h4, this.f88101s4);
        long jMul32x32_68 = mul32x32_64(this.f88084h0, this.f88097r4) + mul32x32_64(this.f88085h1, this.f88096r3) + mul32x32_64(this.f88086h2, this.f88095r2) + mul32x32_64(this.f88087h3, this.f88094r1) + mul32x32_64(this.f88088h4, this.f88093r0);
        long j11 = jMul32x32_65 + (jMul32x32_64 >>> 26);
        long j12 = jMul32x32_66 + (j11 >>> 26);
        this.f88086h2 = ((int) j12) & 67108863;
        long j13 = jMul32x32_67 + (j12 >>> 26);
        this.f88087h3 = ((int) j13) & 67108863;
        long j14 = jMul32x32_68 + (j13 >>> 26);
        this.f88088h4 = ((int) j14) & 67108863;
        int i14 = (((int) jMul32x32_64) & 67108863) + (((int) (j14 >>> 26)) * 5);
        this.f88085h1 = (((int) j11) & 67108863) + (i14 >>> 26);
        this.f88084h0 = i14 & 67108863;
    }

    private void setKey(byte[] bArr, byte[] bArr2) {
        if (bArr.length != 32) {
            C16412h0.m82600a("Poly1305 key must be 256 bits.");
            return;
        }
        int i10 = 16;
        if (this.cipher != null && (bArr2 == null || bArr2.length != 16)) {
            C16412h0.m82600a("Poly1305 requires a 128 bit IV.");
            return;
        }
        int iLittleEndianToInt = Pack.littleEndianToInt(bArr, 0);
        int iLittleEndianToInt2 = Pack.littleEndianToInt(bArr, 4);
        int iLittleEndianToInt3 = Pack.littleEndianToInt(bArr, 8);
        int iLittleEndianToInt4 = Pack.littleEndianToInt(bArr, 12);
        this.f88093r0 = 67108863 & iLittleEndianToInt;
        int i11 = ((iLittleEndianToInt >>> 26) | (iLittleEndianToInt2 << 6)) & 67108611;
        this.f88094r1 = i11;
        int i12 = ((iLittleEndianToInt2 >>> 20) | (iLittleEndianToInt3 << 12)) & 67092735;
        this.f88095r2 = i12;
        int i13 = ((iLittleEndianToInt3 >>> 14) | (iLittleEndianToInt4 << 18)) & 66076671;
        this.f88096r3 = i13;
        int i14 = (iLittleEndianToInt4 >>> 8) & ErrorCode.ERR_UNKNOWN;
        this.f88097r4 = i14;
        this.f88098s1 = i11 * 5;
        this.f88099s2 = i12 * 5;
        this.f88100s3 = i13 * 5;
        this.f88101s4 = i14 * 5;
        BlockCipher blockCipher = this.cipher;
        if (blockCipher != null) {
            byte[] bArr3 = new byte[16];
            blockCipher.init(true, new KeyParameter(bArr, 16, 16));
            this.cipher.processBlock(bArr2, 0, bArr3, 0);
            i10 = 0;
            bArr = bArr3;
        }
        this.f88089k0 = Pack.littleEndianToInt(bArr, i10);
        this.f88090k1 = Pack.littleEndianToInt(bArr, i10 + 4);
        this.f88091k2 = Pack.littleEndianToInt(bArr, i10 + 8);
        this.f88092k3 = Pack.littleEndianToInt(bArr, i10 + 12);
    }

    @Override // org.bouncycastle.crypto.Mac
    public int doFinal(byte[] bArr, int i10) throws IllegalStateException, DataLengthException {
        if (i10 + 16 > bArr.length) {
            C17170a.m84760a("Output buffer is too short.");
            return 0;
        }
        if (this.currentBlockOffset > 0) {
            processBlock();
        }
        int i11 = this.f88085h1;
        int i12 = this.f88084h0;
        int i13 = i11 + (i12 >>> 26);
        int i14 = this.f88086h2 + (i13 >>> 26);
        int i15 = this.f88087h3 + (i14 >>> 26);
        int i16 = i14 & 67108863;
        int i17 = this.f88088h4 + (i15 >>> 26);
        int i18 = i15 & 67108863;
        int i19 = (i12 & 67108863) + ((i17 >>> 26) * 5);
        int i20 = i17 & 67108863;
        int i21 = (i13 & 67108863) + (i19 >>> 26);
        int i22 = i19 & 67108863;
        int i23 = i22 + 5;
        int i24 = (i23 >>> 26) + i21;
        int i25 = (i24 >>> 26) + i16;
        int i26 = (i25 >>> 26) + i18;
        int i27 = 67108863 & i26;
        int i28 = ((i26 >>> 26) + i20) - 67108864;
        int i29 = (i28 >>> 31) - 1;
        int i30 = ~i29;
        int i31 = (i22 & i30) | (i23 & 67108863 & i29);
        this.f88084h0 = i31;
        int i32 = (i21 & i30) | (i24 & 67108863 & i29);
        this.f88085h1 = i32;
        int i33 = (i16 & i30) | (i25 & 67108863 & i29);
        this.f88086h2 = i33;
        int i34 = (i27 & i29) | (i18 & i30);
        this.f88087h3 = i34;
        int i35 = (i20 & i30) | (i28 & i29);
        this.f88088h4 = i35;
        long j10 = (((long) (i31 | (i32 << 26))) & 4294967295L) + (((long) this.f88089k0) & 4294967295L);
        long j11 = (((long) ((i32 >>> 6) | (i33 << 20))) & 4294967295L) + (((long) this.f88090k1) & 4294967295L);
        long j12 = (((long) ((i33 >>> 12) | (i34 << 14))) & 4294967295L) + (((long) this.f88091k2) & 4294967295L);
        long j13 = (((long) ((i34 >>> 18) | (i35 << 8))) & 4294967295L) + (4294967295L & ((long) this.f88092k3));
        Pack.intToLittleEndian((int) j10, bArr, i10);
        long j14 = j11 + (j10 >>> 32);
        Pack.intToLittleEndian((int) j14, bArr, i10 + 4);
        long j15 = j12 + (j14 >>> 32);
        Pack.intToLittleEndian((int) j15, bArr, i10 + 8);
        Pack.intToLittleEndian((int) (j13 + (j15 >>> 32)), bArr, i10 + 12);
        reset();
        return 16;
    }

    @Override // org.bouncycastle.crypto.Mac
    public String getAlgorithmName() {
        if (this.cipher == null) {
            return "Poly1305";
        }
        return "Poly1305-" + this.cipher.getAlgorithmName();
    }

    @Override // org.bouncycastle.crypto.Mac
    public int getMacSize() {
        return 16;
    }

    @Override // org.bouncycastle.crypto.Mac
    public void init(CipherParameters cipherParameters) throws IllegalArgumentException {
        byte[] iv;
        if (this.cipher == null) {
            iv = null;
        } else if (!(cipherParameters instanceof ParametersWithIV)) {
            C16412h0.m82600a("Poly1305 requires an IV when used with a block cipher.");
            return;
        } else {
            ParametersWithIV parametersWithIV = (ParametersWithIV) cipherParameters;
            iv = parametersWithIV.getIV();
            cipherParameters = parametersWithIV.getParameters();
        }
        if (!(cipherParameters instanceof KeyParameter)) {
            C16412h0.m82600a("Poly1305 requires a key.");
        } else {
            setKey(((KeyParameter) cipherParameters).getKey(), iv);
            reset();
        }
    }

    @Override // org.bouncycastle.crypto.Mac
    public void reset() {
        this.currentBlockOffset = 0;
        this.f88088h4 = 0;
        this.f88087h3 = 0;
        this.f88086h2 = 0;
        this.f88085h1 = 0;
        this.f88084h0 = 0;
    }

    @Override // org.bouncycastle.crypto.Mac
    public void update(byte[] bArr, int i10, int i11) throws IllegalStateException, DataLengthException {
        int i12 = 0;
        while (i11 > i12) {
            if (this.currentBlockOffset == 16) {
                processBlock();
                this.currentBlockOffset = 0;
            }
            int iMin = Math.min(i11 - i12, 16 - this.currentBlockOffset);
            System.arraycopy(bArr, i12 + i10, this.currentBlock, this.currentBlockOffset, iMin);
            i12 += iMin;
            this.currentBlockOffset += iMin;
        }
    }

    public Poly1305() {
        this.singleByte = new byte[1];
        this.currentBlock = new byte[16];
        this.currentBlockOffset = 0;
        this.cipher = null;
    }

    @Override // org.bouncycastle.crypto.Mac
    public void update(byte b10) throws IllegalStateException {
        byte[] bArr = this.singleByte;
        bArr[0] = b10;
        update(bArr, 0, 1);
    }
}
