package org.bouncycastle.crypto.digests;

import org.bouncycastle.pqc.jcajce.spec.McElieceCCA2KeyGenParameterSpec;
import org.bouncycastle.util.Memoable;
import org.bouncycastle.util.Pack;

/* JADX INFO: loaded from: classes5.dex */
public class SHA384Digest extends LongDigest {
    private static final int DIGEST_LENGTH = 48;

    public SHA384Digest(byte[] bArr) {
        restoreState(bArr);
    }

    @Override // org.bouncycastle.util.Memoable
    public Memoable copy() {
        return new SHA384Digest(this);
    }

    @Override // org.bouncycastle.crypto.Digest
    public int doFinal(byte[] bArr, int i10) {
        finish();
        Pack.longToBigEndian(this.f87835H1, bArr, i10);
        Pack.longToBigEndian(this.f87836H2, bArr, i10 + 8);
        Pack.longToBigEndian(this.f87837H3, bArr, i10 + 16);
        Pack.longToBigEndian(this.f87838H4, bArr, i10 + 24);
        Pack.longToBigEndian(this.f87839H5, bArr, i10 + 32);
        Pack.longToBigEndian(this.f87840H6, bArr, i10 + 40);
        reset();
        return 48;
    }

    @Override // org.bouncycastle.crypto.Digest
    public String getAlgorithmName() {
        return McElieceCCA2KeyGenParameterSpec.SHA384;
    }

    @Override // org.bouncycastle.crypto.Digest
    public int getDigestSize() {
        return 48;
    }

    @Override // org.bouncycastle.crypto.digests.EncodableDigest
    public byte[] getEncodedState() {
        byte[] bArr = new byte[getEncodedStateSize()];
        super.populateState(bArr);
        return bArr;
    }

    @Override // org.bouncycastle.crypto.digests.LongDigest, org.bouncycastle.crypto.Digest
    public void reset() {
        super.reset();
        this.f87835H1 = -3766243637369397544L;
        this.f87836H2 = 7105036623409894663L;
        this.f87837H3 = -7973340178411365097L;
        this.f87838H4 = 1526699215303891257L;
        this.f87839H5 = 7436329637833083697L;
        this.f87840H6 = -8163818279084223215L;
        this.f87841H7 = -2662702644619276377L;
        this.f87842H8 = 5167115440072839076L;
    }

    public SHA384Digest(SHA384Digest sHA384Digest) {
        super(sHA384Digest);
    }

    public SHA384Digest() {
    }

    @Override // org.bouncycastle.util.Memoable
    public void reset(Memoable memoable) {
        super.copyIn((SHA384Digest) memoable);
    }
}
