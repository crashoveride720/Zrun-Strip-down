package org.bouncycastle.pqc.jcajce.spec;

import java.security.spec.AlgorithmParameterSpec;
import org.bouncycastle.pqc.math.linearalgebra.PolynomialRingGF2;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes5.dex */
public class McElieceCCA2KeyGenParameterSpec implements AlgorithmParameterSpec {
    public static final int DEFAULT_M = 11;
    public static final int DEFAULT_T = 50;
    public static final String SHA1 = "SHA-1";
    public static final String SHA224 = "SHA-224";
    public static final String SHA256 = "SHA-256";
    public static final String SHA384 = "SHA-384";
    public static final String SHA512 = "SHA-512";
    private final String digest;
    private int fieldPoly;

    /* JADX INFO: renamed from: m */
    private final int f88582m;

    /* JADX INFO: renamed from: n */
    private final int f88583n;

    /* JADX INFO: renamed from: t */
    private final int f88584t;

    public McElieceCCA2KeyGenParameterSpec(int i10, int i11, int i12, String str) {
        this.f88582m = i10;
        if (i10 < 1) {
            C16412h0.m82600a("m must be positive");
            throw null;
        }
        if (i10 > 32) {
            C16412h0.m82600a(" m is too large");
            throw null;
        }
        int i13 = 1 << i10;
        this.f88583n = i13;
        this.f88584t = i11;
        if (i11 < 0) {
            C16412h0.m82600a("t must be positive");
            throw null;
        }
        if (i11 > i13) {
            C16412h0.m82600a("t must be less than n = 2^m");
            throw null;
        }
        if (PolynomialRingGF2.degree(i12) != i10 || !PolynomialRingGF2.isIrreducible(i12)) {
            C16412h0.m82600a("polynomial is not a field polynomial for GF(2^m)");
            throw null;
        }
        this.fieldPoly = i12;
        this.digest = str;
    }

    public String getDigest() {
        return this.digest;
    }

    public int getFieldPoly() {
        return this.fieldPoly;
    }

    public int getM() {
        return this.f88582m;
    }

    public int getN() {
        return this.f88583n;
    }

    public int getT() {
        return this.f88584t;
    }

    public McElieceCCA2KeyGenParameterSpec(int i10) {
        this(i10, "SHA-256");
    }

    public McElieceCCA2KeyGenParameterSpec(int i10, int i11) {
        this(i10, i11, "SHA-256");
    }

    public McElieceCCA2KeyGenParameterSpec(int i10, int i11, int i12) {
        this(i10, i11, i12, "SHA-256");
    }

    public McElieceCCA2KeyGenParameterSpec() {
        this(11, 50, "SHA-256");
    }

    public McElieceCCA2KeyGenParameterSpec(int i10, int i11, String str) {
        if (i10 < 1) {
            C16412h0.m82600a("m must be positive");
            throw null;
        }
        if (i10 > 32) {
            C16412h0.m82600a("m is too large");
            throw null;
        }
        this.f88582m = i10;
        int i12 = 1 << i10;
        this.f88583n = i12;
        if (i11 < 0) {
            C16412h0.m82600a("t must be positive");
            throw null;
        }
        if (i11 > i12) {
            C16412h0.m82600a("t must be less than n = 2^m");
            throw null;
        }
        this.f88584t = i11;
        this.fieldPoly = PolynomialRingGF2.getIrreduciblePolynomial(i10);
        this.digest = str;
    }

    public McElieceCCA2KeyGenParameterSpec(int i10, String str) {
        int i11 = 1;
        if (i10 < 1) {
            C16412h0.m82600a("key size must be positive");
            throw null;
        }
        int i12 = 0;
        while (i11 < i10) {
            i11 <<= 1;
            i12++;
        }
        this.f88584t = (i11 >>> 1) / i12;
        this.f88582m = i12;
        this.f88583n = i11;
        this.fieldPoly = PolynomialRingGF2.getIrreduciblePolynomial(i12);
        this.digest = str;
    }
}
