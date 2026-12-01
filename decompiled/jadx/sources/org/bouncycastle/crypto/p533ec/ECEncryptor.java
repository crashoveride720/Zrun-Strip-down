package org.bouncycastle.crypto.p533ec;

import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.math.p539ec.ECPoint;

/* JADX INFO: loaded from: classes5.dex */
public interface ECEncryptor {
    ECPair encrypt(ECPoint eCPoint);

    void init(CipherParameters cipherParameters);
}
