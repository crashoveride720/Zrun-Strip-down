package org.bouncycastle.pqc.crypto.gmss;

import java.lang.reflect.Array;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.pqc.crypto.gmss.util.GMSSRandom;
import org.bouncycastle.util.encoders.Hex;

/* JADX INFO: loaded from: classes5.dex */
public class GMSSRootSig {
    private long big8;
    private int checksum;
    private int counter;
    private GMSSRandom gmssRandom;
    private byte[] hash;
    private int height;

    /* JADX INFO: renamed from: ii */
    private int f88487ii;

    /* JADX INFO: renamed from: k */
    private int f88488k;
    private int keysize;
    private int mdsize;
    private Digest messDigestOTS;
    private int messagesize;
    private byte[] privateKeyOTS;

    /* JADX INFO: renamed from: r */
    private int f88489r;
    private byte[] seed;
    private byte[] sign;
    private int steps;
    private int test;
    private long test8;

    /* JADX INFO: renamed from: w */
    private int f88490w;

    public GMSSRootSig(Digest digest, byte[][] bArr, int[] iArr) {
        this.messDigestOTS = digest;
        this.gmssRandom = new GMSSRandom(digest);
        this.counter = iArr[0];
        this.test = iArr[1];
        this.f88487ii = iArr[2];
        this.f88489r = iArr[3];
        this.steps = iArr[4];
        this.keysize = iArr[5];
        this.height = iArr[6];
        this.f88490w = iArr[7];
        this.checksum = iArr[8];
        int digestSize = this.messDigestOTS.getDigestSize();
        this.mdsize = digestSize;
        int i10 = this.f88490w;
        this.f88488k = (1 << i10) - 1;
        this.messagesize = (int) Math.ceil(((double) (digestSize << 3)) / ((double) i10));
        this.privateKeyOTS = bArr[0];
        this.seed = bArr[1];
        this.hash = bArr[2];
        this.sign = bArr[3];
        byte[] bArr2 = bArr[4];
        this.test8 = (((long) (bArr2[2] & 255)) << 16) | ((long) (bArr2[0] & 255)) | (((long) (bArr2[1] & 255)) << 8) | (((long) (bArr2[3] & 255)) << 24) | (((long) (bArr2[4] & 255)) << 32) | (((long) (bArr2[5] & 255)) << 40) | (((long) (bArr2[6] & 255)) << 48) | (((long) (bArr2[7] & 255)) << 56);
        this.big8 = (((long) (bArr2[15] & 255)) << 56) | ((long) (bArr2[8] & 255)) | (((long) (bArr2[9] & 255)) << 8) | (((long) (bArr2[10] & 255)) << 16) | (((long) (bArr2[11] & 255)) << 24) | (((long) (bArr2[12] & 255)) << 32) | (((long) (bArr2[13] & 255)) << 40) | (((long) (bArr2[14] & 255)) << 48);
    }

    private void oneStep() {
        long j10;
        int i10 = this.f88490w;
        if (8 % i10 == 0) {
            int i11 = this.test;
            if (i11 == 0) {
                this.privateKeyOTS = this.gmssRandom.nextSeed(this.seed);
                int i12 = this.f88487ii;
                if (i12 < this.mdsize) {
                    byte[] bArr = this.hash;
                    byte b10 = bArr[i12];
                    this.test = this.f88488k & b10;
                    bArr[i12] = (byte) (b10 >>> this.f88490w);
                } else {
                    int i13 = this.checksum;
                    this.test = this.f88488k & i13;
                    this.checksum = i13 >>> this.f88490w;
                }
            } else if (i11 > 0) {
                Digest digest = this.messDigestOTS;
                byte[] bArr2 = this.privateKeyOTS;
                digest.update(bArr2, 0, bArr2.length);
                byte[] bArr3 = new byte[this.messDigestOTS.getDigestSize()];
                this.privateKeyOTS = bArr3;
                this.messDigestOTS.doFinal(bArr3, 0);
                this.test--;
            }
            if (this.test == 0) {
                byte[] bArr4 = this.privateKeyOTS;
                byte[] bArr5 = this.sign;
                int i14 = this.counter;
                int i15 = this.mdsize;
                System.arraycopy(bArr4, 0, bArr5, i14 * i15, i15);
                int i16 = this.counter + 1;
                this.counter = i16;
                if (i16 % (8 / this.f88490w) == 0) {
                    this.f88487ii++;
                    return;
                }
                return;
            }
            return;
        }
        if (i10 < 8) {
            int i17 = this.test;
            if (i17 == 0) {
                int i18 = this.counter;
                if (i18 % 8 == 0) {
                    int i19 = this.f88487ii;
                    int i20 = this.mdsize;
                    if (i19 < i20) {
                        this.big8 = 0L;
                        if (i18 < ((i20 / i10) << 3)) {
                            for (int i21 = 0; i21 < this.f88490w; i21++) {
                                long j11 = this.big8;
                                byte[] bArr6 = this.hash;
                                int i22 = this.f88487ii;
                                this.big8 = j11 ^ ((long) ((bArr6[i22] & 255) << (i21 << 3)));
                                this.f88487ii = i22 + 1;
                            }
                        } else {
                            for (int i23 = 0; i23 < this.mdsize % this.f88490w; i23++) {
                                long j12 = this.big8;
                                byte[] bArr7 = this.hash;
                                int i24 = this.f88487ii;
                                this.big8 = j12 ^ ((long) ((bArr7[i24] & 255) << (i23 << 3)));
                                this.f88487ii = i24 + 1;
                            }
                        }
                    }
                }
                if (this.counter == this.messagesize) {
                    this.big8 = this.checksum;
                }
                this.test = (int) (this.big8 & ((long) this.f88488k));
                this.privateKeyOTS = this.gmssRandom.nextSeed(this.seed);
            } else if (i17 > 0) {
                Digest digest2 = this.messDigestOTS;
                byte[] bArr8 = this.privateKeyOTS;
                digest2.update(bArr8, 0, bArr8.length);
                byte[] bArr9 = new byte[this.messDigestOTS.getDigestSize()];
                this.privateKeyOTS = bArr9;
                this.messDigestOTS.doFinal(bArr9, 0);
                this.test--;
            }
            if (this.test == 0) {
                byte[] bArr10 = this.privateKeyOTS;
                byte[] bArr11 = this.sign;
                int i25 = this.counter;
                int i26 = this.mdsize;
                System.arraycopy(bArr10, 0, bArr11, i25 * i26, i26);
                this.big8 >>>= this.f88490w;
                this.counter++;
                return;
            }
            return;
        }
        if (i10 < 57) {
            long j13 = this.test8;
            if (j13 == 0) {
                this.big8 = 0L;
                this.f88487ii = 0;
                int i27 = this.f88489r;
                int i28 = i27 % 8;
                int i29 = i27 >>> 3;
                int i30 = this.mdsize;
                if (i29 < i30) {
                    if (i27 <= (i30 << 3) - i10) {
                        int i31 = i27 + i10;
                        this.f88489r = i31;
                        i30 = (i31 + 7) >>> 3;
                    } else {
                        this.f88489r = i27 + i10;
                    }
                    while (true) {
                        j10 = this.big8;
                        if (i29 >= i30) {
                            break;
                        }
                        int i32 = this.hash[i29] & 255;
                        int i33 = this.f88487ii;
                        this.big8 = j10 ^ ((long) (i32 << (i33 << 3)));
                        this.f88487ii = i33 + 1;
                        i29++;
                    }
                    long j14 = j10 >>> i28;
                    this.big8 = j14;
                    this.test8 = j14 & ((long) this.f88488k);
                } else {
                    int i34 = this.checksum;
                    this.test8 = this.f88488k & i34;
                    this.checksum = i34 >>> i10;
                }
                this.privateKeyOTS = this.gmssRandom.nextSeed(this.seed);
            } else if (j13 > 0) {
                Digest digest3 = this.messDigestOTS;
                byte[] bArr12 = this.privateKeyOTS;
                digest3.update(bArr12, 0, bArr12.length);
                byte[] bArr13 = new byte[this.messDigestOTS.getDigestSize()];
                this.privateKeyOTS = bArr13;
                this.messDigestOTS.doFinal(bArr13, 0);
                this.test8--;
            }
            if (this.test8 == 0) {
                byte[] bArr14 = this.privateKeyOTS;
                byte[] bArr15 = this.sign;
                int i35 = this.counter;
                int i36 = this.mdsize;
                System.arraycopy(bArr14, 0, bArr15, i35 * i36, i36);
                this.counter++;
            }
        }
    }

    public int getLog(int i10) {
        int i11 = 1;
        int i12 = 2;
        while (i12 < i10) {
            i12 <<= 1;
            i11++;
        }
        return i11;
    }

    public byte[] getSig() {
        return this.sign;
    }

    public byte[][] getStatByte() {
        byte[][] bArr = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, 5, this.mdsize);
        bArr[0] = this.privateKeyOTS;
        bArr[1] = this.seed;
        bArr[2] = this.hash;
        bArr[3] = this.sign;
        bArr[4] = getStatLong();
        return bArr;
    }

    public int[] getStatInt() {
        return new int[]{this.counter, this.test, this.f88487ii, this.f88489r, this.steps, this.keysize, this.height, this.f88490w, this.checksum};
    }

    public byte[] getStatLong() {
        long j10 = this.test8;
        long j11 = this.big8;
        return new byte[]{(byte) (j10 & 255), (byte) ((j10 >> 8) & 255), (byte) ((j10 >> 16) & 255), (byte) ((j10 >> 24) & 255), (byte) ((j10 >> 32) & 255), (byte) ((j10 >> 40) & 255), (byte) ((j10 >> 48) & 255), (byte) ((j10 >> 56) & 255), (byte) (j11 & 255), (byte) ((j11 >> 8) & 255), (byte) ((j11 >> 16) & 255), (byte) ((j11 >> 24) & 255), (byte) ((j11 >> 32) & 255), (byte) ((j11 >> 40) & 255), (byte) ((j11 >> 48) & 255), (byte) ((j11 >> 56) & 255)};
    }

    public void initSign(byte[] bArr, byte[] bArr2) {
        int i10;
        int i11;
        this.hash = new byte[this.mdsize];
        this.messDigestOTS.update(bArr2, 0, bArr2.length);
        byte[] bArr3 = new byte[this.messDigestOTS.getDigestSize()];
        this.hash = bArr3;
        this.messDigestOTS.doFinal(bArr3, 0);
        int i12 = this.mdsize;
        byte[] bArr4 = new byte[i12];
        System.arraycopy(this.hash, 0, bArr4, 0, i12);
        int log = getLog((this.messagesize << this.f88490w) + 1);
        int i13 = this.f88490w;
        int i14 = 8;
        if (8 % i13 == 0) {
            int i15 = 8 / i13;
            i10 = 0;
            for (int i16 = 0; i16 < this.mdsize; i16++) {
                for (int i17 = 0; i17 < i15; i17++) {
                    byte b10 = bArr4[i16];
                    i10 += this.f88488k & b10;
                    bArr4[i16] = (byte) (b10 >>> this.f88490w);
                }
            }
            int i18 = (this.messagesize << this.f88490w) - i10;
            this.checksum = i18;
            int i19 = 0;
            while (i19 < log) {
                i10 += this.f88488k & i18;
                int i20 = this.f88490w;
                i18 >>>= i20;
                i19 += i20;
            }
        } else if (i13 < 8) {
            int i21 = this.mdsize / i13;
            int i22 = 0;
            int i23 = 0;
            for (int i24 = 0; i24 < i21; i24++) {
                long j10 = 0;
                for (int i25 = 0; i25 < this.f88490w; i25++) {
                    j10 ^= (long) ((bArr4[i22] & 255) << (i25 << 3));
                    i22++;
                }
                int i26 = 0;
                while (i26 < i14) {
                    i23 += (int) (((long) this.f88488k) & j10);
                    j10 >>>= this.f88490w;
                    i26++;
                    i14 = i14;
                    i21 = i21;
                }
            }
            int i27 = this.mdsize % this.f88490w;
            long j11 = 0;
            for (int i28 = 0; i28 < i27; i28++) {
                j11 ^= (long) ((bArr4[i22] & 255) << (i28 << 3));
                i22++;
            }
            int i29 = i27 << 3;
            int i30 = 0;
            while (i30 < i29) {
                i23 += (int) (((long) this.f88488k) & j11);
                int i31 = this.f88490w;
                j11 >>>= i31;
                i30 += i31;
            }
            int i32 = (this.messagesize << this.f88490w) - i23;
            this.checksum = i32;
            int i33 = 0;
            i10 = i23;
            while (i33 < log) {
                i10 += this.f88488k & i32;
                int i34 = this.f88490w;
                i32 >>>= i34;
                i33 += i34;
            }
        } else if (i13 < 57) {
            int i35 = 0;
            int i36 = 0;
            while (true) {
                i11 = this.mdsize;
                int i37 = this.f88490w;
                if (i35 > (i11 << 3) - i37) {
                    break;
                }
                int i38 = i35 % 8;
                i35 += i37;
                int i39 = (i35 + 7) >>> 3;
                int i40 = 0;
                long j12 = 0;
                for (int i41 = i35 >>> 3; i41 < i39; i41++) {
                    j12 ^= (long) ((bArr4[i41] & 255) << (i40 << 3));
                    i40++;
                }
                i36 = (int) (((long) i36) + ((j12 >>> i38) & ((long) this.f88488k)));
            }
            int i42 = i35 >>> 3;
            if (i42 < i11) {
                int i43 = i35 % 8;
                int i44 = 0;
                long j13 = 0;
                while (i42 < this.mdsize) {
                    j13 ^= (long) ((bArr4[i42] & 255) << (i44 << 3));
                    i44++;
                    i42++;
                }
                i36 = (int) (((long) i36) + ((j13 >>> i43) & ((long) this.f88488k)));
            }
            int i45 = (this.messagesize << this.f88490w) - i36;
            this.checksum = i45;
            int i46 = 0;
            i10 = i36;
            while (i46 < log) {
                i10 += this.f88488k & i45;
                int i47 = this.f88490w;
                i45 >>>= i47;
                i46 += i47;
            }
        } else {
            i10 = 0;
        }
        int iCeil = this.messagesize + ((int) Math.ceil(((double) log) / ((double) this.f88490w)));
        this.keysize = iCeil;
        this.steps = (int) Math.ceil(((double) (iCeil + i10)) / ((double) (1 << this.height)));
        int i48 = this.keysize;
        int i49 = this.mdsize;
        this.sign = new byte[i48 * i49];
        this.counter = 0;
        this.test = 0;
        this.f88487ii = 0;
        this.test8 = 0L;
        this.f88489r = 0;
        this.privateKeyOTS = new byte[i49];
        byte[] bArr5 = new byte[i49];
        this.seed = bArr5;
        System.arraycopy(bArr, 0, bArr5, 0, i49);
    }

    public String toString() {
        String str = "" + this.big8 + "  ";
        int[] statInt = getStatInt();
        byte[][] statByte = getStatByte();
        for (int i10 = 0; i10 < 9; i10++) {
            str = str + statInt[i10] + " ";
        }
        for (int i11 = 0; i11 < 5; i11++) {
            str = str + new String(Hex.encode(statByte[i11])) + " ";
        }
        return str;
    }

    public boolean updateSign() {
        for (int i10 = 0; i10 < this.steps; i10++) {
            if (this.counter < this.keysize) {
                oneStep();
            }
            if (this.counter == this.keysize) {
                return true;
            }
        }
        return false;
    }

    public GMSSRootSig(Digest digest, int i10, int i11) {
        this.messDigestOTS = digest;
        this.gmssRandom = new GMSSRandom(digest);
        int digestSize = this.messDigestOTS.getDigestSize();
        this.mdsize = digestSize;
        this.f88490w = i10;
        this.height = i11;
        this.f88488k = (1 << i10) - 1;
        this.messagesize = (int) Math.ceil(((double) (digestSize << 3)) / ((double) i10));
    }
}
