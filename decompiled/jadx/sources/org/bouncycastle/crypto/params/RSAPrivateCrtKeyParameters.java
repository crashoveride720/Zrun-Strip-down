package org.bouncycastle.crypto.params;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes5.dex */
public class RSAPrivateCrtKeyParameters extends RSAKeyParameters {

    /* JADX INFO: renamed from: dP */
    private BigInteger f88226dP;

    /* JADX INFO: renamed from: dQ */
    private BigInteger f88227dQ;

    /* JADX INFO: renamed from: e */
    private BigInteger f88228e;

    /* JADX INFO: renamed from: p */
    private BigInteger f88229p;

    /* JADX INFO: renamed from: q */
    private BigInteger f88230q;
    private BigInteger qInv;

    public RSAPrivateCrtKeyParameters(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4, BigInteger bigInteger5, BigInteger bigInteger6, BigInteger bigInteger7, BigInteger bigInteger8) {
        super(true, bigInteger, bigInteger3);
        this.f88228e = bigInteger2;
        this.f88229p = bigInteger4;
        this.f88230q = bigInteger5;
        this.f88226dP = bigInteger6;
        this.f88227dQ = bigInteger7;
        this.qInv = bigInteger8;
    }

    public BigInteger getDP() {
        return this.f88226dP;
    }

    public BigInteger getDQ() {
        return this.f88227dQ;
    }

    public BigInteger getP() {
        return this.f88229p;
    }

    public BigInteger getPublicExponent() {
        return this.f88228e;
    }

    public BigInteger getQ() {
        return this.f88230q;
    }

    public BigInteger getQInv() {
        return this.qInv;
    }
}
