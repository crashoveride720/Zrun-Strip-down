package org.bouncycastle.crypto.agreement.kdf;

import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.DerivationParameters;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.DigestDerivationFunction;
import org.bouncycastle.crypto.macs.C17176b;
import org.bouncycastle.util.Arrays;
import org.bouncycastle.util.Pack;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes5.dex */
public class GSKKFDGenerator implements DigestDerivationFunction {
    private byte[] buf;
    private int counter;
    private final Digest digest;

    /* JADX INFO: renamed from: r */
    private byte[] f87774r;

    /* JADX INFO: renamed from: z */
    private byte[] f87775z;

    public GSKKFDGenerator(Digest digest) {
        this.digest = digest;
        this.buf = new byte[digest.getDigestSize()];
    }

    @Override // org.bouncycastle.crypto.DerivationFunction
    public int generateBytes(byte[] bArr, int i10, int i11) throws DataLengthException, IllegalArgumentException {
        if (i10 + i11 > bArr.length) {
            C17176b.m84767a("output buffer too small");
            return 0;
        }
        Digest digest = this.digest;
        byte[] bArr2 = this.f87775z;
        digest.update(bArr2, 0, bArr2.length);
        int i12 = this.counter;
        this.counter = i12 + 1;
        byte[] bArrIntToBigEndian = Pack.intToBigEndian(i12);
        this.digest.update(bArrIntToBigEndian, 0, bArrIntToBigEndian.length);
        byte[] bArr3 = this.f87774r;
        if (bArr3 != null) {
            this.digest.update(bArr3, 0, bArr3.length);
        }
        this.digest.doFinal(this.buf, 0);
        System.arraycopy(this.buf, 0, bArr, i10, i11);
        Arrays.clear(this.buf);
        return i11;
    }

    @Override // org.bouncycastle.crypto.DigestDerivationFunction
    public Digest getDigest() {
        return this.digest;
    }

    @Override // org.bouncycastle.crypto.DerivationFunction
    public void init(DerivationParameters derivationParameters) {
        if (!(derivationParameters instanceof GSKKDFParameters)) {
            C16412h0.m82600a("unkown parameters type");
            return;
        }
        GSKKDFParameters gSKKDFParameters = (GSKKDFParameters) derivationParameters;
        this.f87775z = gSKKDFParameters.getZ();
        this.counter = gSKKDFParameters.getStartCounter();
        this.f87774r = gSKKDFParameters.getNonce();
    }
}
