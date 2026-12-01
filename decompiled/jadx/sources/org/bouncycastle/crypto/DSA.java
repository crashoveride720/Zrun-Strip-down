package org.bouncycastle.crypto;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes5.dex */
public interface DSA {
    BigInteger[] generateSignature(byte[] bArr);

    void init(boolean z10, CipherParameters cipherParameters);

    boolean verifySignature(byte[] bArr, BigInteger bigInteger, BigInteger bigInteger2);
}
