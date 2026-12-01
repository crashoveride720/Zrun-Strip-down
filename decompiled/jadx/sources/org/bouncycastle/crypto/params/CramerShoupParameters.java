package org.bouncycastle.crypto.params;

import java.math.BigInteger;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.util.Memoable;

/* JADX INFO: loaded from: classes5.dex */
public class CramerShoupParameters implements CipherParameters {

    /* JADX INFO: renamed from: H */
    private Digest f88168H;

    /* JADX INFO: renamed from: g1 */
    private BigInteger f88169g1;

    /* JADX INFO: renamed from: g2 */
    private BigInteger f88170g2;

    /* JADX INFO: renamed from: p */
    private BigInteger f88171p;

    public CramerShoupParameters(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, Digest digest) {
        this.f88171p = bigInteger;
        this.f88169g1 = bigInteger2;
        this.f88170g2 = bigInteger3;
        Digest digest2 = (Digest) ((Memoable) digest).copy();
        this.f88168H = digest2;
        digest2.reset();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof CramerShoupParameters)) {
            return false;
        }
        CramerShoupParameters cramerShoupParameters = (CramerShoupParameters) obj;
        return cramerShoupParameters.getP().equals(this.f88171p) && cramerShoupParameters.getG1().equals(this.f88169g1) && cramerShoupParameters.getG2().equals(this.f88170g2);
    }

    public BigInteger getG1() {
        return this.f88169g1;
    }

    public BigInteger getG2() {
        return this.f88170g2;
    }

    public Digest getH() {
        return (Digest) ((Memoable) this.f88168H).copy();
    }

    public BigInteger getP() {
        return this.f88171p;
    }

    public int hashCode() {
        return (getP().hashCode() ^ getG1().hashCode()) ^ getG2().hashCode();
    }
}
