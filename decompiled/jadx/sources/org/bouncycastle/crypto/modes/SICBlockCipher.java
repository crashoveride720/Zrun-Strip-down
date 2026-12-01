package org.bouncycastle.crypto.modes;

import com.baidu.p051a.C2896l;
import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.SkippingStreamCipher;
import org.bouncycastle.crypto.StreamBlockCipher;
import org.bouncycastle.crypto.fpe.C17170a;
import org.bouncycastle.crypto.macs.C17176b;
import org.bouncycastle.crypto.params.ParametersWithIV;
import org.bouncycastle.util.Arrays;
import org.bouncycastle.util.Pack;
import p490n6.C16412h0;
import p614rp.C18248r0;

/* JADX INFO: loaded from: classes5.dex */
public class SICBlockCipher extends StreamBlockCipher implements SkippingStreamCipher {

    /* JADX INFO: renamed from: IV */
    private byte[] f88152IV;
    private final int blockSize;
    private int byteCount;
    private final BlockCipher cipher;
    private byte[] counter;
    private byte[] counterOut;

    public SICBlockCipher(BlockCipher blockCipher) {
        super(blockCipher);
        this.cipher = blockCipher;
        int blockSize = blockCipher.getBlockSize();
        this.blockSize = blockSize;
        this.f88152IV = new byte[blockSize];
        this.counter = new byte[blockSize];
        this.counterOut = new byte[blockSize];
        this.byteCount = 0;
    }

    private void adjustCounter(long j10) {
        long j11;
        long j12;
        int i10 = this.byteCount;
        int i11 = 5;
        if (j10 >= 0) {
            long j13 = (((long) i10) + j10) / ((long) this.blockSize);
            if (j13 > 255) {
                j12 = j13;
                while (i11 >= 1) {
                    long j14 = 1 << (i11 * 8);
                    while (j12 >= j14) {
                        incrementCounterAt(i11);
                        j12 -= j14;
                    }
                    i11--;
                }
            } else {
                j12 = j13;
            }
            incrementCounter((int) j12);
            this.byteCount = (int) ((j10 + ((long) this.byteCount)) - (((long) this.blockSize) * j13));
            return;
        }
        long j15 = ((-j10) - ((long) i10)) / ((long) this.blockSize);
        if (j15 > 255) {
            j11 = j15;
            while (i11 >= 1) {
                long j16 = 1 << (i11 * 8);
                while (j11 > j16) {
                    decrementCounterAt(i11);
                    j11 -= j16;
                }
                i11--;
            }
        } else {
            j11 = j15;
        }
        for (long j17 = 0; j17 != j11; j17++) {
            decrementCounterAt(0);
        }
        int i12 = (int) (((long) this.byteCount) + j10 + (((long) this.blockSize) * j15));
        if (i12 >= 0) {
            this.byteCount = 0;
        } else {
            decrementCounterAt(0);
            this.byteCount = this.blockSize + i12;
        }
    }

    private void checkCounter() {
        if (this.f88152IV.length >= this.blockSize) {
            return;
        }
        int i10 = 0;
        while (true) {
            byte[] bArr = this.f88152IV;
            if (i10 == bArr.length) {
                return;
            }
            if (this.counter[i10] != bArr[i10]) {
                C18248r0.m88772a("Counter in CTR/SIC mode out of range.");
                return;
            }
            i10++;
        }
    }

    private void decrementCounterAt(int i10) {
        byte b10;
        int length = this.counter.length - i10;
        do {
            length--;
            if (length < 0) {
                return;
            }
            byte[] bArr = this.counter;
            b10 = (byte) (bArr[length] - 1);
            bArr[length] = b10;
        } while (b10 == -1);
    }

    private void incrementCounter(int i10) {
        byte[] bArr = this.counter;
        byte b10 = bArr[bArr.length - 1];
        int length = bArr.length - 1;
        bArr[length] = (byte) (bArr[length] + i10);
        if (b10 == 0 || bArr[bArr.length - 1] >= b10) {
            return;
        }
        incrementCounterAt(1);
    }

    private void incrementCounterAt(int i10) {
        byte b10;
        int length = this.counter.length - i10;
        do {
            length--;
            if (length < 0) {
                return;
            }
            byte[] bArr = this.counter;
            b10 = (byte) (bArr[length] + 1);
            bArr[length] = b10;
        } while (b10 == 0);
    }

    private void incrementCounterChecked() {
        byte b10;
        int length = this.counter.length;
        do {
            length--;
            if (length < 0) {
                break;
            }
            byte[] bArr = this.counter;
            b10 = (byte) (bArr[length] + 1);
            bArr[length] = b10;
        } while (b10 == 0);
        byte[] bArr2 = this.f88152IV;
        if (length >= bArr2.length || bArr2.length >= this.blockSize) {
            return;
        }
        C18248r0.m88772a("Counter in CTR/SIC mode out of range.");
    }

    @Override // org.bouncycastle.crypto.StreamBlockCipher
    public byte calculateByte(byte b10) throws IllegalStateException, DataLengthException {
        int i10 = this.byteCount;
        if (i10 == 0) {
            this.cipher.processBlock(this.counter, 0, this.counterOut, 0);
            byte[] bArr = this.counterOut;
            int i11 = this.byteCount;
            this.byteCount = i11 + 1;
            return (byte) (b10 ^ bArr[i11]);
        }
        byte[] bArr2 = this.counterOut;
        int i12 = i10 + 1;
        this.byteCount = i12;
        byte b11 = (byte) (b10 ^ bArr2[i10]);
        if (i12 == this.counter.length) {
            this.byteCount = 0;
            incrementCounterChecked();
        }
        return b11;
    }

    @Override // org.bouncycastle.crypto.BlockCipher
    public String getAlgorithmName() {
        return this.cipher.getAlgorithmName() + "/SIC";
    }

    @Override // org.bouncycastle.crypto.BlockCipher
    public int getBlockSize() {
        return this.cipher.getBlockSize();
    }

    @Override // org.bouncycastle.crypto.SkippingCipher
    public long getPosition() {
        byte[] bArr = this.counter;
        int length = bArr.length;
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, 0, bArr2, 0, length);
        int i10 = length - 1;
        while (i10 >= 1) {
            byte[] bArr3 = this.f88152IV;
            int i11 = i10 < bArr3.length ? (bArr2[i10] & 255) - (bArr3[i10] & 255) : bArr2[i10] & 255;
            if (i11 < 0) {
                int i12 = i10 - 1;
                bArr2[i12] = (byte) (bArr2[i12] - 1);
                i11 += 256;
            }
            bArr2[i10] = (byte) i11;
            i10--;
        }
        return (Pack.bigEndianToLong(bArr2, length - 8) * ((long) this.blockSize)) + ((long) this.byteCount);
    }

    @Override // org.bouncycastle.crypto.BlockCipher
    public void init(boolean z10, CipherParameters cipherParameters) throws IllegalArgumentException {
        if (!(cipherParameters instanceof ParametersWithIV)) {
            C16412h0.m82600a("CTR/SIC mode requires ParametersWithIV");
            return;
        }
        ParametersWithIV parametersWithIV = (ParametersWithIV) cipherParameters;
        byte[] bArrClone = Arrays.clone(parametersWithIV.getIV());
        this.f88152IV = bArrClone;
        int i10 = this.blockSize;
        if (i10 < bArrClone.length) {
            C2896l.m12728a("CTR/SIC mode requires IV no greater than: ", this.blockSize, " bytes.");
            return;
        }
        int i11 = 8 > i10 / 2 ? i10 / 2 : 8;
        if (i10 - bArrClone.length > i11) {
            C2896l.m12728a("CTR/SIC mode requires IV of at least: ", this.blockSize - i11, " bytes.");
            return;
        }
        if (parametersWithIV.getParameters() != null) {
            this.cipher.init(true, parametersWithIV.getParameters());
        }
        reset();
    }

    @Override // org.bouncycastle.crypto.BlockCipher
    public int processBlock(byte[] bArr, int i10, byte[] bArr2, int i11) throws IllegalStateException, DataLengthException {
        int i12 = this.byteCount;
        int i13 = this.blockSize;
        if (i12 != 0) {
            processBytes(bArr, i10, i13, bArr2, i11);
            return this.blockSize;
        }
        if (i10 + i13 > bArr.length) {
            C17176b.m84767a("input buffer too small");
            return 0;
        }
        if (i11 + i13 > bArr2.length) {
            C17170a.m84760a("output buffer too short");
            return 0;
        }
        this.cipher.processBlock(this.counter, 0, this.counterOut, 0);
        for (int i14 = 0; i14 < this.blockSize; i14++) {
            bArr2[i11 + i14] = (byte) (bArr[i10 + i14] ^ this.counterOut[i14]);
        }
        incrementCounterChecked();
        return this.blockSize;
    }

    @Override // org.bouncycastle.crypto.StreamBlockCipher, org.bouncycastle.crypto.StreamCipher
    public int processBytes(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) throws DataLengthException {
        byte b10;
        int i13 = this.blockSize;
        if (i10 + i13 > bArr.length) {
            C17176b.m84767a("input buffer too small");
            return 0;
        }
        if (i13 + i12 > bArr2.length) {
            C17170a.m84760a("output buffer too short");
            return 0;
        }
        for (int i14 = 0; i14 < i11; i14++) {
            int i15 = this.byteCount;
            if (i15 == 0) {
                this.cipher.processBlock(this.counter, 0, this.counterOut, 0);
                byte b11 = bArr[i10 + i14];
                byte[] bArr3 = this.counterOut;
                int i16 = this.byteCount;
                this.byteCount = i16 + 1;
                b10 = (byte) (b11 ^ bArr3[i16]);
            } else {
                byte b12 = bArr[i10 + i14];
                byte[] bArr4 = this.counterOut;
                int i17 = i15 + 1;
                this.byteCount = i17;
                b10 = (byte) (bArr4[i15] ^ b12);
                if (i17 == this.counter.length) {
                    this.byteCount = 0;
                    incrementCounterChecked();
                }
            }
            bArr2[i12 + i14] = b10;
        }
        return i11;
    }

    @Override // org.bouncycastle.crypto.BlockCipher
    public void reset() {
        Arrays.fill(this.counter, (byte) 0);
        byte[] bArr = this.f88152IV;
        System.arraycopy(bArr, 0, this.counter, 0, bArr.length);
        this.cipher.reset();
        this.byteCount = 0;
    }

    @Override // org.bouncycastle.crypto.SkippingCipher
    public long seekTo(long j10) {
        reset();
        return skip(j10);
    }

    @Override // org.bouncycastle.crypto.SkippingCipher
    public long skip(long j10) {
        adjustCounter(j10);
        checkCounter();
        this.cipher.processBlock(this.counter, 0, this.counterOut, 0);
        return j10;
    }
}
