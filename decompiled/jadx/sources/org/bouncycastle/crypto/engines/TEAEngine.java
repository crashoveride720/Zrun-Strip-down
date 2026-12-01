package org.bouncycastle.crypto.engines;

import com.qix.library.sdk.BTConstants;
import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.fpe.C17170a;
import org.bouncycastle.crypto.macs.C17175a;
import org.bouncycastle.crypto.macs.C17176b;
import org.bouncycastle.crypto.params.KeyParameter;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes5.dex */
public class TEAEngine implements BlockCipher {
    private static final int block_size = 8;
    private static final int d_sum = -957401312;
    private static final int delta = -1640531527;
    private static final int rounds = 32;

    /* JADX INFO: renamed from: _a */
    private int f88044_a;

    /* JADX INFO: renamed from: _b */
    private int f88045_b;

    /* JADX INFO: renamed from: _c */
    private int f88046_c;

    /* JADX INFO: renamed from: _d */
    private int f88047_d;
    private boolean _forEncryption;
    private boolean _initialised = false;

    private int bytesToInt(byte[] bArr, int i10) {
        int i11 = ((bArr[i10 + 1] & 255) << 16) | (bArr[i10] << BTConstants.NOTIFY_TYPE_MEITUAN);
        return (bArr[i10 + 3] & 255) | i11 | ((bArr[i10 + 2] & 255) << 8);
    }

    private int decryptBlock(byte[] bArr, int i10, byte[] bArr2, int i11) {
        int iBytesToInt = bytesToInt(bArr, i10);
        int iBytesToInt2 = bytesToInt(bArr, i10 + 4);
        int i12 = d_sum;
        for (int i13 = 0; i13 != 32; i13++) {
            iBytesToInt2 -= (((iBytesToInt << 4) + this.f88046_c) ^ (iBytesToInt + i12)) ^ ((iBytesToInt >>> 5) + this.f88047_d);
            iBytesToInt -= (((iBytesToInt2 << 4) + this.f88044_a) ^ (iBytesToInt2 + i12)) ^ ((iBytesToInt2 >>> 5) + this.f88045_b);
            i12 += 1640531527;
        }
        unpackInt(iBytesToInt, bArr2, i11);
        unpackInt(iBytesToInt2, bArr2, i11 + 4);
        return 8;
    }

    private int encryptBlock(byte[] bArr, int i10, byte[] bArr2, int i11) {
        int iBytesToInt = bytesToInt(bArr, i10);
        int iBytesToInt2 = bytesToInt(bArr, i10 + 4);
        int i12 = iBytesToInt;
        int i13 = 0;
        for (int i14 = 0; i14 != 32; i14++) {
            i13 -= 1640531527;
            i12 += (((iBytesToInt2 << 4) + this.f88044_a) ^ (iBytesToInt2 + i13)) ^ ((iBytesToInt2 >>> 5) + this.f88045_b);
            iBytesToInt2 += (((i12 << 4) + this.f88046_c) ^ (i12 + i13)) ^ ((i12 >>> 5) + this.f88047_d);
        }
        unpackInt(i12, bArr2, i11);
        unpackInt(iBytesToInt2, bArr2, i11 + 4);
        return 8;
    }

    private void setKey(byte[] bArr) {
        if (bArr.length != 16) {
            C16412h0.m82600a("Key size must be 128 bits.");
            return;
        }
        this.f88044_a = bytesToInt(bArr, 0);
        this.f88045_b = bytesToInt(bArr, 4);
        this.f88046_c = bytesToInt(bArr, 8);
        this.f88047_d = bytesToInt(bArr, 12);
    }

    private void unpackInt(int i10, byte[] bArr, int i11) {
        bArr[i11] = (byte) (i10 >>> 24);
        bArr[i11 + 1] = (byte) (i10 >>> 16);
        bArr[i11 + 2] = (byte) (i10 >>> 8);
        bArr[i11 + 3] = (byte) i10;
    }

    @Override // org.bouncycastle.crypto.BlockCipher
    public String getAlgorithmName() {
        return "TEA";
    }

    @Override // org.bouncycastle.crypto.BlockCipher
    public int getBlockSize() {
        return 8;
    }

    @Override // org.bouncycastle.crypto.BlockCipher
    public void init(boolean z10, CipherParameters cipherParameters) {
        if (!(cipherParameters instanceof KeyParameter)) {
            C16412h0.m82600a("invalid parameter passed to TEA init - ".concat(cipherParameters.getClass().getName()));
            return;
        }
        this._forEncryption = z10;
        this._initialised = true;
        setKey(((KeyParameter) cipherParameters).getKey());
    }

    @Override // org.bouncycastle.crypto.BlockCipher
    public int processBlock(byte[] bArr, int i10, byte[] bArr2, int i11) {
        if (!this._initialised) {
            C17175a.m84766a(getAlgorithmName(), " not initialised");
            return 0;
        }
        if (i10 + 8 > bArr.length) {
            C17176b.m84767a("input buffer too short");
            return 0;
        }
        if (i11 + 8 <= bArr2.length) {
            return this._forEncryption ? encryptBlock(bArr, i10, bArr2, i11) : decryptBlock(bArr, i10, bArr2, i11);
        }
        C17170a.m84760a("output buffer too short");
        return 0;
    }

    @Override // org.bouncycastle.crypto.BlockCipher
    public void reset() {
    }
}
