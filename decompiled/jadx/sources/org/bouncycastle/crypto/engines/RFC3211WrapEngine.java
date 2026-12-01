package org.bouncycastle.crypto.engines;

import java.security.SecureRandom;
import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.CryptoServicesRegistrar;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.Wrapper;
import org.bouncycastle.crypto.modes.CBCBlockCipher;
import org.bouncycastle.crypto.params.ParametersWithIV;
import org.bouncycastle.crypto.params.ParametersWithRandom;
import org.bouncycastle.util.Arrays;
import p490n6.C16412h0;
import p614rp.C18248r0;

/* JADX INFO: loaded from: classes5.dex */
public class RFC3211WrapEngine implements Wrapper {
    private CBCBlockCipher engine;
    private boolean forWrapping;
    private ParametersWithIV param;
    private SecureRandom rand;

    public RFC3211WrapEngine(BlockCipher blockCipher) {
        this.engine = new CBCBlockCipher(blockCipher);
    }

    @Override // org.bouncycastle.crypto.Wrapper
    public String getAlgorithmName() {
        return this.engine.getUnderlyingCipher().getAlgorithmName() + "/RFC3211Wrap";
    }

    @Override // org.bouncycastle.crypto.Wrapper
    public void init(boolean z10, CipherParameters cipherParameters) {
        this.forWrapping = z10;
        if (cipherParameters instanceof ParametersWithRandom) {
            ParametersWithRandom parametersWithRandom = (ParametersWithRandom) cipherParameters;
            this.rand = parametersWithRandom.getRandom();
            if (parametersWithRandom.getParameters() instanceof ParametersWithIV) {
                this.param = (ParametersWithIV) parametersWithRandom.getParameters();
                return;
            } else {
                C16412h0.m82600a("RFC3211Wrap requires an IV");
                return;
            }
        }
        if (z10) {
            this.rand = CryptoServicesRegistrar.getSecureRandom();
        }
        if (cipherParameters instanceof ParametersWithIV) {
            this.param = (ParametersWithIV) cipherParameters;
        } else {
            C16412h0.m82600a("RFC3211Wrap requires an IV");
        }
    }

    @Override // org.bouncycastle.crypto.Wrapper
    public byte[] unwrap(byte[] bArr, int i10, int i11) throws InvalidCipherTextException {
        String str;
        if (this.forWrapping) {
            C18248r0.m88772a("not set for unwrapping");
            return null;
        }
        int blockSize = this.engine.getBlockSize();
        if (i11 >= blockSize * 2) {
            byte[] bArr2 = new byte[i11];
            byte[] bArr3 = new byte[blockSize];
            System.arraycopy(bArr, i10, bArr2, 0, i11);
            System.arraycopy(bArr, i10, bArr3, 0, blockSize);
            this.engine.init(false, new ParametersWithIV(this.param.getParameters(), bArr3));
            for (int i12 = blockSize; i12 < i11; i12 += blockSize) {
                this.engine.processBlock(bArr2, i12, bArr2, i12);
            }
            System.arraycopy(bArr2, i11 - blockSize, bArr3, 0, blockSize);
            this.engine.init(false, new ParametersWithIV(this.param.getParameters(), bArr3));
            this.engine.processBlock(bArr2, 0, bArr2, 0);
            this.engine.init(false, this.param);
            for (int i13 = 0; i13 < i11; i13 += blockSize) {
                this.engine.processBlock(bArr2, i13, bArr2, i13);
            }
            int i14 = bArr2[0];
            int i15 = i11 - 4;
            boolean z10 = (i14 & 255) > i15;
            byte[] bArr4 = z10 ? new byte[i15] : new byte[i14 & 255];
            System.arraycopy(bArr2, 4, bArr4, 0, bArr4.length);
            int i16 = 0;
            int i17 = 0;
            while (i16 != 3) {
                int i18 = i16 + 1;
                i17 |= bArr2[i16 + 4] ^ ((byte) (~bArr2[i18]));
                i16 = i18;
            }
            Arrays.clear(bArr2);
            if (!z10 && !(i17 != 0)) {
                return bArr4;
            }
            str = "wrapped key corrupted";
        } else {
            str = "input too short";
        }
        C17169b.m84759a(str);
        return null;
    }

    @Override // org.bouncycastle.crypto.Wrapper
    public byte[] wrap(byte[] bArr, int i10, int i11) {
        if (!this.forWrapping) {
            C18248r0.m88772a("not set for wrapping");
            return null;
        }
        if (i11 > 255 || i11 < 0) {
            C16412h0.m82600a("input must be from 0 to 255 bytes");
            return null;
        }
        this.engine.init(true, this.param);
        int blockSize = this.engine.getBlockSize();
        int i12 = i11 + 4;
        int i13 = blockSize * 2;
        if (i12 >= i13) {
            i13 = i12 % blockSize == 0 ? i12 : ((i12 / blockSize) + 1) * blockSize;
        }
        byte[] bArr2 = new byte[i13];
        bArr2[0] = (byte) i11;
        System.arraycopy(bArr, i10, bArr2, 4, i11);
        int length = bArr2.length - i12;
        byte[] bArr3 = new byte[length];
        this.rand.nextBytes(bArr3);
        System.arraycopy(bArr3, 0, bArr2, i12, length);
        bArr2[1] = (byte) (~bArr2[4]);
        bArr2[2] = (byte) (~bArr2[5]);
        bArr2[3] = (byte) (~bArr2[6]);
        for (int i14 = 0; i14 < bArr2.length; i14 += blockSize) {
            this.engine.processBlock(bArr2, i14, bArr2, i14);
        }
        for (int i15 = 0; i15 < bArr2.length; i15 += blockSize) {
            this.engine.processBlock(bArr2, i15, bArr2, i15);
        }
        return bArr2;
    }
}
