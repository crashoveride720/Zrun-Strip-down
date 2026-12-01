package org.bouncycastle.pqc.crypto.mceliece;

import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.pqc.math.linearalgebra.PolynomialRingGF2;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes5.dex */
public class McElieceParameters implements CipherParameters {
    public static final int DEFAULT_M = 11;
    public static final int DEFAULT_T = 50;
    private Digest digest;
    private int fieldPoly;

    /* JADX INFO: renamed from: m */
    private int f88543m;

    /* JADX INFO: renamed from: n */
    private int f88544n;

    /* JADX INFO: renamed from: t */
    private int f88545t;

    public McElieceParameters(int i10, int i11, int i12, Digest digest) {
        this.f88543m = i10;
        if (i10 < 1) {
            C16412h0.m82600a("m must be positive");
            throw null;
        }
        if (i10 > 32) {
            C16412h0.m82600a(" m is too large");
            throw null;
        }
        int i13 = 1 << i10;
        this.f88544n = i13;
        this.f88545t = i11;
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
        this.digest = digest;
    }

    public int getFieldPoly() {
        return this.fieldPoly;
    }

    public int getM() {
        return this.f88543m;
    }

    public int getN() {
        return this.f88544n;
    }

    public int getT() {
        return this.f88545t;
    }

    public McElieceParameters(int i10) {
        this(i10, (Digest) null);
    }

    public McElieceParameters(int i10, int i11) {
        this(i10, i11, (Digest) null);
    }

    public McElieceParameters(int i10, int i11, int i12) {
        this(i10, i11, i12, null);
    }

    public McElieceParameters() {
        this(11, 50);
    }

    public McElieceParameters(int i10, int i11, Digest digest) {
        if (i10 < 1) {
            C16412h0.m82600a("m must be positive");
            throw null;
        }
        if (i10 > 32) {
            C16412h0.m82600a("m is too large");
            throw null;
        }
        this.f88543m = i10;
        int i12 = 1 << i10;
        this.f88544n = i12;
        if (i11 < 0) {
            C16412h0.m82600a("t must be positive");
            throw null;
        }
        if (i11 > i12) {
            C16412h0.m82600a("t must be less than n = 2^m");
            throw null;
        }
        this.f88545t = i11;
        this.fieldPoly = PolynomialRingGF2.getIrreduciblePolynomial(i10);
        this.digest = digest;
    }

    public McElieceParameters(int i10, Digest digest) {
        if (i10 < 1) {
            C16412h0.m82600a("key size must be positive");
            throw null;
        }
        this.f88543m = 0;
        this.f88544n = 1;
        while (true) {
            int i11 = this.f88544n;
            if (i11 >= i10) {
                int i12 = i11 >>> 1;
                this.f88545t = i12;
                int i13 = this.f88543m;
                this.f88545t = i12 / i13;
                this.fieldPoly = PolynomialRingGF2.getIrreduciblePolynomial(i13);
                this.digest = digest;
                return;
            }
            this.f88544n = i11 << 1;
            this.f88543m++;
        }
    }

    public McElieceParameters(Digest digest) {
        this(11, 50, digest);
    }
}
