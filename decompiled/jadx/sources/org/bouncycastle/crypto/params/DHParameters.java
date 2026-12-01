package org.bouncycastle.crypto.params;

import java.math.BigInteger;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.util.Properties;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes5.dex */
public class DHParameters implements CipherParameters {
    private static final int DEFAULT_MINIMUM_LENGTH = 160;

    /* JADX INFO: renamed from: g */
    private BigInteger f88181g;

    /* JADX INFO: renamed from: j */
    private BigInteger f88182j;

    /* JADX INFO: renamed from: l */
    private int f88183l;

    /* JADX INFO: renamed from: m */
    private int f88184m;

    /* JADX INFO: renamed from: p */
    private BigInteger f88185p;

    /* JADX INFO: renamed from: q */
    private BigInteger f88186q;
    private DHValidationParameters validation;

    public DHParameters(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, int i10, int i11, BigInteger bigInteger4, DHValidationParameters dHValidationParameters) {
        if (i11 != 0) {
            if (i11 > bigInteger.bitLength()) {
                C16412h0.m82600a("when l value specified, it must satisfy 2^(l-1) <= p");
                throw null;
            }
            if (i11 < i10) {
                C16412h0.m82600a("when l value specified, it may not be less than m value");
                throw null;
            }
        }
        if (i10 > bigInteger.bitLength() && !Properties.isOverrideSet("org.bouncycastle.dh.allow_unsafe_p_value")) {
            C16412h0.m82600a("unsafe p value so small specific l required");
            throw null;
        }
        this.f88181g = bigInteger2;
        this.f88185p = bigInteger;
        this.f88186q = bigInteger3;
        this.f88184m = i10;
        this.f88183l = i11;
        this.f88182j = bigInteger4;
        this.validation = dHValidationParameters;
    }

    private static int getDefaultMParam(int i10) {
        if (i10 != 0 && i10 < 160) {
            return i10;
        }
        return 160;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof DHParameters)) {
            return false;
        }
        DHParameters dHParameters = (DHParameters) obj;
        if (getQ() != null) {
            if (!getQ().equals(dHParameters.getQ())) {
                return false;
            }
        } else if (dHParameters.getQ() != null) {
            return false;
        }
        return dHParameters.getP().equals(this.f88185p) && dHParameters.getG().equals(this.f88181g);
    }

    public BigInteger getG() {
        return this.f88181g;
    }

    public BigInteger getJ() {
        return this.f88182j;
    }

    public int getL() {
        return this.f88183l;
    }

    public int getM() {
        return this.f88184m;
    }

    public BigInteger getP() {
        return this.f88185p;
    }

    public BigInteger getQ() {
        return this.f88186q;
    }

    public DHValidationParameters getValidationParameters() {
        return this.validation;
    }

    public int hashCode() {
        return (getP().hashCode() ^ getG().hashCode()) ^ (getQ() != null ? getQ().hashCode() : 0);
    }

    public DHParameters(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
        this(bigInteger, bigInteger2, bigInteger3, 0);
    }

    public DHParameters(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, int i10) {
        this(bigInteger, bigInteger2, bigInteger3, getDefaultMParam(i10), i10, null, null);
    }

    public DHParameters(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, int i10, int i11) {
        this(bigInteger, bigInteger2, bigInteger3, i10, i11, null, null);
    }

    public DHParameters(BigInteger bigInteger, BigInteger bigInteger2) {
        this(bigInteger, bigInteger2, null, 0);
    }

    public DHParameters(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4, DHValidationParameters dHValidationParameters) {
        this(bigInteger, bigInteger2, bigInteger3, 160, 0, bigInteger4, dHValidationParameters);
    }
}
