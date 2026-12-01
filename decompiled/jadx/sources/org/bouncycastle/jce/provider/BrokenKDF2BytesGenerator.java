package org.bouncycastle.jce.provider;

import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.DerivationFunction;
import org.bouncycastle.crypto.DerivationParameters;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.fpe.C17170a;
import org.bouncycastle.crypto.params.KDFParameters;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes5.dex */
public class BrokenKDF2BytesGenerator implements DerivationFunction {
    private Digest digest;

    /* JADX INFO: renamed from: iv */
    private byte[] f88294iv;
    private byte[] shared;

    public BrokenKDF2BytesGenerator(Digest digest) {
        this.digest = digest;
    }

    @Override // org.bouncycastle.crypto.DerivationFunction
    public int generateBytes(byte[] bArr, int i10, int i11) throws DataLengthException, IllegalArgumentException {
        if (bArr.length - i11 < i10) {
            C17170a.m84760a("output buffer too small");
            return 0;
        }
        long j10 = ((long) i11) * 8;
        if (j10 > ((long) this.digest.getDigestSize()) * 17179869184L) {
            C16412h0.m82600a("Output length too large");
            return 0;
        }
        int digestSize = (int) (j10 / ((long) this.digest.getDigestSize()));
        int digestSize2 = this.digest.getDigestSize();
        byte[] bArr2 = new byte[digestSize2];
        int i12 = 1;
        while (true) {
            Digest digest = this.digest;
            if (i12 > digestSize) {
                digest.reset();
                return i11;
            }
            byte[] bArr3 = this.shared;
            digest.update(bArr3, 0, bArr3.length);
            this.digest.update((byte) (i12 & 255));
            this.digest.update((byte) ((i12 >> 8) & 255));
            this.digest.update((byte) ((i12 >> 16) & 255));
            this.digest.update((byte) ((i12 >> 24) & 255));
            Digest digest2 = this.digest;
            byte[] bArr4 = this.f88294iv;
            digest2.update(bArr4, 0, bArr4.length);
            this.digest.doFinal(bArr2, 0);
            int i13 = i11 - i10;
            if (i13 > digestSize2) {
                System.arraycopy(bArr2, 0, bArr, i10, digestSize2);
                i10 += digestSize2;
            } else {
                System.arraycopy(bArr2, 0, bArr, i10, i13);
            }
            i12++;
        }
    }

    public Digest getDigest() {
        return this.digest;
    }

    @Override // org.bouncycastle.crypto.DerivationFunction
    public void init(DerivationParameters derivationParameters) {
        if (!(derivationParameters instanceof KDFParameters)) {
            C16412h0.m82600a("KDF parameters required for generator");
            return;
        }
        KDFParameters kDFParameters = (KDFParameters) derivationParameters;
        this.shared = kDFParameters.getSharedSecret();
        this.f88294iv = kDFParameters.getIV();
    }
}
