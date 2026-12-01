package org.bouncycastle.crypto.digests;

import com.qix.library.sdk.BTConstants;
import org.bouncycastle.pqc.jcajce.spec.McElieceCCA2KeyGenParameterSpec;
import org.bouncycastle.util.Memoable;
import org.bouncycastle.util.Pack;

/* JADX INFO: loaded from: classes5.dex */
public class SHA224Digest extends GeneralDigest implements EncodableDigest {
    private static final int DIGEST_LENGTH = 28;

    /* JADX INFO: renamed from: K */
    static final int[] f87900K = {1116352408, 1899447441, -1245643825, -373957723, 961987163, 1508970993, -1841331548, -1424204075, -670586216, 310598401, 607225278, 1426881987, 1925078388, -2132889090, -1680079193, -1046744716, -459576895, -272742522, 264347078, 604807628, 770255983, 1249150122, 1555081692, 1996064986, -1740746414, -1473132947, -1341970488, -1084653625, -958395405, -710438585, 113926993, 338241895, 666307205, 773529912, 1294757372, 1396182291, 1695183700, 1986661051, -2117940946, -1838011259, -1564481375, -1474664885, -1035236496, -949202525, -778901479, -694614492, -200395387, 275423344, 430227734, 506948616, 659060556, 883997877, 958139571, 1322822218, 1537002063, 1747873779, 1955562222, 2024104815, -2067236844, -1933114872, -1866530822, -1538233109, -1090935817, -965641998};

    /* JADX INFO: renamed from: H1 */
    private int f87901H1;

    /* JADX INFO: renamed from: H2 */
    private int f87902H2;

    /* JADX INFO: renamed from: H3 */
    private int f87903H3;

    /* JADX INFO: renamed from: H4 */
    private int f87904H4;

    /* JADX INFO: renamed from: H5 */
    private int f87905H5;

    /* JADX INFO: renamed from: H6 */
    private int f87906H6;

    /* JADX INFO: renamed from: H7 */
    private int f87907H7;

    /* JADX INFO: renamed from: H8 */
    private int f87908H8;

    /* JADX INFO: renamed from: X */
    private int[] f87909X;
    private int xOff;

    public SHA224Digest(byte[] bArr) {
        super(bArr);
        this.f87909X = new int[64];
        this.f87901H1 = Pack.bigEndianToInt(bArr, 16);
        this.f87902H2 = Pack.bigEndianToInt(bArr, 20);
        this.f87903H3 = Pack.bigEndianToInt(bArr, 24);
        this.f87904H4 = Pack.bigEndianToInt(bArr, 28);
        this.f87905H5 = Pack.bigEndianToInt(bArr, 32);
        this.f87906H6 = Pack.bigEndianToInt(bArr, 36);
        this.f87907H7 = Pack.bigEndianToInt(bArr, 40);
        this.f87908H8 = Pack.bigEndianToInt(bArr, 44);
        this.xOff = Pack.bigEndianToInt(bArr, 48);
        for (int i10 = 0; i10 != this.xOff; i10++) {
            this.f87909X[i10] = Pack.bigEndianToInt(bArr, (i10 * 4) + 52);
        }
    }

    /* JADX INFO: renamed from: Ch */
    private int m84716Ch(int i10, int i11, int i12) {
        return ((~i10) & i12) ^ (i11 & i10);
    }

    private int Maj(int i10, int i11, int i12) {
        return ((i10 & i12) ^ (i10 & i11)) ^ (i11 & i12);
    }

    private int Sum0(int i10) {
        return ((i10 << 10) | (i10 >>> 22)) ^ (((i10 >>> 2) | (i10 << 30)) ^ ((i10 >>> 13) | (i10 << 19)));
    }

    private int Sum1(int i10) {
        return ((i10 << 7) | (i10 >>> 25)) ^ (((i10 >>> 6) | (i10 << 26)) ^ ((i10 >>> 11) | (i10 << 21)));
    }

    private int Theta0(int i10) {
        return (i10 >>> 3) ^ (((i10 >>> 7) | (i10 << 25)) ^ ((i10 >>> 18) | (i10 << 14)));
    }

    private int Theta1(int i10) {
        return (i10 >>> 10) ^ (((i10 >>> 17) | (i10 << 15)) ^ ((i10 >>> 19) | (i10 << 13)));
    }

    private void doCopy(SHA224Digest sHA224Digest) {
        super.copyIn(sHA224Digest);
        this.f87901H1 = sHA224Digest.f87901H1;
        this.f87902H2 = sHA224Digest.f87902H2;
        this.f87903H3 = sHA224Digest.f87903H3;
        this.f87904H4 = sHA224Digest.f87904H4;
        this.f87905H5 = sHA224Digest.f87905H5;
        this.f87906H6 = sHA224Digest.f87906H6;
        this.f87907H7 = sHA224Digest.f87907H7;
        this.f87908H8 = sHA224Digest.f87908H8;
        int[] iArr = sHA224Digest.f87909X;
        System.arraycopy(iArr, 0, this.f87909X, 0, iArr.length);
        this.xOff = sHA224Digest.xOff;
    }

    @Override // org.bouncycastle.util.Memoable
    public Memoable copy() {
        return new SHA224Digest(this);
    }

    @Override // org.bouncycastle.crypto.Digest
    public int doFinal(byte[] bArr, int i10) {
        finish();
        Pack.intToBigEndian(this.f87901H1, bArr, i10);
        Pack.intToBigEndian(this.f87902H2, bArr, i10 + 4);
        Pack.intToBigEndian(this.f87903H3, bArr, i10 + 8);
        Pack.intToBigEndian(this.f87904H4, bArr, i10 + 12);
        Pack.intToBigEndian(this.f87905H5, bArr, i10 + 16);
        Pack.intToBigEndian(this.f87906H6, bArr, i10 + 20);
        Pack.intToBigEndian(this.f87907H7, bArr, i10 + 24);
        reset();
        return 28;
    }

    @Override // org.bouncycastle.crypto.Digest
    public String getAlgorithmName() {
        return McElieceCCA2KeyGenParameterSpec.SHA224;
    }

    @Override // org.bouncycastle.crypto.Digest
    public int getDigestSize() {
        return 28;
    }

    @Override // org.bouncycastle.crypto.digests.EncodableDigest
    public byte[] getEncodedState() {
        byte[] bArr = new byte[(this.xOff * 4) + 52];
        super.populateState(bArr);
        Pack.intToBigEndian(this.f87901H1, bArr, 16);
        Pack.intToBigEndian(this.f87902H2, bArr, 20);
        Pack.intToBigEndian(this.f87903H3, bArr, 24);
        Pack.intToBigEndian(this.f87904H4, bArr, 28);
        Pack.intToBigEndian(this.f87905H5, bArr, 32);
        Pack.intToBigEndian(this.f87906H6, bArr, 36);
        Pack.intToBigEndian(this.f87907H7, bArr, 40);
        Pack.intToBigEndian(this.f87908H8, bArr, 44);
        Pack.intToBigEndian(this.xOff, bArr, 48);
        for (int i10 = 0; i10 != this.xOff; i10++) {
            Pack.intToBigEndian(this.f87909X[i10], bArr, (i10 * 4) + 52);
        }
        return bArr;
    }

    @Override // org.bouncycastle.crypto.digests.GeneralDigest
    public void processBlock() {
        for (int i10 = 16; i10 <= 63; i10++) {
            int[] iArr = this.f87909X;
            int iTheta1 = Theta1(iArr[i10 - 2]);
            int[] iArr2 = this.f87909X;
            iArr[i10] = iTheta1 + iArr2[i10 - 7] + Theta0(iArr2[i10 - 15]) + this.f87909X[i10 - 16];
        }
        int iSum0 = this.f87901H1;
        int iSum1 = this.f87902H2;
        int iSum2 = this.f87903H3;
        int iSum3 = this.f87904H4;
        int i11 = this.f87905H5;
        int i12 = this.f87906H6;
        int i13 = this.f87907H7;
        int i14 = this.f87908H8;
        int i15 = 0;
        for (int i16 = 0; i16 < 8; i16++) {
            int iSum4 = Sum1(i11) + m84716Ch(i11, i12, i13);
            int[] iArr3 = f87900K;
            int i17 = i14 + iSum4 + iArr3[i15] + this.f87909X[i15];
            int i18 = iSum3 + i17;
            int iSum5 = i17 + Sum0(iSum0) + Maj(iSum0, iSum1, iSum2);
            int i19 = i15 + 1;
            int iSum6 = i13 + Sum1(i18) + m84716Ch(i18, i11, i12) + iArr3[i19] + this.f87909X[i19];
            int i20 = iSum2 + iSum6;
            int iSum7 = iSum6 + Sum0(iSum5) + Maj(iSum5, iSum0, iSum1);
            int i21 = i15 + 2;
            int iSum8 = i12 + Sum1(i20) + m84716Ch(i20, i18, i11) + iArr3[i21] + this.f87909X[i21];
            int i22 = iSum1 + iSum8;
            int iSum9 = iSum8 + Sum0(iSum7) + Maj(iSum7, iSum5, iSum0);
            int i23 = i15 + 3;
            int iSum10 = i11 + Sum1(i22) + m84716Ch(i22, i20, i18) + iArr3[i23] + this.f87909X[i23];
            int i24 = iSum0 + iSum10;
            int iSum11 = iSum10 + Sum0(iSum9) + Maj(iSum9, iSum7, iSum5);
            int i25 = i15 + 4;
            int iSum12 = i18 + Sum1(i24) + m84716Ch(i24, i22, i20) + iArr3[i25] + this.f87909X[i25];
            i14 = iSum5 + iSum12;
            iSum3 = iSum12 + Sum0(iSum11) + Maj(iSum11, iSum9, iSum7);
            int i26 = i15 + 5;
            int iSum13 = i20 + Sum1(i14) + m84716Ch(i14, i24, i22) + iArr3[i26] + this.f87909X[i26];
            i13 = iSum7 + iSum13;
            iSum2 = iSum13 + Sum0(iSum3) + Maj(iSum3, iSum11, iSum9);
            int i27 = i15 + 6;
            int iSum14 = i22 + Sum1(i13) + m84716Ch(i13, i14, i24) + iArr3[i27] + this.f87909X[i27];
            i12 = iSum9 + iSum14;
            iSum1 = iSum14 + Sum0(iSum2) + Maj(iSum2, iSum3, iSum11);
            int i28 = i15 + 7;
            int iSum15 = i24 + Sum1(i12) + m84716Ch(i12, i13, i14) + iArr3[i28] + this.f87909X[i28];
            i11 = iSum11 + iSum15;
            iSum0 = iSum15 + Sum0(iSum1) + Maj(iSum1, iSum2, iSum3);
            i15 += 8;
        }
        this.f87901H1 += iSum0;
        this.f87902H2 += iSum1;
        this.f87903H3 += iSum2;
        this.f87904H4 += iSum3;
        this.f87905H5 += i11;
        this.f87906H6 += i12;
        this.f87907H7 += i13;
        this.f87908H8 += i14;
        this.xOff = 0;
        for (int i29 = 0; i29 < 16; i29++) {
            this.f87909X[i29] = 0;
        }
    }

    @Override // org.bouncycastle.crypto.digests.GeneralDigest
    public void processLength(long j10) {
        if (this.xOff > 14) {
            processBlock();
        }
        int[] iArr = this.f87909X;
        iArr[14] = (int) (j10 >>> 32);
        iArr[15] = (int) j10;
    }

    @Override // org.bouncycastle.crypto.digests.GeneralDigest
    public void processWord(byte[] bArr, int i10) {
        int i11 = (bArr[i10 + 3] & 255) | (bArr[i10] << BTConstants.NOTIFY_TYPE_MEITUAN) | ((bArr[i10 + 1] & 255) << 16) | ((bArr[i10 + 2] & 255) << 8);
        int[] iArr = this.f87909X;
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
        this.f87901H1 = -1056596264;
        this.f87902H2 = 914150663;
        this.f87903H3 = 812702999;
        this.f87904H4 = -150054599;
        this.f87905H5 = -4191439;
        this.f87906H6 = 1750603025;
        this.f87907H7 = 1694076839;
        this.f87908H8 = -1090891868;
        this.xOff = 0;
        int i10 = 0;
        while (true) {
            int[] iArr = this.f87909X;
            if (i10 == iArr.length) {
                return;
            }
            iArr[i10] = 0;
            i10++;
        }
    }

    @Override // org.bouncycastle.util.Memoable
    public void reset(Memoable memoable) {
        doCopy((SHA224Digest) memoable);
    }

    public SHA224Digest(SHA224Digest sHA224Digest) {
        super(sHA224Digest);
        this.f87909X = new int[64];
        doCopy(sHA224Digest);
    }

    public SHA224Digest() {
        this.f87909X = new int[64];
        reset();
    }
}
