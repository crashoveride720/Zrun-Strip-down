package org.bouncycastle.crypto.fpe;

import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.engines.AESEngine;
import org.bouncycastle.crypto.params.FPEParameters;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.util.Arrays;
import org.bouncycastle.util.Properties;
import p490n6.C16412h0;
import p614rp.C18237m;

/* JADX INFO: loaded from: classes5.dex */
public class FPEFF3_1Engine extends FPEEngine {
    public FPEFF3_1Engine(BlockCipher blockCipher) {
        super(blockCipher);
        if (blockCipher.getBlockSize() != 16) {
            C16412h0.m82600a("base cipher needs to be 128 bits");
            throw null;
        }
        if (Properties.isOverrideSet("org.bouncycastle.fpe.disable")) {
            C18237m.m88688a("FPE disabled");
            throw null;
        }
    }

    @Override // org.bouncycastle.crypto.fpe.FPEEngine
    public int decryptBlock(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) {
        int i13;
        byte[] bArrDecryptFF3_1;
        int radix = this.fpeParameters.getRadix();
        BlockCipher blockCipher = this.baseCipher;
        if (radix > 256) {
            bArrDecryptFF3_1 = FPEEngine.toByteArray(SP80038G.decryptFF3_1w(blockCipher, this.fpeParameters.getRadix(), this.fpeParameters.getTweak(), FPEEngine.toShortArray(bArr), i10, i11 / 2));
            i13 = i11;
        } else {
            i13 = i11;
            bArrDecryptFF3_1 = SP80038G.decryptFF3_1(blockCipher, this.fpeParameters.getRadix(), this.fpeParameters.getTweak(), bArr, i10, i13);
        }
        System.arraycopy(bArrDecryptFF3_1, 0, bArr2, i12, i13);
        return i13;
    }

    @Override // org.bouncycastle.crypto.fpe.FPEEngine
    public int encryptBlock(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) {
        int i13;
        byte[] bArrEncryptFF3_1;
        int radix = this.fpeParameters.getRadix();
        BlockCipher blockCipher = this.baseCipher;
        if (radix > 256) {
            bArrEncryptFF3_1 = FPEEngine.toByteArray(SP80038G.encryptFF3_1w(blockCipher, this.fpeParameters.getRadix(), this.fpeParameters.getTweak(), FPEEngine.toShortArray(bArr), i10, i11 / 2));
            i13 = i11;
        } else {
            i13 = i11;
            bArrEncryptFF3_1 = SP80038G.encryptFF3_1(blockCipher, this.fpeParameters.getRadix(), this.fpeParameters.getTweak(), bArr, i10, i13);
        }
        System.arraycopy(bArrEncryptFF3_1, 0, bArr2, i12, i13);
        return i13;
    }

    @Override // org.bouncycastle.crypto.fpe.FPEEngine
    public String getAlgorithmName() {
        return "FF3-1";
    }

    @Override // org.bouncycastle.crypto.fpe.FPEEngine
    public void init(boolean z10, CipherParameters cipherParameters) {
        this.forEncryption = z10;
        FPEParameters fPEParameters = (FPEParameters) cipherParameters;
        this.fpeParameters = fPEParameters;
        this.baseCipher.init(!fPEParameters.isUsingInverseFunction(), new KeyParameter(Arrays.reverse(this.fpeParameters.getKey().getKey())));
        if (this.fpeParameters.getTweak().length == 7) {
            return;
        }
        C16412h0.m82600a("tweak should be 56 bits");
    }

    public FPEFF3_1Engine() {
        this(new AESEngine());
    }
}
