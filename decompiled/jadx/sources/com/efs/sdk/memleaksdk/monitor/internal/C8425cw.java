package com.efs.sdk.memleaksdk.monitor.internal;

import p443ko.C15487a;
import p490n6.C16412h0;

/* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.cw */
/* JADX INFO: loaded from: classes3.dex */
public final class C8425cw {

    /* JADX INFO: renamed from: a */
    public static final a f41068a = new a(0);

    /* JADX INFO: renamed from: j */
    private static final int f41069j = 32;

    /* JADX INFO: renamed from: k */
    private static final int f41070k = 7;

    /* JADX INFO: renamed from: l */
    private static final int f41071l = 256;

    /* JADX INFO: renamed from: m */
    private static final boolean f41072m = false;

    /* JADX INFO: renamed from: b */
    private int f41073b;

    /* JADX INFO: renamed from: c */
    private byte[] f41074c;

    /* JADX INFO: renamed from: d */
    private int f41075d;

    /* JADX INFO: renamed from: e */
    private final int[] f41076e;

    /* JADX INFO: renamed from: f */
    private final int[] f41077f;

    /* JADX INFO: renamed from: g */
    private final byte[] f41078g;

    /* JADX INFO: renamed from: h */
    private final InterfaceC8424cv f41079h;

    /* JADX INFO: renamed from: i */
    private final int f41080i;

    private C8425cw(byte[] bArr, InterfaceC8424cv interfaceC8424cv, int i10) {
        this.f41078g = bArr;
        this.f41079h = interfaceC8424cv;
        this.f41080i = i10;
        this.f41073b = f41070k;
        int length = bArr.length / i10;
        int i11 = f41071l;
        this.f41074c = new byte[i10 * (length < i11 * 2 ? length >>> 1 : i11)];
        int i12 = length < 120 ? 5 : length < 1542 ? 10 : length < 119151 ? 19 : 40;
        this.f41076e = new int[i12];
        this.f41077f = new int[i12];
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0193 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:102:0x00ba A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:42:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:45:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:46:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:49:0x00ed A[LOOP:6: B:48:0x00eb->B:49:0x00ed, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:53:0x0105  */
    /* JADX WARN: Code duplicated, block: B:55:0x0118  */
    /* JADX WARN: Code duplicated, block: B:58:0x012e  */
    /* JADX WARN: Code duplicated, block: B:61:0x0137 A[LOOP:7: B:60:0x0135->B:61:0x0137, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:78:0x017f  */
    /* JADX WARN: Code duplicated, block: B:80:0x0185  */
    /* JADX WARN: Code duplicated, block: B:81:0x0187  */
    /* JADX WARN: Code duplicated, block: B:83:0x018a  */
    /* JADX WARN: Code duplicated, block: B:84:0x018c  */
    /* JADX WARN: Code duplicated, block: B:88:0x0192  */
    /* JADX WARN: Code duplicated, block: B:90:0x019e A[LOOP:5: B:40:0x00bf->B:90:0x019e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:91:0x01a4 A[LOOP:3: B:20:0x0061->B:91:0x01a4, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:96:0x00da A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:0x0100 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:0x0128 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:0x014b A[SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    private final void m44551a(int i10, int i11, int i12, int i13) {
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int iM44569b;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int iM44563a;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        boolean z10;
        boolean z11;
        int i32;
        int i33;
        int i34 = i11;
        if (f41072m && i34 > 0 && i13 > 0) {
            int i35 = i10 + i34;
        }
        byte[] bArr = this.f41078g;
        int i36 = this.f41080i;
        byte[] bArrM44557b = m44557b(i34);
        int i37 = i10 * i36;
        int i38 = i34 * i36;
        int i39 = 0;
        System.arraycopy(bArr, i37, bArrM44557b, 0, i38);
        int i40 = i12 * i36;
        for (int i41 = 0; i41 < i36; i41++) {
            bArr[i37 + i41] = bArr[i40 + i41];
        }
        int i42 = 1;
        int i43 = i10 + 1;
        int i44 = i12 + 1;
        int i45 = i13 - 1;
        if (i45 == 0) {
            System.arraycopy(bArrM44557b, 0, bArr, i43 * i36, i38);
            return;
        }
        if (i34 == 1) {
            System.arraycopy(bArr, i44 * i36, bArr, i43 * i36, i45 * i36);
            int i46 = (i43 + i45) * i36;
            while (i39 < i36) {
                bArr[i46 + i39] = bArrM44557b[i39];
                i39++;
            }
            return;
        }
        InterfaceC8424cv interfaceC8424cv = this.f41079h;
        int i47 = this.f41073b;
        int i48 = 0;
        loop2: while (true) {
            i14 = i48;
            i15 = i43;
            i16 = i45;
            int i49 = i39;
            int i50 = i49;
            while (true) {
                boolean z12 = f41072m;
                byte[] bArr2 = bArr;
                byte[] bArr3 = bArrM44557b;
                int i51 = i36;
                InterfaceC8424cv interfaceC8424cv2 = interfaceC8424cv;
                int i52 = i44;
                int iMo44547a = interfaceC8424cv2.mo44547a(i51, bArr2, i52, bArr3, i14);
                interfaceC8424cv = interfaceC8424cv2;
                i36 = i51;
                bArr = bArr2;
                if (iMo44547a < 0) {
                    int i53 = i15 * i36;
                    int i54 = i52 * i36;
                    for (int i55 = i39; i55 < i36; i55++) {
                        bArr[i53 + i55] = bArr[i54 + i55];
                    }
                    i15++;
                    i44 = i52 + 1;
                    i50++;
                    i16--;
                    if (i16 == 0) {
                        bArrM44557b = bArr3;
                        break loop2;
                    }
                    i49 = i39;
                    if ((i49 | i50) >= i47) {
                        i17 = i44;
                        bArrM44557b = bArr3;
                        i18 = i14;
                        i19 = i34;
                        i20 = i47;
                        while (true) {
                            boolean z13 = f41072m;
                            iM44569b = f41068a.m44569b(bArr, i17, bArrM44557b, i18, i19, 0, i36, interfaceC8424cv);
                            if (iM44569b != 0) {
                                System.arraycopy(bArrM44557b, i18 * i36, bArr, i15 * i36, iM44569b * i36);
                                i15 += iM44569b;
                                i32 = i18 + iM44569b;
                                i33 = i19 - iM44569b;
                                if (i33 <= i42) {
                                    i47 = i20;
                                    i14 = i32;
                                    i44 = i17;
                                    i34 = i33;
                                    i42 = i42;
                                    break loop2;
                                }
                                i14 = i32;
                                i21 = i33;
                            } else {
                                i21 = i19;
                                i14 = i18;
                            }
                            i22 = i15 * i36;
                            i23 = i17 * i36;
                            for (i24 = 0; i24 < i36; i24++) {
                                bArr[i22 + i24] = bArr[i23 + i24];
                            }
                            i15++;
                            i25 = i17 + 1;
                            i16--;
                            if (i16 == 0) {
                                i47 = i20;
                                i42 = i42;
                                i44 = i25;
                                i34 = i21;
                                break loop2;
                            }
                            byte[] bArr4 = bArrM44557b;
                            byte[] bArr5 = bArr;
                            i26 = i14;
                            iM44563a = f41068a.m44563a(bArr4, i26, bArr5, i25, i16, 0, i36, interfaceC8424cv);
                            bArrM44557b = bArr4;
                            bArr = bArr5;
                            if (iM44563a != 0) {
                                System.arraycopy(bArr, i25 * i36, bArr, i15 * i36, iM44563a * i36);
                                i15 += iM44563a;
                                i27 = i25 + iM44563a;
                                i16 -= iM44563a;
                                if (i16 == 0) {
                                    i47 = i20;
                                    i44 = i27;
                                    i14 = i26;
                                    i34 = i21;
                                    i42 = 1;
                                    break loop2;
                                }
                            } else {
                                i27 = i25;
                                i16 = i16;
                            }
                            i28 = i15 * i36;
                            i29 = i26 * i36;
                            for (i30 = 0; i30 < i36; i30++) {
                                bArr[i28 + i30] = bArrM44557b[i29 + i30];
                            }
                            i15++;
                            i18 = i26 + 1;
                            i19 = i21 - 1;
                            i42 = 1;
                            if (i19 == 1) {
                                i47 = i20;
                                i44 = i27;
                                i34 = i19;
                                i14 = i18;
                                break loop2;
                            }
                            i20--;
                            i31 = f41070k;
                            if (iM44569b >= i31) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            if (iM44563a >= i31) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            if (!z10 && !z11) {
                                break;
                            }
                            i17 = i27;
                            i42 = 1;
                        }
                        if (i20 < 0) {
                            i20 = 0;
                        }
                        i47 = i20 + 2;
                        i44 = i27;
                        i42 = 1;
                        i48 = i18;
                        i34 = i19;
                        i43 = i15;
                        i45 = i16;
                        i39 = 0;
                    } else {
                        bArrM44557b = bArr3;
                    }
                } else {
                    int i56 = i15 * i36;
                    int i57 = i14 * i36;
                    for (int i58 = i39; i58 < i36; i58++) {
                        bArr[i56 + i58] = bArr3[i57 + i58];
                    }
                    i15++;
                    i14++;
                    i49++;
                    i34--;
                    if (i34 == i42) {
                        i44 = i52;
                        bArrM44557b = bArr3;
                        break loop2;
                    }
                    i44 = i52;
                    i50 = i39;
                    if ((i49 | i50) >= i47) {
                        i17 = i44;
                        bArrM44557b = bArr3;
                        i18 = i14;
                        i19 = i34;
                        i20 = i47;
                        while (true) {
                            boolean z14 = f41072m;
                            iM44569b = f41068a.m44569b(bArr, i17, bArrM44557b, i18, i19, 0, i36, interfaceC8424cv);
                            if (iM44569b != 0) {
                                System.arraycopy(bArrM44557b, i18 * i36, bArr, i15 * i36, iM44569b * i36);
                                i15 += iM44569b;
                                i32 = i18 + iM44569b;
                                i33 = i19 - iM44569b;
                                if (i33 <= i42) {
                                    i47 = i20;
                                    i14 = i32;
                                    i44 = i17;
                                    i34 = i33;
                                    i42 = i42;
                                    break loop2;
                                }
                                i14 = i32;
                                i21 = i33;
                            } else {
                                i21 = i19;
                                i14 = i18;
                            }
                            i22 = i15 * i36;
                            i23 = i17 * i36;
                            while (i24 < i36) {
                                bArr[i22 + i24] = bArr[i23 + i24];
                            }
                            i15++;
                            i25 = i17 + 1;
                            i16--;
                            if (i16 == 0) {
                                i47 = i20;
                                i42 = i42;
                                i44 = i25;
                                i34 = i21;
                                break loop2;
                            }
                            byte[] bArr6 = bArrM44557b;
                            byte[] bArr7 = bArr;
                            i26 = i14;
                            iM44563a = f41068a.m44563a(bArr6, i26, bArr7, i25, i16, 0, i36, interfaceC8424cv);
                            bArrM44557b = bArr6;
                            bArr = bArr7;
                            if (iM44563a != 0) {
                                System.arraycopy(bArr, i25 * i36, bArr, i15 * i36, iM44563a * i36);
                                i15 += iM44563a;
                                i27 = i25 + iM44563a;
                                i16 -= iM44563a;
                                if (i16 == 0) {
                                    i47 = i20;
                                    i44 = i27;
                                    i14 = i26;
                                    i34 = i21;
                                    i42 = 1;
                                    break loop2;
                                }
                            } else {
                                i27 = i25;
                                i16 = i16;
                            }
                            i28 = i15 * i36;
                            i29 = i26 * i36;
                            while (i30 < i36) {
                                bArr[i28 + i30] = bArrM44557b[i29 + i30];
                            }
                            i15++;
                            i18 = i26 + 1;
                            i19 = i21 - 1;
                            i42 = 1;
                            if (i19 == 1) {
                                i47 = i20;
                                i44 = i27;
                                i34 = i19;
                                i14 = i18;
                                break loop2;
                            }
                            i20--;
                            i31 = f41070k;
                            if (iM44569b >= i31) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            if (iM44563a >= i31) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            if (!z10 && !z11) {
                                break;
                            }
                            i17 = i27;
                            i42 = 1;
                        }
                        if (i20 < 0) {
                            i20 = 0;
                        }
                        i47 = i20 + 2;
                        i44 = i27;
                        i42 = 1;
                        i48 = i18;
                        i34 = i19;
                        i43 = i15;
                        i45 = i16;
                        i39 = 0;
                    } else {
                        bArrM44557b = bArr3;
                    }
                }
            }
        }
        if (i47 < i42) {
            i47 = i42;
        }
        this.f41073b = i47;
        if (i34 != i42) {
            if (i34 != 0) {
                System.arraycopy(bArrM44557b, i14 * i36, bArr, i15 * i36, i34 * i36);
                return;
            } else {
                C16412h0.m82600a("Comparison method violates its general contract!");
                return;
            }
        }
        System.arraycopy(bArr, i44 * i36, bArr, i15 * i36, i16 * i36);
        int i59 = (i15 + i16) * i36;
        int i60 = i14 * i36;
        for (int i61 = 0; i61 < i36; i61++) {
            bArr[i59 + i61] = bArrM44557b[i60 + i61];
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01b1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:102:0x00c0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:104:0x01ae A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:42:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:45:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:48:0x0101 A[LOOP:6: B:47:0x00ff->B:48:0x0101, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:53:0x011c  */
    /* JADX WARN: Code duplicated, block: B:55:0x012a  */
    /* JADX WARN: Code duplicated, block: B:58:0x0144  */
    /* JADX WARN: Code duplicated, block: B:61:0x014e A[LOOP:7: B:60:0x014c->B:61:0x014e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:78:0x019b  */
    /* JADX WARN: Code duplicated, block: B:80:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:81:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:83:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:84:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:88:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:90:0x01bb A[LOOP:5: B:40:0x00c4->B:90:0x01bb, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:91:0x01c0 A[LOOP:3: B:21:0x006f->B:91:0x01c0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:96:0x00f0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:0x0115 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:0x0140 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:0x0161 A[SYNTHETIC] */
    /* JADX INFO: renamed from: b */
    private final void m44554b(int i10, int i11, int i12, int i13) {
        int i14;
        int i15;
        int i16;
        byte[] bArr;
        int i17;
        int i18;
        int i19;
        byte[] bArr2;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int iM44563a;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        boolean z10;
        boolean z11;
        int i32;
        int i33 = i13;
        if (f41072m && i11 > 0 && i33 > 0) {
            int i34 = i10 + i11;
        }
        byte[] bArr3 = this.f41078g;
        byte[] bArrM44557b = m44557b(i33);
        int i35 = this.f41080i;
        int i36 = i33 * i35;
        int i37 = 0;
        System.arraycopy(bArr3, i12 * i35, bArrM44557b, 0, i36);
        int i38 = i10 + i11;
        int i39 = i33 - 1;
        int i40 = i12 + i33;
        int i41 = (i40 - 1) * i35;
        int i42 = (i38 - 1) * i35;
        for (int i43 = 0; i43 < i35; i43++) {
            bArr3[i41 + i43] = bArr3[i42 + i43];
        }
        int i44 = i40 - 2;
        int i45 = i38 - 2;
        int i46 = i11 - 1;
        if (i46 == 0) {
            System.arraycopy(bArrM44557b, 0, bArr3, (i44 - i39) * i35, i36);
            return;
        }
        int i47 = 1;
        if (i33 == 1) {
            int i48 = i44 - i46;
            System.arraycopy(bArr3, ((i45 - i46) + 1) * i35, bArr3, (i48 + 1) * i35, i46 * i35);
            int i49 = i48 * i35;
            int i50 = i39 * i35;
            while (i37 < i35) {
                bArr3[i49 + i37] = bArrM44557b[i50 + i37];
                i37++;
            }
            return;
        }
        InterfaceC8424cv interfaceC8424cv = this.f41079h;
        int i51 = this.f41073b;
        loop2: while (true) {
            i14 = i45;
            i15 = i46;
            i16 = i39;
            int i52 = i37;
            int i53 = i52;
            while (true) {
                boolean z12 = f41072m;
                byte[] bArr4 = bArr3;
                int i54 = i35;
                InterfaceC8424cv interfaceC8424cv2 = interfaceC8424cv;
                int iMo44547a = interfaceC8424cv2.mo44547a(i54, bArrM44557b, i16, bArr4, i14);
                interfaceC8424cv = interfaceC8424cv2;
                i35 = i54;
                bArr3 = bArr4;
                if (iMo44547a < 0) {
                    int i55 = i44 * i35;
                    int i56 = i14 * i35;
                    while (i37 < i35) {
                        bArr3[i55 + i37] = bArr3[i56 + i37];
                        i37++;
                    }
                    i44--;
                    i14--;
                    i52 += i47;
                    i15--;
                    if (i15 == 0) {
                        bArr = bArrM44557b;
                        break loop2;
                    }
                    i53 = 0;
                    if ((i52 | i53) >= i51) {
                        int i57 = i14;
                        i17 = i15;
                        i18 = i57;
                        i51 = i51;
                        while (true) {
                            boolean z13 = f41072m;
                            i19 = i16;
                            byte[] bArr5 = bArr3;
                            bArr2 = bArrM44557b;
                            int iM44569b = f41068a.m44569b(bArr2, i19, bArr5, i10, i17, i17 - 1, i35, interfaceC8424cv);
                            bArr3 = bArr5;
                            i20 = i17 - iM44569b;
                            if (i20 != 0) {
                                i44 -= i20;
                                int i58 = i18 - i20;
                                i32 = i17 - i20;
                                System.arraycopy(bArr3, (i58 + 1) * i35, bArr3, (i44 + 1) * i35, i20 * i35);
                                i14 = i58;
                                i15 = i32;
                                if (i32 == 0) {
                                    bArr = bArr2;
                                    i51 = i51;
                                    i16 = i19;
                                    break loop2;
                                }
                            } else {
                                int i59 = i17;
                                i14 = i18;
                                i15 = i59;
                            }
                            i21 = i44 * i35;
                            i22 = i19 * i35;
                            for (i23 = 0; i23 < i35; i23++) {
                                bArr3[i21 + i23] = bArr2[i22 + i23];
                            }
                            i44--;
                            i24 = i19 - 1;
                            i25 = i14;
                            i26 = i33 - 1;
                            if (i26 == i47) {
                                bArr = bArr2;
                                i33 = i26;
                                i16 = i24;
                            } else {
                                bArr = bArr2;
                                iM44563a = i26 - f41068a.m44563a(bArr3, i25, bArr2, 0, i26, i33 - 2, i35, interfaceC8424cv);
                                if (iM44563a != 0) {
                                    int i60 = i44 - iM44563a;
                                    i16 = i24 - iM44563a;
                                    i27 = i26 - iM44563a;
                                    System.arraycopy(bArr, (i16 + 1) * i35, bArr3, (i60 + 1) * i35, iM44563a * i35);
                                    i44 = i60;
                                    if (i27 <= i47) {
                                        i14 = i25;
                                        i33 = i27;
                                        i51 = i51;
                                        break loop2;
                                    }
                                } else {
                                    i27 = i26;
                                    i16 = i24;
                                }
                                i28 = i44 * i35;
                                i29 = i25 * i35;
                                for (i30 = 0; i30 < i35; i30++) {
                                    bArr3[i28 + i30] = bArr3[i29 + i30];
                                }
                                i44--;
                                i25--;
                                i17 = i15 - 1;
                                if (i17 == 0) {
                                    i33 = i27;
                                    i15 = i17;
                                    i47 = 1;
                                } else {
                                    i47 = 1;
                                    i51--;
                                    i31 = f41070k;
                                    if (i20 >= i31) {
                                        z10 = true;
                                    } else {
                                        z10 = false;
                                    }
                                    if (iM44563a >= i31) {
                                        z11 = true;
                                    } else {
                                        z11 = false;
                                    }
                                    if (z11 || z10) {
                                        i18 = i25;
                                        i33 = i27;
                                        bArrM44557b = bArr;
                                    } else {
                                        if (i51 < 0) {
                                            i51 = 0;
                                        }
                                        i51 += 2;
                                        i37 = 0;
                                        i45 = i25;
                                        i33 = i27;
                                        bArrM44557b = bArr;
                                        i39 = i16;
                                        i46 = i17;
                                    }
                                }
                            }
                            i14 = i25;
                            break loop2;
                        }
                    }
                    i37 = 0;
                } else {
                    int i61 = i44 * i35;
                    int i62 = i16 * i35;
                    for (int i63 = 0; i63 < i35; i63++) {
                        bArr3[i61 + i63] = bArrM44557b[i62 + i63];
                    }
                    i44--;
                    i16--;
                    i53++;
                    i33--;
                    if (i33 == i47) {
                        bArr = bArrM44557b;
                        break loop2;
                    }
                    i52 = 0;
                    if ((i52 | i53) >= i51) {
                        int i510 = i14;
                        i17 = i15;
                        i18 = i510;
                        i51 = i51;
                        while (true) {
                            boolean z14 = f41072m;
                            i19 = i16;
                            byte[] bArr6 = bArr3;
                            bArr2 = bArrM44557b;
                            int iM44569b2 = f41068a.m44569b(bArr2, i19, bArr6, i10, i17, i17 - 1, i35, interfaceC8424cv);
                            bArr3 = bArr6;
                            i20 = i17 - iM44569b2;
                            if (i20 != 0) {
                                i44 -= i20;
                                int i511 = i18 - i20;
                                i32 = i17 - i20;
                                System.arraycopy(bArr3, (i511 + 1) * i35, bArr3, (i44 + 1) * i35, i20 * i35);
                                i14 = i511;
                                i15 = i32;
                                if (i32 == 0) {
                                    bArr = bArr2;
                                    i51 = i51;
                                    i16 = i19;
                                    break loop2;
                                }
                            } else {
                                int i512 = i17;
                                i14 = i18;
                                i15 = i512;
                            }
                            i21 = i44 * i35;
                            i22 = i19 * i35;
                            while (i23 < i35) {
                                bArr3[i21 + i23] = bArr2[i22 + i23];
                            }
                            i44--;
                            i24 = i19 - 1;
                            i25 = i14;
                            i26 = i33 - 1;
                            if (i26 == i47) {
                                bArr = bArr2;
                                i33 = i26;
                                i16 = i24;
                            } else {
                                bArr = bArr2;
                                iM44563a = i26 - f41068a.m44563a(bArr3, i25, bArr2, 0, i26, i33 - 2, i35, interfaceC8424cv);
                                if (iM44563a != 0) {
                                    int i64 = i44 - iM44563a;
                                    i16 = i24 - iM44563a;
                                    i27 = i26 - iM44563a;
                                    System.arraycopy(bArr, (i16 + 1) * i35, bArr3, (i64 + 1) * i35, iM44563a * i35);
                                    i44 = i64;
                                    if (i27 <= i47) {
                                        i14 = i25;
                                        i33 = i27;
                                        i51 = i51;
                                        break loop2;
                                    }
                                } else {
                                    i27 = i26;
                                    i16 = i24;
                                }
                                i28 = i44 * i35;
                                i29 = i25 * i35;
                                while (i30 < i35) {
                                    bArr3[i28 + i30] = bArr3[i29 + i30];
                                }
                                i44--;
                                i25--;
                                i17 = i15 - 1;
                                if (i17 == 0) {
                                    i33 = i27;
                                    i15 = i17;
                                    i47 = 1;
                                } else {
                                    i47 = 1;
                                    i51--;
                                    i31 = f41070k;
                                    if (i20 >= i31) {
                                        z10 = true;
                                    } else {
                                        z10 = false;
                                    }
                                    if (iM44563a >= i31) {
                                        z11 = true;
                                    } else {
                                        z11 = false;
                                    }
                                    if (z11 || z10) {
                                        i18 = i25;
                                        i33 = i27;
                                        bArrM44557b = bArr;
                                    } else {
                                        if (i51 < 0) {
                                            i51 = 0;
                                        }
                                        i51 += 2;
                                        i37 = 0;
                                        i45 = i25;
                                        i33 = i27;
                                        bArrM44557b = bArr;
                                        i39 = i16;
                                        i46 = i17;
                                    }
                                }
                            }
                            i14 = i25;
                            break loop2;
                        }
                    }
                    i37 = 0;
                }
            }
        }
        if (i51 < i47) {
            i51 = i47;
        }
        this.f41073b = i51;
        if (i33 != i47) {
            if (i33 != 0) {
                System.arraycopy(bArr, 0, bArr3, (i44 - (i33 - 1)) * i35, i33 * i35);
                return;
            } else {
                C16412h0.m82600a("Comparison method violates its general contract!");
                return;
            }
        }
        int i65 = i44 - i15;
        System.arraycopy(bArr3, ((i14 - i15) + i47) * i35, bArr3, (i65 + 1) * i35, i15 * i35);
        int i66 = i65 * i35;
        int i67 = i16 * i35;
        for (int i68 = 0; i68 < i35; i68++) {
            bArr3[i66 + i68] = bArr[i67 + i68];
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:10:0x001b  */
    /* JADX WARN: Code duplicated, block: B:12:0x002a  */
    /* JADX WARN: Code duplicated, block: B:14:0x0036  */
    /* JADX WARN: Code duplicated, block: B:21:0x0048 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:22:0x0044 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:24:0x0044 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX INFO: renamed from: c */
    public final void m44559c() {
        int[] iArr;
        int[] iArr2;
        int[] iArr3;
        while (true) {
            int i10 = this.f41075d;
            if (i10 <= 1) {
                return;
            }
            int i11 = i10 - 2;
            if (i11 >= 1) {
                int[] iArr4 = this.f41077f;
                if (iArr4[i10 - 3] > iArr4[i11] + iArr4[i10 - 1]) {
                    if (i11 >= 2) {
                        iArr2 = this.f41077f;
                        if (iArr2[i10 - 4] <= iArr2[i11] + iArr2[i10 - 3]) {
                            iArr3 = this.f41077f;
                            if (iArr3[i10 - 3] < iArr3[i10 - 1]) {
                                i11 = i10 - 3;
                            }
                        }
                    }
                    iArr = this.f41077f;
                    if (iArr[i11] > iArr[i10 - 1]) {
                        return;
                    }
                } else {
                    iArr3 = this.f41077f;
                    if (iArr3[i10 - 3] < iArr3[i10 - 1]) {
                        i11 = i10 - 3;
                    }
                }
            } else {
                if (i11 >= 2) {
                    iArr2 = this.f41077f;
                    if (iArr2[i10 - 4] <= iArr2[i11] + iArr2[i10 - 3]) {
                        iArr3 = this.f41077f;
                        if (iArr3[i10 - 3] < iArr3[i10 - 1]) {
                            i11 = i10 - 3;
                        }
                    }
                }
                iArr = this.f41077f;
                if (iArr[i11] > iArr[i10 - 1]) {
                    return;
                }
            }
            m44549a(i11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public final void m44560d() {
        while (true) {
            int i10 = this.f41075d;
            if (i10 <= 1) {
                return;
            }
            int i11 = i10 - 2;
            if (i11 > 0) {
                int[] iArr = this.f41077f;
                if (iArr[i10 - 3] < iArr[i10 - 1]) {
                    i11 = i10 - 3;
                }
            }
            m44549a(i11);
        }
    }

    /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.cw$a */
    public static final class a {
        private a() {
        }

        /* JADX INFO: renamed from: a */
        private final void m44566a(byte[] bArr, int i10, int i11, int i12, int i13, InterfaceC8424cv interfaceC8424cv) {
            boolean unused = C8425cw.f41072m;
            if (i12 == i10) {
                i12++;
            }
            byte[] bArr2 = new byte[i13];
            while (i12 < i11) {
                int i14 = i12 * i13;
                for (int i15 = 0; i15 < i13; i15++) {
                    bArr2[i15] = bArr[i14 + i15];
                }
                boolean unused2 = C8425cw.f41072m;
                int i16 = i10;
                int i17 = i12;
                while (i16 < i17) {
                    int i18 = (i16 + i17) >>> 1;
                    byte[] bArr3 = bArr;
                    int i19 = i13;
                    InterfaceC8424cv interfaceC8424cv2 = interfaceC8424cv;
                    if (interfaceC8424cv2.mo44547a(i19, bArr2, 0, bArr3, i18) < 0) {
                        i17 = i18;
                    } else {
                        i16 = i18 + 1;
                    }
                    interfaceC8424cv = interfaceC8424cv2;
                    i13 = i19;
                    bArr = bArr3;
                }
                byte[] bArr4 = bArr;
                int i20 = i13;
                InterfaceC8424cv interfaceC8424cv3 = interfaceC8424cv;
                boolean unused3 = C8425cw.f41072m;
                int i21 = i12 - i16;
                if (i21 == 1) {
                    int i22 = i16 * i20;
                    int i23 = (i16 + 1) * i20;
                    for (int i24 = 0; i24 < i20; i24++) {
                        bArr4[i23 + i24] = bArr4[i22 + i24];
                    }
                } else if (i21 != 2) {
                    System.arraycopy(bArr4, i16 * i20, bArr4, (i16 + 1) * i20, i21 * i20);
                } else {
                    int i25 = i16 * i20;
                    int i26 = (i16 + 1) * i20;
                    int i27 = (i16 + 2) * i20;
                    for (int i28 = 0; i28 < i20; i28++) {
                        bArr4[i27 + i28] = bArr4[i26 + i28];
                    }
                    for (int i29 = 0; i29 < i20; i29++) {
                        bArr4[i26 + i29] = bArr4[i25 + i29];
                    }
                }
                int i30 = i16 * i20;
                for (int i31 = 0; i31 < i20; i31++) {
                    bArr4[i30 + i31] = bArr2[i31];
                }
                i12++;
                interfaceC8424cv = interfaceC8424cv3;
                i13 = i20;
                bArr = bArr4;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public final int m44569b(byte[] bArr, int i10, byte[] bArr2, int i11, int i12, int i13, int i14, InterfaceC8424cv interfaceC8424cv) {
            int i15;
            int i16;
            boolean unused = C8425cw.f41072m;
            int i17 = i11 + i13;
            if (interfaceC8424cv.mo44547a(i14, bArr, i10, bArr2, i17) < 0) {
                int i18 = i13 + 1;
                int i19 = 0;
                int i20 = 1;
                while (i20 < i18 && interfaceC8424cv.mo44547a(i14, bArr, i10, bArr2, i17 - i20) < 0) {
                    int i21 = (i20 * 2) + 1;
                    if (i21 <= 0) {
                        i21 = i18;
                    }
                    int i22 = i21;
                    i19 = i20;
                    i20 = i22;
                }
                if (i20 <= i18) {
                    i18 = i20;
                }
                i16 = i13 - i18;
                i15 = i13 - i19;
            } else {
                int i23 = i12 - i13;
                int i24 = 0;
                int i25 = 1;
                while (i25 < i23 && interfaceC8424cv.mo44547a(i14, bArr, i10, bArr2, i17 + i25) >= 0) {
                    int i26 = (i25 * 2) + 1;
                    if (i26 <= 0) {
                        i26 = i23;
                    }
                    int i27 = i26;
                    i24 = i25;
                    i25 = i27;
                }
                if (i25 <= i23) {
                    i23 = i25;
                }
                i15 = i13 + i23;
                i16 = i24 + i13;
            }
            if (C8425cw.f41072m) {
            }
            int i28 = i16 + 1;
            while (i28 < i15) {
                int i29 = ((i15 - i28) >>> 1) + i28;
                if (interfaceC8424cv.mo44547a(i14, bArr, i10, bArr2, i11 + i29) < 0) {
                    i15 = i29;
                } else {
                    i28 = i29 + 1;
                }
            }
            boolean unused2 = C8425cw.f41072m;
            return i15;
        }

        public /* synthetic */ a(byte b10) {
            this();
        }

        /* JADX INFO: renamed from: b */
        private final int m44568b(byte[] bArr, int i10, int i11, int i12, InterfaceC8424cv interfaceC8424cv) {
            boolean unused = C8425cw.f41072m;
            int i13 = i10 + 1;
            if (i13 == i11) {
                return 1;
            }
            int iMo44547a = interfaceC8424cv.mo44547a(i12, bArr, i13, bArr, i10);
            int i14 = i10 + 2;
            if (iMo44547a < 0) {
                while (i14 < i11 && interfaceC8424cv.mo44547a(i12, bArr, i14, bArr, i14 - 1) < 0) {
                    i14++;
                }
                m44565a(bArr, i10, i14, i12);
            } else {
                while (i14 < i11 && interfaceC8424cv.mo44547a(i12, bArr, i14, bArr, i14 - 1) >= 0) {
                    i14++;
                }
            }
            return i14 - i10;
        }

        /* JADX INFO: renamed from: a */
        public final void m44570a(byte[] bArr, int i10, int i11, int i12, InterfaceC8424cv interfaceC8424cv) {
            bArr.getClass();
            interfaceC8424cv.getClass();
            m44564a(bArr.length / i12, i10, i11);
            int i13 = i11 - i10;
            if (i13 < 2) {
                return;
            }
            if (i13 < C8425cw.f41069j) {
                m44566a(bArr, i10, i11, i10 + m44568b(bArr, i10, i11, i12, interfaceC8424cv), i12, interfaceC8424cv);
                return;
            }
            int i14 = i11;
            int i15 = i12;
            InterfaceC8424cv interfaceC8424cv2 = interfaceC8424cv;
            C8425cw c8425cw = new C8425cw(bArr, interfaceC8424cv2, i15, (byte) 0);
            int iM44561a = m44561a(i13);
            int i16 = i10;
            while (true) {
                int i17 = i15;
                InterfaceC8424cv interfaceC8424cv3 = interfaceC8424cv2;
                int iM44568b = m44568b(bArr, i16, i14, i17, interfaceC8424cv3);
                int i18 = i14;
                interfaceC8424cv2 = interfaceC8424cv3;
                i15 = i17;
                if (iM44568b < iM44561a) {
                    int i19 = i13 <= iM44561a ? i13 : iM44561a;
                    m44566a(bArr, i16, i16 + i19, i16 + iM44568b, i15, interfaceC8424cv2);
                    iM44568b = i19;
                }
                c8425cw.m44550a(i16, iM44568b);
                c8425cw.m44559c();
                int i20 = i16 + iM44568b;
                i13 -= iM44568b;
                if (i13 == 0) {
                    break;
                }
                i14 = i18;
                i16 = i20;
            }
            boolean unused = C8425cw.f41072m;
            c8425cw.m44560d();
            if (C8425cw.f41072m) {
                int unused2 = c8425cw.f41075d;
            }
        }

        /* JADX INFO: renamed from: a */
        private final void m44564a(int i10, int i11, int i12) {
            if (i11 >= 0 && i12 <= i10) {
                if (i11 <= i12) {
                    return;
                }
                C15487a.m79852a("start > end: ", i11, " > ", i12);
            } else {
                throw new ArrayIndexOutOfBoundsException("start < 0 || end > len. start=" + i11 + ", end=" + i12 + ", len=" + i10);
            }
        }

        /* JADX INFO: renamed from: a */
        private final void m44565a(byte[] bArr, int i10, int i11, int i12) {
            while (true) {
                i11--;
                if (i10 >= i11) {
                    return;
                }
                int i13 = i10 * i12;
                int i14 = i11 * i12;
                for (int i15 = 0; i15 < i12; i15++) {
                    int i16 = i13 + i15;
                    byte b10 = bArr[i16];
                    int i17 = i14 + i15;
                    bArr[i16] = bArr[i17];
                    bArr[i17] = b10;
                }
                i10++;
            }
        }

        /* JADX INFO: renamed from: a */
        private final int m44561a(int i10) {
            boolean unused = C8425cw.f41072m;
            int i11 = 0;
            while (i10 >= C8425cw.f41069j) {
                i11 |= i10 & 1;
                i10 >>= 1;
            }
            return i10 + i11;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public final int m44563a(byte[] bArr, int i10, byte[] bArr2, int i11, int i12, int i13, int i14, InterfaceC8424cv interfaceC8424cv) {
            int i15;
            int i16;
            boolean unused = C8425cw.f41072m;
            int i17 = i11 + i13;
            if (interfaceC8424cv.mo44547a(i14, bArr, i10, bArr2, i17) > 0) {
                int i18 = i12 - i13;
                int i19 = 0;
                int i20 = 1;
                while (i20 < i18 && interfaceC8424cv.mo44547a(i14, bArr, i10, bArr2, i17 + i20) > 0) {
                    int i21 = (i20 * 2) + 1;
                    if (i21 <= 0) {
                        i21 = i18;
                    }
                    int i22 = i21;
                    i19 = i20;
                    i20 = i22;
                }
                if (i20 <= i18) {
                    i18 = i20;
                }
                i15 = i19 + i13;
                i16 = i18 + i13;
            } else {
                int i23 = i13 + 1;
                int i24 = 0;
                int i25 = 1;
                while (i25 < i23 && interfaceC8424cv.mo44547a(i14, bArr, i10, bArr2, i17 - i25) <= 0) {
                    int i26 = (i25 * 2) + 1;
                    if (i26 <= 0) {
                        i26 = i23;
                    }
                    int i27 = i26;
                    i24 = i25;
                    i25 = i27;
                }
                if (i25 <= i23) {
                    i23 = i25;
                }
                int i28 = i13 - i24;
                i15 = i13 - i23;
                i16 = i28;
            }
            if (C8425cw.f41072m) {
            }
            int i29 = i15 + 1;
            while (i29 < i16) {
                int i30 = ((i16 - i29) >>> 1) + i29;
                if (interfaceC8424cv.mo44547a(i14, bArr, i10, bArr2, i11 + i30) > 0) {
                    i29 = i30 + 1;
                } else {
                    i16 = i30;
                }
            }
            boolean unused2 = C8425cw.f41072m;
            return i16;
        }
    }

    public /* synthetic */ C8425cw(byte[] bArr, InterfaceC8424cv interfaceC8424cv, int i10, byte b10) {
        this(bArr, interfaceC8424cv, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public final void m44550a(int i10, int i11) {
        int[] iArr = this.f41076e;
        int i12 = this.f41075d;
        iArr[i12] = i10;
        this.f41077f[i12] = i11;
        this.f41075d = i12 + 1;
    }

    /* JADX INFO: renamed from: a */
    private final void m44549a(int i10) {
        byte[] bArr;
        int iM44563a;
        if (f41072m) {
            int i11 = this.f41075d;
            if (i10 != i11 - 2) {
                int i12 = i11 - 3;
            }
        }
        int[] iArr = this.f41076e;
        int i13 = iArr[i10];
        int[] iArr2 = this.f41077f;
        int i14 = iArr2[i10];
        int i15 = i10 + 1;
        int i16 = iArr[i15];
        int i17 = iArr2[i15];
        iArr2[i10] = i14 + i17;
        int i18 = this.f41075d;
        if (i10 == i18 - 3) {
            int i19 = i10 + 2;
            iArr[i15] = iArr[i19];
            iArr2[i15] = iArr2[i19];
        }
        this.f41075d = i18 - 1;
        a aVar = f41068a;
        byte[] bArr2 = this.f41078g;
        int iM44569b = aVar.m44569b(bArr2, i16, bArr2, i13, i14, 0, this.f41080i, this.f41079h);
        int i20 = i13 + iM44569b;
        int i21 = i14 - iM44569b;
        if (i21 == 0 || (iM44563a = aVar.m44563a((bArr = this.f41078g), (i20 + i21) - 1, bArr, i16, i17, i17 - 1, this.f41080i, this.f41079h)) == 0) {
            return;
        }
        if (i21 <= iM44563a) {
            m44551a(i20, i21, i16, iM44563a);
        } else {
            m44554b(i20, i21, i16, iM44563a);
        }
    }

    /* JADX INFO: renamed from: b */
    private final byte[] m44557b(int i10) {
        byte[] bArr = this.f41074c;
        bArr.getClass();
        int length = bArr.length;
        int i11 = this.f41080i;
        if (length < i10 * i11) {
            int i12 = (i10 >> 1) | i10;
            int i13 = i12 | (i12 >> 2);
            int i14 = i13 | (i13 >> 4);
            int i15 = i14 | (i14 >> 8);
            int i16 = (i15 | (i15 >> 16)) + 1;
            if (i16 >= 0) {
                i10 = Math.min(i16, (this.f41078g.length / i11) >>> 1);
            }
            this.f41074c = new byte[i10 * this.f41080i];
        }
        byte[] bArr2 = this.f41074c;
        bArr2.getClass();
        return bArr2;
    }
}
