package org.bouncycastle.crypto.params;

import org.bouncycastle.crypto.CipherParameters;

/* JADX INFO: loaded from: classes5.dex */
public class ParametersWithID implements CipherParameters {

    /* JADX INFO: renamed from: id */
    private byte[] f88224id;
    private CipherParameters parameters;

    public ParametersWithID(CipherParameters cipherParameters, byte[] bArr) {
        this.parameters = cipherParameters;
        this.f88224id = bArr;
    }

    public byte[] getID() {
        return this.f88224id;
    }

    public CipherParameters getParameters() {
        return this.parameters;
    }
}
