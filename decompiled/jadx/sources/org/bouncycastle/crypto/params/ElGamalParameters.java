package org.bouncycastle.crypto.params;

import java.math.BigInteger;
import org.bouncycastle.crypto.CipherParameters;

/* JADX INFO: loaded from: classes5.dex */
public class ElGamalParameters implements CipherParameters {

    /* JADX INFO: renamed from: g */
    private BigInteger f88201g;

    /* JADX INFO: renamed from: l */
    private int f88202l;

    /* JADX INFO: renamed from: p */
    private BigInteger f88203p;

    public ElGamalParameters(BigInteger bigInteger, BigInteger bigInteger2, int i10) {
        this.f88201g = bigInteger2;
        this.f88203p = bigInteger;
        this.f88202l = i10;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof ElGamalParameters)) {
            return false;
        }
        ElGamalParameters elGamalParameters = (ElGamalParameters) obj;
        return elGamalParameters.getP().equals(this.f88203p) && elGamalParameters.getG().equals(this.f88201g) && elGamalParameters.getL() == this.f88202l;
    }

    public BigInteger getG() {
        return this.f88201g;
    }

    public int getL() {
        return this.f88202l;
    }

    public BigInteger getP() {
        return this.f88203p;
    }

    public int hashCode() {
        return (getP().hashCode() ^ getG().hashCode()) + this.f88202l;
    }

    public ElGamalParameters(BigInteger bigInteger, BigInteger bigInteger2) {
        this(bigInteger, bigInteger2, 0);
    }
}
