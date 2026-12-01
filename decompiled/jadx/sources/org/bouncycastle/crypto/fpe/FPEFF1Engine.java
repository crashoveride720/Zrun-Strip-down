package org.bouncycastle.crypto.fpe;

import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.engines.AESEngine;
import org.bouncycastle.crypto.params.FPEParameters;
import org.bouncycastle.util.Properties;
import p490n6.C16412h0;
import p614rp.C18237m;

/* JADX INFO: loaded from: classes5.dex */
public class FPEFF1Engine extends FPEEngine {
    public FPEFF1Engine(BlockCipher blockCipher) {
        super(blockCipher);
        if (blockCipher.getBlockSize() != 16) {
            C16412h0.m82600a("base cipher needs to be 128 bits");
            throw null;
        }
        if (Properties.isOverrideSet("org.bouncycastle.fpe.disable") || Properties.isOverrideSet("org.bouncycastle.fpe.disable_ff1")) {
            C18237m.m88688a("FF1 encryption disabled");
            throw null;
        }
    }

    @Override // org.bouncycastle.crypto.fpe.FPEEngine
    public int decryptBlock(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) {
        int i13;
        byte[] bArrDecryptFF1;
        int radix = this.fpeParameters.getRadix();
        BlockCipher blockCipher = this.baseCipher;
        if (radix > 256) {
            bArrDecryptFF1 = FPEEngine.toByteArray(SP80038G.decryptFF1w(blockCipher, this.fpeParameters.getRadix(), this.fpeParameters.getTweak(), FPEEngine.toShortArray(bArr), i10, i11 / 2));
            i13 = i11;
        } else {
            i13 = i11;
            bArrDecryptFF1 = SP80038G.decryptFF1(blockCipher, this.fpeParameters.getRadix(), this.fpeParameters.getTweak(), bArr, i10, i13);
        }
        System.arraycopy(bArrDecryptFF1, 0, bArr2, i12, i13);
        return i13;
    }

    @Override // org.bouncycastle.crypto.fpe.FPEEngine
    public int encryptBlock(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) {
        int i13;
        byte[] bArrEncryptFF1;
        int radix = this.fpeParameters.getRadix();
        BlockCipher blockCipher = this.baseCipher;
        if (radix > 256) {
            bArrEncryptFF1 = FPEEngine.toByteArray(SP80038G.encryptFF1w(blockCipher, this.fpeParameters.getRadix(), this.fpeParameters.getTweak(), FPEEngine.toShortArray(bArr), i10, i11 / 2));
            i13 = i11;
        } else {
            i13 = i11;
            bArrEncryptFF1 = SP80038G.encryptFF1(blockCipher, this.fpeParameters.getRadix(), this.fpeParameters.getTweak(), bArr, i10, i13);
        }
        System.arraycopy(bArrEncryptFF1, 0, bArr2, i12, i13);
        return i13;
    }

    @Override // org.bouncycastle.crypto.fpe.FPEEngine
    public String getAlgorithmName() {
        return "FF1";
    }

    @Override // org.bouncycastle.crypto.fpe.FPEEngine
    public void init(boolean z10, CipherParameters cipherParameters) {
        this.forEncryption = z10;
        FPEParameters fPEParameters = (FPEParameters) cipherParameters;
        this.fpeParameters = fPEParameters;
        this.baseCipher.init(!fPEParameters.isUsingInverseFunction(), this.fpeParameters.getKey());
    }

    public FPEFF1Engine() {
        this(new AESEngine());
    }
}
