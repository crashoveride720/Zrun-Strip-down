package org.bouncycastle.crypto.digests;

import org.bouncycastle.crypto.ExtendedDigest;
import org.bouncycastle.util.Memoable;
import org.bouncycastle.util.Pack;

/* JADX INFO: loaded from: classes5.dex */
public abstract class LongDigest implements ExtendedDigest, Memoable, EncodableDigest {
    private static final int BYTE_LENGTH = 128;

    /* JADX INFO: renamed from: K */
    static final long[] f87834K = {4794697086780616226L, 8158064640168781261L, -5349999486874862801L, -1606136188198331460L, 4131703408338449720L, 6480981068601479193L, -7908458776815382629L, -6116909921290321640L, -2880145864133508542L, 1334009975649890238L, 2608012711638119052L, 6128411473006802146L, 8268148722764581231L, -9160688886553864527L, -7215885187991268811L, -4495734319001033068L, -1973867731355612462L, -1171420211273849373L, 1135362057144423861L, 2597628984639134821L, 3308224258029322869L, 5365058923640841347L, 6679025012923562964L, 8573033837759648693L, -7476448914759557205L, -6327057829258317296L, -5763719355590565569L, -4658551843659510044L, -4116276920077217854L, -3051310485924567259L, 489312712824947311L, 1452737877330783856L, 2861767655752347644L, 3322285676063803686L, 5560940570517711597L, 5996557281743188959L, 7280758554555802590L, 8532644243296465576L, -9096487096722542874L, -7894198246740708037L, -6719396339535248540L, -6333637450476146687L, -4446306890439682159L, -4076793802049405392L, -3345356375505022440L, -2983346525034927856L, -860691631967231958L, 1182934255886127544L, 1847814050463011016L, 2177327727835720531L, 2830643537854262169L, 3796741975233480872L, 4115178125766777443L, 5681478168544905931L, 6601373596472566643L, 7507060721942968483L, 8399075790359081724L, 8693463985226723168L, -8878714635349349518L, -8302665154208450068L, -8016688836872298968L, -6606660893046293015L, -4685533653050689259L, -4147400797238176981L, -3880063495543823972L, -3348786107499101689L, -1523767162380948706L, -757361751448694408L, 500013540394364858L, 748580250866718886L, 1242879168328830382L, 1977374033974150939L, 2944078676154940804L, 3659926193048069267L, 4368137639120453308L, 4836135668995329356L, 5532061633213252278L, 6448918945643986474L, 6902733635092675308L, 7801388544844847127L};

    /* JADX INFO: renamed from: H1 */
    protected long f87835H1;

    /* JADX INFO: renamed from: H2 */
    protected long f87836H2;

    /* JADX INFO: renamed from: H3 */
    protected long f87837H3;

    /* JADX INFO: renamed from: H4 */
    protected long f87838H4;

    /* JADX INFO: renamed from: H5 */
    protected long f87839H5;

    /* JADX INFO: renamed from: H6 */
    protected long f87840H6;

    /* JADX INFO: renamed from: H7 */
    protected long f87841H7;

    /* JADX INFO: renamed from: H8 */
    protected long f87842H8;

    /* JADX INFO: renamed from: W */
    private long[] f87843W;
    private long byteCount1;
    private long byteCount2;
    private int wOff;
    private byte[] xBuf;
    private int xBufOff;

    public LongDigest() {
        this.xBuf = new byte[8];
        this.f87843W = new long[80];
        this.xBufOff = 0;
        reset();
    }

    /* JADX INFO: renamed from: Ch */
    private long m84675Ch(long j10, long j11, long j12) {
        return ((~j10) & j12) ^ (j11 & j10);
    }

    private long Maj(long j10, long j11, long j12) {
        return ((j10 & j12) ^ (j10 & j11)) ^ (j11 & j12);
    }

    private long Sigma0(long j10) {
        return (j10 >>> 7) ^ (((j10 << 63) | (j10 >>> 1)) ^ ((j10 << 56) | (j10 >>> 8)));
    }

    private long Sigma1(long j10) {
        return (j10 >>> 6) ^ (((j10 << 45) | (j10 >>> 19)) ^ ((j10 << 3) | (j10 >>> 61)));
    }

    private long Sum0(long j10) {
        return ((j10 >>> 39) | (j10 << 25)) ^ (((j10 << 36) | (j10 >>> 28)) ^ ((j10 << 30) | (j10 >>> 34)));
    }

    private long Sum1(long j10) {
        return ((j10 >>> 41) | (j10 << 23)) ^ (((j10 << 50) | (j10 >>> 14)) ^ ((j10 << 46) | (j10 >>> 18)));
    }

    private void adjustByteCounts() {
        long j10 = this.byteCount1;
        if (j10 > 2305843009213693951L) {
            this.byteCount2 += j10 >>> 61;
            this.byteCount1 = j10 & 2305843009213693951L;
        }
    }

    public void copyIn(LongDigest longDigest) {
        byte[] bArr = longDigest.xBuf;
        System.arraycopy(bArr, 0, this.xBuf, 0, bArr.length);
        this.xBufOff = longDigest.xBufOff;
        this.byteCount1 = longDigest.byteCount1;
        this.byteCount2 = longDigest.byteCount2;
        this.f87835H1 = longDigest.f87835H1;
        this.f87836H2 = longDigest.f87836H2;
        this.f87837H3 = longDigest.f87837H3;
        this.f87838H4 = longDigest.f87838H4;
        this.f87839H5 = longDigest.f87839H5;
        this.f87840H6 = longDigest.f87840H6;
        this.f87841H7 = longDigest.f87841H7;
        this.f87842H8 = longDigest.f87842H8;
        long[] jArr = longDigest.f87843W;
        System.arraycopy(jArr, 0, this.f87843W, 0, jArr.length);
        this.wOff = longDigest.wOff;
    }

    public void finish() {
        adjustByteCounts();
        long j10 = this.byteCount1 << 3;
        long j11 = this.byteCount2;
        byte b10 = -128;
        while (true) {
            update(b10);
            if (this.xBufOff == 0) {
                processLength(j10, j11);
                processBlock();
                return;
            }
            b10 = 0;
        }
    }

    @Override // org.bouncycastle.crypto.ExtendedDigest
    public int getByteLength() {
        return 128;
    }

    public int getEncodedStateSize() {
        return (this.wOff * 8) + 96;
    }

    public void populateState(byte[] bArr) {
        System.arraycopy(this.xBuf, 0, bArr, 0, this.xBufOff);
        Pack.intToBigEndian(this.xBufOff, bArr, 8);
        Pack.longToBigEndian(this.byteCount1, bArr, 12);
        Pack.longToBigEndian(this.byteCount2, bArr, 20);
        Pack.longToBigEndian(this.f87835H1, bArr, 28);
        Pack.longToBigEndian(this.f87836H2, bArr, 36);
        Pack.longToBigEndian(this.f87837H3, bArr, 44);
        Pack.longToBigEndian(this.f87838H4, bArr, 52);
        Pack.longToBigEndian(this.f87839H5, bArr, 60);
        Pack.longToBigEndian(this.f87840H6, bArr, 68);
        Pack.longToBigEndian(this.f87841H7, bArr, 76);
        Pack.longToBigEndian(this.f87842H8, bArr, 84);
        Pack.intToBigEndian(this.wOff, bArr, 92);
        for (int i10 = 0; i10 < this.wOff; i10++) {
            Pack.longToBigEndian(this.f87843W[i10], bArr, (i10 * 8) + 96);
        }
    }

    public void processBlock() {
        adjustByteCounts();
        for (int i10 = 16; i10 <= 79; i10++) {
            long[] jArr = this.f87843W;
            long jSigma1 = Sigma1(jArr[i10 - 2]);
            long[] jArr2 = this.f87843W;
            jArr[i10] = jSigma1 + jArr2[i10 - 7] + Sigma0(jArr2[i10 - 15]) + this.f87843W[i10 - 16];
        }
        long j10 = this.f87835H1;
        long j11 = this.f87836H2;
        long j12 = this.f87837H3;
        long j13 = this.f87838H4;
        long j14 = this.f87839H5;
        long j15 = j13;
        long j16 = this.f87840H6;
        int i11 = 0;
        int i12 = 0;
        long j17 = j12;
        long j18 = this.f87841H7;
        long j19 = this.f87842H8;
        long jSum0 = j10;
        long j20 = j14;
        long j21 = j11;
        while (i11 < 10) {
            long j22 = j16;
            long j23 = j20;
            long j24 = j18;
            long jSum1 = Sum1(j20) + m84675Ch(j20, j22, j18);
            long[] jArr3 = f87834K;
            int i13 = i12 + 1;
            long j25 = j19 + jSum1 + jArr3[i12] + this.f87843W[i12];
            long j26 = j15 + j25;
            long j27 = jSum0;
            long j28 = j21;
            long j29 = j17;
            long jSum2 = j25 + Sum0(jSum0) + Maj(j27, j28, j29);
            int i14 = i12 + 2;
            long jSum3 = j24 + Sum1(j26) + m84675Ch(j26, j23, j22) + jArr3[i13] + this.f87843W[i13];
            long j30 = j29 + jSum3;
            long jSum4 = jSum3 + Sum0(jSum2) + Maj(jSum2, j27, j28);
            int i15 = i12 + 3;
            long jSum5 = j22 + Sum1(j30) + m84675Ch(j30, j26, j23) + jArr3[i14] + this.f87843W[i14];
            long j31 = j28 + jSum5;
            long jSum6 = jSum5 + Sum0(jSum4) + Maj(jSum4, jSum2, j27);
            int i16 = i12 + 4;
            long jSum7 = j23 + Sum1(j31) + m84675Ch(j31, j30, j26) + jArr3[i15] + this.f87843W[i15];
            long j32 = j27 + jSum7;
            long jSum8 = jSum7 + Sum0(jSum6) + Maj(jSum6, jSum4, jSum2);
            int i17 = i12 + 5;
            long jSum9 = j26 + Sum1(j32) + m84675Ch(j32, j31, j30) + jArr3[i16] + this.f87843W[i16];
            long j33 = jSum2 + jSum9;
            long jSum10 = jSum9 + Sum0(jSum8) + Maj(jSum8, jSum6, jSum4);
            int i18 = i12 + 6;
            long jSum11 = j30 + Sum1(j33) + m84675Ch(j33, j32, j31) + jArr3[i17] + this.f87843W[i17];
            long j34 = jSum4 + jSum11;
            long jSum12 = jSum11 + Sum0(jSum10) + Maj(jSum10, jSum8, jSum6);
            int i19 = i12 + 7;
            long jSum13 = j31 + Sum1(j34) + m84675Ch(j34, j33, j32) + jArr3[i18] + this.f87843W[i18];
            long j35 = jSum6 + jSum13;
            long jSum14 = jSum13 + Sum0(jSum12) + Maj(jSum12, jSum10, jSum8);
            i12 += 8;
            long jSum15 = j32 + Sum1(j35) + m84675Ch(j35, j34, j33) + jArr3[i19] + this.f87843W[i19];
            long j36 = jSum8 + jSum15;
            jSum0 = jSum15 + Sum0(jSum14) + Maj(jSum14, jSum12, jSum10);
            i11++;
            j21 = jSum14;
            j20 = j36;
            j17 = jSum12;
            j19 = j33;
            j16 = j35;
            j18 = j34;
            j15 = jSum10;
        }
        this.f87835H1 += jSum0;
        this.f87836H2 += j21;
        this.f87837H3 += j17;
        this.f87838H4 += j15;
        this.f87839H5 += j20;
        this.f87840H6 += j16;
        this.f87841H7 += j18;
        this.f87842H8 += j19;
        this.wOff = 0;
        for (int i20 = 0; i20 < 16; i20++) {
            this.f87843W[i20] = 0;
        }
    }

    public void processLength(long j10, long j11) {
        if (this.wOff > 14) {
            processBlock();
        }
        long[] jArr = this.f87843W;
        jArr[14] = j11;
        jArr[15] = j10;
    }

    public void processWord(byte[] bArr, int i10) {
        this.f87843W[this.wOff] = Pack.bigEndianToLong(bArr, i10);
        int i11 = this.wOff + 1;
        this.wOff = i11;
        if (i11 == 16) {
            processBlock();
        }
    }

    @Override // org.bouncycastle.crypto.Digest
    public void reset() {
        this.byteCount1 = 0L;
        this.byteCount2 = 0L;
        int i10 = 0;
        this.xBufOff = 0;
        int i11 = 0;
        while (true) {
            byte[] bArr = this.xBuf;
            if (i11 >= bArr.length) {
                break;
            }
            bArr[i11] = 0;
            i11++;
        }
        this.wOff = 0;
        while (true) {
            long[] jArr = this.f87843W;
            if (i10 == jArr.length) {
                return;
            }
            jArr[i10] = 0;
            i10++;
        }
    }

    public void restoreState(byte[] bArr) {
        int iBigEndianToInt = Pack.bigEndianToInt(bArr, 8);
        this.xBufOff = iBigEndianToInt;
        System.arraycopy(bArr, 0, this.xBuf, 0, iBigEndianToInt);
        this.byteCount1 = Pack.bigEndianToLong(bArr, 12);
        this.byteCount2 = Pack.bigEndianToLong(bArr, 20);
        this.f87835H1 = Pack.bigEndianToLong(bArr, 28);
        this.f87836H2 = Pack.bigEndianToLong(bArr, 36);
        this.f87837H3 = Pack.bigEndianToLong(bArr, 44);
        this.f87838H4 = Pack.bigEndianToLong(bArr, 52);
        this.f87839H5 = Pack.bigEndianToLong(bArr, 60);
        this.f87840H6 = Pack.bigEndianToLong(bArr, 68);
        this.f87841H7 = Pack.bigEndianToLong(bArr, 76);
        this.f87842H8 = Pack.bigEndianToLong(bArr, 84);
        this.wOff = Pack.bigEndianToInt(bArr, 92);
        for (int i10 = 0; i10 < this.wOff; i10++) {
            this.f87843W[i10] = Pack.bigEndianToLong(bArr, (i10 * 8) + 96);
        }
    }

    @Override // org.bouncycastle.crypto.Digest
    public void update(byte[] bArr, int i10, int i11) {
        while (this.xBufOff != 0 && i11 > 0) {
            update(bArr[i10]);
            i10++;
            i11--;
        }
        while (i11 > this.xBuf.length) {
            processWord(bArr, i10);
            byte[] bArr2 = this.xBuf;
            i10 += bArr2.length;
            i11 -= bArr2.length;
            this.byteCount1 += (long) bArr2.length;
        }
        while (i11 > 0) {
            update(bArr[i10]);
            i10++;
            i11--;
        }
    }

    public LongDigest(LongDigest longDigest) {
        this.xBuf = new byte[8];
        this.f87843W = new long[80];
        copyIn(longDigest);
    }

    @Override // org.bouncycastle.crypto.Digest
    public void update(byte b10) {
        byte[] bArr = this.xBuf;
        int i10 = this.xBufOff;
        int i11 = i10 + 1;
        this.xBufOff = i11;
        bArr[i10] = b10;
        if (i11 == bArr.length) {
            processWord(bArr, 0);
            this.xBufOff = 0;
        }
        this.byteCount1++;
    }
}
