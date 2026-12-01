package org.bouncycastle.crypto.digests;

import org.bouncycastle.util.Memoable;
import org.bouncycastle.util.Pack;

/* JADX INFO: loaded from: classes5.dex */
public class SM3Digest extends GeneralDigest {
    private static final int BLOCK_SIZE = 16;
    private static final int DIGEST_LENGTH = 32;

    /* JADX INFO: renamed from: T */
    private static final int[] f87920T = new int[64];

    /* JADX INFO: renamed from: V */
    private int[] f87921V;

    /* JADX INFO: renamed from: W */
    private int[] f87922W;
    private int[] inwords;
    private int xOff;

    static {
        int i10;
        int i11 = 0;
        while (true) {
            if (i11 >= 16) {
                break;
            }
            f87920T[i11] = (2043430169 >>> (32 - i11)) | (2043430169 << i11);
            i11++;
        }
        for (i10 = 16; i10 < 64; i10++) {
            int i12 = i10 % 32;
            f87920T[i10] = (2055708042 >>> (32 - i12)) | (2055708042 << i12);
        }
    }

    public SM3Digest() {
        this.f87921V = new int[8];
        this.inwords = new int[16];
        this.f87922W = new int[68];
        reset();
    }

    private int FF0(int i10, int i11, int i12) {
        return (i10 ^ i11) ^ i12;
    }

    private int FF1(int i10, int i11, int i12) {
        return (i10 & (i11 | i12)) | (i11 & i12);
    }

    private int GG0(int i10, int i11, int i12) {
        return (i10 ^ i11) ^ i12;
    }

    private int GG1(int i10, int i11, int i12) {
        return ((~i10) & i12) | (i11 & i10);
    }

    /* JADX INFO: renamed from: P0 */
    private int m84718P0(int i10) {
        return (i10 ^ ((i10 << 9) | (i10 >>> 23))) ^ ((i10 << 17) | (i10 >>> 15));
    }

    /* JADX INFO: renamed from: P1 */
    private int m84719P1(int i10) {
        return (i10 ^ ((i10 << 15) | (i10 >>> 17))) ^ ((i10 << 23) | (i10 >>> 9));
    }

    private void copyIn(SM3Digest sM3Digest) {
        int[] iArr = sM3Digest.f87921V;
        int[] iArr2 = this.f87921V;
        System.arraycopy(iArr, 0, iArr2, 0, iArr2.length);
        int[] iArr3 = sM3Digest.inwords;
        int[] iArr4 = this.inwords;
        System.arraycopy(iArr3, 0, iArr4, 0, iArr4.length);
        this.xOff = sM3Digest.xOff;
    }

    @Override // org.bouncycastle.util.Memoable
    public Memoable copy() {
        return new SM3Digest(this);
    }

    @Override // org.bouncycastle.crypto.Digest
    public int doFinal(byte[] bArr, int i10) {
        finish();
        Pack.intToBigEndian(this.f87921V, bArr, i10);
        reset();
        return 32;
    }

    @Override // org.bouncycastle.crypto.Digest
    public String getAlgorithmName() {
        return "SM3";
    }

    @Override // org.bouncycastle.crypto.Digest
    public int getDigestSize() {
        return 32;
    }

    @Override // org.bouncycastle.crypto.digests.GeneralDigest
    public void processBlock() {
        int i10;
        int i11 = 0;
        while (true) {
            if (i11 >= 16) {
                break;
            }
            this.f87922W[i11] = this.inwords[i11];
            i11++;
        }
        for (int i12 = 16; i12 < 68; i12++) {
            int[] iArr = this.f87922W;
            int i13 = iArr[i12 - 3];
            int i14 = iArr[i12 - 13];
            iArr[i12] = (m84719P1(((i13 >>> 17) | (i13 << 15)) ^ (iArr[i12 - 16] ^ iArr[i12 - 9])) ^ ((i14 >>> 25) | (i14 << 7))) ^ this.f87922W[i12 - 6];
        }
        int[] iArr2 = this.f87921V;
        int i15 = iArr2[0];
        int i16 = iArr2[1];
        int i17 = iArr2[2];
        char c10 = 3;
        int i18 = iArr2[3];
        int iM84718P0 = iArr2[4];
        int i19 = iArr2[5];
        int i20 = iArr2[6];
        int i21 = iArr2[7];
        int i22 = i20;
        int i23 = 0;
        for (i10 = 16; i23 < i10; i10 = 16) {
            int i24 = (i15 << 12) | (i15 >>> 20);
            int i25 = i24 + iM84718P0 + f87920T[i23];
            int i26 = (i25 << 7) | (i25 >>> 25);
            int[] iArr3 = this.f87922W;
            int i27 = iArr3[i23];
            int i28 = i27 ^ iArr3[i23 + 4];
            int iFF0 = FF0(i15, i16, i17) + i18;
            int iGG0 = GG0(iM84718P0, i19, i22) + i21 + i26 + i27;
            int i29 = (i16 << 9) | (i16 >>> 23);
            int i30 = (i19 << 19) | (i19 >>> 13);
            i23++;
            i19 = iM84718P0;
            iM84718P0 = m84718P0(iGG0);
            i18 = i17;
            i17 = i29;
            i21 = i22;
            i22 = i30;
            i16 = i15;
            i15 = iFF0 + (i26 ^ i24) + i28;
        }
        int i31 = i21;
        int i32 = i22;
        int i33 = i15;
        int i34 = 16;
        while (i34 < 64) {
            int i35 = (i33 << 12) | (i33 >>> 20);
            int i36 = i35 + iM84718P0 + f87920T[i34];
            int i37 = (i36 << 7) | (i36 >>> 25);
            char c11 = c10;
            int[] iArr4 = this.f87922W;
            int i38 = iArr4[i34];
            int iFF1 = FF1(i33, i16, i17) + i18 + (i37 ^ i35) + (i38 ^ iArr4[i34 + 4]);
            int iGG1 = GG1(iM84718P0, i19, i32) + i31 + i37 + i38;
            int i39 = (i16 << 9) | (i16 >>> 23);
            int i40 = (i19 << 19) | (i19 >>> 13);
            i34++;
            i18 = i17;
            i19 = iM84718P0;
            i17 = i39;
            iM84718P0 = m84718P0(iGG1);
            c10 = c11;
            i31 = i32;
            i32 = i40;
            i16 = i33;
            i33 = iFF1;
        }
        char c12 = c10;
        int[] iArr5 = this.f87921V;
        iArr5[0] = i33 ^ iArr5[0];
        iArr5[1] = iArr5[1] ^ i16;
        iArr5[2] = iArr5[2] ^ i17;
        iArr5[c12] = iArr5[c12] ^ i18;
        iArr5[4] = iArr5[4] ^ iM84718P0;
        iArr5[5] = iArr5[5] ^ i19;
        iArr5[6] = i32 ^ iArr5[6];
        iArr5[7] = iArr5[7] ^ i31;
        this.xOff = 0;
    }

    @Override // org.bouncycastle.crypto.digests.GeneralDigest
    public void processLength(long j10) {
        int i10 = this.xOff;
        if (i10 > 14) {
            this.inwords[i10] = 0;
            this.xOff = i10 + 1;
            processBlock();
        }
        while (true) {
            int i11 = this.xOff;
            int[] iArr = this.inwords;
            if (i11 >= 14) {
                int i12 = i11 + 1;
                this.xOff = i12;
                iArr[i11] = (int) (j10 >>> 32);
                this.xOff = i11 + 2;
                iArr[i12] = (int) j10;
                return;
            }
            iArr[i11] = 0;
            this.xOff = i11 + 1;
        }
    }

    @Override // org.bouncycastle.crypto.digests.GeneralDigest
    public void processWord(byte[] bArr, int i10) {
        int i11 = (bArr[i10 + 3] & 255) | ((bArr[i10] & 255) << 24) | ((bArr[i10 + 1] & 255) << 16) | ((bArr[i10 + 2] & 255) << 8);
        int[] iArr = this.inwords;
        int i12 = this.xOff;
        iArr[i12] = i11;
        int i13 = i12 + 1;
        this.xOff = i13;
        if (i13 >= 16) {
            processBlock();
        }
    }

    @Override // org.bouncycastle.crypto.digests.GeneralDigest, org.bouncycastle.crypto.Digest
    public void reset() {
        super.reset();
        int[] iArr = this.f87921V;
        iArr[0] = 1937774191;
        iArr[1] = 1226093241;
        iArr[2] = 388252375;
        iArr[3] = -628488704;
        iArr[4] = -1452330820;
        iArr[5] = 372324522;
        iArr[6] = -477237683;
        iArr[7] = -1325724082;
        this.xOff = 0;
    }

    public SM3Digest(SM3Digest sM3Digest) {
        super(sM3Digest);
        this.f87921V = new int[8];
        this.inwords = new int[16];
        this.f87922W = new int[68];
        copyIn(sM3Digest);
    }

    @Override // org.bouncycastle.util.Memoable
    public void reset(Memoable memoable) {
        SM3Digest sM3Digest = (SM3Digest) memoable;
        super.copyIn((GeneralDigest) sM3Digest);
        copyIn(sM3Digest);
    }
}
