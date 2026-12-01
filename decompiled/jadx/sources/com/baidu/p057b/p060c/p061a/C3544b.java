package com.baidu.p057b.p060c.p061a;

import com.qix.library.sdk.BTConstants;
import java.lang.reflect.Array;
import java.security.InvalidKeyException;

/* JADX INFO: renamed from: com.baidu.b.c.a.b */
/* JADX INFO: loaded from: classes.dex */
public final class C3544b implements InterfaceC3543a {

    /* JADX INFO: renamed from: b */
    private static int[] f16352b;

    /* JADX INFO: renamed from: c */
    private static int[] f16353c;

    /* JADX INFO: renamed from: d */
    private static final byte[] f16354d = new byte[256];

    /* JADX INFO: renamed from: e */
    private static final byte[] f16355e = new byte[256];

    /* JADX INFO: renamed from: f */
    private static final int[] f16356f = new int[256];

    /* JADX INFO: renamed from: g */
    private static final int[] f16357g = new int[256];

    /* JADX INFO: renamed from: h */
    private static final int[] f16358h = new int[256];

    /* JADX INFO: renamed from: i */
    private static final int[] f16359i = new int[256];

    /* JADX INFO: renamed from: j */
    private static final int[] f16360j = new int[256];

    /* JADX INFO: renamed from: k */
    private static final int[] f16361k = new int[256];

    /* JADX INFO: renamed from: l */
    private static final int[] f16362l = new int[256];

    /* JADX INFO: renamed from: m */
    private static final int[] f16363m = new int[256];

    /* JADX INFO: renamed from: n */
    private static final int[] f16364n = new int[256];

    /* JADX INFO: renamed from: o */
    private static final int[] f16365o = new int[256];

    /* JADX INFO: renamed from: p */
    private static final int[] f16366p = new int[256];

    /* JADX INFO: renamed from: q */
    private static final int[] f16367q = new int[256];

    /* JADX INFO: renamed from: r */
    private static final byte[] f16368r = new byte[30];

    /* JADX INFO: renamed from: s */
    private boolean f16369s = false;

    /* JADX INFO: renamed from: t */
    private boolean f16370t = false;

    /* JADX INFO: renamed from: u */
    private Object[] f16371u = null;

    /* JADX INFO: renamed from: v */
    private int[] f16372v = null;

    /* JADX INFO: renamed from: w */
    private int f16373w = 0;

    static {
        int[] iArr = new int[256];
        f16352b = iArr;
        f16353c = new int[256];
        byte b10 = 0;
        byte b11 = 1;
        iArr[0] = 1;
        for (int i10 = 1; i10 < 256; i10++) {
            int[] iArr2 = f16352b;
            int i11 = iArr2[i10 - 1];
            int i12 = i11 ^ (i11 << 1);
            if ((i12 & 256) != 0) {
                i12 ^= 283;
            }
            iArr2[i10] = i12;
        }
        for (int i13 = 1; i13 < 255; i13++) {
            f16353c[f16352b[i13]] = i13;
        }
        byte[][] bArr = {new byte[]{1, 1, 1, 1, 1, 0, 0, 0}, new byte[]{0, 1, 1, 1, 1, 1, 0, 0}, new byte[]{0, 0, 1, 1, 1, 1, 1, 0}, new byte[]{0, 0, 0, 1, 1, 1, 1, 1}, new byte[]{1, 0, 0, 0, 1, 1, 1, 1}, new byte[]{1, 1, 0, 0, 0, 1, 1, 1}, new byte[]{1, 1, 1, 0, 0, 0, 1, 1}, new byte[]{1, 1, 1, 1, 0, 0, 0, 1}};
        byte[] bArr2 = {0, 1, 1, 0, 0, 0, 1, 1};
        int i14 = 2;
        Class cls = Byte.TYPE;
        byte[][] bArr3 = (byte[][]) Array.newInstance((Class<?>) cls, 256, 8);
        bArr3[1][7] = 1;
        for (int i15 = 2; i15 < 256; i15++) {
            int i16 = f16352b[255 - f16353c[i15]];
            int i17 = b10;
            while (i17 < 8) {
                bArr3[i15][i17] = (byte) ((i16 >>> (7 - i17)) & 1);
                i17++;
                b10 = b10;
            }
        }
        byte b12 = b10;
        int[] iArr3 = new int[2];
        iArr3[1] = 8;
        iArr3[b12] = 256;
        byte[][] bArr4 = (byte[][]) Array.newInstance((Class<?>) cls, iArr3);
        for (int i18 = b12; i18 < 256; i18++) {
            for (int i19 = b12; i19 < 8; i19++) {
                bArr4[i18][i19] = bArr2[i19];
                int i20 = b12;
                while (i20 < 8) {
                    byte[] bArr5 = bArr4[i18];
                    bArr5[i19] = (byte) (bArr5[i19] ^ (bArr[i19][i20] * bArr3[i18][i20]));
                    i20++;
                    b11 = b11;
                }
            }
        }
        byte b13 = b11;
        for (int i21 = b12; i21 < 256; i21++) {
            f16354d[i21] = (byte) (bArr4[i21][b12] << 7);
            for (int i22 = b13; i22 < 8; i22++) {
                byte[] bArr6 = f16354d;
                bArr6[i21] = (byte) (bArr6[i21] ^ (bArr4[i21][i22] << (7 - i22)));
            }
            f16355e[f16354d[i21] & 255] = (byte) i21;
        }
        byte[][] bArr7 = {new byte[]{2, 1, 1, 3}, new byte[]{3, 2, 1, 1}, new byte[]{1, 3, 2, 1}, new byte[]{1, 1, 3, 2}};
        int[] iArr4 = new int[2];
        iArr4[b13] = 8;
        iArr4[b12] = 4;
        byte[][] bArr8 = (byte[][]) Array.newInstance((Class<?>) cls, iArr4);
        for (int i23 = b12; i23 < 4; i23++) {
            for (int i24 = b12; i24 < 4; i24++) {
                bArr8[i23][i24] = bArr7[i23][i24];
            }
            bArr8[i23][i23 + 4] = b13;
        }
        int[] iArr5 = new int[2];
        iArr5[b13] = 4;
        iArr5[b12] = 4;
        byte[][] bArr9 = (byte[][]) Array.newInstance((Class<?>) cls, iArr5);
        int i25 = b12;
        while (i25 < 4) {
            byte b14 = bArr8[i25][i25];
            if (b14 == 0) {
                int i26 = i25 + 1;
                while (bArr8[i26][i25] == 0 && i26 < 4) {
                    i26++;
                }
                if (i26 == 4) {
                    C3552j.m15396a("G matrix is not invertible");
                    return;
                }
                for (int i27 = b12; i27 < 8; i27++) {
                    byte[] bArr10 = bArr8[i25];
                    byte b15 = bArr10[i27];
                    byte[] bArr11 = bArr8[i26];
                    bArr10[i27] = bArr11[i27];
                    bArr11[i27] = b15;
                }
                b14 = bArr8[i25][i25];
            }
            int i28 = b12;
            while (i28 < 8) {
                byte[] bArr12 = bArr8[i25];
                byte b16 = bArr12[i28];
                if (b16 != 0) {
                    int[] iArr6 = f16352b;
                    int[] iArr7 = f16353c;
                    bArr12[i28] = (byte) iArr6[((iArr7[b16 & 255] + 255) - iArr7[b14 & 255]) % 255];
                }
                i28++;
                i14 = i14;
            }
            int i29 = i14;
            for (int i30 = b12; i30 < 4; i30++) {
                if (i25 != i30) {
                    for (int i31 = i25 + 1; i31 < 8; i31++) {
                        byte[] bArr13 = bArr8[i30];
                        bArr13[i31] = (byte) (bArr13[i31] ^ m15366a(bArr8[i25][i31], bArr13[i25]));
                    }
                    bArr8[i30][i25] = b12;
                }
            }
            i25++;
            i14 = i29;
        }
        int i32 = i14;
        for (int i33 = b12; i33 < 4; i33++) {
            for (int i34 = b12; i34 < 4; i34++) {
                bArr9[i33][i34] = bArr8[i33][i34 + 4];
            }
        }
        for (int i35 = b12; i35 < 256; i35++) {
            byte b17 = f16354d[i35];
            f16356f[i35] = m15367a(b17, bArr7[b12]);
            f16357g[i35] = m15367a(b17, bArr7[b13]);
            f16358h[i35] = m15367a(b17, bArr7[i32]);
            f16359i[i35] = m15367a(b17, bArr7[3]);
            byte b18 = f16355e[i35];
            f16360j[i35] = m15367a(b18, bArr9[b12]);
            f16361k[i35] = m15367a(b18, bArr9[b13]);
            f16362l[i35] = m15367a(b18, bArr9[i32]);
            f16363m[i35] = m15367a(b18, bArr9[3]);
            f16364n[i35] = m15367a(i35, bArr9[b12]);
            f16365o[i35] = m15367a(i35, bArr9[b13]);
            f16366p[i35] = m15367a(i35, bArr9[i32]);
            f16367q[i35] = m15367a(i35, bArr9[3]);
        }
        f16368r[b12] = b13;
        int iM15366a = b13;
        for (int i36 = iM15366a; i36 < 30; i36++) {
            iM15366a = m15366a(i32, iM15366a);
            f16368r[i36] = (byte) iM15366a;
        }
        f16353c = null;
        f16352b = null;
    }

    /* JADX INFO: renamed from: a */
    public void m15374a(byte[] bArr, int i10, byte[] bArr2, int i11) {
        int i12 = ((bArr[i10 + 1] & 255) << 16) | (bArr[i10] << BTConstants.NOTIFY_TYPE_MEITUAN) | ((bArr[i10 + 2] & 255) << 8) | (bArr[i10 + 3] & 255);
        int[] iArr = this.f16372v;
        int i13 = i12 ^ iArr[0];
        int i14 = ((((bArr[i10 + 4] << BTConstants.NOTIFY_TYPE_MEITUAN) | ((bArr[i10 + 5] & 255) << 16)) | ((bArr[i10 + 6] & 255) << 8)) | (bArr[i10 + 7] & 255)) ^ iArr[1];
        int i15 = (((((bArr[i10 + 9] & 255) << 16) | (bArr[i10 + 8] << BTConstants.NOTIFY_TYPE_MEITUAN)) | ((bArr[i10 + 10] & 255) << 8)) | (bArr[i10 + 11] & 255)) ^ iArr[2];
        int i16 = ((bArr[i10 + 13] & 255) << 16) | (bArr[i10 + 12] << BTConstants.NOTIFY_TYPE_MEITUAN) | ((bArr[i10 + 14] & 255) << 8) | (bArr[i10 + 15] & 255);
        char c10 = 3;
        int i17 = iArr[3] ^ i16;
        int i18 = 4;
        while (i18 < this.f16373w) {
            int[] iArr2 = f16356f;
            int i19 = iArr2[i13 >>> 24];
            int[] iArr3 = f16357g;
            int i20 = i19 ^ iArr3[(i14 >>> 16) & 255];
            int[] iArr4 = f16358h;
            int i21 = i20 ^ iArr4[(i15 >>> 8) & 255];
            int[] iArr5 = f16359i;
            int i22 = i21 ^ iArr5[i17 & 255];
            int[] iArr6 = this.f16372v;
            int i23 = i22 ^ iArr6[i18];
            int i24 = iArr6[i18 + 1] ^ (((iArr2[i14 >>> 24] ^ iArr3[(i15 >>> 16) & 255]) ^ iArr4[(i17 >>> 8) & 255]) ^ iArr5[i13 & 255]);
            char c11 = c10;
            int i25 = ((iArr3[(i17 >>> 16) & 255] ^ iArr2[i15 >>> 24]) ^ iArr4[(i13 >>> 8) & 255]) ^ iArr5[i14 & 255];
            int i26 = i18 + 3;
            int i27 = i25 ^ iArr6[i18 + 2];
            i18 += 4;
            i17 = iArr6[i26] ^ (((iArr3[(i13 >>> 16) & 255] ^ iArr2[i17 >>> 24]) ^ iArr4[(i14 >>> 8) & 255]) ^ iArr5[i15 & 255]);
            i15 = i27;
            i13 = i23;
            i14 = i24;
            c10 = c11;
        }
        int[] iArr7 = this.f16372v;
        int i28 = iArr7[i18];
        byte[] bArr3 = f16354d;
        bArr2[i11] = (byte) (bArr3[i13 >>> 24] ^ (i28 >>> 24));
        bArr2[i11 + 1] = (byte) (bArr3[(i14 >>> 16) & 255] ^ (i28 >>> 16));
        bArr2[i11 + 2] = (byte) (bArr3[(i15 >>> 8) & 255] ^ (i28 >>> 8));
        bArr2[i11 + 3] = (byte) (i28 ^ bArr3[i17 & 255]);
        int i29 = iArr7[i18 + 1];
        bArr2[i11 + 4] = (byte) (bArr3[i14 >>> 24] ^ (i29 >>> 24));
        bArr2[i11 + 5] = (byte) (bArr3[(i15 >>> 16) & 255] ^ (i29 >>> 16));
        bArr2[i11 + 6] = (byte) (bArr3[(i17 >>> 8) & 255] ^ (i29 >>> 8));
        bArr2[i11 + 7] = (byte) (i29 ^ bArr3[i13 & 255]);
        int i30 = iArr7[i18 + 2];
        bArr2[i11 + 8] = (byte) (bArr3[i15 >>> 24] ^ (i30 >>> 24));
        bArr2[i11 + 9] = (byte) (bArr3[(i17 >>> 16) & 255] ^ (i30 >>> 16));
        bArr2[i11 + 10] = (byte) (bArr3[(i13 >>> 8) & 255] ^ (i30 >>> 8));
        bArr2[i11 + 11] = (byte) (i30 ^ bArr3[i14 & 255]);
        int i31 = iArr7[i18 + 3];
        bArr2[i11 + 12] = (byte) (bArr3[i17 >>> 24] ^ (i31 >>> 24));
        bArr2[i11 + 13] = (byte) (bArr3[(i13 >>> 16) & 255] ^ (i31 >>> 16));
        bArr2[i11 + 14] = (byte) (bArr3[(i14 >>> 8) & 255] ^ (i31 >>> 8));
        bArr2[i11 + 15] = (byte) (bArr3[i15 & 255] ^ i31);
    }

    /* JADX INFO: renamed from: b */
    public void m15375b(byte[] bArr, int i10, byte[] bArr2, int i11) {
        int i12;
        int i13 = ((bArr[i10 + 1] & 255) << 16) | (bArr[i10] << BTConstants.NOTIFY_TYPE_MEITUAN) | ((bArr[i10 + 2] & 255) << 8) | (bArr[i10 + 3] & 255);
        int[] iArr = this.f16372v;
        int i14 = i13 ^ iArr[4];
        int i15 = ((((bArr[i10 + 4] << BTConstants.NOTIFY_TYPE_MEITUAN) | ((bArr[i10 + 5] & 255) << 16)) | ((bArr[i10 + 6] & 255) << 8)) | (bArr[i10 + 7] & 255)) ^ iArr[5];
        int i16 = (((((bArr[i10 + 9] & 255) << 16) | (bArr[i10 + 8] << BTConstants.NOTIFY_TYPE_MEITUAN)) | ((bArr[i10 + 10] & 255) << 8)) | (bArr[i10 + 11] & 255)) ^ iArr[6];
        int i17 = (((((bArr[i10 + 13] & 255) << 16) | (bArr[i10 + 12] << BTConstants.NOTIFY_TYPE_MEITUAN)) | ((bArr[i10 + 14] & 255) << 8)) | (bArr[i10 + 15] & 255)) ^ iArr[7];
        if (this.f16369s) {
            int[] iArr2 = f16360j;
            int i18 = iArr2[i14 >>> 24];
            int[] iArr3 = f16361k;
            int i19 = i18 ^ iArr3[(i17 >>> 16) & 255];
            int[] iArr4 = f16362l;
            int i20 = i19 ^ iArr4[(i16 >>> 8) & 255];
            int[] iArr5 = f16363m;
            int i21 = (i20 ^ iArr5[i15 & 255]) ^ iArr[8];
            int i22 = (((iArr3[(i14 >>> 16) & 255] ^ iArr2[i15 >>> 24]) ^ iArr4[(i17 >>> 8) & 255]) ^ iArr5[i16 & 255]) ^ iArr[9];
            int i23 = (((iArr3[(i15 >>> 16) & 255] ^ iArr2[i16 >>> 24]) ^ iArr4[(i14 >>> 8) & 255]) ^ iArr5[i17 & 255]) ^ iArr[10];
            int i24 = (iArr5[i14 & 255] ^ (iArr4[(i15 >>> 8) & 255] ^ (iArr3[(i16 >>> 16) & 255] ^ iArr2[i17 >>> 24]))) ^ iArr[11];
            int i25 = (((iArr2[i21 >>> 24] ^ iArr3[(i24 >>> 16) & 255]) ^ iArr4[(i23 >>> 8) & 255]) ^ iArr5[i22 & 255]) ^ iArr[12];
            int i26 = (((iArr2[i22 >>> 24] ^ iArr3[(i21 >>> 16) & 255]) ^ iArr4[(i24 >>> 8) & 255]) ^ iArr5[i23 & 255]) ^ iArr[13];
            int i27 = (((iArr2[i23 >>> 24] ^ iArr3[(i22 >>> 16) & 255]) ^ iArr4[(i21 >>> 8) & 255]) ^ iArr5[i24 & 255]) ^ iArr[14];
            int i28 = (((iArr2[i24 >>> 24] ^ iArr3[(i23 >>> 16) & 255]) ^ iArr4[(i22 >>> 8) & 255]) ^ iArr5[i21 & 255]) ^ iArr[15];
            if (this.f16370t) {
                int i29 = (((iArr2[i25 >>> 24] ^ iArr3[(i28 >>> 16) & 255]) ^ iArr4[(i27 >>> 8) & 255]) ^ iArr5[i26 & 255]) ^ iArr[16];
                int i30 = (((iArr2[i26 >>> 24] ^ iArr3[(i25 >>> 16) & 255]) ^ iArr4[(i28 >>> 8) & 255]) ^ iArr5[i27 & 255]) ^ iArr[17];
                int i31 = (((iArr2[i27 >>> 24] ^ iArr3[(i26 >>> 16) & 255]) ^ iArr4[(i25 >>> 8) & 255]) ^ iArr5[i28 & 255]) ^ iArr[18];
                int i32 = (((iArr2[i28 >>> 24] ^ iArr3[(i27 >>> 16) & 255]) ^ iArr4[(i26 >>> 8) & 255]) ^ iArr5[i25 & 255]) ^ iArr[19];
                int i33 = (((iArr2[i29 >>> 24] ^ iArr3[(i32 >>> 16) & 255]) ^ iArr4[(i31 >>> 8) & 255]) ^ iArr5[i30 & 255]) ^ iArr[20];
                int i34 = (((iArr2[i30 >>> 24] ^ iArr3[(i29 >>> 16) & 255]) ^ iArr4[(i32 >>> 8) & 255]) ^ iArr5[i31 & 255]) ^ iArr[21];
                int i35 = (((iArr2[i31 >>> 24] ^ iArr3[(i30 >>> 16) & 255]) ^ iArr4[(i29 >>> 8) & 255]) ^ iArr5[i32 & 255]) ^ iArr[22];
                i17 = (((iArr2[i32 >>> 24] ^ iArr3[(i31 >>> 16) & 255]) ^ iArr4[(i30 >>> 8) & 255]) ^ iArr5[i29 & 255]) ^ iArr[23];
                i14 = i33;
                i15 = i34;
                i16 = i35;
                i12 = 24;
            } else {
                i17 = i28;
                i14 = i25;
                i15 = i26;
                i16 = i27;
                i12 = 16;
            }
        } else {
            i12 = 8;
        }
        int[] iArr6 = f16360j;
        int i36 = iArr6[i14 >>> 24];
        int[] iArr7 = f16361k;
        int i37 = i36 ^ iArr7[(i17 >>> 16) & 255];
        int[] iArr8 = f16362l;
        int i38 = i37 ^ iArr8[(i16 >>> 8) & 255];
        int[] iArr9 = f16363m;
        int i39 = (i38 ^ iArr9[i15 & 255]) ^ iArr[i12];
        int i40 = (((iArr7[(i14 >>> 16) & 255] ^ iArr6[i15 >>> 24]) ^ iArr8[(i17 >>> 8) & 255]) ^ iArr9[i16 & 255]) ^ iArr[i12 + 1];
        int i41 = (((iArr7[(i15 >>> 16) & 255] ^ iArr6[i16 >>> 24]) ^ iArr8[(i14 >>> 8) & 255]) ^ iArr9[i17 & 255]) ^ iArr[i12 + 2];
        int i42 = (iArr9[i14 & 255] ^ (iArr8[(i15 >>> 8) & 255] ^ (iArr7[(i16 >>> 16) & 255] ^ iArr6[i17 >>> 24]))) ^ iArr[i12 + 3];
        int i43 = iArr[i12 + 4] ^ (((iArr6[i39 >>> 24] ^ iArr7[(i42 >>> 16) & 255]) ^ iArr8[(i41 >>> 8) & 255]) ^ iArr9[i40 & 255]);
        int i44 = (((iArr6[i40 >>> 24] ^ iArr7[(i39 >>> 16) & 255]) ^ iArr8[(i42 >>> 8) & 255]) ^ iArr9[i41 & 255]) ^ iArr[i12 + 5];
        int i45 = (((iArr6[i41 >>> 24] ^ iArr7[(i40 >>> 16) & 255]) ^ iArr8[(i39 >>> 8) & 255]) ^ iArr9[i42 & 255]) ^ iArr[i12 + 6];
        int i46 = (((iArr6[i42 >>> 24] ^ iArr7[(i41 >>> 16) & 255]) ^ iArr8[(i40 >>> 8) & 255]) ^ iArr9[i39 & 255]) ^ iArr[i12 + 7];
        int i47 = iArr[i12 + 8] ^ (((iArr6[i43 >>> 24] ^ iArr7[(i46 >>> 16) & 255]) ^ iArr8[(i45 >>> 8) & 255]) ^ iArr9[i44 & 255]);
        int i48 = (((iArr6[i44 >>> 24] ^ iArr7[(i43 >>> 16) & 255]) ^ iArr8[(i46 >>> 8) & 255]) ^ iArr9[i45 & 255]) ^ iArr[i12 + 9];
        int i49 = (((iArr6[i45 >>> 24] ^ iArr7[(i44 >>> 16) & 255]) ^ iArr8[(i43 >>> 8) & 255]) ^ iArr9[i46 & 255]) ^ iArr[i12 + 10];
        int i50 = (((iArr6[i46 >>> 24] ^ iArr7[(i45 >>> 16) & 255]) ^ iArr8[(i44 >>> 8) & 255]) ^ iArr9[i43 & 255]) ^ iArr[i12 + 11];
        int i51 = iArr[i12 + 12] ^ (((iArr6[i47 >>> 24] ^ iArr7[(i50 >>> 16) & 255]) ^ iArr8[(i49 >>> 8) & 255]) ^ iArr9[i48 & 255]);
        int i52 = (((iArr6[i48 >>> 24] ^ iArr7[(i47 >>> 16) & 255]) ^ iArr8[(i50 >>> 8) & 255]) ^ iArr9[i49 & 255]) ^ iArr[i12 + 13];
        int i53 = (((iArr6[i49 >>> 24] ^ iArr7[(i48 >>> 16) & 255]) ^ iArr8[(i47 >>> 8) & 255]) ^ iArr9[i50 & 255]) ^ iArr[i12 + 14];
        int i54 = (((iArr6[i50 >>> 24] ^ iArr7[(i49 >>> 16) & 255]) ^ iArr8[(i48 >>> 8) & 255]) ^ iArr9[i47 & 255]) ^ iArr[i12 + 15];
        int i55 = iArr[i12 + 16] ^ (((iArr6[i51 >>> 24] ^ iArr7[(i54 >>> 16) & 255]) ^ iArr8[(i53 >>> 8) & 255]) ^ iArr9[i52 & 255]);
        int i56 = (((iArr6[i52 >>> 24] ^ iArr7[(i51 >>> 16) & 255]) ^ iArr8[(i54 >>> 8) & 255]) ^ iArr9[i53 & 255]) ^ iArr[i12 + 17];
        int i57 = (((iArr6[i53 >>> 24] ^ iArr7[(i52 >>> 16) & 255]) ^ iArr8[(i51 >>> 8) & 255]) ^ iArr9[i54 & 255]) ^ iArr[i12 + 18];
        int i58 = (((iArr6[i54 >>> 24] ^ iArr7[(i53 >>> 16) & 255]) ^ iArr8[(i52 >>> 8) & 255]) ^ iArr9[i51 & 255]) ^ iArr[i12 + 19];
        int i59 = iArr[i12 + 20] ^ (((iArr6[i55 >>> 24] ^ iArr7[(i58 >>> 16) & 255]) ^ iArr8[(i57 >>> 8) & 255]) ^ iArr9[i56 & 255]);
        int i60 = (((iArr6[i56 >>> 24] ^ iArr7[(i55 >>> 16) & 255]) ^ iArr8[(i58 >>> 8) & 255]) ^ iArr9[i57 & 255]) ^ iArr[i12 + 21];
        int i61 = (((iArr6[i57 >>> 24] ^ iArr7[(i56 >>> 16) & 255]) ^ iArr8[(i55 >>> 8) & 255]) ^ iArr9[i58 & 255]) ^ iArr[i12 + 22];
        int i62 = (((iArr6[i58 >>> 24] ^ iArr7[(i57 >>> 16) & 255]) ^ iArr8[(i56 >>> 8) & 255]) ^ iArr9[i55 & 255]) ^ iArr[i12 + 23];
        int i63 = iArr[i12 + 24] ^ (((iArr6[i59 >>> 24] ^ iArr7[(i62 >>> 16) & 255]) ^ iArr8[(i61 >>> 8) & 255]) ^ iArr9[i60 & 255]);
        int i64 = (((iArr6[i60 >>> 24] ^ iArr7[(i59 >>> 16) & 255]) ^ iArr8[(i62 >>> 8) & 255]) ^ iArr9[i61 & 255]) ^ iArr[i12 + 25];
        int i65 = (((iArr6[i61 >>> 24] ^ iArr7[(i60 >>> 16) & 255]) ^ iArr8[(i59 >>> 8) & 255]) ^ iArr9[i62 & 255]) ^ iArr[i12 + 26];
        int i66 = (((iArr6[i62 >>> 24] ^ iArr7[(i61 >>> 16) & 255]) ^ iArr8[(i60 >>> 8) & 255]) ^ iArr9[i59 & 255]) ^ iArr[i12 + 27];
        int i67 = iArr[i12 + 28] ^ (((iArr6[i63 >>> 24] ^ iArr7[(i66 >>> 16) & 255]) ^ iArr8[(i65 >>> 8) & 255]) ^ iArr9[i64 & 255]);
        int i68 = (((iArr6[i64 >>> 24] ^ iArr7[(i63 >>> 16) & 255]) ^ iArr8[(i66 >>> 8) & 255]) ^ iArr9[i65 & 255]) ^ iArr[i12 + 29];
        int i69 = (((iArr6[i65 >>> 24] ^ iArr7[(i64 >>> 16) & 255]) ^ iArr8[(i63 >>> 8) & 255]) ^ iArr9[i66 & 255]) ^ iArr[i12 + 30];
        int i70 = (((iArr6[i66 >>> 24] ^ iArr7[(i65 >>> 16) & 255]) ^ iArr8[(i64 >>> 8) & 255]) ^ iArr9[i63 & 255]) ^ iArr[i12 + 31];
        int i71 = iArr[i12 + 32] ^ (((iArr6[i67 >>> 24] ^ iArr7[(i70 >>> 16) & 255]) ^ iArr8[(i69 >>> 8) & 255]) ^ iArr9[i68 & 255]);
        int i72 = (((iArr6[i68 >>> 24] ^ iArr7[(i67 >>> 16) & 255]) ^ iArr8[(i70 >>> 8) & 255]) ^ iArr9[i69 & 255]) ^ iArr[i12 + 33];
        int i73 = (((iArr6[i69 >>> 24] ^ iArr7[(i68 >>> 16) & 255]) ^ iArr8[(i67 >>> 8) & 255]) ^ iArr9[i70 & 255]) ^ iArr[i12 + 34];
        int i74 = (((iArr6[i70 >>> 24] ^ iArr7[(i69 >>> 16) & 255]) ^ iArr8[(i68 >>> 8) & 255]) ^ iArr9[i67 & 255]) ^ iArr[i12 + 35];
        int i75 = iArr[0];
        byte[] bArr3 = f16355e;
        bArr2[i11] = (byte) (bArr3[i71 >>> 24] ^ (i75 >>> 24));
        bArr2[i11 + 1] = (byte) (bArr3[(i74 >>> 16) & 255] ^ (i75 >>> 16));
        bArr2[i11 + 2] = (byte) (bArr3[(i73 >>> 8) & 255] ^ (i75 >>> 8));
        bArr2[i11 + 3] = (byte) (i75 ^ bArr3[i72 & 255]);
        int i76 = iArr[1];
        bArr2[i11 + 4] = (byte) (bArr3[i72 >>> 24] ^ (i76 >>> 24));
        bArr2[i11 + 5] = (byte) (bArr3[(i71 >>> 16) & 255] ^ (i76 >>> 16));
        bArr2[i11 + 6] = (byte) (bArr3[(i74 >>> 8) & 255] ^ (i76 >>> 8));
        bArr2[i11 + 7] = (byte) (i76 ^ bArr3[i73 & 255]);
        int i77 = iArr[2];
        bArr2[i11 + 8] = (byte) (bArr3[i73 >>> 24] ^ (i77 >>> 24));
        bArr2[i11 + 9] = (byte) (bArr3[(i72 >>> 16) & 255] ^ (i77 >>> 16));
        bArr2[i11 + 10] = (byte) (bArr3[(i71 >>> 8) & 255] ^ (i77 >>> 8));
        bArr2[i11 + 11] = (byte) (i77 ^ bArr3[i74 & 255]);
        int i78 = iArr[3];
        bArr2[i11 + 12] = (byte) (bArr3[i74 >>> 24] ^ (i78 >>> 24));
        bArr2[i11 + 13] = (byte) (bArr3[(i73 >>> 16) & 255] ^ (i78 >>> 16));
        bArr2[i11 + 14] = (byte) (bArr3[(i72 >>> 8) & 255] ^ (i78 >>> 8));
        bArr2[i11 + 15] = (byte) (bArr3[i71 & 255] ^ i78);
    }

    /* JADX INFO: renamed from: a */
    private static final int m15366a(int i10, int i11) {
        if (i10 == 0 || i11 == 0) {
            return 0;
        }
        int[] iArr = f16352b;
        int[] iArr2 = f16353c;
        return iArr[(iArr2[i10 & 255] + iArr2[i11 & 255]) % 255];
    }

    /* JADX INFO: renamed from: a */
    private static final int m15367a(int i10, byte[] bArr) {
        if (i10 == 0) {
            return 0;
        }
        int[] iArr = f16353c;
        int i11 = iArr[i10 & 255];
        byte b10 = bArr[0];
        int i12 = b10 != 0 ? f16352b[(iArr[b10 & 255] + i11) % 255] & 255 : 0;
        byte b11 = bArr[1];
        int i13 = b11 != 0 ? f16352b[(iArr[b11 & 255] + i11) % 255] & 255 : 0;
        byte b12 = bArr[2];
        int i14 = b12 != 0 ? f16352b[(iArr[b12 & 255] + i11) % 255] & 255 : 0;
        byte b13 = bArr[3];
        return (i12 << 24) | (i13 << 16) | (i14 << 8) | (b13 != 0 ? f16352b[(i11 + iArr[b13 & 255]) % 255] & 255 : 0);
    }

    /* JADX INFO: renamed from: a */
    private void m15368a(boolean z10) {
        int[] iArr;
        int[][] iArr2 = (int[][]) this.f16371u[z10 ? 1 : 0];
        int length = iArr2.length;
        this.f16372v = new int[length * 4];
        for (int i10 = 0; i10 < length; i10++) {
            for (int i11 = 0; i11 < 4; i11++) {
                this.f16372v[(i10 * 4) + i11] = iArr2[i10][i11];
            }
        }
        if (z10) {
            int[] iArr3 = this.f16372v;
            int i12 = iArr3[iArr3.length - 4];
            int i13 = iArr3[iArr3.length - 3];
            int i14 = iArr3[iArr3.length - 2];
            int i15 = iArr3[iArr3.length - 1];
            int length2 = iArr3.length - 1;
            while (true) {
                iArr = this.f16372v;
                if (length2 <= 3) {
                    break;
                }
                iArr[length2] = iArr[length2 - 4];
                length2--;
            }
            iArr[0] = i12;
            iArr[1] = i13;
            iArr[2] = i14;
            iArr[3] = i15;
        }
        this.f16369s = length >= 13;
        this.f16370t = length == 15;
        this.f16373w = (length - 1) * 4;
    }

    /* JADX INFO: renamed from: a */
    public void m15373a(boolean z10, String str, byte[] bArr) throws InvalidKeyException {
        if (m15369a(bArr.length)) {
            this.f16371u = m15370a(bArr);
            m15368a(z10);
        } else {
            throw new InvalidKeyException("Invalid AES key length: " + bArr.length + " bytes");
        }
    }

    /* JADX INFO: renamed from: a */
    public int m15372a() {
        return 16;
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m15369a(int i10) {
        int i11 = 0;
        while (true) {
            int[] iArr = InterfaceC3543a.f16351a;
            if (i11 >= iArr.length) {
                return false;
            }
            if (i10 == iArr[i11]) {
                return true;
            }
            i11++;
        }
    }

    /* JADX INFO: renamed from: a */
    private static Object[] m15370a(byte[] bArr) throws InvalidKeyException {
        int i10;
        if (bArr == null) {
            C3553k.m15397a("Empty key");
            return null;
        }
        if (m15369a(bArr.length)) {
            int iM15371b = m15371b(bArr.length);
            int i11 = iM15371b + 1;
            int i12 = i11 * 4;
            int i13 = 1;
            int i14 = 0;
            Class cls = Integer.TYPE;
            int[][] iArr = (int[][]) Array.newInstance((Class<?>) cls, i11, 4);
            int[][] iArr2 = (int[][]) Array.newInstance((Class<?>) cls, i11, 4);
            int length = bArr.length / 4;
            int[] iArr3 = new int[length];
            int i15 = 0;
            int i16 = 0;
            while (i15 < length) {
                iArr3[i15] = ((bArr[i16 + 2] & 255) << 8) | (bArr[i16] << BTConstants.NOTIFY_TYPE_MEITUAN) | ((bArr[i16 + 1] & 255) << 16) | (bArr[i16 + 3] & 255);
                i15++;
                i16 += 4;
            }
            int i17 = 0;
            int i18 = 0;
            while (i17 < length && i18 < i12) {
                int i19 = i18 / 4;
                int i20 = i18 % 4;
                iArr[i19][i20] = iArr3[i17];
                iArr2[iM15371b - i19][i20] = iArr3[i17];
                i17++;
                i18++;
            }
            int i21 = 0;
            while (i18 < i12) {
                int i22 = iArr3[length - 1];
                int i23 = iArr3[i14];
                byte[] bArr2 = f16354d;
                int i24 = i13;
                int i25 = ((((bArr2[(i22 >>> 8) & 255] & 255) << 16) ^ (bArr2[(i22 >>> 16) & 255] << BTConstants.NOTIFY_TYPE_MEITUAN)) ^ ((bArr2[i22 & 255] & 255) << 8)) ^ (bArr2[i22 >>> 24] & 255);
                int i26 = i21 + 1;
                iArr3[i14] = ((f16368r[i21] << BTConstants.NOTIFY_TYPE_MEITUAN) ^ i25) ^ i23;
                int i27 = i14;
                int i28 = i24;
                if (length != 8) {
                    while (i28 < length) {
                        iArr3[i28] = iArr3[i28] ^ iArr3[i27];
                        i28++;
                        i27++;
                    }
                } else {
                    while (true) {
                        i10 = length / 2;
                        if (i28 >= i10) {
                            break;
                        }
                        iArr3[i28] = iArr3[i28] ^ iArr3[i27];
                        i28++;
                        i27++;
                    }
                    int i29 = iArr3[i10 - 1];
                    int i30 = iArr3[i10];
                    byte[] bArr3 = f16354d;
                    iArr3[i10] = ((bArr3[i29 >>> 24] << BTConstants.NOTIFY_TYPE_MEITUAN) ^ ((((bArr3[(i29 >>> 8) & 255] & 255) << 8) ^ (bArr3[i29 & 255] & 255)) ^ ((bArr3[(i29 >>> 16) & 255] & 255) << 16))) ^ i30;
                    int i31 = i10 + 1;
                    while (i31 < length) {
                        iArr3[i31] = iArr3[i31] ^ iArr3[i10];
                        i31++;
                        i10++;
                    }
                }
                int i32 = 0;
                while (i32 < length && i18 < i12) {
                    int i33 = i18 / 4;
                    int i34 = i18 % 4;
                    iArr[i33][i34] = iArr3[i32];
                    iArr2[iM15371b - i33][i34] = iArr3[i32];
                    i32++;
                    i18++;
                }
                i21 = i26;
                i13 = i24;
                i14 = 0;
            }
            while (i13 < iM15371b) {
                for (int i35 = 0; i35 < 4; i35++) {
                    int[] iArr4 = iArr2[i13];
                    int i36 = iArr4[i35];
                    iArr4[i35] = f16367q[i36 & 255] ^ ((f16364n[(i36 >>> 24) & 255] ^ f16365o[(i36 >>> 16) & 255]) ^ f16366p[(i36 >>> 8) & 255]);
                }
                i13++;
            }
            return new Object[]{iArr, iArr2};
        }
        throw new InvalidKeyException("Invalid AES key length: " + bArr.length + " bytes");
    }

    /* JADX INFO: renamed from: b */
    private static int m15371b(int i10) {
        return (i10 >> 2) + 6;
    }
}
