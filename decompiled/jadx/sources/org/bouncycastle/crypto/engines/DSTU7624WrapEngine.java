package org.bouncycastle.crypto.engines;

import java.util.ArrayList;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.Wrapper;
import org.bouncycastle.crypto.generators.C17172a;
import org.bouncycastle.crypto.macs.C17176b;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.crypto.params.ParametersWithRandom;
import org.bouncycastle.util.Arrays;
import p490n6.C16412h0;
import p614rp.C18248r0;

/* JADX INFO: loaded from: classes5.dex */
public class DSTU7624WrapEngine implements Wrapper {
    private static final int BYTES_IN_INTEGER = 4;

    /* JADX INFO: renamed from: B */
    private byte[] f88000B;
    private ArrayList<byte[]> Btemp;
    private byte[] checkSumArray;
    private DSTU7624Engine engine;
    private boolean forWrapping;
    private byte[] intArray;
    private byte[] zeroArray;

    public DSTU7624WrapEngine(int i10) {
        DSTU7624Engine dSTU7624Engine = new DSTU7624Engine(i10);
        this.engine = dSTU7624Engine;
        this.f88000B = new byte[dSTU7624Engine.getBlockSize() / 2];
        this.checkSumArray = new byte[this.engine.getBlockSize()];
        this.zeroArray = new byte[this.engine.getBlockSize()];
        this.Btemp = new ArrayList<>();
        this.intArray = new byte[4];
    }

    private void intToBytes(int i10, byte[] bArr, int i11) {
        bArr[i11 + 3] = (byte) (i10 >> 24);
        bArr[i11 + 2] = (byte) (i10 >> 16);
        bArr[i11 + 1] = (byte) (i10 >> 8);
        bArr[i11] = (byte) i10;
    }

    @Override // org.bouncycastle.crypto.Wrapper
    public String getAlgorithmName() {
        return "DSTU7624WrapEngine";
    }

    @Override // org.bouncycastle.crypto.Wrapper
    public void init(boolean z10, CipherParameters cipherParameters) {
        if (cipherParameters instanceof ParametersWithRandom) {
            cipherParameters = ((ParametersWithRandom) cipherParameters).getParameters();
        }
        this.forWrapping = z10;
        if (cipherParameters instanceof KeyParameter) {
            this.engine.init(z10, cipherParameters);
        } else {
            C16412h0.m82600a("invalid parameters passed to DSTU7624WrapEngine");
        }
    }

    @Override // org.bouncycastle.crypto.Wrapper
    public byte[] unwrap(byte[] bArr, int i10, int i11) throws InvalidCipherTextException {
        DSTU7624Engine dSTU7624Engine;
        if (this.forWrapping) {
            C18248r0.m88772a("not set for unwrapping");
            return null;
        }
        int blockSize = i11 % this.engine.getBlockSize();
        DSTU7624Engine dSTU7624Engine2 = this.engine;
        if (blockSize != 0) {
            C17172a.m84764a("unwrap data must be a multiple of ", dSTU7624Engine2.getBlockSize(), " bytes");
            return null;
        }
        int blockSize2 = (i11 * 2) / dSTU7624Engine2.getBlockSize();
        int i12 = blockSize2 - 1;
        int i13 = i12 * 6;
        byte[] bArr2 = new byte[i11];
        System.arraycopy(bArr, i10, bArr2, 0, i11);
        byte[] bArr3 = new byte[this.engine.getBlockSize() / 2];
        System.arraycopy(bArr2, 0, bArr3, 0, this.engine.getBlockSize() / 2);
        this.Btemp.clear();
        int blockSize3 = i11 - (this.engine.getBlockSize() / 2);
        int blockSize4 = this.engine.getBlockSize() / 2;
        while (blockSize3 != 0) {
            byte[] bArr4 = new byte[this.engine.getBlockSize() / 2];
            System.arraycopy(bArr2, blockSize4, bArr4, 0, this.engine.getBlockSize() / 2);
            this.Btemp.add(bArr4);
            blockSize3 -= this.engine.getBlockSize() / 2;
            blockSize4 += this.engine.getBlockSize() / 2;
        }
        for (int i14 = 0; i14 < i13; i14++) {
            System.arraycopy(this.Btemp.get(blockSize2 - 2), 0, bArr2, 0, this.engine.getBlockSize() / 2);
            System.arraycopy(bArr3, 0, bArr2, this.engine.getBlockSize() / 2, this.engine.getBlockSize() / 2);
            intToBytes(i13 - i14, this.intArray, 0);
            int i15 = 0;
            while (true) {
                dSTU7624Engine = this.engine;
                if (i15 >= 4) {
                    break;
                }
                int blockSize5 = (dSTU7624Engine.getBlockSize() / 2) + i15;
                bArr2[blockSize5] = (byte) (bArr2[blockSize5] ^ this.intArray[i15]);
                i15++;
            }
            dSTU7624Engine.processBlock(bArr2, 0, bArr2, 0);
            System.arraycopy(bArr2, 0, bArr3, 0, this.engine.getBlockSize() / 2);
            for (int i16 = 2; i16 < blockSize2; i16++) {
                int i17 = blockSize2 - i16;
                System.arraycopy(this.Btemp.get(i17 - 1), 0, this.Btemp.get(i17), 0, this.engine.getBlockSize() / 2);
            }
            System.arraycopy(bArr2, this.engine.getBlockSize() / 2, this.Btemp.get(0), 0, this.engine.getBlockSize() / 2);
        }
        System.arraycopy(bArr3, 0, bArr2, 0, this.engine.getBlockSize() / 2);
        int blockSize6 = this.engine.getBlockSize() / 2;
        for (int i18 = 0; i18 < i12; i18++) {
            System.arraycopy(this.Btemp.get(i18), 0, bArr2, blockSize6, this.engine.getBlockSize() / 2);
            blockSize6 += this.engine.getBlockSize() / 2;
        }
        System.arraycopy(bArr2, i11 - this.engine.getBlockSize(), this.checkSumArray, 0, this.engine.getBlockSize());
        byte[] bArr5 = new byte[i11 - this.engine.getBlockSize()];
        if (Arrays.areEqual(this.checkSumArray, this.zeroArray)) {
            System.arraycopy(bArr2, 0, bArr5, 0, i11 - this.engine.getBlockSize());
            return bArr5;
        }
        C17169b.m84759a("checksum failed");
        return null;
    }

    @Override // org.bouncycastle.crypto.Wrapper
    public byte[] wrap(byte[] bArr, int i10, int i11) {
        byte[] bArr2;
        DSTU7624Engine dSTU7624Engine;
        ArrayList<byte[]> arrayList;
        if (!this.forWrapping) {
            C18248r0.m88772a("not set for wrapping");
            return null;
        }
        if (i11 % this.engine.getBlockSize() != 0) {
            C17172a.m84764a("wrap data must be a multiple of ", this.engine.getBlockSize(), " bytes");
            return null;
        }
        if (i10 + i11 > bArr.length) {
            C17176b.m84767a("input buffer too short");
            return null;
        }
        int blockSize = ((i11 / this.engine.getBlockSize()) + 1) * 2;
        int i12 = blockSize - 1;
        int i13 = i12 * 6;
        int blockSize2 = this.engine.getBlockSize() + i11;
        byte[] bArr3 = new byte[blockSize2];
        System.arraycopy(bArr, i10, bArr3, 0, i11);
        System.arraycopy(bArr3, 0, this.f88000B, 0, this.engine.getBlockSize() / 2);
        this.Btemp.clear();
        int blockSize3 = blockSize2 - (this.engine.getBlockSize() / 2);
        int blockSize4 = this.engine.getBlockSize() / 2;
        while (blockSize3 != 0) {
            byte[] bArr4 = new byte[this.engine.getBlockSize() / 2];
            System.arraycopy(bArr3, blockSize4, bArr4, 0, this.engine.getBlockSize() / 2);
            this.Btemp.add(bArr4);
            blockSize3 -= this.engine.getBlockSize() / 2;
            blockSize4 += this.engine.getBlockSize() / 2;
        }
        int i14 = 0;
        while (true) {
            bArr2 = this.f88000B;
            if (i14 >= i13) {
                break;
            }
            System.arraycopy(bArr2, 0, bArr3, 0, this.engine.getBlockSize() / 2);
            System.arraycopy(this.Btemp.get(0), 0, bArr3, this.engine.getBlockSize() / 2, this.engine.getBlockSize() / 2);
            this.engine.processBlock(bArr3, 0, bArr3, 0);
            i14++;
            intToBytes(i14, this.intArray, 0);
            int i15 = 0;
            while (true) {
                dSTU7624Engine = this.engine;
                if (i15 >= 4) {
                    break;
                }
                int blockSize5 = (dSTU7624Engine.getBlockSize() / 2) + i15;
                bArr3[blockSize5] = (byte) (bArr3[blockSize5] ^ this.intArray[i15]);
                i15++;
            }
            System.arraycopy(bArr3, dSTU7624Engine.getBlockSize() / 2, this.f88000B, 0, this.engine.getBlockSize() / 2);
            int i16 = 2;
            while (true) {
                arrayList = this.Btemp;
                if (i16 < blockSize) {
                    System.arraycopy(arrayList.get(i16 - 1), 0, this.Btemp.get(i16 - 2), 0, this.engine.getBlockSize() / 2);
                    i16++;
                }
            }
            System.arraycopy(bArr3, 0, arrayList.get(blockSize - 2), 0, this.engine.getBlockSize() / 2);
        }
        System.arraycopy(bArr2, 0, bArr3, 0, this.engine.getBlockSize() / 2);
        int blockSize6 = this.engine.getBlockSize() / 2;
        for (int i17 = 0; i17 < i12; i17++) {
            System.arraycopy(this.Btemp.get(i17), 0, bArr3, blockSize6, this.engine.getBlockSize() / 2);
            blockSize6 += this.engine.getBlockSize() / 2;
        }
        return bArr3;
    }
}
