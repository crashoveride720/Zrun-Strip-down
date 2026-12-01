package org.bouncycastle.crypto.params;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes5.dex */
public class SRP6GroupParameters {

    /* JADX INFO: renamed from: N */
    private BigInteger f88231N;

    /* JADX INFO: renamed from: g */
    private BigInteger f88232g;

    public SRP6GroupParameters(BigInteger bigInteger, BigInteger bigInteger2) {
        this.f88231N = bigInteger;
        this.f88232g = bigInteger2;
    }

    public BigInteger getG() {
        return this.f88232g;
    }

    public BigInteger getN() {
        return this.f88231N;
    }
}
