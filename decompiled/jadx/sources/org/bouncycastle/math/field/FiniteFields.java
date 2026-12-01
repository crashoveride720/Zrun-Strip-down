package org.bouncycastle.math.field;

import java.math.BigInteger;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes5.dex */
public abstract class FiniteFields {
    static final FiniteField GF_2 = new PrimeField(BigInteger.valueOf(2));
    static final FiniteField GF_3 = new PrimeField(BigInteger.valueOf(3));

    public static PolynomialExtensionField getBinaryExtensionField(int[] iArr) {
        String str;
        if (iArr[0] == 0) {
            for (int i10 = 1; i10 < iArr.length; i10++) {
                if (iArr[i10] <= iArr[i10 - 1]) {
                    str = "Polynomial exponents must be monotonically increasing";
                }
            }
            return new GenericPolynomialExtensionField(GF_2, new GF2Polynomial(iArr));
        }
        str = "Irreducible polynomials in GF(2) must have constant term";
        C16412h0.m82600a(str);
        return null;
    }

    public static FiniteField getPrimeField(BigInteger bigInteger) {
        int iBitLength = bigInteger.bitLength();
        if (bigInteger.signum() <= 0 || iBitLength < 2) {
            C16412h0.m82600a("'characteristic' must be >= 2");
            return null;
        }
        if (iBitLength < 3) {
            int iIntValue = bigInteger.intValue();
            if (iIntValue == 2) {
                return GF_2;
            }
            if (iIntValue == 3) {
                return GF_3;
            }
        }
        return new PrimeField(bigInteger);
    }
}
