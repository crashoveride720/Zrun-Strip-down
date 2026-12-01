package org.bouncycastle.crypto.engines;

import com.qix.library.command.CommandCode;
import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.fpe.C17170a;
import org.bouncycastle.crypto.macs.C17175a;
import org.bouncycastle.crypto.macs.C17176b;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.crypto.signers.PSSSigner;
import org.bouncycastle.util.Integers;
import org.bouncycastle.util.Pack;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes5.dex */
public class NoekeonEngine implements BlockCipher {
    private static final int SIZE = 16;
    private static final byte[] roundConstants = {-128, CommandCode.COMMAND_SET_BRIGHT_SCREEN, CommandCode.COMMAND_RET_BS_DATA, 108, CommandCode.COMMAND_SET_GeoInfo, CommandCode.COMMAND_TEST_GET_FLASH_RECORD1, 77, -102, 47, 94, PSSSigner.TRAILER_IMPLICIT, 99, CommandCode.COMMAND_REQ_BADGE_INFO, -105, CommandCode.COMMAND_SET_PAYMENT_INFO, 106, -44};
    private boolean _forEncryption;

    /* JADX INFO: renamed from: k */
    private final int[] f88017k = new int[4];
    private boolean _initialised = false;

    private int decryptBlock(byte[] bArr, int i10, byte[] bArr2, int i11) {
        int iBigEndianToInt = Pack.bigEndianToInt(bArr, i10);
        int iBigEndianToInt2 = Pack.bigEndianToInt(bArr, i10 + 4);
        int iBigEndianToInt3 = Pack.bigEndianToInt(bArr, i10 + 8);
        int iBigEndianToInt4 = Pack.bigEndianToInt(bArr, i10 + 12);
        int[] iArr = this.f88017k;
        int i12 = iArr[0];
        int i13 = iArr[1];
        int i14 = iArr[2];
        int i15 = iArr[3];
        int i16 = 16;
        while (true) {
            int i17 = iBigEndianToInt ^ iBigEndianToInt3;
            int iRotateLeft = i17 ^ (Integers.rotateLeft(i17, 8) ^ Integers.rotateLeft(i17, 24));
            int i18 = iBigEndianToInt2 ^ i13;
            int i19 = iBigEndianToInt4 ^ i15;
            int i20 = i18 ^ i19;
            int iRotateLeft2 = i20 ^ (Integers.rotateLeft(i20, 24) ^ Integers.rotateLeft(i20, 8));
            int i21 = i18 ^ iRotateLeft;
            int i22 = (iBigEndianToInt3 ^ i14) ^ iRotateLeft2;
            int i23 = i19 ^ iRotateLeft;
            int i24 = ((iBigEndianToInt ^ i12) ^ iRotateLeft2) ^ (roundConstants[i16] & 255);
            i16--;
            if (i16 < 0) {
                Pack.intToBigEndian(i24, bArr2, i11);
                Pack.intToBigEndian(i21, bArr2, i11 + 4);
                Pack.intToBigEndian(i22, bArr2, i11 + 8);
                Pack.intToBigEndian(i23, bArr2, i11 + 12);
                return 16;
            }
            int iRotateLeft3 = Integers.rotateLeft(i21, 1);
            int iRotateLeft4 = Integers.rotateLeft(i22, 5);
            int iRotateLeft5 = Integers.rotateLeft(i23, 2);
            int i25 = iRotateLeft3 ^ (iRotateLeft5 | iRotateLeft4);
            int i26 = ~i25;
            int i27 = i24 ^ (iRotateLeft4 & i26);
            int i28 = (iRotateLeft4 ^ (i26 ^ iRotateLeft5)) ^ i27;
            int i29 = i25 ^ (i27 | i28);
            int i30 = iRotateLeft5 ^ (i28 & i29);
            iBigEndianToInt2 = Integers.rotateLeft(i29, 31);
            iBigEndianToInt3 = Integers.rotateLeft(i28, 27);
            int iRotateLeft6 = Integers.rotateLeft(i27, 30);
            iBigEndianToInt = i30;
            iBigEndianToInt4 = iRotateLeft6;
        }
    }

    private int encryptBlock(byte[] bArr, int i10, byte[] bArr2, int i11) {
        int iBigEndianToInt = Pack.bigEndianToInt(bArr, i10);
        int iBigEndianToInt2 = Pack.bigEndianToInt(bArr, i10 + 4);
        int iBigEndianToInt3 = Pack.bigEndianToInt(bArr, i10 + 8);
        int iBigEndianToInt4 = Pack.bigEndianToInt(bArr, i10 + 12);
        int[] iArr = this.f88017k;
        int i12 = 0;
        int i13 = iArr[0];
        int i14 = 1;
        int i15 = iArr[1];
        int i16 = iArr[2];
        int i17 = iArr[3];
        while (true) {
            int i18 = iBigEndianToInt ^ (roundConstants[i12] & 255);
            int i19 = i18 ^ iBigEndianToInt3;
            int iRotateLeft = i19 ^ (Integers.rotateLeft(i19, 8) ^ Integers.rotateLeft(i19, 24));
            int i20 = iBigEndianToInt2 ^ i15;
            int i21 = iBigEndianToInt4 ^ i17;
            int i22 = i14;
            int i23 = i20 ^ i21;
            int iRotateLeft2 = i23 ^ (Integers.rotateLeft(i23, 24) ^ Integers.rotateLeft(i23, 8));
            int i24 = (i18 ^ i13) ^ iRotateLeft2;
            int i25 = i20 ^ iRotateLeft;
            int i26 = (iBigEndianToInt3 ^ i16) ^ iRotateLeft2;
            int i27 = i21 ^ iRotateLeft;
            i12++;
            if (i12 > 16) {
                Pack.intToBigEndian(i24, bArr2, i11);
                Pack.intToBigEndian(i25, bArr2, i11 + 4);
                Pack.intToBigEndian(i26, bArr2, i11 + 8);
                Pack.intToBigEndian(i27, bArr2, i11 + 12);
                return 16;
            }
            i14 = i22;
            int iRotateLeft3 = Integers.rotateLeft(i25, i14);
            int iRotateLeft4 = Integers.rotateLeft(i26, 5);
            int iRotateLeft5 = Integers.rotateLeft(i27, 2);
            int i28 = iRotateLeft3 ^ (iRotateLeft5 | iRotateLeft4);
            int i29 = ~i28;
            int i30 = i24 ^ (iRotateLeft4 & i29);
            int i31 = (iRotateLeft4 ^ (i29 ^ iRotateLeft5)) ^ i30;
            int i32 = i28 ^ (i30 | i31);
            int i33 = iRotateLeft5 ^ (i31 & i32);
            iBigEndianToInt2 = Integers.rotateLeft(i32, 31);
            iBigEndianToInt3 = Integers.rotateLeft(i31, 27);
            int iRotateLeft6 = Integers.rotateLeft(i30, 30);
            iBigEndianToInt = i33;
            iBigEndianToInt4 = iRotateLeft6;
        }
    }

    @Override // org.bouncycastle.crypto.BlockCipher
    public String getAlgorithmName() {
        return "Noekeon";
    }

    @Override // org.bouncycastle.crypto.BlockCipher
    public int getBlockSize() {
        return 16;
    }

    @Override // org.bouncycastle.crypto.BlockCipher
    public void init(boolean z10, CipherParameters cipherParameters) {
        if (!(cipherParameters instanceof KeyParameter)) {
            C16412h0.m82600a("invalid parameter passed to Noekeon init - ".concat(cipherParameters.getClass().getName()));
            return;
        }
        byte[] key = ((KeyParameter) cipherParameters).getKey();
        if (key.length != 16) {
            C16412h0.m82600a("Key length not 128 bits.");
            return;
        }
        Pack.bigEndianToInt(key, 0, this.f88017k, 0, 4);
        if (!z10) {
            int[] iArr = this.f88017k;
            int i10 = iArr[0];
            int i11 = iArr[1];
            int i12 = iArr[2];
            int i13 = iArr[3];
            int i14 = i10 ^ i12;
            int iRotateLeft = i14 ^ (Integers.rotateLeft(i14, 8) ^ Integers.rotateLeft(i14, 24));
            int i15 = i11 ^ i13;
            int iRotateLeft2 = (Integers.rotateLeft(i15, 8) ^ Integers.rotateLeft(i15, 24)) ^ i15;
            int i16 = i11 ^ iRotateLeft;
            int i17 = i13 ^ iRotateLeft;
            int[] iArr2 = this.f88017k;
            iArr2[0] = i10 ^ iRotateLeft2;
            iArr2[1] = i16;
            iArr2[2] = i12 ^ iRotateLeft2;
            iArr2[3] = i17;
        }
        this._forEncryption = z10;
        this._initialised = true;
    }

    @Override // org.bouncycastle.crypto.BlockCipher
    public int processBlock(byte[] bArr, int i10, byte[] bArr2, int i11) {
        if (!this._initialised) {
            C17175a.m84766a(getAlgorithmName(), " not initialised");
            return 0;
        }
        if (i10 > bArr.length - 16) {
            C17176b.m84767a("input buffer too short");
            return 0;
        }
        if (i11 <= bArr2.length - 16) {
            return this._forEncryption ? encryptBlock(bArr, i10, bArr2, i11) : decryptBlock(bArr, i10, bArr2, i11);
        }
        C17170a.m84760a("output buffer too short");
        return 0;
    }

    @Override // org.bouncycastle.crypto.BlockCipher
    public void reset() {
    }
}
