package org.bouncycastle.crypto.engines;

import com.qix.library.command.CommandCode;
import java.security.SecureRandom;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.CryptoServicesRegistrar;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.Wrapper;
import org.bouncycastle.crypto.modes.CBCBlockCipher;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.crypto.params.ParametersWithIV;
import org.bouncycastle.crypto.params.ParametersWithRandom;
import org.bouncycastle.crypto.util.DigestFactory;
import org.bouncycastle.util.Arrays;
import p490n6.C16412h0;
import p614rp.C18248r0;

/* JADX INFO: loaded from: classes5.dex */
public class DESedeWrapEngine implements Wrapper {
    private static final byte[] IV2 = {CommandCode.COMMAND_GET_VIDEO_ALTITUDE, -35, CommandCode.COMMAND_TEST_LOED, 44, 121, CommandCode.COMMAND_RET_AI_DIAL_CMD, CommandCode.COMMAND_RET_SYNCH_STATE, 5};
    private CBCBlockCipher engine;
    private boolean forWrapping;

    /* JADX INFO: renamed from: iv */
    private byte[] f87991iv;
    private KeyParameter param;
    private ParametersWithIV paramPlusIV;
    Digest sha1 = DigestFactory.createSHA1();
    byte[] digest = new byte[20];

    private byte[] calculateCMSKeyChecksum(byte[] bArr) {
        byte[] bArr2 = new byte[8];
        this.sha1.update(bArr, 0, bArr.length);
        this.sha1.doFinal(this.digest, 0);
        System.arraycopy(this.digest, 0, bArr2, 0, 8);
        return bArr2;
    }

    private boolean checkCMSKeyChecksum(byte[] bArr, byte[] bArr2) {
        return Arrays.constantTimeAreEqual(calculateCMSKeyChecksum(bArr), bArr2);
    }

    private static byte[] reverse(byte[] bArr) {
        byte[] bArr2 = new byte[bArr.length];
        int i10 = 0;
        while (i10 < bArr.length) {
            int i11 = i10 + 1;
            bArr2[i10] = bArr[bArr.length - i11];
            i10 = i11;
        }
        return bArr2;
    }

    @Override // org.bouncycastle.crypto.Wrapper
    public String getAlgorithmName() {
        return "DESede";
    }

    @Override // org.bouncycastle.crypto.Wrapper
    public void init(boolean z10, CipherParameters cipherParameters) {
        SecureRandom secureRandom;
        this.forWrapping = z10;
        this.engine = new CBCBlockCipher(new DESedeEngine());
        if (cipherParameters instanceof ParametersWithRandom) {
            ParametersWithRandom parametersWithRandom = (ParametersWithRandom) cipherParameters;
            CipherParameters parameters = parametersWithRandom.getParameters();
            SecureRandom random = parametersWithRandom.getRandom();
            cipherParameters = parameters;
            secureRandom = random;
        } else {
            secureRandom = CryptoServicesRegistrar.getSecureRandom();
        }
        if (cipherParameters instanceof KeyParameter) {
            this.param = (KeyParameter) cipherParameters;
            if (this.forWrapping) {
                byte[] bArr = new byte[8];
                this.f87991iv = bArr;
                secureRandom.nextBytes(bArr);
                this.paramPlusIV = new ParametersWithIV(this.param, this.f87991iv);
                return;
            }
            return;
        }
        if (cipherParameters instanceof ParametersWithIV) {
            ParametersWithIV parametersWithIV = (ParametersWithIV) cipherParameters;
            this.paramPlusIV = parametersWithIV;
            this.f87991iv = parametersWithIV.getIV();
            this.param = (KeyParameter) this.paramPlusIV.getParameters();
            if (!this.forWrapping) {
                C16412h0.m82600a("You should not supply an IV for unwrapping");
                return;
            }
            byte[] bArr2 = this.f87991iv;
            if (bArr2 == null || bArr2.length != 8) {
                C16412h0.m82600a("IV is not 8 octets");
            }
        }
    }

    @Override // org.bouncycastle.crypto.Wrapper
    public byte[] unwrap(byte[] bArr, int i10, int i11) throws InvalidCipherTextException {
        String str;
        if (this.forWrapping) {
            C18248r0.m88772a("Not set for unwrapping");
            return null;
        }
        if (bArr != null) {
            int blockSize = this.engine.getBlockSize();
            if (i11 % blockSize != 0) {
                throw new InvalidCipherTextException("Ciphertext not multiple of " + blockSize);
            }
            this.engine.init(false, new ParametersWithIV(this.param, IV2));
            byte[] bArr2 = new byte[i11];
            for (int i12 = 0; i12 != i11; i12 += blockSize) {
                this.engine.processBlock(bArr, i10 + i12, bArr2, i12);
            }
            byte[] bArrReverse = reverse(bArr2);
            byte[] bArr3 = new byte[8];
            this.f87991iv = bArr3;
            int length = bArrReverse.length;
            int i13 = length - 8;
            byte[] bArr4 = new byte[i13];
            System.arraycopy(bArrReverse, 0, bArr3, 0, 8);
            System.arraycopy(bArrReverse, 8, bArr4, 0, bArrReverse.length - 8);
            ParametersWithIV parametersWithIV = new ParametersWithIV(this.param, this.f87991iv);
            this.paramPlusIV = parametersWithIV;
            this.engine.init(false, parametersWithIV);
            byte[] bArr5 = new byte[i13];
            for (int i14 = 0; i14 != i13; i14 += blockSize) {
                this.engine.processBlock(bArr4, i14, bArr5, i14);
            }
            int i15 = length - 16;
            byte[] bArr6 = new byte[i15];
            byte[] bArr7 = new byte[8];
            System.arraycopy(bArr5, 0, bArr6, 0, i15);
            System.arraycopy(bArr5, i15, bArr7, 0, 8);
            if (checkCMSKeyChecksum(bArr6, bArr7)) {
                return bArr6;
            }
            str = "Checksum inside ciphertext is corrupted";
        } else {
            str = "Null pointer as ciphertext";
        }
        C17169b.m84759a(str);
        return null;
    }

    @Override // org.bouncycastle.crypto.Wrapper
    public byte[] wrap(byte[] bArr, int i10, int i11) {
        String str;
        if (this.forWrapping) {
            byte[] bArr2 = new byte[i11];
            System.arraycopy(bArr, i10, bArr2, 0, i11);
            byte[] bArrCalculateCMSKeyChecksum = calculateCMSKeyChecksum(bArr2);
            int length = bArrCalculateCMSKeyChecksum.length + i11;
            byte[] bArr3 = new byte[length];
            System.arraycopy(bArr2, 0, bArr3, 0, i11);
            System.arraycopy(bArrCalculateCMSKeyChecksum, 0, bArr3, i11, bArrCalculateCMSKeyChecksum.length);
            int blockSize = this.engine.getBlockSize();
            if (length % blockSize == 0) {
                this.engine.init(true, this.paramPlusIV);
                byte[] bArr4 = new byte[length];
                for (int i12 = 0; i12 != length; i12 += blockSize) {
                    this.engine.processBlock(bArr3, i12, bArr4, i12);
                }
                byte[] bArr5 = this.f87991iv;
                byte[] bArr6 = new byte[bArr5.length + length];
                System.arraycopy(bArr5, 0, bArr6, 0, bArr5.length);
                System.arraycopy(bArr4, 0, bArr6, this.f87991iv.length, length);
                byte[] bArrReverse = reverse(bArr6);
                this.engine.init(true, new ParametersWithIV(this.param, IV2));
                for (int i13 = 0; i13 != bArrReverse.length; i13 += blockSize) {
                    this.engine.processBlock(bArrReverse, i13, bArrReverse, i13);
                }
                return bArrReverse;
            }
            str = "Not multiple of block length";
        } else {
            str = "Not initialized for wrapping";
        }
        C18248r0.m88772a(str);
        return null;
    }
}
