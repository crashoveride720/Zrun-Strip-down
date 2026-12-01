package org.bouncycastle.crypto.macs;

import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.util.Pack;

/* JADX INFO: loaded from: classes5.dex */
public class SipHash128 extends SipHash {
    public SipHash128() {
    }

    @Override // org.bouncycastle.crypto.macs.SipHash, org.bouncycastle.crypto.Mac
    public int doFinal(byte[] bArr, int i10) throws IllegalStateException, DataLengthException {
        long j10 = this.f88106m;
        int i11 = this.wordPos;
        this.f88106m = ((j10 >>> ((7 - i11) << 3)) >>> 8) | ((((long) ((this.wordCount << 3) + i11)) & 255) << 56);
        processMessageWord();
        this.f88109v2 ^= 238;
        applySipRounds(this.f88103d);
        long j11 = this.f88107v0;
        long j12 = this.f88108v1;
        long j13 = ((j11 ^ j12) ^ this.f88109v2) ^ this.f88110v3;
        this.f88108v1 = j12 ^ 221;
        applySipRounds(this.f88103d);
        long j14 = ((this.f88107v0 ^ this.f88108v1) ^ this.f88109v2) ^ this.f88110v3;
        reset();
        Pack.longToLittleEndian(j13, bArr, i10);
        Pack.longToLittleEndian(j14, bArr, i10 + 8);
        return 16;
    }

    @Override // org.bouncycastle.crypto.macs.SipHash, org.bouncycastle.crypto.Mac
    public String getAlgorithmName() {
        return "SipHash128-" + this.f88102c + "-" + this.f88103d;
    }

    @Override // org.bouncycastle.crypto.macs.SipHash, org.bouncycastle.crypto.Mac
    public int getMacSize() {
        return 16;
    }

    @Override // org.bouncycastle.crypto.macs.SipHash, org.bouncycastle.crypto.Mac
    public void reset() {
        super.reset();
        this.f88108v1 ^= 238;
    }

    public SipHash128(int i10, int i11) {
        super(i10, i11);
    }

    @Override // org.bouncycastle.crypto.macs.SipHash
    public long doFinal() throws IllegalStateException, DataLengthException {
        throw new UnsupportedOperationException("doFinal() is not supported");
    }
}
