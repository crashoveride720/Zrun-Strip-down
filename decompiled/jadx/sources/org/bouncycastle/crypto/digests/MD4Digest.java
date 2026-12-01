package org.bouncycastle.crypto.digests;

import org.bouncycastle.util.Memoable;

/* JADX INFO: loaded from: classes5.dex */
public class MD4Digest extends GeneralDigest {
    private static final int DIGEST_LENGTH = 16;
    private static final int S11 = 3;
    private static final int S12 = 7;
    private static final int S13 = 11;
    private static final int S14 = 19;
    private static final int S21 = 3;
    private static final int S22 = 5;
    private static final int S23 = 9;
    private static final int S24 = 13;
    private static final int S31 = 3;
    private static final int S32 = 9;
    private static final int S33 = 11;
    private static final int S34 = 15;

    /* JADX INFO: renamed from: H1 */
    private int f87848H1;

    /* JADX INFO: renamed from: H2 */
    private int f87849H2;

    /* JADX INFO: renamed from: H3 */
    private int f87850H3;

    /* JADX INFO: renamed from: H4 */
    private int f87851H4;

    /* JADX INFO: renamed from: X */
    private int[] f87852X;
    private int xOff;

    public MD4Digest() {
        this.f87852X = new int[16];
        reset();
    }

    /* JADX INFO: renamed from: F */
    private int m84676F(int i10, int i11, int i12) {
        return ((~i10) & i12) | (i11 & i10);
    }

    /* JADX INFO: renamed from: G */
    private int m84677G(int i10, int i11, int i12) {
        return (i10 & (i11 | i12)) | (i11 & i12);
    }

    /* JADX INFO: renamed from: H */
    private int m84678H(int i10, int i11, int i12) {
        return (i10 ^ i11) ^ i12;
    }

    private void copyIn(MD4Digest mD4Digest) {
        super.copyIn((GeneralDigest) mD4Digest);
        this.f87848H1 = mD4Digest.f87848H1;
        this.f87849H2 = mD4Digest.f87849H2;
        this.f87850H3 = mD4Digest.f87850H3;
        this.f87851H4 = mD4Digest.f87851H4;
        int[] iArr = mD4Digest.f87852X;
        System.arraycopy(iArr, 0, this.f87852X, 0, iArr.length);
        this.xOff = mD4Digest.xOff;
    }

    private int rotateLeft(int i10, int i11) {
        return (i10 >>> (32 - i11)) | (i10 << i11);
    }

    private void unpackWord(int i10, byte[] bArr, int i11) {
        bArr[i11] = (byte) i10;
        bArr[i11 + 1] = (byte) (i10 >>> 8);
        bArr[i11 + 2] = (byte) (i10 >>> 16);
        bArr[i11 + 3] = (byte) (i10 >>> 24);
    }

    @Override // org.bouncycastle.util.Memoable
    public Memoable copy() {
        return new MD4Digest(this);
    }

    @Override // org.bouncycastle.crypto.Digest
    public int doFinal(byte[] bArr, int i10) {
        finish();
        unpackWord(this.f87848H1, bArr, i10);
        unpackWord(this.f87849H2, bArr, i10 + 4);
        unpackWord(this.f87850H3, bArr, i10 + 8);
        unpackWord(this.f87851H4, bArr, i10 + 12);
        reset();
        return 16;
    }

    @Override // org.bouncycastle.crypto.Digest
    public String getAlgorithmName() {
        return "MD4";
    }

    @Override // org.bouncycastle.crypto.Digest
    public int getDigestSize() {
        return 16;
    }

    @Override // org.bouncycastle.crypto.digests.GeneralDigest
    public void processBlock() {
        int i10 = this.f87848H1;
        int i11 = this.f87849H2;
        int i12 = this.f87850H3;
        int i13 = this.f87851H4;
        int iRotateLeft = rotateLeft(i10 + m84676F(i11, i12, i13) + this.f87852X[0], 3);
        int iRotateLeft2 = rotateLeft(i13 + m84676F(iRotateLeft, i11, i12) + this.f87852X[1], 7);
        int iRotateLeft3 = rotateLeft(i12 + m84676F(iRotateLeft2, iRotateLeft, i11) + this.f87852X[2], 11);
        int iRotateLeft4 = rotateLeft(i11 + m84676F(iRotateLeft3, iRotateLeft2, iRotateLeft) + this.f87852X[3], 19);
        int iRotateLeft5 = rotateLeft(iRotateLeft + m84676F(iRotateLeft4, iRotateLeft3, iRotateLeft2) + this.f87852X[4], 3);
        int iRotateLeft6 = rotateLeft(iRotateLeft2 + m84676F(iRotateLeft5, iRotateLeft4, iRotateLeft3) + this.f87852X[5], 7);
        int iRotateLeft7 = rotateLeft(iRotateLeft3 + m84676F(iRotateLeft6, iRotateLeft5, iRotateLeft4) + this.f87852X[6], 11);
        int iRotateLeft8 = rotateLeft(iRotateLeft4 + m84676F(iRotateLeft7, iRotateLeft6, iRotateLeft5) + this.f87852X[7], 19);
        int iRotateLeft9 = rotateLeft(iRotateLeft5 + m84676F(iRotateLeft8, iRotateLeft7, iRotateLeft6) + this.f87852X[8], 3);
        int iRotateLeft10 = rotateLeft(iRotateLeft6 + m84676F(iRotateLeft9, iRotateLeft8, iRotateLeft7) + this.f87852X[9], 7);
        int iRotateLeft11 = rotateLeft(iRotateLeft7 + m84676F(iRotateLeft10, iRotateLeft9, iRotateLeft8) + this.f87852X[10], 11);
        int iRotateLeft12 = rotateLeft(iRotateLeft8 + m84676F(iRotateLeft11, iRotateLeft10, iRotateLeft9) + this.f87852X[11], 19);
        int iRotateLeft13 = rotateLeft(iRotateLeft9 + m84676F(iRotateLeft12, iRotateLeft11, iRotateLeft10) + this.f87852X[12], 3);
        int iRotateLeft14 = rotateLeft(iRotateLeft10 + m84676F(iRotateLeft13, iRotateLeft12, iRotateLeft11) + this.f87852X[13], 7);
        int iRotateLeft15 = rotateLeft(iRotateLeft11 + m84676F(iRotateLeft14, iRotateLeft13, iRotateLeft12) + this.f87852X[14], 11);
        int iRotateLeft16 = rotateLeft(iRotateLeft12 + m84676F(iRotateLeft15, iRotateLeft14, iRotateLeft13) + this.f87852X[15], 19);
        int iRotateLeft17 = rotateLeft(iRotateLeft13 + m84677G(iRotateLeft16, iRotateLeft15, iRotateLeft14) + this.f87852X[0] + 1518500249, 3);
        int iRotateLeft18 = rotateLeft(iRotateLeft14 + m84677G(iRotateLeft17, iRotateLeft16, iRotateLeft15) + this.f87852X[4] + 1518500249, 5);
        int iRotateLeft19 = rotateLeft(iRotateLeft15 + m84677G(iRotateLeft18, iRotateLeft17, iRotateLeft16) + this.f87852X[8] + 1518500249, 9);
        int iRotateLeft20 = rotateLeft(iRotateLeft16 + m84677G(iRotateLeft19, iRotateLeft18, iRotateLeft17) + this.f87852X[12] + 1518500249, 13);
        int iRotateLeft21 = rotateLeft(iRotateLeft17 + m84677G(iRotateLeft20, iRotateLeft19, iRotateLeft18) + this.f87852X[1] + 1518500249, 3);
        int iRotateLeft22 = rotateLeft(iRotateLeft18 + m84677G(iRotateLeft21, iRotateLeft20, iRotateLeft19) + this.f87852X[5] + 1518500249, 5);
        int iRotateLeft23 = rotateLeft(iRotateLeft19 + m84677G(iRotateLeft22, iRotateLeft21, iRotateLeft20) + this.f87852X[9] + 1518500249, 9);
        int iRotateLeft24 = rotateLeft(iRotateLeft20 + m84677G(iRotateLeft23, iRotateLeft22, iRotateLeft21) + this.f87852X[13] + 1518500249, 13);
        int iRotateLeft25 = rotateLeft(iRotateLeft21 + m84677G(iRotateLeft24, iRotateLeft23, iRotateLeft22) + this.f87852X[2] + 1518500249, 3);
        int iRotateLeft26 = rotateLeft(iRotateLeft22 + m84677G(iRotateLeft25, iRotateLeft24, iRotateLeft23) + this.f87852X[6] + 1518500249, 5);
        int iRotateLeft27 = rotateLeft(iRotateLeft23 + m84677G(iRotateLeft26, iRotateLeft25, iRotateLeft24) + this.f87852X[10] + 1518500249, 9);
        int iRotateLeft28 = rotateLeft(iRotateLeft24 + m84677G(iRotateLeft27, iRotateLeft26, iRotateLeft25) + this.f87852X[14] + 1518500249, 13);
        int iRotateLeft29 = rotateLeft(iRotateLeft25 + m84677G(iRotateLeft28, iRotateLeft27, iRotateLeft26) + this.f87852X[3] + 1518500249, 3);
        int iRotateLeft30 = rotateLeft(iRotateLeft26 + m84677G(iRotateLeft29, iRotateLeft28, iRotateLeft27) + this.f87852X[7] + 1518500249, 5);
        int iRotateLeft31 = rotateLeft(iRotateLeft27 + m84677G(iRotateLeft30, iRotateLeft29, iRotateLeft28) + this.f87852X[11] + 1518500249, 9);
        int iRotateLeft32 = rotateLeft(iRotateLeft28 + m84677G(iRotateLeft31, iRotateLeft30, iRotateLeft29) + this.f87852X[15] + 1518500249, 13);
        int iRotateLeft33 = rotateLeft(iRotateLeft29 + m84678H(iRotateLeft32, iRotateLeft31, iRotateLeft30) + this.f87852X[0] + 1859775393, 3);
        int iRotateLeft34 = rotateLeft(iRotateLeft30 + m84678H(iRotateLeft33, iRotateLeft32, iRotateLeft31) + this.f87852X[8] + 1859775393, 9);
        int iRotateLeft35 = rotateLeft(iRotateLeft31 + m84678H(iRotateLeft34, iRotateLeft33, iRotateLeft32) + this.f87852X[4] + 1859775393, 11);
        int iRotateLeft36 = rotateLeft(iRotateLeft32 + m84678H(iRotateLeft35, iRotateLeft34, iRotateLeft33) + this.f87852X[12] + 1859775393, 15);
        int iRotateLeft37 = rotateLeft(iRotateLeft33 + m84678H(iRotateLeft36, iRotateLeft35, iRotateLeft34) + this.f87852X[2] + 1859775393, 3);
        int iRotateLeft38 = rotateLeft(iRotateLeft34 + m84678H(iRotateLeft37, iRotateLeft36, iRotateLeft35) + this.f87852X[10] + 1859775393, 9);
        int iRotateLeft39 = rotateLeft(iRotateLeft35 + m84678H(iRotateLeft38, iRotateLeft37, iRotateLeft36) + this.f87852X[6] + 1859775393, 11);
        int iRotateLeft40 = rotateLeft(iRotateLeft36 + m84678H(iRotateLeft39, iRotateLeft38, iRotateLeft37) + this.f87852X[14] + 1859775393, 15);
        int iRotateLeft41 = rotateLeft(iRotateLeft37 + m84678H(iRotateLeft40, iRotateLeft39, iRotateLeft38) + this.f87852X[1] + 1859775393, 3);
        int iRotateLeft42 = rotateLeft(iRotateLeft38 + m84678H(iRotateLeft41, iRotateLeft40, iRotateLeft39) + this.f87852X[9] + 1859775393, 9);
        int iRotateLeft43 = rotateLeft(iRotateLeft39 + m84678H(iRotateLeft42, iRotateLeft41, iRotateLeft40) + this.f87852X[5] + 1859775393, 11);
        int iRotateLeft44 = rotateLeft(iRotateLeft40 + m84678H(iRotateLeft43, iRotateLeft42, iRotateLeft41) + this.f87852X[13] + 1859775393, 15);
        int iRotateLeft45 = rotateLeft(iRotateLeft41 + m84678H(iRotateLeft44, iRotateLeft43, iRotateLeft42) + this.f87852X[3] + 1859775393, 3);
        int iRotateLeft46 = rotateLeft(iRotateLeft42 + m84678H(iRotateLeft45, iRotateLeft44, iRotateLeft43) + this.f87852X[11] + 1859775393, 9);
        int iRotateLeft47 = rotateLeft(iRotateLeft43 + m84678H(iRotateLeft46, iRotateLeft45, iRotateLeft44) + this.f87852X[7] + 1859775393, 11);
        int iRotateLeft48 = rotateLeft(iRotateLeft44 + m84678H(iRotateLeft47, iRotateLeft46, iRotateLeft45) + this.f87852X[15] + 1859775393, 15);
        this.f87848H1 += iRotateLeft45;
        this.f87849H2 += iRotateLeft48;
        this.f87850H3 += iRotateLeft47;
        this.f87851H4 += iRotateLeft46;
        this.xOff = 0;
        int i14 = 0;
        while (true) {
            int[] iArr = this.f87852X;
            if (i14 == iArr.length) {
                return;
            }
            iArr[i14] = 0;
            i14++;
        }
    }

    @Override // org.bouncycastle.crypto.digests.GeneralDigest
    public void processLength(long j10) {
        if (this.xOff > 14) {
            processBlock();
        }
        int[] iArr = this.f87852X;
        iArr[14] = (int) j10;
        iArr[15] = (int) (j10 >>> 32);
    }

    @Override // org.bouncycastle.crypto.digests.GeneralDigest
    public void processWord(byte[] bArr, int i10) {
        int[] iArr = this.f87852X;
        int i11 = this.xOff;
        int i12 = i11 + 1;
        this.xOff = i12;
        iArr[i11] = ((bArr[i10 + 3] & 255) << 24) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
        if (i12 == 16) {
            processBlock();
        }
    }

    @Override // org.bouncycastle.crypto.digests.GeneralDigest, org.bouncycastle.crypto.Digest
    public void reset() {
        super.reset();
        this.f87848H1 = 1732584193;
        this.f87849H2 = -271733879;
        this.f87850H3 = -1732584194;
        this.f87851H4 = 271733878;
        this.xOff = 0;
        int i10 = 0;
        while (true) {
            int[] iArr = this.f87852X;
            if (i10 == iArr.length) {
                return;
            }
            iArr[i10] = 0;
            i10++;
        }
    }

    public MD4Digest(MD4Digest mD4Digest) {
        super(mD4Digest);
        this.f87852X = new int[16];
        copyIn(mD4Digest);
    }

    @Override // org.bouncycastle.util.Memoable
    public void reset(Memoable memoable) {
        copyIn((MD4Digest) memoable);
    }
}
