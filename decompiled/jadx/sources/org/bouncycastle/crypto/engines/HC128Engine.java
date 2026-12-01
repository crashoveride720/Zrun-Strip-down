package org.bouncycastle.crypto.engines;

import com.p259uc.crashsdk.export.LogType;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.StreamCipher;
import org.bouncycastle.crypto.fpe.C17170a;
import org.bouncycastle.crypto.macs.C17175a;
import org.bouncycastle.crypto.macs.C17176b;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.crypto.params.ParametersWithIV;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes5.dex */
public class HC128Engine implements StreamCipher {
    private boolean initialised;

    /* JADX INFO: renamed from: iv */
    private byte[] f88006iv;
    private byte[] key;

    /* JADX INFO: renamed from: p */
    private int[] f88007p = new int[512];

    /* JADX INFO: renamed from: q */
    private int[] f88008q = new int[512];
    private int cnt = 0;
    private byte[] buf = new byte[4];
    private int idx = 0;

    private static int dim(int i10, int i11) {
        return mod512(i10 - i11);
    }

    /* JADX INFO: renamed from: f1 */
    private static int m84734f1(int i10) {
        return (i10 >>> 3) ^ (rotateRight(i10, 7) ^ rotateRight(i10, 18));
    }

    /* JADX INFO: renamed from: f2 */
    private static int m84735f2(int i10) {
        return (i10 >>> 10) ^ (rotateRight(i10, 17) ^ rotateRight(i10, 19));
    }

    /* JADX INFO: renamed from: g1 */
    private int m84736g1(int i10, int i11, int i12) {
        return (rotateRight(i10, 10) ^ rotateRight(i12, 23)) + rotateRight(i11, 8);
    }

    /* JADX INFO: renamed from: g2 */
    private int m84737g2(int i10, int i11, int i12) {
        return (rotateLeft(i10, 10) ^ rotateLeft(i12, 23)) + rotateLeft(i11, 8);
    }

    private byte getByte() {
        if (this.idx == 0) {
            int iStep = step();
            byte[] bArr = this.buf;
            bArr[0] = (byte) (iStep & 255);
            bArr[1] = (byte) ((iStep >> 8) & 255);
            bArr[2] = (byte) ((iStep >> 16) & 255);
            bArr[3] = (byte) ((iStep >> 24) & 255);
        }
        byte[] bArr2 = this.buf;
        int i10 = this.idx;
        byte b10 = bArr2[i10];
        this.idx = 3 & (i10 + 1);
        return b10;
    }

    /* JADX INFO: renamed from: h1 */
    private int m84738h1(int i10) {
        int[] iArr = this.f88008q;
        return iArr[i10 & 255] + iArr[((i10 >> 16) & 255) + 256];
    }

    /* JADX INFO: renamed from: h2 */
    private int m84739h2(int i10) {
        int[] iArr = this.f88007p;
        return iArr[i10 & 255] + iArr[((i10 >> 16) & 255) + 256];
    }

    private void init() {
        if (this.key.length != 16) {
            C16412h0.m82600a("The key must be 128 bits long");
            return;
        }
        this.idx = 0;
        this.cnt = 0;
        int[] iArr = new int[1280];
        for (int i10 = 0; i10 < 16; i10++) {
            int i11 = i10 >> 2;
            iArr[i11] = ((this.key[i10] & 255) << ((i10 & 3) * 8)) | iArr[i11];
        }
        System.arraycopy(iArr, 0, iArr, 4, 4);
        int i12 = 0;
        while (true) {
            byte[] bArr = this.f88006iv;
            if (i12 >= bArr.length || i12 >= 16) {
                break;
            }
            int i13 = (i12 >> 2) + 8;
            iArr[i13] = ((bArr[i12] & 255) << ((i12 & 3) * 8)) | iArr[i13];
            i12++;
        }
        System.arraycopy(iArr, 8, iArr, 12, 4);
        for (int i14 = 16; i14 < 1280; i14++) {
            iArr[i14] = m84735f2(iArr[i14 - 2]) + iArr[i14 - 7] + m84734f1(iArr[i14 - 15]) + iArr[i14 - 16] + i14;
        }
        System.arraycopy(iArr, 256, this.f88007p, 0, 512);
        System.arraycopy(iArr, LogType.UNEXP_OTHER, this.f88008q, 0, 512);
        for (int i15 = 0; i15 < 512; i15++) {
            this.f88007p[i15] = step();
        }
        for (int i16 = 0; i16 < 512; i16++) {
            this.f88008q[i16] = step();
        }
        this.cnt = 0;
    }

    private static int mod1024(int i10) {
        return i10 & 1023;
    }

    private static int mod512(int i10) {
        return i10 & 511;
    }

    private static int rotateLeft(int i10, int i11) {
        return (i10 >>> (-i11)) | (i10 << i11);
    }

    private static int rotateRight(int i10, int i11) {
        return (i10 << (-i11)) | (i10 >>> i11);
    }

    private int step() {
        int iM84739h2;
        int i10;
        int iMod512 = mod512(this.cnt);
        if (this.cnt < 512) {
            int[] iArr = this.f88007p;
            iArr[iMod512] = iArr[iMod512] + m84736g1(iArr[dim(iMod512, 3)], this.f88007p[dim(iMod512, 10)], this.f88007p[dim(iMod512, 511)]);
            iM84739h2 = m84738h1(this.f88007p[dim(iMod512, 12)]);
            i10 = this.f88007p[iMod512];
        } else {
            int[] iArr2 = this.f88008q;
            iArr2[iMod512] = iArr2[iMod512] + m84737g2(iArr2[dim(iMod512, 3)], this.f88008q[dim(iMod512, 10)], this.f88008q[dim(iMod512, 511)]);
            iM84739h2 = m84739h2(this.f88008q[dim(iMod512, 12)]);
            i10 = this.f88008q[iMod512];
        }
        int i11 = i10 ^ iM84739h2;
        this.cnt = mod1024(this.cnt + 1);
        return i11;
    }

    @Override // org.bouncycastle.crypto.StreamCipher
    public String getAlgorithmName() {
        return "HC-128";
    }

    @Override // org.bouncycastle.crypto.StreamCipher
    public int processBytes(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) throws DataLengthException {
        if (!this.initialised) {
            C17175a.m84766a(getAlgorithmName(), " not initialised");
            return 0;
        }
        if (i10 + i11 > bArr.length) {
            C17176b.m84767a("input buffer too short");
            return 0;
        }
        if (i12 + i11 > bArr2.length) {
            C17170a.m84760a("output buffer too short");
            return 0;
        }
        for (int i13 = 0; i13 < i11; i13++) {
            bArr2[i12 + i13] = (byte) (bArr[i10 + i13] ^ getByte());
        }
        return i11;
    }

    @Override // org.bouncycastle.crypto.StreamCipher
    public void reset() {
        init();
    }

    @Override // org.bouncycastle.crypto.StreamCipher
    public byte returnByte(byte b10) {
        return (byte) (b10 ^ getByte());
    }

    @Override // org.bouncycastle.crypto.StreamCipher
    public void init(boolean z10, CipherParameters cipherParameters) throws IllegalArgumentException {
        CipherParameters parameters;
        if (cipherParameters instanceof ParametersWithIV) {
            ParametersWithIV parametersWithIV = (ParametersWithIV) cipherParameters;
            this.f88006iv = parametersWithIV.getIV();
            parameters = parametersWithIV.getParameters();
        } else {
            this.f88006iv = new byte[0];
            parameters = cipherParameters;
        }
        if (!(parameters instanceof KeyParameter)) {
            C16412h0.m82600a("Invalid parameter passed to HC128 init - ".concat(cipherParameters.getClass().getName()));
            return;
        }
        this.key = ((KeyParameter) parameters).getKey();
        init();
        this.initialised = true;
    }
}
