package org.bouncycastle.crypto.params;

import com.baidu.navisdk.comapi.mapcontrol.BNMapObserver;
import com.baidu.p057b.C3582i;
import java.math.BigInteger;
import org.bouncycastle.asn1.p532x9.X9ECParameters;
import org.bouncycastle.math.p539ec.ECAlgorithms;
import org.bouncycastle.math.p539ec.ECConstants;
import org.bouncycastle.math.p539ec.ECCurve;
import org.bouncycastle.math.p539ec.ECPoint;
import org.bouncycastle.util.Arrays;
import org.bouncycastle.util.BigIntegers;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes5.dex */
public class ECDomainParameters implements ECConstants {

    /* JADX INFO: renamed from: G */
    private final ECPoint f88196G;
    private final ECCurve curve;

    /* JADX INFO: renamed from: h */
    private final BigInteger f88197h;
    private BigInteger hInv;

    /* JADX INFO: renamed from: n */
    private final BigInteger f88198n;
    private final byte[] seed;

    public ECDomainParameters(ECCurve eCCurve, ECPoint eCPoint, BigInteger bigInteger, BigInteger bigInteger2, byte[] bArr) {
        this.hInv = null;
        if (eCCurve == null) {
            C3582i.m15514a("curve");
            throw null;
        }
        if (bigInteger == null) {
            C3582i.m15514a("n");
            throw null;
        }
        this.curve = eCCurve;
        this.f88196G = validatePublicPoint(eCCurve, eCPoint);
        this.f88198n = bigInteger;
        this.f88197h = bigInteger2;
        this.seed = Arrays.clone(bArr);
    }

    public static ECPoint validatePublicPoint(ECCurve eCCurve, ECPoint eCPoint) {
        String str;
        if (eCPoint == null) {
            C3582i.m15514a("Point cannot be null");
            return null;
        }
        ECPoint eCPointNormalize = ECAlgorithms.importPoint(eCCurve, eCPoint).normalize();
        if (eCPointNormalize.isInfinity()) {
            str = "Point at infinity";
        } else {
            if (eCPointNormalize.isValid()) {
                return eCPointNormalize;
            }
            str = "Point not on curve";
        }
        C16412h0.m82600a(str);
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ECDomainParameters)) {
            return false;
        }
        ECDomainParameters eCDomainParameters = (ECDomainParameters) obj;
        return this.curve.equals(eCDomainParameters.curve) && this.f88196G.equals(eCDomainParameters.f88196G) && this.f88198n.equals(eCDomainParameters.f88198n);
    }

    public ECCurve getCurve() {
        return this.curve;
    }

    public ECPoint getG() {
        return this.f88196G;
    }

    public BigInteger getH() {
        return this.f88197h;
    }

    public synchronized BigInteger getHInv() {
        try {
            if (this.hInv == null) {
                this.hInv = BigIntegers.modOddInverseVar(this.f88198n, this.f88197h);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.hInv;
    }

    public BigInteger getN() {
        return this.f88198n;
    }

    public byte[] getSeed() {
        return Arrays.clone(this.seed);
    }

    public int hashCode() {
        return ((((this.curve.hashCode() ^ 1028) * BNMapObserver.EventMapView.EVENT_MAP_ANIMATION_FINISHED) ^ this.f88196G.hashCode()) * BNMapObserver.EventMapView.EVENT_MAP_ANIMATION_FINISHED) ^ this.f88198n.hashCode();
    }

    public BigInteger validatePrivateScalar(BigInteger bigInteger) {
        if (bigInteger == null) {
            C3582i.m15514a("Scalar cannot be null");
            return null;
        }
        if (bigInteger.compareTo(ECConstants.ONE) >= 0 && bigInteger.compareTo(getN()) < 0) {
            return bigInteger;
        }
        C16412h0.m82600a("Scalar is not in the interval [1, n - 1]");
        return null;
    }

    public ECPoint validatePublicPoint(ECPoint eCPoint) {
        return validatePublicPoint(getCurve(), eCPoint);
    }

    public ECDomainParameters(ECCurve eCCurve, ECPoint eCPoint, BigInteger bigInteger) {
        this(eCCurve, eCPoint, bigInteger, ECConstants.ONE, null);
    }

    public ECDomainParameters(ECCurve eCCurve, ECPoint eCPoint, BigInteger bigInteger, BigInteger bigInteger2) {
        this(eCCurve, eCPoint, bigInteger, bigInteger2, null);
    }

    public ECDomainParameters(X9ECParameters x9ECParameters) {
        this(x9ECParameters.getCurve(), x9ECParameters.getG(), x9ECParameters.getN(), x9ECParameters.getH(), x9ECParameters.getSeed());
    }
}
