package org.bouncycastle.crypto.params;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes5.dex */
public class CramerShoupPublicKeyParameters extends CramerShoupKeyParameters {

    /* JADX INFO: renamed from: c */
    private BigInteger f88178c;

    /* JADX INFO: renamed from: d */
    private BigInteger f88179d;

    /* JADX INFO: renamed from: h */
    private BigInteger f88180h;

    public CramerShoupPublicKeyParameters(CramerShoupParameters cramerShoupParameters, BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
        super(false, cramerShoupParameters);
        this.f88178c = bigInteger;
        this.f88179d = bigInteger2;
        this.f88180h = bigInteger3;
    }

    @Override // org.bouncycastle.crypto.params.CramerShoupKeyParameters
    public boolean equals(Object obj) {
        if (!(obj instanceof CramerShoupPublicKeyParameters)) {
            return false;
        }
        CramerShoupPublicKeyParameters cramerShoupPublicKeyParameters = (CramerShoupPublicKeyParameters) obj;
        return cramerShoupPublicKeyParameters.getC().equals(this.f88178c) && cramerShoupPublicKeyParameters.getD().equals(this.f88179d) && cramerShoupPublicKeyParameters.getH().equals(this.f88180h) && super.equals(obj);
    }

    public BigInteger getC() {
        return this.f88178c;
    }

    public BigInteger getD() {
        return this.f88179d;
    }

    public BigInteger getH() {
        return this.f88180h;
    }

    @Override // org.bouncycastle.crypto.params.CramerShoupKeyParameters
    public int hashCode() {
        return ((this.f88178c.hashCode() ^ this.f88179d.hashCode()) ^ this.f88180h.hashCode()) ^ super.hashCode();
    }
}
