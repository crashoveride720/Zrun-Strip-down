package org.bouncycastle.crypto.prng.drbg;

import org.bouncycastle.math.p539ec.ECPoint;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes5.dex */
public class DualECPoints {
    private final int cofactor;

    /* JADX INFO: renamed from: p */
    private final ECPoint f88241p;

    /* JADX INFO: renamed from: q */
    private final ECPoint f88242q;
    private final int securityStrength;

    public DualECPoints(int i10, ECPoint eCPoint, ECPoint eCPoint2, int i11) {
        if (!eCPoint.getCurve().equals(eCPoint2.getCurve())) {
            C16412h0.m82600a("points need to be on the same curve");
            throw null;
        }
        this.securityStrength = i10;
        this.f88241p = eCPoint;
        this.f88242q = eCPoint2;
        this.cofactor = i11;
    }

    private static int log2(int i10) {
        int i11 = 0;
        while (true) {
            i10 >>= 1;
            if (i10 == 0) {
                return i11;
            }
            i11++;
        }
    }

    public int getCofactor() {
        return this.cofactor;
    }

    public int getMaxOutlen() {
        return ((this.f88241p.getCurve().getFieldSize() - (log2(this.cofactor) + 13)) / 8) * 8;
    }

    public ECPoint getP() {
        return this.f88241p;
    }

    public ECPoint getQ() {
        return this.f88242q;
    }

    public int getSecurityStrength() {
        return this.securityStrength;
    }

    public int getSeedLen() {
        return this.f88241p.getCurve().getFieldSize();
    }
}
