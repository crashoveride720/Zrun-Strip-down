package org.bouncycastle.crypto.agreement.jpake;

import java.math.BigInteger;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes5.dex */
public class JPAKEPrimeOrderGroup {

    /* JADX INFO: renamed from: g */
    private final BigInteger f87766g;

    /* JADX INFO: renamed from: p */
    private final BigInteger f87767p;

    /* JADX INFO: renamed from: q */
    private final BigInteger f87768q;

    public JPAKEPrimeOrderGroup(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, boolean z10) {
        JPAKEUtil.validateNotNull(bigInteger, "p");
        JPAKEUtil.validateNotNull(bigInteger2, "q");
        JPAKEUtil.validateNotNull(bigInteger3, "g");
        if (!z10) {
            BigInteger bigInteger4 = JPAKEUtil.ONE;
            if (!bigInteger.subtract(bigInteger4).mod(bigInteger2).equals(JPAKEUtil.ZERO)) {
                C16412h0.m82600a("p-1 must be evenly divisible by q");
                throw null;
            }
            if (bigInteger3.compareTo(BigInteger.valueOf(2L)) == -1 || bigInteger3.compareTo(bigInteger.subtract(bigInteger4)) == 1) {
                C16412h0.m82600a("g must be in [2, p-1]");
                throw null;
            }
            if (!bigInteger3.modPow(bigInteger2, bigInteger).equals(bigInteger4)) {
                C16412h0.m82600a("g^q mod p must equal 1");
                throw null;
            }
            if (!bigInteger.isProbablePrime(20)) {
                C16412h0.m82600a("p must be prime");
                throw null;
            }
            if (!bigInteger2.isProbablePrime(20)) {
                C16412h0.m82600a("q must be prime");
                throw null;
            }
        }
        this.f87767p = bigInteger;
        this.f87768q = bigInteger2;
        this.f87766g = bigInteger3;
    }

    public BigInteger getG() {
        return this.f87766g;
    }

    public BigInteger getP() {
        return this.f87767p;
    }

    public BigInteger getQ() {
        return this.f87768q;
    }

    public JPAKEPrimeOrderGroup(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
        this(bigInteger, bigInteger2, bigInteger3, false);
    }
}
