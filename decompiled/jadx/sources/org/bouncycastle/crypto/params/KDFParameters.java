package org.bouncycastle.crypto.params;

import org.bouncycastle.crypto.DerivationParameters;

/* JADX INFO: loaded from: classes5.dex */
public class KDFParameters implements DerivationParameters {

    /* JADX INFO: renamed from: iv */
    byte[] f88221iv;
    byte[] shared;

    public KDFParameters(byte[] bArr, byte[] bArr2) {
        this.shared = bArr;
        this.f88221iv = bArr2;
    }

    public byte[] getIV() {
        return this.f88221iv;
    }

    public byte[] getSharedSecret() {
        return this.shared;
    }
}
