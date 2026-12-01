package org.bouncycastle.pqc.math.linearalgebra;

import java.security.SecureRandom;
import org.bouncycastle.crypto.CryptoServicesRegistrar;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes5.dex */
public class GF2mField {
    private int degree;
    private int polynomial;

    public GF2mField(byte[] bArr) {
        this.degree = 0;
        if (bArr.length != 4) {
            C16412h0.m82600a("byte array is not an encoded finite field");
            throw null;
        }
        int iOS2IP = LittleEndianConversions.OS2IP(bArr);
        this.polynomial = iOS2IP;
        if (PolynomialRingGF2.isIrreducible(iOS2IP)) {
            this.degree = PolynomialRingGF2.degree(this.polynomial);
        } else {
            C16412h0.m82600a("byte array is not an encoded finite field");
            throw null;
        }
    }

    private static String polyToString(int i10) {
        if (i10 == 0) {
            return "0";
        }
        String str = ((byte) (i10 & 1)) == 1 ? "1" : "";
        int i11 = i10 >>> 1;
        int i12 = 1;
        while (i11 != 0) {
            if (((byte) (i11 & 1)) == 1) {
                str = str + "+x^" + i12;
            }
            i11 >>>= 1;
            i12++;
        }
        return str;
    }

    public int add(int i10, int i11) {
        return i10 ^ i11;
    }

    public String elementToStr(int i10) {
        String strConcat = "";
        for (int i11 = 0; i11 < this.degree; i11++) {
            strConcat = ((((byte) i10) & 1) == 0 ? "0" : "1").concat(strConcat);
            i10 >>>= 1;
        }
        return strConcat;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof GF2mField)) {
            GF2mField gF2mField = (GF2mField) obj;
            if (this.degree == gF2mField.degree && this.polynomial == gF2mField.polynomial) {
                return true;
            }
        }
        return false;
    }

    public int exp(int i10, int i11) {
        if (i11 == 0) {
            return 1;
        }
        if (i10 == 0) {
            return 0;
        }
        if (i10 == 1) {
            return 1;
        }
        if (i11 < 0) {
            i10 = inverse(i10);
            i11 = -i11;
        }
        int iMult = 1;
        while (i11 != 0) {
            if ((i11 & 1) == 1) {
                iMult = mult(iMult, i10);
            }
            i10 = mult(i10, i10);
            i11 >>>= 1;
        }
        return iMult;
    }

    public int getDegree() {
        return this.degree;
    }

    public byte[] getEncoded() {
        return LittleEndianConversions.I2OSP(this.polynomial);
    }

    public int getPolynomial() {
        return this.polynomial;
    }

    public int getRandomElement(SecureRandom secureRandom) {
        return RandUtils.nextInt(secureRandom, 1 << this.degree);
    }

    public int getRandomNonZeroElement(SecureRandom secureRandom) {
        int iNextInt = RandUtils.nextInt(secureRandom, 1 << this.degree);
        int i10 = 0;
        while (iNextInt == 0 && i10 < 1048576) {
            iNextInt = RandUtils.nextInt(secureRandom, 1 << this.degree);
            i10++;
        }
        if (i10 == 1048576) {
            return 1;
        }
        return iNextInt;
    }

    public int hashCode() {
        return this.polynomial;
    }

    public int inverse(int i10) {
        return exp(i10, (1 << this.degree) - 2);
    }

    public boolean isElementOfThisField(int i10) {
        int i11 = this.degree;
        if (i11 == 31) {
            return i10 >= 0;
        }
        return i10 >= 0 && i10 < (1 << i11);
    }

    public int mult(int i10, int i11) {
        return PolynomialRingGF2.modMultiply(i10, i11, this.polynomial);
    }

    public int sqRoot(int i10) {
        for (int i11 = 1; i11 < this.degree; i11++) {
            i10 = mult(i10, i10);
        }
        return i10;
    }

    public String toString() {
        return "Finite Field GF(2^" + this.degree + ") = GF(2)[X]/<" + polyToString(this.polynomial) + "> ";
    }

    public int getRandomNonZeroElement() {
        return getRandomNonZeroElement(CryptoServicesRegistrar.getSecureRandom());
    }

    public GF2mField(int i10, int i11) {
        this.degree = 0;
        if (i10 != PolynomialRingGF2.degree(i11)) {
            C16412h0.m82600a(" Error: the degree is not correct");
            throw null;
        }
        if (!PolynomialRingGF2.isIrreducible(i11)) {
            C16412h0.m82600a(" Error: given polynomial is reducible");
            throw null;
        }
        this.degree = i10;
        this.polynomial = i11;
    }

    public GF2mField(GF2mField gF2mField) {
        this.degree = 0;
        this.degree = gF2mField.degree;
        this.polynomial = gF2mField.polynomial;
    }

    public GF2mField(int i10) {
        this.degree = 0;
        if (i10 >= 32) {
            C16412h0.m82600a(" Error: the degree of field is too large ");
            throw null;
        }
        if (i10 < 1) {
            C16412h0.m82600a(" Error: the degree of field is non-positive ");
            throw null;
        }
        this.degree = i10;
        this.polynomial = PolynomialRingGF2.getIrreduciblePolynomial(i10);
    }
}
