package org.bouncycastle.crypto;

import org.bouncycastle.crypto.fpe.C17170a;
import org.bouncycastle.crypto.macs.C17176b;

/* JADX INFO: loaded from: classes5.dex */
public abstract class StreamBlockCipher implements BlockCipher, StreamCipher {
    private final BlockCipher cipher;

    public StreamBlockCipher(BlockCipher blockCipher) {
        this.cipher = blockCipher;
    }

    public abstract byte calculateByte(byte b10);

    public BlockCipher getUnderlyingCipher() {
        return this.cipher;
    }

    @Override // org.bouncycastle.crypto.StreamCipher
    public int processBytes(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) throws DataLengthException {
        int i13 = i10 + i11;
        if (i13 > bArr.length) {
            C17176b.m84767a("input buffer too small");
            return 0;
        }
        if (i12 + i11 > bArr2.length) {
            C17170a.m84760a("output buffer too short");
            return 0;
        }
        while (i10 < i13) {
            bArr2[i12] = calculateByte(bArr[i10]);
            i12++;
            i10++;
        }
        return i11;
    }

    @Override // org.bouncycastle.crypto.StreamCipher
    public final byte returnByte(byte b10) {
        return calculateByte(b10);
    }
}
