package org.bouncycastle.crypto.agreement.kdf;

import org.bouncycastle.crypto.DerivationParameters;

/* JADX INFO: loaded from: classes5.dex */
public class GSKKDFParameters implements DerivationParameters {
    private final byte[] nonce;
    private final int startCounter;

    /* JADX INFO: renamed from: z */
    private final byte[] f87773z;

    public GSKKDFParameters(byte[] bArr, int i10, byte[] bArr2) {
        this.f87773z = bArr;
        this.startCounter = i10;
        this.nonce = bArr2;
    }

    public byte[] getNonce() {
        return this.nonce;
    }

    public int getStartCounter() {
        return this.startCounter;
    }

    public byte[] getZ() {
        return this.f87773z;
    }

    public GSKKDFParameters(byte[] bArr, int i10) {
        this(bArr, i10, null);
    }
}
