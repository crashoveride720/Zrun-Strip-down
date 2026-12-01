package org.bouncycastle.jce.spec;

import java.math.BigInteger;
import java.security.spec.KeySpec;

/* JADX INFO: loaded from: classes5.dex */
public class GOST3410PublicKeySpec implements KeySpec {

    /* JADX INFO: renamed from: a */
    private BigInteger f88324a;

    /* JADX INFO: renamed from: p */
    private BigInteger f88325p;

    /* JADX INFO: renamed from: q */
    private BigInteger f88326q;

    /* JADX INFO: renamed from: y */
    private BigInteger f88327y;

    public GOST3410PublicKeySpec(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4) {
        this.f88327y = bigInteger;
        this.f88325p = bigInteger2;
        this.f88326q = bigInteger3;
        this.f88324a = bigInteger4;
    }

    public BigInteger getA() {
        return this.f88324a;
    }

    public BigInteger getP() {
        return this.f88325p;
    }

    public BigInteger getQ() {
        return this.f88326q;
    }

    public BigInteger getY() {
        return this.f88327y;
    }
}
