package org.bouncycastle.jce.spec;

import java.math.BigInteger;
import java.security.spec.AlgorithmParameterSpec;

/* JADX INFO: loaded from: classes5.dex */
public class ElGamalParameterSpec implements AlgorithmParameterSpec {

    /* JADX INFO: renamed from: g */
    private BigInteger f88313g;

    /* JADX INFO: renamed from: p */
    private BigInteger f88314p;

    public ElGamalParameterSpec(BigInteger bigInteger, BigInteger bigInteger2) {
        this.f88314p = bigInteger;
        this.f88313g = bigInteger2;
    }

    public BigInteger getG() {
        return this.f88313g;
    }

    public BigInteger getP() {
        return this.f88314p;
    }
}
