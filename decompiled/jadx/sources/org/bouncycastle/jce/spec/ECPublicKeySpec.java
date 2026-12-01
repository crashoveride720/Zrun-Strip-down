package org.bouncycastle.jce.spec;

import org.bouncycastle.math.p539ec.ECPoint;

/* JADX INFO: loaded from: classes5.dex */
public class ECPublicKeySpec extends ECKeySpec {

    /* JADX INFO: renamed from: q */
    private ECPoint f88312q;

    public ECPublicKeySpec(ECPoint eCPoint, ECParameterSpec eCParameterSpec) {
        super(eCParameterSpec);
        if (eCPoint.getCurve() != null) {
            this.f88312q = eCPoint.normalize();
        } else {
            this.f88312q = eCPoint;
        }
    }

    public ECPoint getQ() {
        return this.f88312q;
    }
}
