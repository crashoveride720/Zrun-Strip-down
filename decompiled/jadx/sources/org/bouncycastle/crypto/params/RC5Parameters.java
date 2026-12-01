package org.bouncycastle.crypto.params;

import org.bouncycastle.crypto.CipherParameters;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes5.dex */
public class RC5Parameters implements CipherParameters {
    private byte[] key;
    private int rounds;

    public RC5Parameters(byte[] bArr, int i10) {
        if (bArr.length > 255) {
            C16412h0.m82600a("RC5 key length can be no greater than 255");
            throw null;
        }
        byte[] bArr2 = new byte[bArr.length];
        this.key = bArr2;
        this.rounds = i10;
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
    }

    public byte[] getKey() {
        return this.key;
    }

    public int getRounds() {
        return this.rounds;
    }
}
