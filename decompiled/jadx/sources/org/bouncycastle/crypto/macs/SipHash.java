package org.bouncycastle.crypto.macs;

import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.Mac;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.util.Pack;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes5.dex */
public class SipHash implements Mac {

    /* JADX INFO: renamed from: c */
    protected final int f88102c;

    /* JADX INFO: renamed from: d */
    protected final int f88103d;

    /* JADX INFO: renamed from: k0 */
    protected long f88104k0;

    /* JADX INFO: renamed from: k1 */
    protected long f88105k1;

    /* JADX INFO: renamed from: m */
    protected long f88106m;

    /* JADX INFO: renamed from: v0 */
    protected long f88107v0;

    /* JADX INFO: renamed from: v1 */
    protected long f88108v1;

    /* JADX INFO: renamed from: v2 */
    protected long f88109v2;

    /* JADX INFO: renamed from: v3 */
    protected long f88110v3;
    protected int wordCount;
    protected int wordPos;

    public SipHash() {
        this.f88106m = 0L;
        this.wordPos = 0;
        this.wordCount = 0;
        this.f88102c = 2;
        this.f88103d = 4;
    }

    public static long rotateLeft(long j10, int i10) {
        return (j10 >>> (-i10)) | (j10 << i10);
    }

    public void applySipRounds(int i10) {
        long jRotateLeft = this.f88107v0;
        long jRotateLeft2 = this.f88108v1;
        long jRotateLeft3 = this.f88109v2;
        long jRotateLeft4 = this.f88110v3;
        for (int i11 = 0; i11 < i10; i11++) {
            long j10 = jRotateLeft + jRotateLeft2;
            long j11 = jRotateLeft3 + jRotateLeft4;
            long jRotateLeft5 = rotateLeft(jRotateLeft2, 13) ^ j10;
            long jRotateLeft6 = rotateLeft(jRotateLeft4, 16) ^ j11;
            long j12 = j11 + jRotateLeft5;
            jRotateLeft = rotateLeft(j10, 32) + jRotateLeft6;
            jRotateLeft2 = rotateLeft(jRotateLeft5, 17) ^ j12;
            jRotateLeft4 = rotateLeft(jRotateLeft6, 21) ^ jRotateLeft;
            jRotateLeft3 = rotateLeft(j12, 32);
        }
        this.f88107v0 = jRotateLeft;
        this.f88108v1 = jRotateLeft2;
        this.f88109v2 = jRotateLeft3;
        this.f88110v3 = jRotateLeft4;
    }

    public long doFinal() throws IllegalStateException, DataLengthException {
        long j10 = this.f88106m;
        int i10 = this.wordPos;
        this.f88106m = ((j10 >>> ((7 - i10) << 3)) >>> 8) | ((((long) ((this.wordCount << 3) + i10)) & 255) << 56);
        processMessageWord();
        this.f88109v2 ^= 255;
        applySipRounds(this.f88103d);
        long j11 = ((this.f88107v0 ^ this.f88108v1) ^ this.f88109v2) ^ this.f88110v3;
        reset();
        return j11;
    }

    @Override // org.bouncycastle.crypto.Mac
    public String getAlgorithmName() {
        return "SipHash-" + this.f88102c + "-" + this.f88103d;
    }

    @Override // org.bouncycastle.crypto.Mac
    public int getMacSize() {
        return 8;
    }

    @Override // org.bouncycastle.crypto.Mac
    public void init(CipherParameters cipherParameters) throws IllegalArgumentException {
        if (!(cipherParameters instanceof KeyParameter)) {
            C16412h0.m82600a("'params' must be an instance of KeyParameter");
            return;
        }
        byte[] key = ((KeyParameter) cipherParameters).getKey();
        if (key.length != 16) {
            C16412h0.m82600a("'params' must be a 128-bit key");
            return;
        }
        this.f88104k0 = Pack.littleEndianToLong(key, 0);
        this.f88105k1 = Pack.littleEndianToLong(key, 8);
        reset();
    }

    public void processMessageWord() {
        this.wordCount++;
        this.f88110v3 ^= this.f88106m;
        applySipRounds(this.f88102c);
        this.f88107v0 ^= this.f88106m;
    }

    @Override // org.bouncycastle.crypto.Mac
    public void reset() {
        long j10 = this.f88104k0;
        this.f88107v0 = 8317987319222330741L ^ j10;
        long j11 = this.f88105k1;
        this.f88108v1 = 7237128888997146477L ^ j11;
        this.f88109v2 = j10 ^ 7816392313619706465L;
        this.f88110v3 = 8387220255154660723L ^ j11;
        this.f88106m = 0L;
        this.wordPos = 0;
        this.wordCount = 0;
    }

    @Override // org.bouncycastle.crypto.Mac
    public void update(byte[] bArr, int i10, int i11) throws IllegalStateException, DataLengthException {
        int i12 = i11 & (-8);
        int i13 = this.wordPos;
        char c10 = '8';
        long j10 = 255;
        int i14 = 0;
        if (i13 == 0) {
            while (i14 < i12) {
                this.f88106m = Pack.littleEndianToLong(bArr, i10 + i14);
                processMessageWord();
                i14 += 8;
            }
            while (i14 < i11) {
                long j11 = this.f88106m >>> 8;
                this.f88106m = j11;
                this.f88106m = j11 | ((((long) bArr[i10 + i14]) & 255) << 56);
                i14++;
            }
            this.wordPos = i11 - i12;
            return;
        }
        int i15 = i13 << 3;
        int i16 = 0;
        while (i16 < i12) {
            long jLittleEndianToLong = Pack.littleEndianToLong(bArr, i10 + i16);
            this.f88106m = (this.f88106m >>> (-i15)) | (jLittleEndianToLong << i15);
            processMessageWord();
            this.f88106m = jLittleEndianToLong;
            i16 += 8;
            c10 = c10;
            j10 = j10;
        }
        char c11 = c10;
        long j12 = j10;
        while (i16 < i11) {
            long j13 = this.f88106m >>> 8;
            this.f88106m = j13;
            this.f88106m = j13 | ((((long) bArr[i10 + i16]) & j12) << c11);
            int i17 = this.wordPos + 1;
            this.wordPos = i17;
            if (i17 == 8) {
                processMessageWord();
                this.wordPos = 0;
            }
            i16++;
        }
    }

    public SipHash(int i10, int i11) {
        this.f88106m = 0L;
        this.wordPos = 0;
        this.wordCount = 0;
        this.f88102c = i10;
        this.f88103d = i11;
    }

    @Override // org.bouncycastle.crypto.Mac
    public int doFinal(byte[] bArr, int i10) throws IllegalStateException, DataLengthException {
        Pack.longToLittleEndian(doFinal(), bArr, i10);
        return 8;
    }

    @Override // org.bouncycastle.crypto.Mac
    public void update(byte b10) throws IllegalStateException {
        this.f88106m = (this.f88106m >>> 8) | ((((long) b10) & 255) << 56);
        int i10 = this.wordPos + 1;
        this.wordPos = i10;
        if (i10 == 8) {
            processMessageWord();
            this.wordPos = 0;
        }
    }
}
