package org.bouncycastle.crypto.engines;

import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.fpe.C17170a;
import org.bouncycastle.crypto.macs.C17176b;
import org.bouncycastle.crypto.params.KeyParameter;
import p490n6.C16412h0;
import p614rp.C18248r0;

/* JADX INFO: loaded from: classes5.dex */
public class Shacal2Engine implements BlockCipher {
    private static final int BLOCK_SIZE = 32;

    /* JADX INFO: renamed from: K */
    private static final int[] f88043K = {1116352408, 1899447441, -1245643825, -373957723, 961987163, 1508970993, -1841331548, -1424204075, -670586216, 310598401, 607225278, 1426881987, 1925078388, -2132889090, -1680079193, -1046744716, -459576895, -272742522, 264347078, 604807628, 770255983, 1249150122, 1555081692, 1996064986, -1740746414, -1473132947, -1341970488, -1084653625, -958395405, -710438585, 113926993, 338241895, 666307205, 773529912, 1294757372, 1396182291, 1695183700, 1986661051, -2117940946, -1838011259, -1564481375, -1474664885, -1035236496, -949202525, -778901479, -694614492, -200395387, 275423344, 430227734, 506948616, 659060556, 883997877, 958139571, 1322822218, 1537002063, 1747873779, 1955562222, 2024104815, -2067236844, -1933114872, -1866530822, -1538233109, -1090935817, -965641998};
    private static final int ROUNDS = 64;
    private boolean forEncryption = false;
    private int[] workingKey = null;

    private void byteBlockToInts(byte[] bArr, int[] iArr, int i10, int i11) {
        while (i11 < 8) {
            int i12 = ((bArr[i10 + 1] & 255) << 16) | ((bArr[i10] & 255) << 24);
            int i13 = i10 + 3;
            int i14 = ((bArr[i10 + 2] & 255) << 8) | i12;
            i10 += 4;
            iArr[i11] = i14 | (bArr[i13] & 255);
            i11++;
        }
    }

    private void bytes2ints(byte[] bArr, int[] iArr, int i10, int i11) {
        while (i11 < bArr.length / 4) {
            int i12 = ((bArr[i10 + 1] & 255) << 16) | ((bArr[i10] & 255) << 24);
            int i13 = i10 + 3;
            int i14 = i12 | ((bArr[i10 + 2] & 255) << 8);
            i10 += 4;
            iArr[i11] = i14 | (bArr[i13] & 255);
            i11++;
        }
    }

    private void decryptBlock(byte[] bArr, int i10, byte[] bArr2, int i11) {
        int[] iArr = new int[8];
        byteBlockToInts(bArr, iArr, i10, 0);
        for (int i12 = 63; i12 > -1; i12--) {
            int i13 = iArr[0];
            int i14 = iArr[1];
            int i15 = iArr[2];
            int i16 = iArr[3];
            int i17 = (i13 - ((((i14 >>> 2) | (i14 << (-2))) ^ ((i14 >>> 13) | (i14 << (-13)))) ^ ((i14 >>> 22) | (i14 << (-22))))) - (((i14 & i15) ^ (i14 & i16)) ^ (i15 & i16));
            iArr[0] = i14;
            iArr[1] = i15;
            iArr[2] = i16;
            iArr[3] = iArr[4] - i17;
            int i18 = iArr[5];
            iArr[4] = i18;
            int i19 = iArr[6];
            iArr[5] = i19;
            int i20 = iArr[7];
            iArr[6] = i20;
            iArr[7] = (((i17 - f88043K[i12]) - this.workingKey[i12]) - ((((i18 >>> 6) | (i18 << (-6))) ^ ((i18 >>> 11) | (i18 << (-11)))) ^ ((i18 >>> 25) | (i18 << (-25))))) - ((i18 & i19) ^ ((~i18) & i20));
        }
        ints2bytes(iArr, bArr2, i11);
    }

    private void encryptBlock(byte[] bArr, int i10, byte[] bArr2, int i11) {
        int[] iArr = new int[8];
        byteBlockToInts(bArr, iArr, i10, 0);
        for (int i12 = 0; i12 < 64; i12++) {
            int i13 = iArr[4];
            int i14 = iArr[5];
            int i15 = ~i13;
            int i16 = iArr[6];
            int i17 = ((((i13 >>> 6) | (i13 << (-6))) ^ ((i13 >>> 11) | (i13 << (-11)))) ^ ((i13 >>> 25) | (i13 << (-25)))) + ((i13 & i14) ^ (i15 & i16)) + iArr[7] + f88043K[i12] + this.workingKey[i12];
            iArr[7] = i16;
            iArr[6] = i14;
            iArr[5] = i13;
            iArr[4] = iArr[3] + i17;
            int i18 = iArr[2];
            iArr[3] = i18;
            int i19 = iArr[1];
            iArr[2] = i19;
            int i20 = iArr[0];
            iArr[1] = i20;
            iArr[0] = i17 + ((((i20 >>> 2) | (i20 << (-2))) ^ ((i20 >>> 13) | (i20 << (-13)))) ^ ((i20 >>> 22) | (i20 << (-22)))) + (((i20 & i18) ^ (i20 & i19)) ^ (i19 & i18));
        }
        ints2bytes(iArr, bArr2, i11);
    }

    private void ints2bytes(int[] iArr, byte[] bArr, int i10) {
        for (int i11 : iArr) {
            bArr[i10] = (byte) (i11 >>> 24);
            bArr[i10 + 1] = (byte) (i11 >>> 16);
            int i12 = i10 + 3;
            bArr[i10 + 2] = (byte) (i11 >>> 8);
            i10 += 4;
            bArr[i12] = (byte) i11;
        }
    }

    @Override // org.bouncycastle.crypto.BlockCipher
    public String getAlgorithmName() {
        return "Shacal2";
    }

    @Override // org.bouncycastle.crypto.BlockCipher
    public int getBlockSize() {
        return 32;
    }

    @Override // org.bouncycastle.crypto.BlockCipher
    public void init(boolean z10, CipherParameters cipherParameters) throws IllegalArgumentException {
        if (!(cipherParameters instanceof KeyParameter)) {
            C16412h0.m82600a("only simple KeyParameter expected.");
            return;
        }
        this.forEncryption = z10;
        this.workingKey = new int[64];
        setKey(((KeyParameter) cipherParameters).getKey());
    }

    @Override // org.bouncycastle.crypto.BlockCipher
    public int processBlock(byte[] bArr, int i10, byte[] bArr2, int i11) throws IllegalStateException, DataLengthException {
        if (this.workingKey == null) {
            C18248r0.m88772a("Shacal2 not initialised");
            return 0;
        }
        if (i10 + 32 > bArr.length) {
            C17176b.m84767a("input buffer too short");
            return 0;
        }
        if (i11 + 32 > bArr2.length) {
            C17170a.m84760a("output buffer too short");
            return 0;
        }
        if (this.forEncryption) {
            encryptBlock(bArr, i10, bArr2, i11);
            return 32;
        }
        decryptBlock(bArr, i10, bArr2, i11);
        return 32;
    }

    @Override // org.bouncycastle.crypto.BlockCipher
    public void reset() {
    }

    public void setKey(byte[] bArr) {
        if (bArr.length != 0 && bArr.length <= 64) {
            if (bArr.length >= 16 && bArr.length % 8 == 0) {
                bytes2ints(bArr, this.workingKey, 0, 0);
                for (int i10 = 16; i10 < 64; i10++) {
                    int[] iArr = this.workingKey;
                    int i11 = iArr[i10 - 2];
                    int i12 = ((i11 >>> 10) ^ (((i11 >>> 17) | (i11 << (-17))) ^ ((i11 >>> 19) | (i11 << (-19))))) + iArr[i10 - 7];
                    int i13 = iArr[i10 - 15];
                    iArr[i10] = i12 + ((i13 >>> 3) ^ (((i13 >>> 7) | (i13 << (-7))) ^ ((i13 >>> 18) | (i13 << (-18))))) + iArr[i10 - 16];
                }
                return;
            }
        }
        C16412h0.m82600a("Shacal2-key must be 16 - 64 bytes and multiple of 8");
    }
}
