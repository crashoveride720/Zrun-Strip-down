package org.bouncycastle.crypto.digests;

import java.lang.reflect.Array;
import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.ExtendedDigest;
import org.bouncycastle.crypto.engines.GOST28147Engine;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.crypto.params.ParametersWithSBox;
import org.bouncycastle.util.Arrays;
import org.bouncycastle.util.Memoable;
import org.bouncycastle.util.Pack;

/* JADX INFO: loaded from: classes5.dex */
public class GOST3411Digest implements ExtendedDigest, Memoable {

    /* JADX INFO: renamed from: C2 */
    private static final byte[] f87810C2 = {0, -1, 0, -1, 0, -1, 0, -1, -1, 0, -1, 0, -1, 0, -1, 0, 0, -1, -1, 0, -1, 0, 0, -1, -1, 0, 0, 0, -1, -1, 0, -1};
    private static final int DIGEST_LENGTH = 32;

    /* JADX INFO: renamed from: C */
    private byte[][] f87811C;

    /* JADX INFO: renamed from: H */
    private byte[] f87812H;

    /* JADX INFO: renamed from: K */
    private byte[] f87813K;

    /* JADX INFO: renamed from: L */
    private byte[] f87814L;

    /* JADX INFO: renamed from: M */
    private byte[] f87815M;

    /* JADX INFO: renamed from: S */
    byte[] f87816S;
    private byte[] Sum;

    /* JADX INFO: renamed from: U */
    byte[] f87817U;

    /* JADX INFO: renamed from: V */
    byte[] f87818V;

    /* JADX INFO: renamed from: W */
    byte[] f87819W;

    /* JADX INFO: renamed from: a */
    byte[] f87820a;
    private long byteCount;
    private BlockCipher cipher;
    private byte[] sBox;

    /* JADX INFO: renamed from: wS */
    short[] f87821wS;
    short[] w_S;
    private byte[] xBuf;
    private int xBufOff;

    public GOST3411Digest() {
        this.f87812H = new byte[32];
        this.f87814L = new byte[32];
        this.f87815M = new byte[32];
        this.Sum = new byte[32];
        this.f87811C = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, 4, 32);
        this.xBuf = new byte[32];
        this.cipher = new GOST28147Engine();
        this.f87813K = new byte[32];
        this.f87820a = new byte[8];
        this.f87821wS = new short[16];
        this.w_S = new short[16];
        this.f87816S = new byte[32];
        this.f87817U = new byte[32];
        this.f87818V = new byte[32];
        this.f87819W = new byte[32];
        byte[] sBox = GOST28147Engine.getSBox("D-A");
        this.sBox = sBox;
        this.cipher.init(true, new ParametersWithSBox(null, sBox));
        reset();
    }

    /* JADX INFO: renamed from: A */
    private byte[] m84669A(byte[] bArr) {
        for (int i10 = 0; i10 < 8; i10++) {
            this.f87820a[i10] = (byte) (bArr[i10] ^ bArr[i10 + 8]);
        }
        System.arraycopy(bArr, 8, bArr, 0, 24);
        System.arraycopy(this.f87820a, 0, bArr, 24, 8);
        return bArr;
    }

    /* JADX INFO: renamed from: E */
    private void m84670E(byte[] bArr, byte[] bArr2, int i10, byte[] bArr3, int i11) {
        this.cipher.init(true, new KeyParameter(bArr));
        this.cipher.processBlock(bArr3, i11, bArr2, i10);
    }

    /* JADX INFO: renamed from: P */
    private byte[] m84671P(byte[] bArr) {
        int i10 = 0;
        while (true) {
            byte[] bArr2 = this.f87813K;
            if (i10 >= 8) {
                return bArr2;
            }
            int i11 = i10 * 4;
            bArr2[i11] = bArr[i10];
            bArr2[i11 + 1] = bArr[i10 + 8];
            bArr2[i11 + 2] = bArr[i10 + 16];
            bArr2[i11 + 3] = bArr[i10 + 24];
            i10++;
        }
    }

    private void cpyBytesToShort(byte[] bArr, short[] sArr) {
        for (int i10 = 0; i10 < bArr.length / 2; i10++) {
            int i11 = i10 * 2;
            sArr[i10] = (short) ((bArr[i11] & 255) | ((bArr[i11 + 1] << 8) & 65280));
        }
    }

    private void cpyShortToBytes(short[] sArr, byte[] bArr) {
        for (int i10 = 0; i10 < bArr.length / 2; i10++) {
            int i11 = i10 * 2;
            short s10 = sArr[i10];
            bArr[i11 + 1] = (byte) (s10 >> 8);
            bArr[i11] = (byte) s10;
        }
    }

    private void finish() {
        Pack.longToLittleEndian(this.byteCount * 8, this.f87814L, 0);
        while (this.xBufOff != 0) {
            update((byte) 0);
        }
        processBlock(this.f87814L, 0);
        processBlock(this.Sum, 0);
    }

    /* JADX INFO: renamed from: fw */
    private void m84672fw(byte[] bArr) {
        cpyBytesToShort(bArr, this.f87821wS);
        short[] sArr = this.w_S;
        short[] sArr2 = this.f87821wS;
        sArr[15] = (short) (((((sArr2[0] ^ sArr2[1]) ^ sArr2[2]) ^ sArr2[3]) ^ sArr2[12]) ^ sArr2[15]);
        System.arraycopy(sArr2, 1, sArr, 0, 15);
        cpyShortToBytes(this.w_S, bArr);
    }

    private void sumByteArray(byte[] bArr) {
        int i10 = 0;
        int i11 = 0;
        while (true) {
            byte[] bArr2 = this.Sum;
            if (i10 == bArr2.length) {
                return;
            }
            int i12 = (bArr2[i10] & 255) + (bArr[i10] & 255) + i11;
            bArr2[i10] = (byte) i12;
            i11 = i12 >>> 8;
            i10++;
        }
    }

    @Override // org.bouncycastle.util.Memoable
    public Memoable copy() {
        return new GOST3411Digest(this);
    }

    @Override // org.bouncycastle.crypto.Digest
    public int doFinal(byte[] bArr, int i10) {
        finish();
        byte[] bArr2 = this.f87812H;
        System.arraycopy(bArr2, 0, bArr, i10, bArr2.length);
        reset();
        return 32;
    }

    @Override // org.bouncycastle.crypto.Digest
    public String getAlgorithmName() {
        return "GOST3411";
    }

    @Override // org.bouncycastle.crypto.ExtendedDigest
    public int getByteLength() {
        return 32;
    }

    @Override // org.bouncycastle.crypto.Digest
    public int getDigestSize() {
        return 32;
    }

    public void processBlock(byte[] bArr, int i10) {
        byte[] bArr2;
        byte[] bArr3;
        byte[] bArr4;
        System.arraycopy(bArr, i10, this.f87815M, 0, 32);
        System.arraycopy(this.f87812H, 0, this.f87817U, 0, 32);
        System.arraycopy(this.f87815M, 0, this.f87818V, 0, 32);
        int i11 = 0;
        while (true) {
            bArr2 = this.f87819W;
            if (i11 >= 32) {
                break;
            }
            bArr2[i11] = (byte) (this.f87817U[i11] ^ this.f87818V[i11]);
            i11++;
        }
        m84670E(m84671P(bArr2), this.f87816S, 0, this.f87812H, 0);
        for (int i12 = 1; i12 < 4; i12++) {
            byte[] bArrM84669A = m84669A(this.f87817U);
            for (int i13 = 0; i13 < 32; i13++) {
                this.f87817U[i13] = (byte) (bArrM84669A[i13] ^ this.f87811C[i12][i13]);
            }
            this.f87818V = m84669A(m84669A(this.f87818V));
            int i14 = 0;
            while (true) {
                bArr4 = this.f87819W;
                if (i14 < 32) {
                    bArr4[i14] = (byte) (this.f87817U[i14] ^ this.f87818V[i14]);
                    i14++;
                }
            }
            int i15 = i12 * 8;
            m84670E(m84671P(bArr4), this.f87816S, i15, this.f87812H, i15);
        }
        for (int i16 = 0; i16 < 12; i16++) {
            m84672fw(this.f87816S);
        }
        int i17 = 0;
        while (true) {
            bArr3 = this.f87816S;
            if (i17 >= 32) {
                break;
            }
            bArr3[i17] = (byte) (bArr3[i17] ^ this.f87815M[i17]);
            i17++;
        }
        m84672fw(bArr3);
        for (int i18 = 0; i18 < 32; i18++) {
            byte[] bArr5 = this.f87816S;
            bArr5[i18] = (byte) (this.f87812H[i18] ^ bArr5[i18]);
        }
        int i19 = 0;
        while (true) {
            byte[] bArr6 = this.f87816S;
            if (i19 >= 61) {
                byte[] bArr7 = this.f87812H;
                System.arraycopy(bArr6, 0, bArr7, 0, bArr7.length);
                return;
            } else {
                m84672fw(bArr6);
                i19++;
            }
        }
    }

    @Override // org.bouncycastle.util.Memoable
    public void reset(Memoable memoable) {
        GOST3411Digest gOST3411Digest = (GOST3411Digest) memoable;
        byte[] bArr = gOST3411Digest.sBox;
        this.sBox = bArr;
        this.cipher.init(true, new ParametersWithSBox(null, bArr));
        reset();
        byte[] bArr2 = gOST3411Digest.f87812H;
        System.arraycopy(bArr2, 0, this.f87812H, 0, bArr2.length);
        byte[] bArr3 = gOST3411Digest.f87814L;
        System.arraycopy(bArr3, 0, this.f87814L, 0, bArr3.length);
        byte[] bArr4 = gOST3411Digest.f87815M;
        System.arraycopy(bArr4, 0, this.f87815M, 0, bArr4.length);
        byte[] bArr5 = gOST3411Digest.Sum;
        System.arraycopy(bArr5, 0, this.Sum, 0, bArr5.length);
        byte[] bArr6 = gOST3411Digest.f87811C[1];
        System.arraycopy(bArr6, 0, this.f87811C[1], 0, bArr6.length);
        byte[] bArr7 = gOST3411Digest.f87811C[2];
        System.arraycopy(bArr7, 0, this.f87811C[2], 0, bArr7.length);
        byte[] bArr8 = gOST3411Digest.f87811C[3];
        System.arraycopy(bArr8, 0, this.f87811C[3], 0, bArr8.length);
        byte[] bArr9 = gOST3411Digest.xBuf;
        System.arraycopy(bArr9, 0, this.xBuf, 0, bArr9.length);
        this.xBufOff = gOST3411Digest.xBufOff;
        this.byteCount = gOST3411Digest.byteCount;
    }

    @Override // org.bouncycastle.crypto.Digest
    public void update(byte[] bArr, int i10, int i11) {
        while (this.xBufOff != 0 && i11 > 0) {
            update(bArr[i10]);
            i10++;
            i11--;
        }
        while (true) {
            byte[] bArr2 = this.xBuf;
            if (i11 <= bArr2.length) {
                break;
            }
            System.arraycopy(bArr, i10, bArr2, 0, bArr2.length);
            sumByteArray(this.xBuf);
            processBlock(this.xBuf, 0);
            byte[] bArr3 = this.xBuf;
            i10 += bArr3.length;
            i11 -= bArr3.length;
            this.byteCount += (long) bArr3.length;
        }
        while (i11 > 0) {
            update(bArr[i10]);
            i10++;
            i11--;
        }
    }

    @Override // org.bouncycastle.crypto.Digest
    public void update(byte b10) {
        byte[] bArr = this.xBuf;
        int i10 = this.xBufOff;
        int i11 = i10 + 1;
        this.xBufOff = i11;
        bArr[i10] = b10;
        if (i11 == bArr.length) {
            sumByteArray(bArr);
            processBlock(this.xBuf, 0);
            this.xBufOff = 0;
        }
        this.byteCount++;
    }

    @Override // org.bouncycastle.crypto.Digest
    public void reset() {
        this.byteCount = 0L;
        this.xBufOff = 0;
        int i10 = 0;
        while (true) {
            byte[] bArr = this.f87812H;
            if (i10 >= bArr.length) {
                break;
            }
            bArr[i10] = 0;
            i10++;
        }
        int i11 = 0;
        while (true) {
            byte[] bArr2 = this.f87814L;
            if (i11 >= bArr2.length) {
                break;
            }
            bArr2[i11] = 0;
            i11++;
        }
        int i12 = 0;
        while (true) {
            byte[] bArr3 = this.f87815M;
            if (i12 >= bArr3.length) {
                break;
            }
            bArr3[i12] = 0;
            i12++;
        }
        int i13 = 0;
        while (true) {
            byte[] bArr4 = this.f87811C[1];
            if (i13 >= bArr4.length) {
                break;
            }
            bArr4[i13] = 0;
            i13++;
        }
        int i14 = 0;
        while (true) {
            byte[] bArr5 = this.f87811C[3];
            if (i14 >= bArr5.length) {
                break;
            }
            bArr5[i14] = 0;
            i14++;
        }
        int i15 = 0;
        while (true) {
            byte[] bArr6 = this.Sum;
            if (i15 >= bArr6.length) {
                break;
            }
            bArr6[i15] = 0;
            i15++;
        }
        int i16 = 0;
        while (true) {
            byte[] bArr7 = this.xBuf;
            if (i16 >= bArr7.length) {
                byte[] bArr8 = f87810C2;
                System.arraycopy(bArr8, 0, this.f87811C[2], 0, bArr8.length);
                return;
            } else {
                bArr7[i16] = 0;
                i16++;
            }
        }
    }

    public GOST3411Digest(GOST3411Digest gOST3411Digest) {
        this.f87812H = new byte[32];
        this.f87814L = new byte[32];
        this.f87815M = new byte[32];
        this.Sum = new byte[32];
        this.f87811C = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, 4, 32);
        this.xBuf = new byte[32];
        this.cipher = new GOST28147Engine();
        this.f87813K = new byte[32];
        this.f87820a = new byte[8];
        this.f87821wS = new short[16];
        this.w_S = new short[16];
        this.f87816S = new byte[32];
        this.f87817U = new byte[32];
        this.f87818V = new byte[32];
        this.f87819W = new byte[32];
        reset(gOST3411Digest);
    }

    public GOST3411Digest(byte[] bArr) {
        this.f87812H = new byte[32];
        this.f87814L = new byte[32];
        this.f87815M = new byte[32];
        this.Sum = new byte[32];
        this.f87811C = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, 4, 32);
        this.xBuf = new byte[32];
        this.cipher = new GOST28147Engine();
        this.f87813K = new byte[32];
        this.f87820a = new byte[8];
        this.f87821wS = new short[16];
        this.w_S = new short[16];
        this.f87816S = new byte[32];
        this.f87817U = new byte[32];
        this.f87818V = new byte[32];
        this.f87819W = new byte[32];
        byte[] bArrClone = Arrays.clone(bArr);
        this.sBox = bArrClone;
        this.cipher.init(true, new ParametersWithSBox(null, bArrClone));
        reset();
    }
}
