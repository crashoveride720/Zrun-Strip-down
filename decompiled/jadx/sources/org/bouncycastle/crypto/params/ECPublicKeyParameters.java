package org.bouncycastle.crypto.params;

import org.bouncycastle.math.p539ec.ECPoint;

/* JADX INFO: loaded from: classes5.dex */
public class ECPublicKeyParameters extends ECKeyParameters {

    /* JADX INFO: renamed from: q */
    private final ECPoint f88200q;

    public ECPublicKeyParameters(ECPoint eCPoint, ECDomainParameters eCDomainParameters) {
        super(false, eCDomainParameters);
        this.f88200q = eCDomainParameters.validatePublicPoint(eCPoint);
    }

    public ECPoint getQ() {
        return this.f88200q;
    }
}
