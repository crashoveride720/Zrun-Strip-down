package org.bouncycastle.jce.spec;

import java.math.BigInteger;
import java.security.spec.AlgorithmParameterSpec;
import org.bouncycastle.math.p539ec.ECCurve;
import org.bouncycastle.math.p539ec.ECPoint;

/* JADX INFO: loaded from: classes5.dex */
public class ECParameterSpec implements AlgorithmParameterSpec {

    /* JADX INFO: renamed from: G */
    private ECPoint f88308G;
    private ECCurve curve;

    /* JADX INFO: renamed from: h */
    private BigInteger f88309h;

    /* JADX INFO: renamed from: n */
    private BigInteger f88310n;
    private byte[] seed;

    public ECParameterSpec(ECCurve eCCurve, ECPoint eCPoint, BigInteger bigInteger) {
        this.curve = eCCurve;
        this.f88308G = eCPoint.normalize();
        this.f88310n = bigInteger;
        this.f88309h = BigInteger.valueOf(1L);
        this.seed = null;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof ECParameterSpec)) {
            return false;
        }
        ECParameterSpec eCParameterSpec = (ECParameterSpec) obj;
        return getCurve().equals(eCParameterSpec.getCurve()) && getG().equals(eCParameterSpec.getG());
    }

    public ECCurve getCurve() {
        return this.curve;
    }

    public ECPoint getG() {
        return this.f88308G;
    }

    public BigInteger getH() {
        return this.f88309h;
    }

    public BigInteger getN() {
        return this.f88310n;
    }

    public byte[] getSeed() {
        return this.seed;
    }

    public int hashCode() {
        return getCurve().hashCode() ^ getG().hashCode();
    }

    public ECParameterSpec(ECCurve eCCurve, ECPoint eCPoint, BigInteger bigInteger, BigInteger bigInteger2) {
        this.curve = eCCurve;
        this.f88308G = eCPoint.normalize();
        this.f88310n = bigInteger;
        this.f88309h = bigInteger2;
        this.seed = null;
    }

    public ECParameterSpec(ECCurve eCCurve, ECPoint eCPoint, BigInteger bigInteger, BigInteger bigInteger2, byte[] bArr) {
        this.curve = eCCurve;
        this.f88308G = eCPoint.normalize();
        this.f88310n = bigInteger;
        this.f88309h = bigInteger2;
        this.seed = bArr;
    }
}
