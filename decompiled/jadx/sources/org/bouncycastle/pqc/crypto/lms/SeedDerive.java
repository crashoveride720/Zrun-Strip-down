package org.bouncycastle.pqc.crypto.lms;

import org.bouncycastle.crypto.Digest;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes5.dex */
class SeedDerive {

    /* JADX INFO: renamed from: I */
    private final byte[] f88516I;
    private final Digest digest;

    /* JADX INFO: renamed from: j */
    private int f88517j;
    private final byte[] masterSeed;

    /* JADX INFO: renamed from: q */
    private int f88518q;

    public SeedDerive(byte[] bArr, byte[] bArr2, Digest digest) {
        this.f88516I = bArr;
        this.masterSeed = bArr2;
        this.digest = digest;
    }

    public byte[] deriveSeed(byte[] bArr, int i10) {
        if (bArr.length < this.digest.getDigestSize()) {
            C16412h0.m82600a("target length is less than digest size.");
            return null;
        }
        Digest digest = this.digest;
        byte[] bArr2 = this.f88516I;
        digest.update(bArr2, 0, bArr2.length);
        this.digest.update((byte) (this.f88518q >>> 24));
        this.digest.update((byte) (this.f88518q >>> 16));
        this.digest.update((byte) (this.f88518q >>> 8));
        this.digest.update((byte) this.f88518q);
        this.digest.update((byte) (this.f88517j >>> 8));
        this.digest.update((byte) this.f88517j);
        this.digest.update((byte) -1);
        Digest digest2 = this.digest;
        byte[] bArr3 = this.masterSeed;
        digest2.update(bArr3, 0, bArr3.length);
        this.digest.doFinal(bArr, i10);
        return bArr;
    }

    public byte[] getI() {
        return this.f88516I;
    }

    public int getJ() {
        return this.f88517j;
    }

    public byte[] getMasterSeed() {
        return this.masterSeed;
    }

    public int getQ() {
        return this.f88518q;
    }

    public void setJ(int i10) {
        this.f88517j = i10;
    }

    public void setQ(int i10) {
        this.f88518q = i10;
    }

    public void deriveSeed(byte[] bArr, boolean z10, int i10) {
        deriveSeed(bArr, i10);
        if (z10) {
            this.f88517j++;
        }
    }

    public void deriveSeed(byte[] bArr, boolean z10) {
        deriveSeed(bArr, z10, 0);
    }
}
