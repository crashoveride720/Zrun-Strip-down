package org.bouncycastle.crypto.params;

import org.bouncycastle.crypto.DerivationParameters;
import org.bouncycastle.util.Arrays;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes5.dex */
public final class KDFDoublePipelineIterationParameters implements DerivationParameters {
    private static final int UNUSED_R = 32;
    private final byte[] fixedInputData;

    /* JADX INFO: renamed from: ki */
    private final byte[] f88216ki;

    /* JADX INFO: renamed from: r */
    private final int f88217r;
    private final boolean useCounter;

    private KDFDoublePipelineIterationParameters(byte[] bArr, byte[] bArr2, int i10, boolean z10) {
        if (bArr == null) {
            C16412h0.m82600a("A KDF requires Ki (a seed) as input");
            throw null;
        }
        this.f88216ki = Arrays.clone(bArr);
        if (bArr2 == null) {
            this.fixedInputData = new byte[0];
        } else {
            this.fixedInputData = Arrays.clone(bArr2);
        }
        if (i10 != 8 && i10 != 16 && i10 != 24 && i10 != 32) {
            C16412h0.m82600a("Length of counter should be 8, 16, 24 or 32");
            throw null;
        }
        this.f88217r = i10;
        this.useCounter = z10;
    }

    public static KDFDoublePipelineIterationParameters createWithCounter(byte[] bArr, byte[] bArr2, int i10) {
        return new KDFDoublePipelineIterationParameters(bArr, bArr2, i10, true);
    }

    public static KDFDoublePipelineIterationParameters createWithoutCounter(byte[] bArr, byte[] bArr2) {
        return new KDFDoublePipelineIterationParameters(bArr, bArr2, 32, false);
    }

    public byte[] getFixedInputData() {
        return Arrays.clone(this.fixedInputData);
    }

    public byte[] getKI() {
        return this.f88216ki;
    }

    public int getR() {
        return this.f88217r;
    }

    public boolean useCounter() {
        return this.useCounter;
    }
}
