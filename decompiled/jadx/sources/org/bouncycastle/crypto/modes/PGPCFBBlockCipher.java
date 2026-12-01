package org.bouncycastle.crypto.modes;

import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.fpe.C17170a;
import org.bouncycastle.crypto.macs.C17176b;
import org.bouncycastle.crypto.params.ParametersWithIV;

/* JADX INFO: loaded from: classes5.dex */
public class PGPCFBBlockCipher implements BlockCipher {

    /* JADX INFO: renamed from: FR */
    private byte[] f88150FR;
    private byte[] FRE;

    /* JADX INFO: renamed from: IV */
    private byte[] f88151IV;
    private int blockSize;
    private BlockCipher cipher;
    private int count;
    private boolean forEncryption;
    private boolean inlineIv;
    private byte[] tmp;

    public PGPCFBBlockCipher(BlockCipher blockCipher, boolean z10) {
        this.cipher = blockCipher;
        this.inlineIv = z10;
        int blockSize = blockCipher.getBlockSize();
        this.blockSize = blockSize;
        this.f88151IV = new byte[blockSize];
        this.f88150FR = new byte[blockSize];
        this.FRE = new byte[blockSize];
        this.tmp = new byte[blockSize];
    }

    private int decryptBlock(byte[] bArr, int i10, byte[] bArr2, int i11) throws IllegalStateException, DataLengthException {
        int i12 = this.blockSize;
        if (i10 + i12 > bArr.length) {
            C17176b.m84767a("input buffer too short");
            return 0;
        }
        if (i12 + i11 > bArr2.length) {
            C17170a.m84760a("output buffer too short");
            return 0;
        }
        int i13 = 0;
        this.cipher.processBlock(this.f88150FR, 0, this.FRE, 0);
        for (int i14 = 0; i14 < this.blockSize; i14++) {
            bArr2[i11 + i14] = encryptByte(bArr[i10 + i14], i14);
        }
        while (true) {
            int i15 = this.blockSize;
            if (i13 >= i15) {
                return i15;
            }
            this.f88150FR[i13] = bArr[i10 + i13];
            i13++;
        }
    }

    private int decryptBlockWithIV(byte[] bArr, int i10, byte[] bArr2, int i11) throws IllegalStateException, DataLengthException {
        int i12;
        byte[] bArr3;
        int i13 = this.blockSize;
        if (i10 + i13 > bArr.length) {
            C17176b.m84767a("input buffer too short");
            return 0;
        }
        if (i11 + i13 > bArr2.length) {
            C17170a.m84760a("output buffer too short");
            return 0;
        }
        int i14 = this.count;
        if (i14 == 0) {
            for (int i15 = 0; i15 < this.blockSize; i15++) {
                this.f88150FR[i15] = bArr[i10 + i15];
            }
            this.cipher.processBlock(this.f88150FR, 0, this.FRE, 0);
            this.count += this.blockSize;
            return 0;
        }
        if (i14 != i13) {
            if (i14 >= i13 + 2) {
                System.arraycopy(bArr, i10, this.tmp, 0, i13);
                bArr2[i11] = encryptByte(this.tmp[0], this.blockSize - 2);
                bArr2[i11 + 1] = encryptByte(this.tmp[1], this.blockSize - 1);
                System.arraycopy(this.tmp, 0, this.f88150FR, this.blockSize - 2, 2);
                this.cipher.processBlock(this.f88150FR, 0, this.FRE, 0);
                int i16 = 0;
                while (true) {
                    i12 = this.blockSize;
                    int i17 = i12 - 2;
                    bArr3 = this.tmp;
                    if (i16 >= i17) {
                        break;
                    }
                    bArr2[i11 + i16 + 2] = encryptByte(bArr3[i16 + 2], i16);
                    i16++;
                }
                System.arraycopy(bArr3, 2, this.f88150FR, 0, i12 - 2);
            }
            return this.blockSize;
        }
        System.arraycopy(bArr, i10, this.tmp, 0, i13);
        byte[] bArr4 = this.f88150FR;
        System.arraycopy(bArr4, 2, bArr4, 0, this.blockSize - 2);
        byte[] bArr5 = this.f88150FR;
        int i18 = this.blockSize;
        byte[] bArr6 = this.tmp;
        bArr5[i18 - 2] = bArr6[0];
        bArr5[i18 - 1] = bArr6[1];
        this.cipher.processBlock(bArr5, 0, this.FRE, 0);
        int i19 = 0;
        while (true) {
            int i20 = this.blockSize;
            int i21 = i20 - 2;
            byte[] bArr7 = this.tmp;
            if (i19 >= i21) {
                System.arraycopy(bArr7, 2, this.f88150FR, 0, i20 - 2);
                this.count += 2;
                return this.blockSize - 2;
            }
            bArr2[i11 + i19] = encryptByte(bArr7[i19 + 2], i19);
            i19++;
        }
    }

    private int encryptBlock(byte[] bArr, int i10, byte[] bArr2, int i11) throws IllegalStateException, DataLengthException {
        int i12 = this.blockSize;
        if (i10 + i12 > bArr.length) {
            C17176b.m84767a("input buffer too short");
            return 0;
        }
        if (i12 + i11 > bArr2.length) {
            C17170a.m84760a("output buffer too short");
            return 0;
        }
        int i13 = 0;
        this.cipher.processBlock(this.f88150FR, 0, this.FRE, 0);
        for (int i14 = 0; i14 < this.blockSize; i14++) {
            bArr2[i11 + i14] = encryptByte(bArr[i10 + i14], i14);
        }
        while (true) {
            int i15 = this.blockSize;
            if (i13 >= i15) {
                return i15;
            }
            this.f88150FR[i13] = bArr2[i11 + i13];
            i13++;
        }
    }

    private int encryptBlockWithIV(byte[] bArr, int i10, byte[] bArr2, int i11) throws IllegalStateException, DataLengthException {
        int i12;
        int i13;
        int i14 = this.blockSize;
        if (i10 + i14 > bArr.length) {
            C17176b.m84767a("input buffer too short");
            return 0;
        }
        int i15 = this.count;
        if (i15 != 0) {
            if (i15 >= i14 + 2) {
                if (i14 + i11 <= bArr2.length) {
                    this.cipher.processBlock(this.f88150FR, 0, this.FRE, 0);
                    int i16 = 0;
                    while (true) {
                        i12 = this.blockSize;
                        if (i16 >= i12) {
                            break;
                        }
                        bArr2[i11 + i16] = encryptByte(bArr[i10 + i16], i16);
                        i16++;
                    }
                    System.arraycopy(bArr2, i11, this.f88150FR, 0, i12);
                }
            }
            return this.blockSize;
        }
        if ((i14 * 2) + i11 + 2 <= bArr2.length) {
            this.cipher.processBlock(this.f88150FR, 0, this.FRE, 0);
            int i17 = 0;
            while (true) {
                i13 = this.blockSize;
                if (i17 >= i13) {
                    break;
                }
                bArr2[i11 + i17] = encryptByte(this.f88151IV[i17], i17);
                i17++;
            }
            System.arraycopy(bArr2, i11, this.f88150FR, 0, i13);
            this.cipher.processBlock(this.f88150FR, 0, this.FRE, 0);
            int i18 = this.blockSize;
            bArr2[i11 + i18] = encryptByte(this.f88151IV[i18 - 2], 0);
            int i19 = this.blockSize;
            bArr2[i11 + i19 + 1] = encryptByte(this.f88151IV[i19 - 1], 1);
            System.arraycopy(bArr2, i11 + 2, this.f88150FR, 0, this.blockSize);
            this.cipher.processBlock(this.f88150FR, 0, this.FRE, 0);
            int i20 = 0;
            while (true) {
                int i21 = this.blockSize;
                if (i20 >= i21) {
                    System.arraycopy(bArr2, i11 + i21 + 2, this.f88150FR, 0, i21);
                    int i22 = this.count;
                    int i23 = this.blockSize;
                    this.count = i22 + (i23 * 2) + 2;
                    return (i23 * 2) + 2;
                }
                bArr2[i21 + i11 + 2 + i20] = encryptByte(bArr[i10 + i20], i20);
                i20++;
            }
        }
        C17170a.m84760a("output buffer too short");
        return 0;
    }

    private byte encryptByte(byte b10, int i10) {
        return (byte) (b10 ^ this.FRE[i10]);
    }

    @Override // org.bouncycastle.crypto.BlockCipher
    public String getAlgorithmName() {
        StringBuilder sb2;
        String str;
        boolean z10 = this.inlineIv;
        BlockCipher blockCipher = this.cipher;
        if (z10) {
            sb2 = new StringBuilder();
            sb2.append(blockCipher.getAlgorithmName());
            str = "/PGPCFBwithIV";
        } else {
            sb2 = new StringBuilder();
            sb2.append(blockCipher.getAlgorithmName());
            str = "/PGPCFB";
        }
        sb2.append(str);
        return sb2.toString();
    }

    @Override // org.bouncycastle.crypto.BlockCipher
    public int getBlockSize() {
        return this.cipher.getBlockSize();
    }

    public BlockCipher getUnderlyingCipher() {
        return this.cipher;
    }

    @Override // org.bouncycastle.crypto.BlockCipher
    public void init(boolean z10, CipherParameters cipherParameters) throws IllegalArgumentException {
        BlockCipher blockCipher;
        this.forEncryption = z10;
        if (cipherParameters instanceof ParametersWithIV) {
            ParametersWithIV parametersWithIV = (ParametersWithIV) cipherParameters;
            byte[] iv = parametersWithIV.getIV();
            int length = iv.length;
            byte[] bArr = this.f88151IV;
            if (length < bArr.length) {
                System.arraycopy(iv, 0, bArr, bArr.length - iv.length, iv.length);
                int i10 = 0;
                while (true) {
                    byte[] bArr2 = this.f88151IV;
                    if (i10 >= bArr2.length - iv.length) {
                        break;
                    }
                    bArr2[i10] = 0;
                    i10++;
                }
            } else {
                System.arraycopy(iv, 0, bArr, 0, bArr.length);
            }
            reset();
            blockCipher = this.cipher;
            cipherParameters = parametersWithIV.getParameters();
        } else {
            reset();
            blockCipher = this.cipher;
        }
        blockCipher.init(true, cipherParameters);
    }

    @Override // org.bouncycastle.crypto.BlockCipher
    public int processBlock(byte[] bArr, int i10, byte[] bArr2, int i11) throws IllegalStateException, DataLengthException {
        boolean z10 = this.inlineIv;
        boolean z11 = this.forEncryption;
        if (z10) {
            return z11 ? encryptBlockWithIV(bArr, i10, bArr2, i11) : decryptBlockWithIV(bArr, i10, bArr2, i11);
        }
        return z11 ? encryptBlock(bArr, i10, bArr2, i11) : decryptBlock(bArr, i10, bArr2, i11);
    }

    @Override // org.bouncycastle.crypto.BlockCipher
    public void reset() {
        this.count = 0;
        int i10 = 0;
        while (true) {
            byte[] bArr = this.f88150FR;
            if (i10 == bArr.length) {
                this.cipher.reset();
                return;
            }
            if (this.inlineIv) {
                bArr[i10] = 0;
            } else {
                bArr[i10] = this.f88151IV[i10];
            }
            i10++;
        }
    }
}
