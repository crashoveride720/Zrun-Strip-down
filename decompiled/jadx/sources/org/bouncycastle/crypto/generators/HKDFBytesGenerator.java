package org.bouncycastle.crypto.generators;

import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.DerivationFunction;
import org.bouncycastle.crypto.DerivationParameters;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.macs.C17176b;
import org.bouncycastle.crypto.macs.HMac;
import org.bouncycastle.crypto.params.HKDFParameters;
import org.bouncycastle.crypto.params.KeyParameter;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes5.dex */
public class HKDFBytesGenerator implements DerivationFunction {
    private byte[] currentT;
    private int generatedBytes;
    private HMac hMacHash;
    private int hashLen;
    private byte[] info;

    public HKDFBytesGenerator(Digest digest) {
        this.hMacHash = new HMac(digest);
        this.hashLen = digest.getDigestSize();
    }

    private void expandNext() throws DataLengthException {
        int i10 = this.generatedBytes;
        int i11 = this.hashLen;
        int i12 = (i10 / i11) + 1;
        if (i12 >= 256) {
            C17176b.m84767a("HKDF cannot generate more than 255 blocks of HashLen size");
            return;
        }
        if (i10 != 0) {
            this.hMacHash.update(this.currentT, 0, i11);
        }
        HMac hMac = this.hMacHash;
        byte[] bArr = this.info;
        hMac.update(bArr, 0, bArr.length);
        this.hMacHash.update((byte) i12);
        this.hMacHash.doFinal(this.currentT, 0);
    }

    private KeyParameter extract(byte[] bArr, byte[] bArr2) {
        HMac hMac = this.hMacHash;
        if (bArr == null) {
            hMac.init(new KeyParameter(new byte[this.hashLen]));
        } else {
            hMac.init(new KeyParameter(bArr));
        }
        this.hMacHash.update(bArr2, 0, bArr2.length);
        byte[] bArr3 = new byte[this.hashLen];
        this.hMacHash.doFinal(bArr3, 0);
        return new KeyParameter(bArr3);
    }

    @Override // org.bouncycastle.crypto.DerivationFunction
    public int generateBytes(byte[] bArr, int i10, int i11) throws DataLengthException, IllegalArgumentException {
        int i12 = this.generatedBytes;
        int i13 = i12 + i11;
        int i14 = this.hashLen;
        if (i13 > i14 * 255) {
            C17176b.m84767a("HKDF may only be used for 255 * HashLen bytes of output");
            return 0;
        }
        if (i12 % i14 == 0) {
            expandNext();
        }
        int i15 = this.generatedBytes;
        int i16 = this.hashLen;
        int i17 = i15 % i16;
        int iMin = Math.min(i16 - (i15 % i16), i11);
        System.arraycopy(this.currentT, i17, bArr, i10, iMin);
        this.generatedBytes += iMin;
        int i18 = i11 - iMin;
        while (true) {
            i10 += iMin;
            if (i18 <= 0) {
                return i11;
            }
            expandNext();
            iMin = Math.min(this.hashLen, i18);
            System.arraycopy(this.currentT, 0, bArr, i10, iMin);
            this.generatedBytes += iMin;
            i18 -= iMin;
        }
    }

    public Digest getDigest() {
        return this.hMacHash.getUnderlyingDigest();
    }

    @Override // org.bouncycastle.crypto.DerivationFunction
    public void init(DerivationParameters derivationParameters) {
        if (!(derivationParameters instanceof HKDFParameters)) {
            C16412h0.m82600a("HKDF parameters required for HKDFBytesGenerator");
            return;
        }
        HKDFParameters hKDFParameters = (HKDFParameters) derivationParameters;
        this.hMacHash.init(hKDFParameters.skipExtract() ? new KeyParameter(hKDFParameters.getIKM()) : extract(hKDFParameters.getSalt(), hKDFParameters.getIKM()));
        this.info = hKDFParameters.getInfo();
        this.generatedBytes = 0;
        this.currentT = new byte[this.hashLen];
    }
}
