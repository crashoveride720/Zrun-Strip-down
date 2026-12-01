package org.bouncycastle.crypto.params;

import java.math.BigInteger;
import org.bouncycastle.crypto.CipherParameters;

/* JADX INFO: loaded from: classes5.dex */
public class DSAParameters implements CipherParameters {

    /* JADX INFO: renamed from: g */
    private BigInteger f88191g;

    /* JADX INFO: renamed from: p */
    private BigInteger f88192p;

    /* JADX INFO: renamed from: q */
    private BigInteger f88193q;
    private DSAValidationParameters validation;

    public DSAParameters(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, DSAValidationParameters dSAValidationParameters) {
        this.f88191g = bigInteger3;
        this.f88192p = bigInteger;
        this.f88193q = bigInteger2;
        this.validation = dSAValidationParameters;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof DSAParameters)) {
            return false;
        }
        DSAParameters dSAParameters = (DSAParameters) obj;
        return dSAParameters.getP().equals(this.f88192p) && dSAParameters.getQ().equals(this.f88193q) && dSAParameters.getG().equals(this.f88191g);
    }

    public BigInteger getG() {
        return this.f88191g;
    }

    public BigInteger getP() {
        return this.f88192p;
    }

    public BigInteger getQ() {
        return this.f88193q;
    }

    public DSAValidationParameters getValidationParameters() {
        return this.validation;
    }

    public int hashCode() {
        return (getP().hashCode() ^ getQ().hashCode()) ^ getG().hashCode();
    }

    public DSAParameters(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
        this.f88191g = bigInteger3;
        this.f88192p = bigInteger;
        this.f88193q = bigInteger2;
    }
}
