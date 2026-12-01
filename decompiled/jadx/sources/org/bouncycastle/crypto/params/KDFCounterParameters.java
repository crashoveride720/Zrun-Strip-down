package org.bouncycastle.crypto.params;

import org.bouncycastle.crypto.DerivationParameters;
import org.bouncycastle.util.Arrays;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes5.dex */
public final class KDFCounterParameters implements DerivationParameters {
    private byte[] fixedInputDataCounterPrefix;
    private byte[] fixedInputDataCounterSuffix;

    /* JADX INFO: renamed from: ki */
    private byte[] f88214ki;

    /* JADX INFO: renamed from: r */
    private int f88215r;

    public KDFCounterParameters(byte[] bArr, byte[] bArr2, byte[] bArr3, int i10) {
        if (bArr == null) {
            C16412h0.m82600a("A KDF requires Ki (a seed) as input");
            throw null;
        }
        this.f88214ki = Arrays.clone(bArr);
        if (bArr2 == null) {
            this.fixedInputDataCounterPrefix = new byte[0];
        } else {
            this.fixedInputDataCounterPrefix = Arrays.clone(bArr2);
        }
        if (bArr3 == null) {
            this.fixedInputDataCounterSuffix = new byte[0];
        } else {
            this.fixedInputDataCounterSuffix = Arrays.clone(bArr3);
        }
        if (i10 == 8 || i10 == 16 || i10 == 24 || i10 == 32) {
            this.f88215r = i10;
        } else {
            C16412h0.m82600a("Length of counter should be 8, 16, 24 or 32");
            throw null;
        }
    }

    public byte[] getFixedInputData() {
        return Arrays.clone(this.fixedInputDataCounterSuffix);
    }

    public byte[] getFixedInputDataCounterPrefix() {
        return Arrays.clone(this.fixedInputDataCounterPrefix);
    }

    public byte[] getFixedInputDataCounterSuffix() {
        return Arrays.clone(this.fixedInputDataCounterSuffix);
    }

    public byte[] getKI() {
        return this.f88214ki;
    }

    public int getR() {
        return this.f88215r;
    }

    public KDFCounterParameters(byte[] bArr, byte[] bArr2, int i10) {
        this(bArr, null, bArr2, i10);
    }
}
