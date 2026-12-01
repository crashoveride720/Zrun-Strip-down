package org.bouncycastle.crypto.digests;

import com.qix.library.sdk.BTConstants;
import org.bouncycastle.pqc.jcajce.spec.McElieceCCA2KeyGenParameterSpec;
import org.bouncycastle.util.Memoable;
import org.bouncycastle.util.Pack;

/* JADX INFO: loaded from: classes5.dex */
public class SHA1Digest extends GeneralDigest implements EncodableDigest {
    private static final int DIGEST_LENGTH = 20;

    /* JADX INFO: renamed from: Y1 */
    private static final int f87890Y1 = 1518500249;

    /* JADX INFO: renamed from: Y2 */
    private static final int f87891Y2 = 1859775393;

    /* JADX INFO: renamed from: Y3 */
    private static final int f87892Y3 = -1894007588;

    /* JADX INFO: renamed from: Y4 */
    private static final int f87893Y4 = -899497514;

    /* JADX INFO: renamed from: H1 */
    private int f87894H1;

    /* JADX INFO: renamed from: H2 */
    private int f87895H2;

    /* JADX INFO: renamed from: H3 */
    private int f87896H3;

    /* JADX INFO: renamed from: H4 */
    private int f87897H4;

    /* JADX INFO: renamed from: H5 */
    private int f87898H5;

    /* JADX INFO: renamed from: X */
    private int[] f87899X;
    private int xOff;

    public SHA1Digest(byte[] bArr) {
        super(bArr);
        this.f87899X = new int[80];
        this.f87894H1 = Pack.bigEndianToInt(bArr, 16);
        this.f87895H2 = Pack.bigEndianToInt(bArr, 20);
        this.f87896H3 = Pack.bigEndianToInt(bArr, 24);
        this.f87897H4 = Pack.bigEndianToInt(bArr, 28);
        this.f87898H5 = Pack.bigEndianToInt(bArr, 32);
        this.xOff = Pack.bigEndianToInt(bArr, 36);
        for (int i10 = 0; i10 != this.xOff; i10++) {
            this.f87899X[i10] = Pack.bigEndianToInt(bArr, (i10 * 4) + 40);
        }
    }

    private void copyIn(SHA1Digest sHA1Digest) {
        this.f87894H1 = sHA1Digest.f87894H1;
        this.f87895H2 = sHA1Digest.f87895H2;
        this.f87896H3 = sHA1Digest.f87896H3;
        this.f87897H4 = sHA1Digest.f87897H4;
        this.f87898H5 = sHA1Digest.f87898H5;
        int[] iArr = sHA1Digest.f87899X;
        System.arraycopy(iArr, 0, this.f87899X, 0, iArr.length);
        this.xOff = sHA1Digest.xOff;
    }

    /* JADX INFO: renamed from: f */
    private int m84713f(int i10, int i11, int i12) {
        return ((~i10) & i12) | (i11 & i10);
    }

    /* JADX INFO: renamed from: g */
    private int m84714g(int i10, int i11, int i12) {
        return (i10 & (i11 | i12)) | (i11 & i12);
    }

    /* JADX INFO: renamed from: h */
    private int m84715h(int i10, int i11, int i12) {
        return (i10 ^ i11) ^ i12;
    }

    @Override // org.bouncycastle.util.Memoable
    public Memoable copy() {
        return new SHA1Digest(this);
    }

    @Override // org.bouncycastle.crypto.Digest
    public int doFinal(byte[] bArr, int i10) {
        finish();
        Pack.intToBigEndian(this.f87894H1, bArr, i10);
        Pack.intToBigEndian(this.f87895H2, bArr, i10 + 4);
        Pack.intToBigEndian(this.f87896H3, bArr, i10 + 8);
        Pack.intToBigEndian(this.f87897H4, bArr, i10 + 12);
        Pack.intToBigEndian(this.f87898H5, bArr, i10 + 16);
        reset();
        return 20;
    }

    @Override // org.bouncycastle.crypto.Digest
    public String getAlgorithmName() {
        return McElieceCCA2KeyGenParameterSpec.SHA1;
    }

    @Override // org.bouncycastle.crypto.Digest
    public int getDigestSize() {
        return 20;
    }

    @Override // org.bouncycastle.crypto.digests.EncodableDigest
    public byte[] getEncodedState() {
        byte[] bArr = new byte[(this.xOff * 4) + 40];
        super.populateState(bArr);
        Pack.intToBigEndian(this.f87894H1, bArr, 16);
        Pack.intToBigEndian(this.f87895H2, bArr, 20);
        Pack.intToBigEndian(this.f87896H3, bArr, 24);
        Pack.intToBigEndian(this.f87897H4, bArr, 28);
        Pack.intToBigEndian(this.f87898H5, bArr, 32);
        Pack.intToBigEndian(this.xOff, bArr, 36);
        for (int i10 = 0; i10 != this.xOff; i10++) {
            Pack.intToBigEndian(this.f87899X[i10], bArr, (i10 * 4) + 40);
        }
        return bArr;
    }

    @Override // org.bouncycastle.crypto.digests.GeneralDigest
    public void processBlock() {
        for (int i10 = 16; i10 < 80; i10++) {
            int[] iArr = this.f87899X;
            int i11 = ((iArr[i10 - 3] ^ iArr[i10 - 8]) ^ iArr[i10 - 14]) ^ iArr[i10 - 16];
            iArr[i10] = (i11 >>> 31) | (i11 << 1);
        }
        int iM84715h = this.f87894H1;
        int iM84715h2 = this.f87895H2;
        int i12 = this.f87896H3;
        int i13 = this.f87897H4;
        int i14 = this.f87898H5;
        int i15 = 0;
        for (int i16 = 0; i16 < 4; i16++) {
            int iM84713f = i14 + ((iM84715h << 5) | (iM84715h >>> 27)) + m84713f(iM84715h2, i12, i13) + this.f87899X[i15] + f87890Y1;
            int i17 = (iM84715h2 >>> 2) | (iM84715h2 << 30);
            int iM84713f2 = i13 + ((iM84713f << 5) | (iM84713f >>> 27)) + m84713f(iM84715h, i17, i12) + this.f87899X[i15 + 1] + f87890Y1;
            int i18 = (iM84715h >>> 2) | (iM84715h << 30);
            int iM84713f3 = i12 + ((iM84713f2 << 5) | (iM84713f2 >>> 27)) + m84713f(iM84713f, i18, i17) + this.f87899X[i15 + 2] + f87890Y1;
            i14 = (iM84713f >>> 2) | (iM84713f << 30);
            int i19 = i15 + 4;
            iM84715h2 = i17 + ((iM84713f3 << 5) | (iM84713f3 >>> 27)) + m84713f(iM84713f2, i14, i18) + this.f87899X[i15 + 3] + f87890Y1;
            i13 = (iM84713f2 >>> 2) | (iM84713f2 << 30);
            i15 += 5;
            iM84715h = i18 + ((iM84715h2 << 5) | (iM84715h2 >>> 27)) + m84713f(iM84713f3, i13, i14) + this.f87899X[i19] + f87890Y1;
            i12 = (iM84713f3 >>> 2) | (iM84713f3 << 30);
        }
        for (int i20 = 0; i20 < 4; i20++) {
            int iM84715h3 = i14 + ((iM84715h << 5) | (iM84715h >>> 27)) + m84715h(iM84715h2, i12, i13) + this.f87899X[i15] + f87891Y2;
            int i21 = (iM84715h2 >>> 2) | (iM84715h2 << 30);
            int iM84715h4 = i13 + ((iM84715h3 << 5) | (iM84715h3 >>> 27)) + m84715h(iM84715h, i21, i12) + this.f87899X[i15 + 1] + f87891Y2;
            int i22 = (iM84715h >>> 2) | (iM84715h << 30);
            int iM84715h5 = i12 + ((iM84715h4 << 5) | (iM84715h4 >>> 27)) + m84715h(iM84715h3, i22, i21) + this.f87899X[i15 + 2] + f87891Y2;
            i14 = (iM84715h3 >>> 2) | (iM84715h3 << 30);
            int i23 = i15 + 4;
            iM84715h2 = i21 + ((iM84715h5 << 5) | (iM84715h5 >>> 27)) + m84715h(iM84715h4, i14, i22) + this.f87899X[i15 + 3] + f87891Y2;
            i13 = (iM84715h4 >>> 2) | (iM84715h4 << 30);
            i15 += 5;
            iM84715h = i22 + ((iM84715h2 << 5) | (iM84715h2 >>> 27)) + m84715h(iM84715h5, i13, i14) + this.f87899X[i23] + f87891Y2;
            i12 = (iM84715h5 >>> 2) | (iM84715h5 << 30);
        }
        for (int i24 = 0; i24 < 4; i24++) {
            int iM84714g = i14 + ((iM84715h << 5) | (iM84715h >>> 27)) + m84714g(iM84715h2, i12, i13) + this.f87899X[i15] + f87892Y3;
            int i25 = (iM84715h2 >>> 2) | (iM84715h2 << 30);
            int iM84714g2 = i13 + ((iM84714g << 5) | (iM84714g >>> 27)) + m84714g(iM84715h, i25, i12) + this.f87899X[i15 + 1] + f87892Y3;
            int i26 = (iM84715h >>> 2) | (iM84715h << 30);
            int iM84714g3 = i12 + ((iM84714g2 << 5) | (iM84714g2 >>> 27)) + m84714g(iM84714g, i26, i25) + this.f87899X[i15 + 2] + f87892Y3;
            i14 = (iM84714g >>> 2) | (iM84714g << 30);
            int i27 = i15 + 4;
            iM84715h2 = i25 + ((iM84714g3 << 5) | (iM84714g3 >>> 27)) + m84714g(iM84714g2, i14, i26) + this.f87899X[i15 + 3] + f87892Y3;
            i13 = (iM84714g2 >>> 2) | (iM84714g2 << 30);
            i15 += 5;
            iM84715h = i26 + ((iM84715h2 << 5) | (iM84715h2 >>> 27)) + m84714g(iM84714g3, i13, i14) + this.f87899X[i27] + f87892Y3;
            i12 = (iM84714g3 >>> 2) | (iM84714g3 << 30);
        }
        for (int i28 = 0; i28 <= 3; i28++) {
            int iM84715h6 = i14 + ((iM84715h << 5) | (iM84715h >>> 27)) + m84715h(iM84715h2, i12, i13) + this.f87899X[i15] + f87893Y4;
            int i29 = (iM84715h2 >>> 2) | (iM84715h2 << 30);
            int iM84715h7 = i13 + ((iM84715h6 << 5) | (iM84715h6 >>> 27)) + m84715h(iM84715h, i29, i12) + this.f87899X[i15 + 1] + f87893Y4;
            int i30 = (iM84715h >>> 2) | (iM84715h << 30);
            int iM84715h8 = i12 + ((iM84715h7 << 5) | (iM84715h7 >>> 27)) + m84715h(iM84715h6, i30, i29) + this.f87899X[i15 + 2] + f87893Y4;
            i14 = (iM84715h6 >>> 2) | (iM84715h6 << 30);
            int i31 = i15 + 4;
            iM84715h2 = i29 + ((iM84715h8 << 5) | (iM84715h8 >>> 27)) + m84715h(iM84715h7, i14, i30) + this.f87899X[i15 + 3] + f87893Y4;
            i13 = (iM84715h7 >>> 2) | (iM84715h7 << 30);
            i15 += 5;
            iM84715h = i30 + ((iM84715h2 << 5) | (iM84715h2 >>> 27)) + m84715h(iM84715h8, i13, i14) + this.f87899X[i31] + f87893Y4;
            i12 = (iM84715h8 >>> 2) | (iM84715h8 << 30);
        }
        this.f87894H1 += iM84715h;
        this.f87895H2 += iM84715h2;
        this.f87896H3 += i12;
        this.f87897H4 += i13;
        this.f87898H5 += i14;
        this.xOff = 0;
        for (int i32 = 0; i32 < 16; i32++) {
            this.f87899X[i32] = 0;
        }
    }

    @Override // org.bouncycastle.crypto.digests.GeneralDigest
    public void processLength(long j10) {
        if (this.xOff > 14) {
            processBlock();
        }
        int[] iArr = this.f87899X;
        iArr[14] = (int) (j10 >>> 32);
        iArr[15] = (int) j10;
    }

    @Override // org.bouncycastle.crypto.digests.GeneralDigest
    public void processWord(byte[] bArr, int i10) {
        int i11 = (bArr[i10 + 3] & 255) | (bArr[i10] << BTConstants.NOTIFY_TYPE_MEITUAN) | ((bArr[i10 + 1] & 255) << 16) | ((bArr[i10 + 2] & 255) << 8);
        int[] iArr = this.f87899X;
        int i12 = this.xOff;
        iArr[i12] = i11;
        int i13 = i12 + 1;
        this.xOff = i13;
        if (i13 == 16) {
            processBlock();
        }
    }

    @Override // org.bouncycastle.crypto.digests.GeneralDigest, org.bouncycastle.crypto.Digest
    public void reset() {
        super.reset();
        this.f87894H1 = 1732584193;
        this.f87895H2 = -271733879;
        this.f87896H3 = -1732584194;
        this.f87897H4 = 271733878;
        this.f87898H5 = -1009589776;
        this.xOff = 0;
        int i10 = 0;
        while (true) {
            int[] iArr = this.f87899X;
            if (i10 == iArr.length) {
                return;
            }
            iArr[i10] = 0;
            i10++;
        }
    }

    @Override // org.bouncycastle.util.Memoable
    public void reset(Memoable memoable) {
        SHA1Digest sHA1Digest = (SHA1Digest) memoable;
        super.copyIn((GeneralDigest) sHA1Digest);
        copyIn(sHA1Digest);
    }

    public SHA1Digest(SHA1Digest sHA1Digest) {
        super(sHA1Digest);
        this.f87899X = new int[80];
        copyIn(sHA1Digest);
    }

    public SHA1Digest() {
        this.f87899X = new int[80];
        reset();
    }
}
