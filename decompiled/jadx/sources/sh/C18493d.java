package sh;

import p490n6.C16412h0;

/* JADX INFO: renamed from: sh.d */
/* JADX INFO: loaded from: classes4.dex */
public final class C18493d {
    /* JADX INFO: renamed from: a */
    public static int m89721a(C18491b c18491b) {
        return m89722b(c18491b, true) + m89722b(c18491b, false);
    }

    /* JADX INFO: renamed from: b */
    public static int m89722b(C18491b c18491b, boolean z10) {
        int iM89695d = z10 ? c18491b.m89695d() : c18491b.m89696e();
        int iM89696e = z10 ? c18491b.m89696e() : c18491b.m89695d();
        byte[][] bArrM89694c = c18491b.m89694c();
        int i10 = 0;
        for (int i11 = 0; i11 < iM89695d; i11++) {
            byte b10 = -1;
            int i12 = 0;
            for (int i13 = 0; i13 < iM89696e; i13++) {
                byte b11 = z10 ? bArrM89694c[i11][i13] : bArrM89694c[i13][i11];
                if (b11 == b10) {
                    i12++;
                } else {
                    if (i12 >= 5) {
                        i10 += i12 - 2;
                    }
                    i12 = 1;
                    b10 = b11;
                }
            }
            if (i12 >= 5) {
                i10 += i12 - 2;
            }
        }
        return i10;
    }

    /* JADX INFO: renamed from: c */
    public static int m89723c(C18491b c18491b) {
        byte[][] bArrM89694c = c18491b.m89694c();
        int iM89696e = c18491b.m89696e();
        int iM89695d = c18491b.m89695d();
        int i10 = 0;
        for (int i11 = 0; i11 < iM89695d - 1; i11++) {
            byte[] bArr = bArrM89694c[i11];
            int i12 = 0;
            while (i12 < iM89696e - 1) {
                byte b10 = bArr[i12];
                int i13 = i12 + 1;
                if (b10 == bArr[i13]) {
                    byte[] bArr2 = bArrM89694c[i11 + 1];
                    if (b10 == bArr2[i12] && b10 == bArr2[i13]) {
                        i10++;
                    }
                }
                i12 = i13;
            }
        }
        return i10 * 3;
    }

    /* JADX INFO: renamed from: d */
    public static int m89724d(C18491b c18491b) {
        byte[][] bArrM89694c = c18491b.m89694c();
        int iM89696e = c18491b.m89696e();
        int iM89695d = c18491b.m89695d();
        int i10 = 0;
        for (int i11 = 0; i11 < iM89695d; i11++) {
            for (int i12 = 0; i12 < iM89696e; i12++) {
                byte[] bArr = bArrM89694c[i11];
                int i13 = i12 + 6;
                if (i13 < iM89696e && bArr[i12] == 1 && bArr[i12 + 1] == 0 && bArr[i12 + 2] == 1 && bArr[i12 + 3] == 1 && bArr[i12 + 4] == 1 && bArr[i12 + 5] == 0 && bArr[i13] == 1 && (m89727g(bArr, i12 - 4, i12) || m89727g(bArr, i12 + 7, i12 + 11))) {
                    i10++;
                }
                int i14 = i11 + 6;
                if (i14 < iM89695d && bArrM89694c[i11][i12] == 1 && bArrM89694c[i11 + 1][i12] == 0 && bArrM89694c[i11 + 2][i12] == 1 && bArrM89694c[i11 + 3][i12] == 1 && bArrM89694c[i11 + 4][i12] == 1 && bArrM89694c[i11 + 5][i12] == 0 && bArrM89694c[i14][i12] == 1 && (m89728h(bArrM89694c, i12, i11 - 4, i11) || m89728h(bArrM89694c, i12, i11 + 7, i11 + 11))) {
                    i10++;
                }
            }
        }
        return i10 * 40;
    }

    /* JADX INFO: renamed from: e */
    public static int m89725e(C18491b c18491b) {
        byte[][] bArrM89694c = c18491b.m89694c();
        int iM89696e = c18491b.m89696e();
        int iM89695d = c18491b.m89695d();
        int i10 = 0;
        for (int i11 = 0; i11 < iM89695d; i11++) {
            byte[] bArr = bArrM89694c[i11];
            for (int i12 = 0; i12 < iM89696e; i12++) {
                if (bArr[i12] == 1) {
                    i10++;
                }
            }
        }
        int iM89695d2 = c18491b.m89695d() * c18491b.m89696e();
        return ((Math.abs((i10 << 1) - iM89695d2) * 10) / iM89695d2) * 10;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:16:0x003b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:17:0x003c A[RETURN] */
    /* JADX INFO: renamed from: f */
    public static boolean m89726f(int i10, int i11, int i12) {
        int i13;
        int i14;
        switch (i10) {
            case 0:
                i12 += i11;
                i13 = i12 & 1;
                if (i13 == 0) {
                    return true;
                }
                return false;
            case 1:
                i13 = i12 & 1;
                if (i13 == 0) {
                    return true;
                }
                return false;
            case 2:
                i13 = i11 % 3;
                if (i13 == 0) {
                    return true;
                }
                return false;
            case 3:
                i13 = (i12 + i11) % 3;
                if (i13 == 0) {
                    return true;
                }
                return false;
            case 4:
                i12 /= 2;
                i11 /= 3;
                i12 += i11;
                i13 = i12 & 1;
                if (i13 == 0) {
                    return true;
                }
                return false;
            case 5:
                int i15 = i12 * i11;
                i13 = (i15 & 1) + (i15 % 3);
                if (i13 == 0) {
                    return true;
                }
                return false;
            case 6:
                int i16 = i12 * i11;
                i14 = (i16 & 1) + (i16 % 3);
                i13 = i14 & 1;
                if (i13 == 0) {
                    return true;
                }
                return false;
            case 7:
                i14 = ((i12 * i11) % 3) + ((i12 + i11) & 1);
                i13 = i14 & 1;
                if (i13 == 0) {
                    return true;
                }
                return false;
            default:
                C16412h0.m82600a("Invalid mask pattern: ".concat(String.valueOf(i10)));
                return false;
        }
    }

    /* JADX INFO: renamed from: g */
    public static boolean m89727g(byte[] bArr, int i10, int i11) {
        int iMin = Math.min(i11, bArr.length);
        for (int iMax = Math.max(i10, 0); iMax < iMin; iMax++) {
            if (bArr[iMax] == 1) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: h */
    public static boolean m89728h(byte[][] bArr, int i10, int i11, int i12) {
        int iMin = Math.min(i12, bArr.length);
        for (int iMax = Math.max(i11, 0); iMax < iMin; iMax++) {
            if (bArr[iMax][i10] == 1) {
                return false;
            }
        }
        return true;
    }
}
