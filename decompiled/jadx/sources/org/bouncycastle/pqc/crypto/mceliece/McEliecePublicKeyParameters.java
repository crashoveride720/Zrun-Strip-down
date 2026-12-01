package org.bouncycastle.pqc.crypto.mceliece;

import org.bouncycastle.pqc.math.linearalgebra.GF2Matrix;

/* JADX INFO: loaded from: classes5.dex */
public class McEliecePublicKeyParameters extends McElieceKeyParameters {

    /* JADX INFO: renamed from: g */
    private GF2Matrix f88555g;

    /* JADX INFO: renamed from: n */
    private int f88556n;

    /* JADX INFO: renamed from: t */
    private int f88557t;

    public McEliecePublicKeyParameters(int i10, int i11, GF2Matrix gF2Matrix) {
        super(false, null);
        this.f88556n = i10;
        this.f88557t = i11;
        this.f88555g = new GF2Matrix(gF2Matrix);
    }

    public GF2Matrix getG() {
        return this.f88555g;
    }

    public int getK() {
        return this.f88555g.getNumRows();
    }

    public int getN() {
        return this.f88556n;
    }

    public int getT() {
        return this.f88557t;
    }
}
