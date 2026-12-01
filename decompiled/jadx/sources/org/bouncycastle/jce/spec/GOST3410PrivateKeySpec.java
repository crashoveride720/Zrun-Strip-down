package org.bouncycastle.jce.spec;

import java.math.BigInteger;
import java.security.spec.KeySpec;

/* JADX INFO: loaded from: classes5.dex */
public class GOST3410PrivateKeySpec implements KeySpec {

    /* JADX INFO: renamed from: a */
    private BigInteger f88317a;

    /* JADX INFO: renamed from: p */
    private BigInteger f88318p;

    /* JADX INFO: renamed from: q */
    private BigInteger f88319q;

    /* JADX INFO: renamed from: x */
    private BigInteger f88320x;

    public GOST3410PrivateKeySpec(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4) {
        this.f88320x = bigInteger;
        this.f88318p = bigInteger2;
        this.f88319q = bigInteger3;
        this.f88317a = bigInteger4;
    }

    public BigInteger getA() {
        return this.f88317a;
    }

    public BigInteger getP() {
        return this.f88318p;
    }

    public BigInteger getQ() {
        return this.f88319q;
    }

    public BigInteger getX() {
        return this.f88320x;
    }
}
