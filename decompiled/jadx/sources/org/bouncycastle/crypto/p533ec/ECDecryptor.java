package org.bouncycastle.crypto.p533ec;

import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.math.p539ec.ECPoint;

/* JADX INFO: loaded from: classes5.dex */
public interface ECDecryptor {
    ECPoint decrypt(ECPair eCPair);

    void init(CipherParameters cipherParameters);
}
