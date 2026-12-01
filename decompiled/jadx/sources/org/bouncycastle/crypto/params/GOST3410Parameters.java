package org.bouncycastle.crypto.params;

import java.math.BigInteger;
import org.bouncycastle.crypto.CipherParameters;

/* JADX INFO: loaded from: classes5.dex */
public class GOST3410Parameters implements CipherParameters {

    /* JADX INFO: renamed from: a */
    private BigInteger f88206a;

    /* JADX INFO: renamed from: p */
    private BigInteger f88207p;

    /* JADX INFO: renamed from: q */
    private BigInteger f88208q;
    private GOST3410ValidationParameters validation;

    public GOST3410Parameters(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, GOST3410ValidationParameters gOST3410ValidationParameters) {
        this.f88206a = bigInteger3;
        this.f88207p = bigInteger;
        this.f88208q = bigInteger2;
        this.validation = gOST3410ValidationParameters;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof GOST3410Parameters)) {
            return false;
        }
        GOST3410Parameters gOST3410Parameters = (GOST3410Parameters) obj;
        return gOST3410Parameters.getP().equals(this.f88207p) && gOST3410Parameters.getQ().equals(this.f88208q) && gOST3410Parameters.getA().equals(this.f88206a);
    }

    public BigInteger getA() {
        return this.f88206a;
    }

    public BigInteger getP() {
        return this.f88207p;
    }

    public BigInteger getQ() {
        return this.f88208q;
    }

    public GOST3410ValidationParameters getValidationParameters() {
        return this.validation;
    }

    public int hashCode() {
        return (this.f88207p.hashCode() ^ this.f88208q.hashCode()) ^ this.f88206a.hashCode();
    }

    public GOST3410Parameters(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
        this.f88207p = bigInteger;
        this.f88208q = bigInteger2;
        this.f88206a = bigInteger3;
    }
}
