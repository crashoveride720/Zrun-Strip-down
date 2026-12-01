package org.bouncycastle.crypto.params;

import org.bouncycastle.crypto.DerivationParameters;
import org.bouncycastle.util.Arrays;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes5.dex */
public final class KDFFeedbackParameters implements DerivationParameters {
    private static final int UNUSED_R = -1;
    private final byte[] fixedInputData;

    /* JADX INFO: renamed from: iv */
    private final byte[] f88218iv;

    /* JADX INFO: renamed from: ki */
    private final byte[] f88219ki;

    /* JADX INFO: renamed from: r */
    private final int f88220r;
    private final boolean useCounter;

    private KDFFeedbackParameters(byte[] bArr, byte[] bArr2, byte[] bArr3, int i10, boolean z10) {
        if (bArr == null) {
            C16412h0.m82600a("A KDF requires Ki (a seed) as input");
            throw null;
        }
        this.f88219ki = Arrays.clone(bArr);
        if (bArr3 == null) {
            this.fixedInputData = new byte[0];
        } else {
            this.fixedInputData = Arrays.clone(bArr3);
        }
        this.f88220r = i10;
        if (bArr2 == null) {
            this.f88218iv = new byte[0];
        } else {
            this.f88218iv = Arrays.clone(bArr2);
        }
        this.useCounter = z10;
    }

    public static KDFFeedbackParameters createWithCounter(byte[] bArr, byte[] bArr2, byte[] bArr3, int i10) {
        if (i10 == 8 || i10 == 16 || i10 == 24 || i10 == 32) {
            return new KDFFeedbackParameters(bArr, bArr2, bArr3, i10, true);
        }
        C16412h0.m82600a("Length of counter should be 8, 16, 24 or 32");
        return null;
    }

    public static KDFFeedbackParameters createWithoutCounter(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        return new KDFFeedbackParameters(bArr, bArr2, bArr3, -1, false);
    }

    public byte[] getFixedInputData() {
        return Arrays.clone(this.fixedInputData);
    }

    public byte[] getIV() {
        return this.f88218iv;
    }

    public byte[] getKI() {
        return this.f88219ki;
    }

    public int getR() {
        return this.f88220r;
    }

    public boolean useCounter() {
        return this.useCounter;
    }
}
