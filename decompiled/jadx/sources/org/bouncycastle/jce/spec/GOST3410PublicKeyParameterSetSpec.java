package org.bouncycastle.jce.spec;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes5.dex */
public class GOST3410PublicKeyParameterSetSpec {

    /* JADX INFO: renamed from: a */
    private BigInteger f88321a;

    /* JADX INFO: renamed from: p */
    private BigInteger f88322p;

    /* JADX INFO: renamed from: q */
    private BigInteger f88323q;

    public GOST3410PublicKeyParameterSetSpec(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
        this.f88322p = bigInteger;
        this.f88323q = bigInteger2;
        this.f88321a = bigInteger3;
    }

    public boolean equals(Object obj) {
        if (obj instanceof GOST3410PublicKeyParameterSetSpec) {
            GOST3410PublicKeyParameterSetSpec gOST3410PublicKeyParameterSetSpec = (GOST3410PublicKeyParameterSetSpec) obj;
            if (this.f88321a.equals(gOST3410PublicKeyParameterSetSpec.f88321a) && this.f88322p.equals(gOST3410PublicKeyParameterSetSpec.f88322p) && this.f88323q.equals(gOST3410PublicKeyParameterSetSpec.f88323q)) {
                return true;
            }
        }
        return false;
    }

    public BigInteger getA() {
        return this.f88321a;
    }

    public BigInteger getP() {
        return this.f88322p;
    }

    public BigInteger getQ() {
        return this.f88323q;
    }

    public int hashCode() {
        return (this.f88321a.hashCode() ^ this.f88322p.hashCode()) ^ this.f88323q.hashCode();
    }
}
