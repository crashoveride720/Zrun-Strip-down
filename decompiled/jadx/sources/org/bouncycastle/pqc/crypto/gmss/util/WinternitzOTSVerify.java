package org.bouncycastle.pqc.crypto.gmss.util;

import org.bouncycastle.crypto.Digest;

/* JADX INFO: loaded from: classes5.dex */
public class WinternitzOTSVerify {
    private int mdsize;
    private Digest messDigestOTS;

    /* JADX INFO: renamed from: w */
    private int f88491w;

    public WinternitzOTSVerify(Digest digest, int i10) {
        this.f88491w = i10;
        this.messDigestOTS = digest;
        this.mdsize = digest.getDigestSize();
    }

    private void hashSignatureBlock(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) {
        if (i11 < 1) {
            System.arraycopy(bArr, i10, bArr2, i12, this.mdsize);
            return;
        }
        this.messDigestOTS.update(bArr, i10, this.mdsize);
        while (true) {
            this.messDigestOTS.doFinal(bArr2, i12);
            i11--;
            if (i11 <= 0) {
                return;
            } else {
                this.messDigestOTS.update(bArr2, i12, this.mdsize);
            }
        }
    }

    public byte[] Verify(byte[] bArr, byte[] bArr2) {
        int i10;
        int i11;
        int i12;
        int i13 = this.mdsize;
        byte[] bArr3 = new byte[i13];
        int i14 = 0;
        this.messDigestOTS.update(bArr, 0, bArr.length);
        this.messDigestOTS.doFinal(bArr3, 0);
        int i15 = this.mdsize << 3;
        int i16 = this.f88491w;
        int i17 = (i15 + (i16 - 1)) / i16;
        boolean z10 = true;
        int log = getLog((i17 << i16) + 1);
        int i18 = this.f88491w;
        int i19 = this.mdsize;
        int i20 = i19 * ((((log + i18) - 1) / i18) + i17);
        if (i20 != bArr2.length) {
            return null;
        }
        byte[] bArr4 = new byte[i20];
        char c10 = '\b';
        if (8 % i18 == 0) {
            int i21 = 8 / i18;
            int i22 = (1 << i18) - 1;
            int i23 = 0;
            int i24 = 0;
            int i25 = 0;
            while (i25 < i13) {
                int i26 = i24;
                int i27 = 0;
                while (i27 < i21) {
                    int i28 = bArr3[i25] & i22;
                    int i29 = i23 + i28;
                    int i30 = this.mdsize;
                    hashSignatureBlock(bArr2, i26 * i30, i22 - i28, bArr4, i30 * i26);
                    bArr3[i25] = (byte) (bArr3[i25] >>> this.f88491w);
                    i26++;
                    i27++;
                    i23 = i29;
                }
                i25++;
                i24 = i26;
            }
            int i31 = (i17 << this.f88491w) - i23;
            int i32 = i24;
            int i33 = 0;
            while (i33 < log) {
                int i34 = this.mdsize;
                hashSignatureBlock(bArr2, i32 * i34, i22 - (i31 & i22), bArr4, i32 * i34);
                int i35 = this.f88491w;
                i31 >>>= i35;
                i32++;
                i33 += i35;
            }
        } else {
            if (i18 >= 8) {
                if (i18 < 57) {
                    int i36 = (i19 << 3) - i18;
                    int i37 = (1 << i18) - 1;
                    byte[] bArr5 = new byte[i19];
                    int i38 = 0;
                    int i39 = 0;
                    int i40 = 0;
                    while (i38 <= i36) {
                        int i41 = i38 >>> 3;
                        int i42 = i38 % 8;
                        char c11 = c10;
                        i38 += this.f88491w;
                        int i43 = (i38 + 7) >>> 3;
                        int i44 = i14;
                        int i45 = i41;
                        long j10 = 0;
                        while (true) {
                            i12 = i36;
                            if (i45 >= i43) {
                                break;
                            }
                            j10 ^= (long) ((bArr3[i45] & 255) << (i44 << 3));
                            i44++;
                            i45++;
                            i36 = i12;
                            bArr3 = bArr3;
                        }
                        byte[] bArr6 = bArr3;
                        long j11 = i37;
                        long j12 = (j10 >>> i42) & j11;
                        i39 = (int) (((long) i39) + j12);
                        int i46 = this.mdsize;
                        System.arraycopy(bArr2, i40 * i46, bArr5, 0, i46);
                        while (j12 < j11) {
                            this.messDigestOTS.update(bArr5, 0, i19);
                            this.messDigestOTS.doFinal(bArr5, 0);
                            j12++;
                        }
                        int i47 = this.mdsize;
                        System.arraycopy(bArr5, 0, bArr4, i40 * i47, i47);
                        i40++;
                        c10 = c11;
                        i36 = i12;
                        bArr3 = bArr6;
                        i14 = 0;
                    }
                    byte[] bArr7 = bArr3;
                    int i48 = i38 >>> 3;
                    if (i48 < this.mdsize) {
                        int i49 = i38 % 8;
                        int i50 = 0;
                        long j13 = 0;
                        while (true) {
                            i11 = this.mdsize;
                            if (i48 >= i11) {
                                break;
                            }
                            j13 ^= (long) ((bArr7[i48] & 255) << (i50 << 3));
                            i50++;
                            i48++;
                        }
                        long j14 = i37;
                        long j15 = (j13 >>> i49) & j14;
                        i39 = (int) (((long) i39) + j15);
                        System.arraycopy(bArr2, i40 * i11, bArr5, 0, i11);
                        while (j15 < j14) {
                            this.messDigestOTS.update(bArr5, 0, i19);
                            this.messDigestOTS.doFinal(bArr5, 0);
                            j15++;
                        }
                        int i51 = this.mdsize;
                        System.arraycopy(bArr5, 0, bArr4, i40 * i51, i51);
                        i40++;
                    }
                    int i52 = (i17 << this.f88491w) - i39;
                    int i53 = 0;
                    while (i53 < log) {
                        int i54 = this.mdsize;
                        System.arraycopy(bArr2, i40 * i54, bArr5, 0, i54);
                        int i55 = i40;
                        for (long j16 = i52 & i37; j16 < i37; j16++) {
                            this.messDigestOTS.update(bArr5, 0, i19);
                            this.messDigestOTS.doFinal(bArr5, 0);
                        }
                        int i56 = this.mdsize;
                        System.arraycopy(bArr5, 0, bArr4, i55 * i56, i56);
                        int i57 = this.f88491w;
                        i52 >>>= i57;
                        i40 = i55 + 1;
                        i53 += i57;
                    }
                    i10 = 0;
                }
                this.messDigestOTS.update(bArr4, i10, i20);
                byte[] bArr8 = new byte[this.mdsize];
                this.messDigestOTS.doFinal(bArr8, i10);
                return bArr8;
            }
            int i58 = i19 / i18;
            int i59 = (1 << i18) - 1;
            int i60 = 0;
            int i61 = 0;
            int i62 = 0;
            int i63 = 0;
            while (i60 < i58) {
                int i64 = i61;
                boolean z11 = z10;
                long j17 = 0;
                for (int i65 = 0; i65 < this.f88491w; i65++) {
                    j17 ^= (long) ((bArr3[i64] & 255) << (i65 << 3));
                    i64++;
                }
                int i66 = 0;
                while (i66 < 8) {
                    int i67 = (int) (j17 & ((long) i59));
                    int i68 = i62 + i67;
                    int i69 = this.mdsize;
                    hashSignatureBlock(bArr2, i63 * i69, i59 - i67, bArr4, i69 * i63);
                    j17 >>>= this.f88491w;
                    i63++;
                    i66++;
                    i62 = i68;
                    i59 = i59;
                    i60 = i60;
                }
                i60++;
                z10 = z11;
                i61 = i64;
            }
            int i70 = i59;
            int i71 = this.mdsize % this.f88491w;
            long j18 = 0;
            for (int i72 = 0; i72 < i71; i72++) {
                j18 ^= (long) ((bArr3[i61] & 255) << (i72 << 3));
                i61++;
            }
            int i73 = i71 << 3;
            int i74 = 0;
            while (i74 < i73) {
                int i75 = (int) (j18 & ((long) i70));
                int i76 = i62 + i75;
                int i77 = this.mdsize;
                hashSignatureBlock(bArr2, i63 * i77, i70 - i75, bArr4, i63 * i77);
                int i78 = this.f88491w;
                j18 >>>= i78;
                i63++;
                i74 += i78;
                i62 = i76;
            }
            int i79 = (i17 << this.f88491w) - i62;
            int i80 = 0;
            while (i80 < log) {
                int i81 = this.mdsize;
                hashSignatureBlock(bArr2, i63 * i81, i70 - (i79 & i70), bArr4, i63 * i81);
                int i82 = this.f88491w;
                i79 >>>= i82;
                i63++;
                i80 += i82;
            }
        }
        i10 = 0;
        this.messDigestOTS.update(bArr4, i10, i20);
        byte[] bArr9 = new byte[this.mdsize];
        this.messDigestOTS.doFinal(bArr9, i10);
        return bArr9;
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

    public int getSignatureLength() {
        int digestSize = this.messDigestOTS.getDigestSize();
        int i10 = this.f88491w;
        int i11 = ((digestSize << 3) + (i10 - 1)) / i10;
        int log = getLog((i11 << i10) + 1);
        int i12 = this.f88491w;
        return digestSize * (i11 + (((log + i12) - 1) / i12));
    }
}
