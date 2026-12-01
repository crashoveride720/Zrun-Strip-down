package org.bouncycastle.crypto.fpe;

import com.baidu.p057b.C3582i;
import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.macs.C17176b;
import org.bouncycastle.crypto.params.FPEParameters;
import org.bouncycastle.util.Pack;
import p490n6.C16412h0;
import p614rp.C18248r0;

/* JADX INFO: loaded from: classes5.dex */
public abstract class FPEEngine {
    protected final BlockCipher baseCipher;
    protected boolean forEncryption;
    protected FPEParameters fpeParameters;

    public FPEEngine(BlockCipher blockCipher) {
        this.baseCipher = blockCipher;
    }

    public static byte[] toByteArray(short[] sArr) {
        byte[] bArr = new byte[sArr.length * 2];
        for (int i10 = 0; i10 != sArr.length; i10++) {
            Pack.shortToBigEndian(sArr[i10], bArr, i10 * 2);
        }
        return bArr;
    }

    public static short[] toShortArray(byte[] bArr) {
        if ((bArr.length & 1) != 0) {
            C16412h0.m82600a("data must be an even number of bytes for a wide radix");
            return null;
        }
        int length = bArr.length / 2;
        short[] sArr = new short[length];
        for (int i10 = 0; i10 != length; i10++) {
            sArr[i10] = Pack.bigEndianToShort(bArr, i10 * 2);
        }
        return sArr;
    }

    public abstract int decryptBlock(byte[] bArr, int i10, int i11, byte[] bArr2, int i12);

    public abstract int encryptBlock(byte[] bArr, int i10, int i11, byte[] bArr2, int i12);

    public abstract String getAlgorithmName();

    public abstract void init(boolean z10, CipherParameters cipherParameters);

    public int processBlock(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) {
        if (this.fpeParameters == null) {
            C18248r0.m88772a("FPE engine not initialized");
            return 0;
        }
        if (i11 < 0) {
            C16412h0.m82600a("input length cannot be negative");
            return 0;
        }
        if (bArr == null || bArr2 == null) {
            C3582i.m15514a("buffer value is null");
            return 0;
        }
        if (bArr.length < i10 + i11) {
            C17176b.m84767a("input buffer too short");
            return 0;
        }
        if (bArr2.length >= i12 + i11) {
            return this.forEncryption ? encryptBlock(bArr, i10, i11, bArr2, i12) : decryptBlock(bArr, i10, i11, bArr2, i12);
        }
        C17170a.m84760a("output buffer too short");
        return 0;
    }
}
