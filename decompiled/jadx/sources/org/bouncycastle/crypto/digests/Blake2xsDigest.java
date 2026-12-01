package org.bouncycastle.crypto.digests;

import org.bouncycastle.crypto.Xof;
import org.bouncycastle.util.Arrays;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes5.dex */
public class Blake2xsDigest implements Xof {
    private static final int DIGEST_LENGTH = 32;
    private static final long MAX_NUMBER_BLOCKS = 4294967296L;
    public static final int UNKNOWN_DIGEST_LENGTH = 65535;
    private long blockPos;
    private byte[] buf;
    private int bufPos;
    private int digestLength;
    private int digestPos;

    /* JADX INFO: renamed from: h0 */
    private byte[] f87804h0;
    private Blake2sDigest hash;
    private long nodeOffset;

    public Blake2xsDigest(Blake2xsDigest blake2xsDigest) {
        this.f87804h0 = null;
        this.buf = new byte[32];
        this.bufPos = 32;
        this.digestPos = 0;
        this.blockPos = 0L;
        this.digestLength = blake2xsDigest.digestLength;
        this.hash = new Blake2sDigest(blake2xsDigest.hash);
        this.f87804h0 = Arrays.clone(blake2xsDigest.f87804h0);
        this.buf = Arrays.clone(blake2xsDigest.buf);
        this.bufPos = blake2xsDigest.bufPos;
        this.digestPos = blake2xsDigest.digestPos;
        this.blockPos = blake2xsDigest.blockPos;
        this.nodeOffset = blake2xsDigest.nodeOffset;
    }

    private long computeNodeOffset() {
        return ((long) this.digestLength) * MAX_NUMBER_BLOCKS;
    }

    private int computeStepLength() {
        int i10 = this.digestLength;
        if (i10 == 65535) {
            return 32;
        }
        return Math.min(32, i10 - this.digestPos);
    }

    @Override // org.bouncycastle.crypto.Xof
    public int doFinal(byte[] bArr, int i10, int i11) {
        int iDoOutput = doOutput(bArr, i10, i11);
        reset();
        return iDoOutput;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0037  */
    /* JADX WARN: Code duplicated, block: B:19:0x003d  */
    /* JADX WARN: Code duplicated, block: B:25:0x0066 A[SYNTHETIC] */
    @Override // org.bouncycastle.crypto.Xof
    public int doOutput(byte[] bArr, int i10, int i11) {
        String str;
        int i12;
        if (this.f87804h0 == null) {
            byte[] bArr2 = new byte[this.hash.getDigestSize()];
            this.f87804h0 = bArr2;
            this.hash.doFinal(bArr2, 0);
        }
        int i13 = this.digestLength;
        if (i13 != 65535) {
            if (this.digestPos + i11 > i13) {
                str = "Output length is above the digest length";
                C16412h0.m82600a(str);
                return 0;
            }
            for (i12 = 0; i12 < i11; i12++) {
                if (this.bufPos >= 32) {
                    Blake2sDigest blake2sDigest = new Blake2sDigest(computeStepLength(), 32, this.nodeOffset);
                    byte[] bArr3 = this.f87804h0;
                    blake2sDigest.update(bArr3, 0, bArr3.length);
                    Arrays.fill(this.buf, (byte) 0);
                    blake2sDigest.doFinal(this.buf, 0);
                    this.bufPos = 0;
                    this.nodeOffset++;
                    this.blockPos++;
                }
                byte[] bArr4 = this.buf;
                int i14 = this.bufPos;
                bArr[i12] = bArr4[i14];
                this.bufPos = i14 + 1;
                this.digestPos++;
            }
            return i11;
        }
        if ((this.blockPos << 5) >= getUnknownMaxLength()) {
            str = "Maximum length is 2^32 blocks of 32 bytes";
            C16412h0.m82600a(str);
            return 0;
        }
        while (i12 < i11) {
            if (this.bufPos >= 32) {
                Blake2sDigest blake2sDigest2 = new Blake2sDigest(computeStepLength(), 32, this.nodeOffset);
                byte[] bArr5 = this.f87804h0;
                blake2sDigest2.update(bArr5, 0, bArr5.length);
                Arrays.fill(this.buf, (byte) 0);
                blake2sDigest2.doFinal(this.buf, 0);
                this.bufPos = 0;
                this.nodeOffset++;
                this.blockPos++;
            }
            byte[] bArr6 = this.buf;
            int i15 = this.bufPos;
            bArr[i12] = bArr6[i15];
            this.bufPos = i15 + 1;
            this.digestPos++;
        }
        return i11;
    }

    @Override // org.bouncycastle.crypto.Digest
    public String getAlgorithmName() {
        return "BLAKE2xs";
    }

    @Override // org.bouncycastle.crypto.ExtendedDigest
    public int getByteLength() {
        return this.hash.getByteLength();
    }

    @Override // org.bouncycastle.crypto.Digest
    public int getDigestSize() {
        return this.digestLength;
    }

    public long getUnknownMaxLength() {
        return 137438953472L;
    }

    @Override // org.bouncycastle.crypto.Digest
    public void reset() {
        this.hash.reset();
        this.f87804h0 = null;
        this.bufPos = 32;
        this.digestPos = 0;
        this.blockPos = 0L;
        this.nodeOffset = computeNodeOffset();
    }

    @Override // org.bouncycastle.crypto.Digest
    public void update(byte b10) {
        this.hash.update(b10);
    }

    @Override // org.bouncycastle.crypto.Digest
    public void update(byte[] bArr, int i10, int i11) {
        this.hash.update(bArr, i10, i11);
    }

    @Override // org.bouncycastle.crypto.Digest
    public int doFinal(byte[] bArr, int i10) {
        return doFinal(bArr, i10, bArr.length);
    }

    public Blake2xsDigest(int i10) {
        this(i10, null, null, null);
    }

    public Blake2xsDigest(int i10, byte[] bArr) {
        this(i10, bArr, null, null);
    }

    public Blake2xsDigest(int i10, byte[] bArr, byte[] bArr2, byte[] bArr3) {
        this.f87804h0 = null;
        this.buf = new byte[32];
        this.bufPos = 32;
        this.digestPos = 0;
        this.blockPos = 0L;
        if (i10 < 1 || i10 > 65535) {
            C16412h0.m82600a("BLAKE2xs digest length must be between 1 and 2^16-1");
            throw null;
        }
        this.digestLength = i10;
        this.nodeOffset = computeNodeOffset();
        this.hash = new Blake2sDigest(32, bArr, bArr2, bArr3, this.nodeOffset);
    }

    public Blake2xsDigest() {
        this(65535);
    }
}
