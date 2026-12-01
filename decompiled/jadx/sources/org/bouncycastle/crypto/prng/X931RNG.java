package org.bouncycastle.crypto.prng;

import org.bouncycastle.crypto.BlockCipher;
import p490n6.C16412h0;
import p614rp.C18248r0;

/* JADX INFO: loaded from: classes5.dex */
public class X931RNG {
    private static final int BLOCK128_MAX_BITS_REQUEST = 262144;
    private static final long BLOCK128_RESEED_MAX = 8388608;
    private static final int BLOCK64_MAX_BITS_REQUEST = 4096;
    private static final long BLOCK64_RESEED_MAX = 32768;

    /* JADX INFO: renamed from: DT */
    private final byte[] f88236DT;

    /* JADX INFO: renamed from: I */
    private final byte[] f88237I;

    /* JADX INFO: renamed from: R */
    private final byte[] f88238R;

    /* JADX INFO: renamed from: V */
    private byte[] f88239V;
    private final BlockCipher engine;
    private final EntropySource entropySource;
    private long reseedCounter = 1;

    public X931RNG(BlockCipher blockCipher, byte[] bArr, EntropySource entropySource) {
        this.engine = blockCipher;
        this.entropySource = entropySource;
        byte[] bArr2 = new byte[blockCipher.getBlockSize()];
        this.f88236DT = bArr2;
        System.arraycopy(bArr, 0, bArr2, 0, bArr2.length);
        this.f88237I = new byte[blockCipher.getBlockSize()];
        this.f88238R = new byte[blockCipher.getBlockSize()];
    }

    private void increment(byte[] bArr) {
        for (int length = bArr.length - 1; length >= 0; length--) {
            byte b10 = (byte) (bArr[length] + 1);
            bArr[length] = b10;
            if (b10 != 0) {
                return;
            }
        }
    }

    private static boolean isTooLarge(byte[] bArr, int i10) {
        return bArr != null && bArr.length > i10;
    }

    private void process(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        for (int i10 = 0; i10 != bArr.length; i10++) {
            bArr[i10] = (byte) (bArr2[i10] ^ bArr3[i10]);
        }
        this.engine.processBlock(bArr, 0, bArr, 0);
    }

    public int generate(byte[] bArr, boolean z10) {
        int length = this.f88238R.length;
        long j10 = this.reseedCounter;
        if (length == 8) {
            if (j10 > 32768) {
                return -1;
            }
            if (isTooLarge(bArr, 512)) {
                C16412h0.m82600a("Number of bits per request limited to 4096");
                return 0;
            }
        } else {
            if (j10 > BLOCK128_RESEED_MAX) {
                return -1;
            }
            if (isTooLarge(bArr, 32768)) {
                C16412h0.m82600a("Number of bits per request limited to 262144");
                return 0;
            }
        }
        if (z10 || this.f88239V == null) {
            byte[] entropy = this.entropySource.getEntropy();
            this.f88239V = entropy;
            if (entropy.length != this.engine.getBlockSize()) {
                C18248r0.m88772a("Insufficient entropy returned");
                return 0;
            }
        }
        int length2 = bArr.length / this.f88238R.length;
        for (int i10 = 0; i10 < length2; i10++) {
            this.engine.processBlock(this.f88236DT, 0, this.f88237I, 0);
            process(this.f88238R, this.f88237I, this.f88239V);
            process(this.f88239V, this.f88238R, this.f88237I);
            byte[] bArr2 = this.f88238R;
            System.arraycopy(bArr2, 0, bArr, bArr2.length * i10, bArr2.length);
            increment(this.f88236DT);
        }
        int length3 = bArr.length - (this.f88238R.length * length2);
        if (length3 > 0) {
            this.engine.processBlock(this.f88236DT, 0, this.f88237I, 0);
            process(this.f88238R, this.f88237I, this.f88239V);
            process(this.f88239V, this.f88238R, this.f88237I);
            byte[] bArr3 = this.f88238R;
            System.arraycopy(bArr3, 0, bArr, length2 * bArr3.length, length3);
            increment(this.f88236DT);
        }
        this.reseedCounter++;
        return bArr.length;
    }

    public EntropySource getEntropySource() {
        return this.entropySource;
    }

    public void reseed() {
        byte[] entropy = this.entropySource.getEntropy();
        this.f88239V = entropy;
        if (entropy.length == this.engine.getBlockSize()) {
            this.reseedCounter = 1L;
        } else {
            C18248r0.m88772a("Insufficient entropy returned");
        }
    }
}
