package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class j45 extends i45 {

    /* JADX INFO: renamed from: e */
    public static final int[] f50630e = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, -1, 63, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -2, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, -1, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};

    /* JADX INFO: renamed from: c */
    public int f50631c;

    /* JADX INFO: renamed from: d */
    public final int[] f50632d;

    public j45(int i10, byte[] bArr) {
        this.f49750a = bArr;
        this.f50632d = f50630e;
        this.f50631c = 0;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00c7  */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00f7, code lost:
    
        if (r2 != 4) goto L65;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v2, types: [int] */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21, types: [int] */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [int] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m51103a(byte[] bArr, int i10, int i11, boolean z10) {
        boolean z11;
        ?? r10;
        ?? r11;
        int i12 = this.f50631c;
        boolean z12 = false;
        if (i12 == 6) {
            return false;
        }
        byte[] bArr2 = this.f49750a;
        int[] iArr = this.f50632d;
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        ?? r12 = i12;
        while (true) {
            if (i13 >= i11) {
                z11 = z12;
                r10 = r12;
                break;
            }
            if (r12 != 0) {
                z11 = z12;
                r11 = r12;
            } else {
                while (true) {
                    int i16 = i13 + 4;
                    if (i16 > i11) {
                        z11 = z12;
                        break;
                    }
                    z11 = z12;
                    i14 = (iArr[bArr[i13] & 255] << 18) | (iArr[bArr[i13 + 1] & 255] << 12) | (iArr[bArr[i13 + 2] & 255] << 6) | iArr[bArr[i13 + 3] & 255];
                    if (i14 < 0) {
                        break;
                    }
                    bArr2[i15 + 2] = (byte) i14;
                    bArr2[i15 + 1] = (byte) (i14 >> 8);
                    bArr2[i15] = (byte) (i14 >> 16);
                    i15 += 3;
                    z12 = z11;
                    i13 = i16;
                }
                if (i13 >= i11) {
                    r10 = z11;
                    break;
                }
                r11 = z11;
            }
            int i17 = i13 + 1;
            int i18 = iArr[bArr[i13] & 255];
            if (r11 != 0) {
                if (r11 != 1) {
                    if (r11 != 2) {
                        if (r11 != 3) {
                            if (r11 != 4) {
                                if (r11 == 5 && i18 != -1) {
                                    this.f50631c = 6;
                                    return z11;
                                }
                            } else if (i18 == -2) {
                                r11++;
                            } else if (i18 != -1) {
                                this.f50631c = 6;
                                return z11;
                            }
                        } else if (i18 >= 0) {
                            i18 |= i14 << 6;
                            bArr2[i15 + 2] = (byte) i18;
                            bArr2[i15 + 1] = (byte) (i18 >> 8);
                            bArr2[i15] = (byte) (i18 >> 16);
                            i15 += 3;
                            r11 = z11;
                        } else if (i18 == -2) {
                            bArr2[i15 + 1] = (byte) (i14 >> 2);
                            bArr2[i15] = (byte) (i14 >> 10);
                            i15 += 2;
                            r11 = 5;
                        } else if (i18 != -1) {
                            this.f50631c = 6;
                            return z11;
                        }
                    } else if (i18 >= 0) {
                        i18 |= i14 << 6;
                        r11++;
                    } else if (i18 == -2) {
                        bArr2[i15] = (byte) (i14 >> 4);
                        i15++;
                        r11 = 4;
                    } else if (i18 != -1) {
                        this.f50631c = 6;
                        return z11;
                    }
                } else if (i18 >= 0) {
                    i18 |= i14 << 6;
                    r11++;
                } else if (i18 != -1) {
                    this.f50631c = 6;
                    return z11;
                }
                i14 = i18;
            } else if (i18 >= 0) {
                r11++;
                i14 = i18;
            } else if (i18 != -1) {
                this.f50631c = 6;
                return z11;
            }
            i13 = i17;
            z12 = z11;
            r12 = r11;
        }
        if (r10 != 1) {
            if (r10 == 2) {
                bArr2[i15] = (byte) (i14 >> 4);
                i15++;
            } else if (r10 == 3) {
                int i19 = i15 + 1;
                bArr2[i15] = (byte) (i14 >> 10);
                i15 += 2;
                bArr2[i19] = (byte) (i14 >> 2);
            }
            this.f50631c = r10;
            this.f49751b = i15;
            return true;
        }
        this.f50631c = 6;
        return z11;
    }
}
