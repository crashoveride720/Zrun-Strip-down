package org.bouncycastle.crypto.params;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes5.dex */
public class CramerShoupPrivateKeyParameters extends CramerShoupKeyParameters {

    /* JADX INFO: renamed from: pk */
    private CramerShoupPublicKeyParameters f88172pk;

    /* JADX INFO: renamed from: x1 */
    private BigInteger f88173x1;

    /* JADX INFO: renamed from: x2 */
    private BigInteger f88174x2;

    /* JADX INFO: renamed from: y1 */
    private BigInteger f88175y1;

    /* JADX INFO: renamed from: y2 */
    private BigInteger f88176y2;

    /* JADX INFO: renamed from: z */
    private BigInteger f88177z;

    public CramerShoupPrivateKeyParameters(CramerShoupParameters cramerShoupParameters, BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4, BigInteger bigInteger5) {
        super(true, cramerShoupParameters);
        this.f88173x1 = bigInteger;
        this.f88174x2 = bigInteger2;
        this.f88175y1 = bigInteger3;
        this.f88176y2 = bigInteger4;
        this.f88177z = bigInteger5;
    }

    @Override // org.bouncycastle.crypto.params.CramerShoupKeyParameters
    public boolean equals(Object obj) {
        if (!(obj instanceof CramerShoupPrivateKeyParameters)) {
            return false;
        }
        CramerShoupPrivateKeyParameters cramerShoupPrivateKeyParameters = (CramerShoupPrivateKeyParameters) obj;
        return cramerShoupPrivateKeyParameters.getX1().equals(this.f88173x1) && cramerShoupPrivateKeyParameters.getX2().equals(this.f88174x2) && cramerShoupPrivateKeyParameters.getY1().equals(this.f88175y1) && cramerShoupPrivateKeyParameters.getY2().equals(this.f88176y2) && cramerShoupPrivateKeyParameters.getZ().equals(this.f88177z) && super.equals(obj);
    }

    public CramerShoupPublicKeyParameters getPk() {
        return this.f88172pk;
    }

    public BigInteger getX1() {
        return this.f88173x1;
    }

    public BigInteger getX2() {
        return this.f88174x2;
    }

    public BigInteger getY1() {
        return this.f88175y1;
    }

    public BigInteger getY2() {
        return this.f88176y2;
    }

    public BigInteger getZ() {
        return this.f88177z;
    }

    @Override // org.bouncycastle.crypto.params.CramerShoupKeyParameters
    public int hashCode() {
        return ((((this.f88173x1.hashCode() ^ this.f88174x2.hashCode()) ^ this.f88175y1.hashCode()) ^ this.f88176y2.hashCode()) ^ this.f88177z.hashCode()) ^ super.hashCode();
    }

    public void setPk(CramerShoupPublicKeyParameters cramerShoupPublicKeyParameters) {
        this.f88172pk = cramerShoupPublicKeyParameters;
    }
}
