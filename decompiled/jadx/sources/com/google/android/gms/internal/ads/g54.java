package com.google.android.gms.internal.ads;

import com.qix.library.command.CommandCode;
import com.qix.library.sdk.BTConstants;
import java.lang.reflect.Array;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class g54 {

    /* JADX INFO: renamed from: a */
    public static final byte[] f48158a = {0, 0, 0, 1};

    /* JADX INFO: renamed from: b */
    public static final float[] f48159b = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 2.1818182f, 1.8181819f, 2.909091f, 2.4242425f, 1.6363636f, 1.3636364f, 1.939394f, 1.6161616f, 1.3333334f, 1.5f, 2.0f};

    /* JADX INFO: renamed from: c */
    public static final Object f48160c = new Object();

    /* JADX INFO: renamed from: d */
    public static int[] f48161d = new int[10];

    /* JADX INFO: renamed from: a */
    public static int m49609a(byte[] bArr, int i10) {
        int i11;
        synchronized (f48160c) {
            int i12 = 0;
            int i13 = 0;
            while (i12 < i10) {
                while (true) {
                    try {
                        if (i12 >= i10 - 2) {
                            i12 = i10;
                            break;
                        }
                        int i14 = i12 + 1;
                        if (bArr[i12] == 0 && bArr[i14] == 0 && bArr[i12 + 2] == 3) {
                            break;
                        }
                        i12 = i14;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                if (i12 < i10) {
                    int[] iArr = f48161d;
                    int length = iArr.length;
                    if (length <= i13) {
                        f48161d = Arrays.copyOf(iArr, length + length);
                    }
                    f48161d[i13] = i12;
                    i12 += 3;
                    i13++;
                }
            }
            i11 = i10 - i13;
            int i15 = 0;
            int i16 = 0;
            for (int i17 = 0; i17 < i13; i17++) {
                int i18 = f48161d[i17] - i15;
                System.arraycopy(bArr, i15, bArr, i16, i18);
                int i19 = i16 + i18;
                int i20 = i19 + 1;
                bArr[i19] = 0;
                i16 = i19 + 2;
                bArr[i20] = 0;
                i15 += i18 + 3;
            }
            System.arraycopy(bArr, i15, bArr, i16, i11 - i16);
        }
        return i11;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m49610b(lv5 lv5Var, byte[] bArr, int i10) {
        String strM49624p = m49624p(lv5Var);
        if (strM49624p == null) {
            return false;
        }
        int iHashCode = strM49624p.hashCode();
        if (iHashCode != -1662541442) {
            if (iHashCode != 1331836730) {
                return iHashCode == 1331856911 && strM49624p.equals("video/vvc") && ((bArr[5] & 248) >> 3) == 23;
            }
            return strM49624p.equals("video/avc") && (bArr[4] & BTConstants.NOTIFY_TYPE_OTHER) == 6;
        }
        if (strM49624p.equals("video/hevc") && ((bArr[4] & 126) >> 1) == 39) {
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public static int m49611c(lv5 lv5Var) {
        String strM49624p = m49624p(lv5Var);
        if (Objects.equals(strM49624p, "video/avc")) {
            return 1;
        }
        return (Objects.equals(strM49624p, "video/hevc") || Objects.equals(strM49624p, "video/vvc")) ? 2 : 0;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m49612d(byte[] bArr, int i10, int i11, lv5 lv5Var) {
        String str = lv5Var.f52281p;
        if (Objects.equals(str, "video/avc")) {
            byte b10 = bArr[4];
            if (((b10 & CommandCode.COMMAND_REQ_BIND) >> 5) != 0) {
                return true;
            }
            int i12 = b10 & BTConstants.NOTIFY_TYPE_OTHER;
            return (i12 == 1 || i12 == 9 || i12 == 14) ? false : true;
        }
        if (Objects.equals(str, "video/hevc")) {
            ts3 ts3VarM49620l = m49620l(new ud4(bArr, 4, i11 + 4));
            int i13 = ts3VarM49620l.f57357a;
            if (i13 == 35) {
                return false;
            }
            return (i13 <= 14 && i13 % 2 == 0 && ts3VarM49620l.f57359c == lv5Var.f52255H + (-1)) ? false : true;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:102:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:105:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:108:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:110:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:111:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:114:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:116:0x0208  */
    /* JADX WARN: Code duplicated, block: B:117:0x020c  */
    /* JADX WARN: Code duplicated, block: B:120:0x0215  */
    /* JADX WARN: Code duplicated, block: B:123:0x0221  */
    /* JADX WARN: Code duplicated, block: B:126:0x022c  */
    /* JADX WARN: Code duplicated, block: B:129:0x0235  */
    /* JADX WARN: Code duplicated, block: B:132:0x023c  */
    /* JADX WARN: Code duplicated, block: B:135:0x0248  */
    /* JADX WARN: Code duplicated, block: B:137:0x0269  */
    /* JADX WARN: Code duplicated, block: B:142:0x00ab A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:145:0x00a6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:21:0x0059  */
    /* JADX WARN: Code duplicated, block: B:23:0x0061  */
    /* JADX WARN: Code duplicated, block: B:26:0x0076 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:27:0x0078  */
    /* JADX WARN: Code duplicated, block: B:28:0x007a  */
    /* JADX WARN: Code duplicated, block: B:31:0x007f  */
    /* JADX WARN: Code duplicated, block: B:33:0x0085  */
    /* JADX WARN: Code duplicated, block: B:35:0x0088  */
    /* JADX WARN: Code duplicated, block: B:36:0x008b  */
    /* JADX WARN: Code duplicated, block: B:39:0x0094 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x0096  */
    /* JADX WARN: Code duplicated, block: B:42:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:59:0x0110  */
    /* JADX WARN: Code duplicated, block: B:62:0x0124  */
    /* JADX WARN: Code duplicated, block: B:64:0x0136  */
    /* JADX WARN: Code duplicated, block: B:65:0x0139 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x013b  */
    /* JADX WARN: Code duplicated, block: B:67:0x013e  */
    /* JADX WARN: Code duplicated, block: B:69:0x0142  */
    /* JADX WARN: Code duplicated, block: B:70:0x0145  */
    /* JADX WARN: Code duplicated, block: B:85:0x016c A[PHI: r2
      0x016c: PHI (r2v6 int) = (r2v4 int), (r2v3 int) binds: [B:87:0x0171, B:83:0x0168] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:86:0x016f A[PHI: r2
      0x016f: PHI (r2v4 int) = (r2v3 int), (r2v3 int), (r2v3 int), (r2v3 int), (r2v3 int), (r2v7 int) binds: [B:74:0x0156, B:76:0x015a, B:78:0x015e, B:80:0x0162, B:82:0x0166, B:84:0x016a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:88:0x0173  */
    /* JADX WARN: Code duplicated, block: B:91:0x017e  */
    /* JADX WARN: Code duplicated, block: B:93:0x0184  */
    /* JADX WARN: Code duplicated, block: B:95:0x018e  */
    /* JADX WARN: Code duplicated, block: B:99:0x01a1  */
    /* JADX INFO: renamed from: e */
    public static f44 m49613e(byte[] bArr, int i10, int i11) {
        int iM56534g;
        int i12;
        boolean zM56532e;
        int i13;
        int iM56534g2;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int iM56535h;
        int i19;
        int i20;
        int iM56534g3;
        boolean z10;
        boolean zM56532e2;
        int i21;
        int i22;
        int i23;
        int iM56534g4;
        float f10;
        int i24;
        int i25;
        float f11;
        int i26;
        int i27;
        int iM58064b;
        int iM58065c;
        boolean zM56532e3;
        boolean zM56532e4;
        int i28;
        int iM56533f;
        int iM56533f2;
        int iM56533f3;
        int i29;
        int i30;
        ud4 ud4Var = new ud4(bArr, i10, i11);
        int iM56533f4 = ud4Var.m56533f(8);
        int iM56533f5 = ud4Var.m56533f(8);
        int iM56533f6 = ud4Var.m56533f(8);
        int iM56534g5 = ud4Var.m56534g();
        if (iM56533f4 == 100 || iM56533f4 == 110 || iM56533f4 == 122 || iM56533f4 == 244 || iM56533f4 == 44 || iM56533f4 == 83 || iM56533f4 == 86 || iM56533f4 == 118 || iM56533f4 == 128) {
            iM56534g = ud4Var.m56534g();
            if (iM56534g == 3) {
                zM56532e = ud4Var.m56532e();
                i12 = 3;
            } else {
                i12 = iM56534g;
                zM56532e = false;
            }
            i13 = 16;
            int iM56534g6 = ud4Var.m56534g();
            iM56534g2 = ud4Var.m56534g();
            ud4Var.m56528a();
            if (ud4Var.m56532e()) {
                if (i12 != 3) {
                    i15 = 8;
                } else {
                    i15 = 12;
                }
                for (i16 = 0; i16 < i15; i16++) {
                    if (!ud4Var.m56532e()) {
                        if (i16 < 6) {
                            i17 = 16;
                        } else {
                            i17 = 64;
                        }
                        iM56535h = 8;
                        i19 = 8;
                        for (i18 = 0; i18 < i17; i18++) {
                            if (iM56535h != 0) {
                                iM56535h = ((i19 + ud4Var.m56535h()) + 256) % 256;
                            }
                            if (iM56535h != 0) {
                                i19 = iM56535h;
                            }
                        }
                    }
                }
            }
            i14 = iM56534g6;
        } else if (iM56533f4 == 138) {
            iM56533f4 = 138;
            iM56534g = ud4Var.m56534g();
            if (iM56534g == 3) {
                zM56532e = ud4Var.m56532e();
                i12 = 3;
            } else {
                i12 = iM56534g;
                zM56532e = false;
            }
            i13 = 16;
            int iM56534g7 = ud4Var.m56534g();
            iM56534g2 = ud4Var.m56534g();
            ud4Var.m56528a();
            if (ud4Var.m56532e()) {
                if (i12 != 3) {
                    i15 = 8;
                } else {
                    i15 = 12;
                }
                while (i16 < i15) {
                    if (!ud4Var.m56532e()) {
                        if (i16 < 6) {
                            i17 = 16;
                        } else {
                            i17 = 64;
                        }
                        iM56535h = 8;
                        i19 = 8;
                        while (i18 < i17) {
                            if (iM56535h != 0) {
                                iM56535h = ((i19 + ud4Var.m56535h()) + 256) % 256;
                            }
                            if (iM56535h != 0) {
                                i19 = iM56535h;
                            }
                        }
                    }
                }
            }
            i14 = iM56534g7;
        } else {
            iM56534g = 1;
            i13 = 16;
            i14 = 0;
            zM56532e = false;
            iM56534g2 = 0;
        }
        int iM56534g8 = ud4Var.m56534g() + 4;
        int iM56534g9 = ud4Var.m56534g();
        if (iM56534g9 != 0) {
            if (iM56534g9 == 1) {
                boolean zM56532e5 = ud4Var.m56532e();
                ud4Var.m56535h();
                ud4Var.m56535h();
                long jM56534g = ud4Var.m56534g();
                for (int i31 = 0; i31 < jM56534g; i31++) {
                    ud4Var.m56534g();
                }
                z10 = zM56532e5;
                iM56534g9 = 1;
                i20 = 244;
                iM56534g3 = 0;
            } else {
                i20 = 244;
                iM56534g3 = 0;
            }
            int iM56534g10 = ud4Var.m56534g();
            ud4Var.m56528a();
            int iM56534g11 = ud4Var.m56534g() + 1;
            int iM56534g12 = ud4Var.m56534g() + 1;
            zM56532e2 = ud4Var.m56532e();
            i21 = 2 - (zM56532e2 ? 1 : 0);
            if (!zM56532e2) {
                ud4Var.m56528a();
            }
            ud4Var.m56528a();
            i22 = iM56534g11 * 16;
            i23 = iM56534g12 * i21 * 16;
            if (ud4Var.m56532e()) {
                int iM56534g13 = ud4Var.m56534g();
                int iM56534g14 = ud4Var.m56534g();
                int iM56534g15 = ud4Var.m56534g();
                int iM56534g16 = ud4Var.m56534g();
                if (iM56534g == 0) {
                    i29 = 1;
                } else {
                    if (iM56534g == 3) {
                        i29 = 1;
                    } else {
                        i29 = 2;
                    }
                    if (iM56534g == 1) {
                        i30 = 2;
                    } else {
                        i30 = 1;
                    }
                    i21 *= i30;
                }
                i22 -= (iM56534g13 + iM56534g14) * i29;
                i23 -= (iM56534g15 + iM56534g16) * i21;
            }
            if (iM56533f4 != 44 || iM56533f4 == 86 || iM56533f4 == 100 || iM56533f4 == 110 || iM56533f4 == 122) {
                if ((iM56533f5 & 16) != 0) {
                    iM56534g4 = 0;
                } else {
                    iM56534g4 = i13;
                }
            } else if (iM56533f4 == i20) {
                iM56533f4 = i20;
                if ((iM56533f5 & 16) != 0) {
                    iM56534g4 = 0;
                } else {
                    iM56534g4 = i13;
                }
            } else {
                iM56534g4 = i13;
            }
            f10 = 1.0f;
            i24 = -1;
            if (ud4Var.m56532e()) {
                if (ud4Var.m56532e()) {
                    iM56533f = ud4Var.m56533f(8);
                    if (iM56533f == 255) {
                        int i32 = i13;
                        iM56533f2 = ud4Var.m56533f(i32);
                        iM56533f3 = ud4Var.m56533f(i32);
                        if (iM56533f2 != 0 && iM56533f3 != 0) {
                            f10 = iM56533f2 / iM56533f3;
                        }
                    } else if (iM56533f < 17) {
                        f10 = f48159b[iM56533f];
                    } else {
                        StringBuilder sb2 = new StringBuilder(String.valueOf(iM56533f).length() + 35);
                        sb2.append("Unexpected aspect_ratio_idc value: ");
                        sb2.append(iM56533f);
                        t82.m56035c("NalUnitUtil", sb2.toString());
                    }
                }
                if (ud4Var.m56532e()) {
                    ud4Var.m56528a();
                }
                if (ud4Var.m56532e()) {
                    ud4Var.m56529b(3);
                    if (true != ud4Var.m56532e()) {
                        i28 = 2;
                    } else {
                        i28 = 1;
                    }
                    if (ud4Var.m56532e()) {
                        int iM56533f7 = ud4Var.m56533f(8);
                        int iM56533f8 = ud4Var.m56533f(8);
                        ud4Var.m56529b(8);
                        iM58064b = y15.m58064b(iM56533f7);
                        iM58065c = y15.m58065c(iM56533f8);
                    } else {
                        iM58064b = -1;
                        iM58065c = -1;
                    }
                    i24 = i28;
                } else {
                    iM58064b = -1;
                    iM58065c = -1;
                }
                if (ud4Var.m56532e()) {
                    ud4Var.m56534g();
                    ud4Var.m56534g();
                }
                if (ud4Var.m56532e()) {
                    ud4Var.m56529b(65);
                }
                zM56532e3 = ud4Var.m56532e();
                if (zM56532e3) {
                    m49623o(ud4Var);
                }
                zM56532e4 = ud4Var.m56532e();
                if (zM56532e4) {
                    m49623o(ud4Var);
                }
                if (zM56532e3 || zM56532e4) {
                    ud4Var.m56528a();
                }
                ud4Var.m56528a();
                if (ud4Var.m56532e()) {
                    ud4Var.m56528a();
                    ud4Var.m56534g();
                    ud4Var.m56534g();
                    ud4Var.m56534g();
                    ud4Var.m56534g();
                    iM56534g4 = ud4Var.m56534g();
                    ud4Var.m56534g();
                }
                i27 = iM58065c;
                i25 = iM56534g4;
                f11 = f10;
                i26 = i24;
                i24 = iM58064b;
            } else {
                i25 = iM56534g4;
                f11 = 1.0f;
                i26 = -1;
                i27 = -1;
            }
            return new f44(iM56533f4, iM56533f5, iM56533f6, iM56534g5, iM56534g10, i22, i23, f11, i14, iM56534g2, zM56532e, zM56532e2, iM56534g8, iM56534g9, iM56534g3, z10, i24, i26, i27, i25);
        }
        iM56534g3 = ud4Var.m56534g() + 4;
        i20 = 244;
        z10 = false;
        int iM56534g17 = ud4Var.m56534g();
        ud4Var.m56528a();
        int iM56534g18 = ud4Var.m56534g() + 1;
        int iM56534g19 = ud4Var.m56534g() + 1;
        zM56532e2 = ud4Var.m56532e();
        i21 = 2 - (zM56532e2 ? 1 : 0);
        if (!zM56532e2) {
            ud4Var.m56528a();
        }
        ud4Var.m56528a();
        i22 = iM56534g18 * 16;
        i23 = iM56534g19 * i21 * 16;
        if (ud4Var.m56532e()) {
            int iM56534g110 = ud4Var.m56534g();
            int iM56534g111 = ud4Var.m56534g();
            int iM56534g112 = ud4Var.m56534g();
            int iM56534g113 = ud4Var.m56534g();
            if (iM56534g == 0) {
                i29 = 1;
            } else {
                if (iM56534g == 3) {
                    i29 = 1;
                } else {
                    i29 = 2;
                }
                if (iM56534g == 1) {
                    i30 = 2;
                } else {
                    i30 = 1;
                }
                i21 *= i30;
            }
            i22 -= (iM56534g110 + iM56534g111) * i29;
            i23 -= (iM56534g112 + iM56534g113) * i21;
        }
        if (iM56533f4 != 44) {
            if ((iM56533f5 & 16) != 0) {
                iM56534g4 = 0;
            } else {
                iM56534g4 = i13;
            }
        } else if ((iM56533f5 & 16) != 0) {
            iM56534g4 = 0;
        } else {
            iM56534g4 = i13;
        }
        f10 = 1.0f;
        i24 = -1;
        if (ud4Var.m56532e()) {
            if (ud4Var.m56532e()) {
                iM56533f = ud4Var.m56533f(8);
                if (iM56533f == 255) {
                    int i33 = i13;
                    iM56533f2 = ud4Var.m56533f(i33);
                    iM56533f3 = ud4Var.m56533f(i33);
                    if (iM56533f2 != 0) {
                        f10 = iM56533f2 / iM56533f3;
                    }
                } else if (iM56533f < 17) {
                    f10 = f48159b[iM56533f];
                } else {
                    StringBuilder sb3 = new StringBuilder(String.valueOf(iM56533f).length() + 35);
                    sb3.append("Unexpected aspect_ratio_idc value: ");
                    sb3.append(iM56533f);
                    t82.m56035c("NalUnitUtil", sb3.toString());
                }
            }
            if (ud4Var.m56532e()) {
                ud4Var.m56528a();
            }
            if (ud4Var.m56532e()) {
                ud4Var.m56529b(3);
                if (true != ud4Var.m56532e()) {
                    i28 = 2;
                } else {
                    i28 = 1;
                }
                if (ud4Var.m56532e()) {
                    int iM56533f9 = ud4Var.m56533f(8);
                    int iM56533f10 = ud4Var.m56533f(8);
                    ud4Var.m56529b(8);
                    iM58064b = y15.m58064b(iM56533f9);
                    iM58065c = y15.m58065c(iM56533f10);
                } else {
                    iM58064b = -1;
                    iM58065c = -1;
                }
                i24 = i28;
            } else {
                iM58064b = -1;
                iM58065c = -1;
            }
            if (ud4Var.m56532e()) {
                ud4Var.m56534g();
                ud4Var.m56534g();
            }
            if (ud4Var.m56532e()) {
                ud4Var.m56529b(65);
            }
            zM56532e3 = ud4Var.m56532e();
            if (zM56532e3) {
                m49623o(ud4Var);
            }
            zM56532e4 = ud4Var.m56532e();
            if (zM56532e4) {
                m49623o(ud4Var);
            }
            if (zM56532e3) {
                ud4Var.m56528a();
            } else {
                ud4Var.m56528a();
            }
            ud4Var.m56528a();
            if (ud4Var.m56532e()) {
                ud4Var.m56528a();
                ud4Var.m56534g();
                ud4Var.m56534g();
                ud4Var.m56534g();
                ud4Var.m56534g();
                iM56534g4 = ud4Var.m56534g();
                ud4Var.m56534g();
            }
            i27 = iM58065c;
            i25 = iM56534g4;
            f11 = f10;
            i26 = i24;
            i24 = iM58064b;
        } else {
            i25 = iM56534g4;
            f11 = 1.0f;
            i26 = -1;
            i27 = -1;
        }
        return new f44(iM56533f4, iM56533f5, iM56533f6, iM56534g5, iM56534g17, i22, i23, f11, i14, iM56534g2, zM56532e, zM56532e2, iM56534g8, iM56534g9, iM56534g3, z10, i24, i26, i27, i25);
    }

    /* JADX WARN: Code duplicated, block: B:462:0x0158 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x0119  */
    /* JADX WARN: Code duplicated, block: B:68:0x0132  */
    /* JADX WARN: Code duplicated, block: B:72:0x0145  */
    /* JADX WARN: Code duplicated, block: B:74:0x014a  */
    /* JADX WARN: Code duplicated, block: B:76:0x0152  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: f */
    public static c24 m49614f(byte[] bArr, int i10, int i11) {
        int i12;
        b14 b14Var;
        boolean z10;
        int iM56533f;
        int iM56533f2;
        int iM56533f3;
        int iM56533f4;
        int i13;
        int i14;
        int i15;
        boolean[][] zArr;
        int[] iArr;
        boolean[][] zArr2;
        int[] iArr2;
        int i16;
        int i17;
        boolean zM56532e;
        int i18;
        int i19;
        int i20;
        int iM56534g;
        int i21;
        int i22;
        int i23;
        boolean z11;
        boolean z12;
        ud4 ud4Var = new ud4(bArr, i10, i11);
        ts3 ts3VarM49620l = m49620l(ud4Var);
        ud4Var.m56529b(4);
        boolean zM56532e2 = ud4Var.m56532e();
        boolean zM56532e3 = ud4Var.m56532e();
        int iM56533f5 = ud4Var.m56533f(6);
        int i24 = iM56533f5 + 1;
        int iM56533f6 = ud4Var.m56533f(3);
        ud4Var.m56529b(17);
        ut3 ut3VarM49621m = m49621m(ud4Var, true, iM56533f6, null);
        for (int i25 = true != ud4Var.m56532e() ? iM56533f6 : 0; i25 <= iM56533f6; i25++) {
            ud4Var.m56534g();
            ud4Var.m56534g();
            ud4Var.m56534g();
        }
        int iM56533f7 = ud4Var.m56533f(6);
        int iM56534g2 = ud4Var.m56534g() + 1;
        int i26 = 6;
        vu3 vu3Var = new vu3(m94.m52736s(ut3VarM49621m), new int[1]);
        boolean z13 = i24 >= 2 && iM56534g2 >= 2;
        boolean z14 = zM56532e2 && zM56532e3;
        int i27 = 1;
        int i28 = iM56533f7 + 1;
        if (!z13 || !z14 || i28 < i24) {
            return new c24(ts3VarM49620l, null, vu3Var, null, null);
        }
        Class cls = Integer.TYPE;
        int[][] iArr3 = (int[][]) Array.newInstance((Class<?>) cls, iM56534g2, i28);
        int[] iArr4 = new int[iM56534g2];
        int[] iArr5 = new int[iM56534g2];
        iArr3[0][0] = 0;
        iArr4[0] = 1;
        iArr5[0] = 0;
        for (int i29 = 1; i29 < iM56534g2; i29++) {
            int i30 = 0;
            for (int i31 = 0; i31 <= iM56533f7; i31++) {
                if (ud4Var.m56532e()) {
                    iArr3[i29][i30] = i31;
                    iArr5[i29] = i31;
                    i30++;
                }
                iArr4[i29] = i30;
            }
        }
        if (ud4Var.m56532e()) {
            ud4Var.m56529b(64);
            if (ud4Var.m56532e()) {
                ud4Var.m56534g();
            }
            int iM56534g3 = ud4Var.m56534g();
            int i32 = 0;
            while (i32 < iM56534g3) {
                ud4Var.m56534g();
                if (i32 == 0 || ud4Var.m56532e()) {
                    boolean zM56532e4 = ud4Var.m56532e();
                    boolean zM56532e5 = ud4Var.m56532e();
                    if (zM56532e4 || zM56532e5) {
                        zM56532e = ud4Var.m56532e();
                        iM56534g3 = iM56534g3;
                        if (zM56532e) {
                            ud4Var.m56529b(19);
                        }
                        ud4Var.m56529b(8);
                        if (zM56532e) {
                            ud4Var.m56529b(4);
                        }
                        ud4Var.m56529b(15);
                        i19 = zM56532e4;
                        i18 = zM56532e5;
                    } else {
                        z12 = zM56532e4;
                        z11 = zM56532e5;
                    }
                    i20 = 0;
                    while (i20 <= iM56533f6) {
                        if (!ud4Var.m56532e() || ud4Var.m56532e()) {
                            ud4Var.m56534g();
                        } else {
                            if (ud4Var.m56532e()) {
                                iM56534g = 0;
                            }
                            ts3 ts3Var = ts3VarM49620l;
                            i21 = i19 + i18;
                            int[][] iArr6 = iArr3;
                            i22 = 0;
                            while (i22 < i21) {
                                int i33 = i21;
                                for (i23 = 0; i23 <= iM56534g; i23++) {
                                    ud4Var.m56534g();
                                    ud4Var.m56534g();
                                    if (zM56532e) {
                                        ud4Var.m56534g();
                                        ud4Var.m56534g();
                                    }
                                    ud4Var.m56528a();
                                }
                                i22++;
                                i21 = i33;
                            }
                            i20++;
                            ts3VarM49620l = ts3Var;
                            iArr3 = iArr6;
                        }
                        iM56534g = ud4Var.m56534g();
                        ts3 ts3Var2 = ts3VarM49620l;
                        i21 = i19 + i18;
                        int[][] iArr7 = iArr3;
                        i22 = 0;
                        while (i22 < i21) {
                            int i34 = i21;
                            while (i23 <= iM56534g) {
                                ud4Var.m56534g();
                                ud4Var.m56534g();
                                if (zM56532e) {
                                    ud4Var.m56534g();
                                    ud4Var.m56534g();
                                }
                                ud4Var.m56528a();
                            }
                            i22++;
                            i21 = i34;
                        }
                        i20++;
                        ts3VarM49620l = ts3Var2;
                        iArr3 = iArr7;
                    }
                    i32++;
                    iM56534g3 = iM56534g3;
                } else {
                    z12 = false;
                    z11 = false;
                }
                zM56532e = false;
                i19 = z12;
                i18 = z11;
                i20 = 0;
                while (i20 <= iM56533f6) {
                    if (ud4Var.m56532e()) {
                        ud4Var.m56534g();
                        iM56534g = ud4Var.m56534g();
                    } else {
                        ud4Var.m56534g();
                        iM56534g = ud4Var.m56534g();
                    }
                    ts3 ts3Var3 = ts3VarM49620l;
                    i21 = i19 + i18;
                    int[][] iArr8 = iArr3;
                    i22 = 0;
                    while (i22 < i21) {
                        int i35 = i21;
                        while (i23 <= iM56534g) {
                            ud4Var.m56534g();
                            ud4Var.m56534g();
                            if (zM56532e) {
                                ud4Var.m56534g();
                                ud4Var.m56534g();
                            }
                            ud4Var.m56528a();
                        }
                        i22++;
                        i21 = i35;
                    }
                    i20++;
                    ts3VarM49620l = ts3Var3;
                    iArr3 = iArr8;
                }
                i32++;
                iM56534g3 = iM56534g3;
            }
        }
        ts3 ts3Var4 = ts3VarM49620l;
        int[][] iArr9 = iArr3;
        if (!ud4Var.m56532e()) {
            return new c24(ts3Var4, null, vu3Var, null, null);
        }
        ud4Var.m56530c();
        ut3 ut3VarM49621m2 = m49621m(ud4Var, false, iM56533f6, ut3VarM49621m);
        boolean zM56532e6 = ud4Var.m56532e();
        boolean[] zArr3 = new boolean[16];
        int i36 = 0;
        for (int i37 = 0; i37 < 16; i37++) {
            boolean zM56532e7 = ud4Var.m56532e();
            zArr3[i37] = zM56532e7;
            if (zM56532e7) {
                i36++;
            }
        }
        if (i36 == 0 || !zArr3[1]) {
            return new c24(ts3Var4, null, vu3Var, null, null);
        }
        int i38 = i36 + 1;
        int[] iArr10 = new int[i36];
        for (int i39 = 0; i39 < i36 - (zM56532e6 ? 1 : 0); i39++) {
            iArr10[i39] = ud4Var.m56533f(3);
        }
        int[] iArr11 = new int[i38];
        if (zM56532e6) {
            for (int i40 = 1; i40 < i36; i40++) {
                for (int i41 = 0; i41 < i40; i41++) {
                    iArr11[i40] = iArr11[i40] + iArr10[i41] + 1;
                }
            }
            iArr11[i36] = 6;
        }
        int[][] iArr12 = (int[][]) Array.newInstance((Class<?>) cls, i24, i36);
        int[] iArr13 = new int[i24];
        iArr13[0] = 0;
        boolean zM56532e8 = ud4Var.m56532e();
        int i42 = 1;
        while (i42 < i24) {
            if (zM56532e8) {
                iArr13[i42] = ud4Var.m56533f(i26);
            } else {
                iArr13[i42] = i42;
            }
            if (zM56532e6) {
                i17 = i42;
                int i43 = 0;
                while (i43 < i36) {
                    int i44 = i43 + 1;
                    iArr12[i17][i43] = (iArr13[i17] & ((1 << iArr11[i44]) - 1)) >> iArr11[i43];
                    i43 = i44;
                }
            } else {
                int i45 = 0;
                while (i45 < i36) {
                    iArr12[i42][i45] = ud4Var.m56533f(iArr10[i45] + 1);
                    i45++;
                    i42 = i42;
                }
                i17 = i42;
            }
            i42 = i17 + 1;
            i26 = 6;
        }
        int[] iArr14 = new int[i28];
        int i46 = 1;
        int i47 = 0;
        while (i47 < i24) {
            iArr14[iArr13[i47]] = -1;
            int[] iArr15 = iArr14;
            int i48 = 0;
            int i49 = 0;
            while (i48 < 16) {
                if (zArr3[i48]) {
                    i16 = i27;
                    if (i48 == i16) {
                        iArr15[iArr13[i47]] = iArr12[i47][i49];
                        i48 = i16;
                    }
                    i49++;
                } else {
                    i16 = i27;
                }
                i48 += i16;
                i27 = i16;
            }
            if (i47 > 0) {
                int i50 = 0;
                while (true) {
                    if (i50 >= i47) {
                        i46++;
                        break;
                    }
                    if (iArr15[iArr13[i47]] == iArr15[iArr13[i50]]) {
                        break;
                    }
                    i50++;
                }
            }
            i47++;
            iArr14 = iArr15;
            i27 = 1;
        }
        int[] iArr16 = iArr14;
        int iM56533f8 = ud4Var.m56533f(4);
        if (i46 < 2 || iM56533f8 == 0) {
            return new c24(ts3Var4, null, vu3Var, null, null);
        }
        int[] iArr17 = new int[i46];
        for (int i51 = 0; i51 < i46; i51++) {
            iArr17[i51] = ud4Var.m56533f(iM56533f8);
        }
        int[] iArr18 = new int[i28];
        for (int i52 = 0; i52 < i24; i52++) {
            iArr18[Math.min(iArr13[i52], iM56533f7)] = i52;
        }
        i94 i94Var = new i94();
        int i53 = 0;
        while (i53 <= iM56533f7) {
            int[] iArr19 = iArr17;
            int i54 = i46;
            int iMin = Math.min(iArr16[i53], i54 - 1);
            int[] iArr20 = iArr18;
            i94Var.m50653g(new sr3(iArr20[i53], iMin >= 0 ? iArr19[iMin] : -1));
            i53++;
            i46 = i54;
            iArr17 = iArr19;
            iArr18 = iArr20;
        }
        m94 m94VarM50656j = i94Var.m50656j();
        if (((sr3) m94VarM50656j.get(0)).f56561b == -1) {
            return new c24(ts3Var4, null, vu3Var, null, null);
        }
        int i55 = 1;
        while (true) {
            ts3 ts3Var5 = ts3Var4;
            if (i55 > iM56533f7) {
                ts3Var4 = ts3Var5;
                i12 = -1;
                i55 = -1;
                break;
            }
            ts3Var4 = ts3Var5;
            i12 = -1;
            if (((sr3) m94VarM50656j.get(i55)).f56561b != -1) {
                break;
            }
            i55++;
        }
        if (i55 == i12) {
            return new c24(ts3Var4, null, vu3Var, null, null);
        }
        Class cls2 = Boolean.TYPE;
        boolean[][] zArr4 = (boolean[][]) Array.newInstance((Class<?>) cls2, i24, i24);
        boolean[][] zArr5 = (boolean[][]) Array.newInstance((Class<?>) cls2, i24, i24);
        int i56 = 1;
        while (i56 < i24) {
            boolean[][] zArr6 = zArr5;
            for (int i57 = 0; i57 < i56; i57++) {
                boolean[] zArr7 = zArr4[i56];
                boolean[] zArr8 = zArr6[i56];
                boolean zM56532e9 = ud4Var.m56532e();
                zArr8[i57] = zM56532e9;
                zArr7[i57] = zM56532e9;
            }
            i56++;
            zArr5 = zArr6;
        }
        boolean[][] zArr9 = zArr5;
        for (int i58 = 1; i58 < i24; i58++) {
            int i59 = 0;
            while (i59 < iM56533f5) {
                int i60 = i59;
                for (int i61 = 0; i61 < i58; i61++) {
                    boolean[] zArr10 = zArr9[i58];
                    if (zArr10[i61] && zArr9[i61][i60]) {
                        zArr10[i60] = true;
                        break;
                    }
                }
                i59 = i60 + 1;
            }
        }
        int[] iArr21 = new int[i28];
        int i62 = 0;
        while (i62 < i24) {
            int[] iArr22 = iArr21;
            int i63 = 0;
            for (int i64 = 0; i64 < i62; i64++) {
                i63 += zArr4[i62][i64] ? 1 : 0;
            }
            iArr22[iArr13[i62]] = i63;
            i62++;
            iArr21 = iArr22;
        }
        int[] iArr23 = iArr21;
        int i65 = 0;
        for (int i66 = 0; i66 < i24; i66++) {
            if (iArr23[iArr13[i66]] == 0) {
                i65++;
            }
        }
        if (i65 > 1) {
            return new c24(ts3Var4, null, vu3Var, null, null);
        }
        int[] iArr24 = new int[i24];
        int[] iArr25 = new int[iM56534g2];
        if (ud4Var.m56532e()) {
            int i67 = 0;
            while (i67 < i24) {
                int i68 = i67;
                iArr24[i68] = ud4Var.m56533f(3);
                i67 = i68 + 1;
            }
        } else {
            Arrays.fill(iArr24, 0, i24, iM56533f6);
        }
        int i69 = 0;
        while (i69 < iM56534g2) {
            int[] iArr26 = iArr24;
            int i70 = i69;
            int[] iArr27 = iArr13;
            int iMax = 0;
            for (int i71 = 0; i71 < iArr4[i70]; i71++) {
                iMax = Math.max(iMax, iArr26[((sr3) m94VarM50656j.get(iArr9[i70][i71])).f56560a]);
            }
            iArr25[i70] = iMax + 1;
            i69 = i70 + 1;
            iArr24 = iArr26;
            iArr13 = iArr27;
        }
        int[] iArr28 = iArr13;
        if (ud4Var.m56532e()) {
            int i72 = 0;
            while (i72 < iM56533f5) {
                int i73 = i72 + 1;
                int i74 = i73;
                while (i74 < i24) {
                    if (zArr4[i74][i72]) {
                        ud4Var.m56529b(3);
                    }
                    i74++;
                    i72 = i72;
                }
                i72 = i73;
            }
        }
        ud4Var.m56528a();
        int iM56534g4 = ud4Var.m56534g() + 1;
        i94 i94Var2 = new i94();
        i94Var2.m50653g(ut3VarM49621m);
        if (iM56534g4 > 1) {
            i94Var2.m50653g(ut3VarM49621m2);
            for (int i75 = 2; i75 < iM56534g4; i75++) {
                ut3VarM49621m2 = m49621m(ud4Var, ud4Var.m56532e(), iM56533f6, ut3VarM49621m2);
                i94Var2.m50653g(ut3VarM49621m2);
            }
        }
        m94 m94VarM50656j2 = i94Var2.m50656j();
        int iM56534g5 = ud4Var.m56534g() + iM56534g2;
        if (iM56534g5 > iM56534g2) {
            return new c24(ts3Var4, null, vu3Var, null, null);
        }
        int iM56533f9 = ud4Var.m56533f(2);
        boolean[][] zArr11 = (boolean[][]) Array.newInstance((Class<?>) cls2, iM56534g5, i28);
        int[] iArr29 = new int[iM56534g5];
        int i76 = 0;
        int[] iArr30 = new int[iM56534g5];
        int i77 = 0;
        while (i77 < iM56534g2) {
            iArr29[i77] = i76;
            int i78 = i77;
            int i79 = iArr5[i78];
            iArr30[i78] = i79;
            if (iM56533f9 == 0) {
                iArr = iArr5;
                zArr2 = zArr11;
                iArr2 = iArr29;
                Arrays.fill(zArr11[i78], i76, iArr4[i78], true);
                iArr2[i78] = iArr4[i78];
            } else {
                iArr = iArr5;
                zArr2 = zArr11;
                iArr2 = iArr29;
                if (iM56533f9 == 1) {
                    for (int i80 = 0; i80 < iArr4[i78]; i80++) {
                        zArr2[i78][i80] = iArr9[i78][i80] == i79;
                    }
                    iArr2[i78] = 1;
                } else {
                    i76 = 0;
                    zArr2[0][0] = true;
                    iArr2[0] = 1;
                }
                i77 = i78 + 1;
                iArr5 = iArr;
                zArr11 = zArr2;
                iArr29 = iArr2;
            }
            i76 = 0;
            i77 = i78 + 1;
            iArr5 = iArr;
            zArr11 = zArr2;
            iArr29 = iArr2;
        }
        boolean[][] zArr12 = zArr11;
        int[] iArr31 = iArr29;
        int[] iArr32 = new int[i28];
        int i81 = 2;
        int[] iArr33 = new int[2];
        iArr33[1] = i28;
        iArr33[i76] = iM56534g5;
        boolean[][] zArr13 = (boolean[][]) Array.newInstance((Class<?>) cls2, iArr33);
        int i82 = 1;
        int i83 = 0;
        while (i82 < iM56534g5) {
            if (iM56533f9 == i81) {
                for (int i84 = 0; i84 < iArr4[i82]; i84++) {
                    zArr12[i82][i84] = ud4Var.m56532e();
                    int i85 = iArr31[i82];
                    boolean z15 = zArr12[i82][i84];
                    iArr31[i82] = i85 + (z15 ? 1 : 0);
                    if (z15) {
                        iArr30[i82] = iArr9[i82][i84];
                    }
                }
            }
            if (i83 == 0) {
                i13 = 0;
                if (iArr9[i82][0] == 0 && zArr12[i82][0]) {
                    i83 = 0;
                    for (int i86 = 1; i86 < iArr4[i82]; i86++) {
                        if (iArr9[i82][i86] == i55 && zArr12[i82][i55]) {
                            i83 = i82;
                        }
                    }
                } else {
                    i83 = 0;
                }
            } else {
                i13 = 0;
            }
            int i87 = i13;
            while (i87 < iArr4[i82]) {
                if (iM56534g4 > 1) {
                    zArr13[i82][i87] = zArr12[i82][i87];
                    zArr = zArr4;
                    i14 = iM56534g4;
                    int iM56522c = uc4.m56522c(iM56534g4, RoundingMode.CEILING);
                    if (zArr13[i82][i87]) {
                        i15 = iM56533f9;
                        break;
                    }
                    int i88 = ((sr3) m94VarM50656j.get(iArr9[i82][i87])).f56560a;
                    int i89 = i13;
                    while (true) {
                        if (i89 >= i87) {
                            i15 = iM56533f9;
                            break;
                        }
                        i15 = iM56533f9;
                        if (zArr9[i88][((sr3) m94VarM50656j.get(iArr9[i82][i89])).f56560a]) {
                            zArr13[i82][i87] = true;
                            break;
                        }
                        i89++;
                        iM56533f9 = i15;
                    }
                    if (zArr13[i82][i87]) {
                        if (i83 <= 0 || i82 != i83) {
                            ud4Var.m56529b(iM56522c);
                        } else {
                            iArr32[i87] = ud4Var.m56533f(iM56522c);
                        }
                    }
                } else {
                    i14 = iM56534g4;
                    i15 = iM56533f9;
                    zArr = zArr4;
                }
                i87++;
                zArr4 = zArr;
                iM56534g4 = i14;
                iM56533f9 = i15;
            }
            int i90 = iM56534g4;
            int i91 = iM56533f9;
            boolean[][] zArr14 = zArr4;
            if (iArr31[i82] == 1 && iArr23[iArr30[i82]] > 0) {
                ud4Var.m56528a();
            }
            i82++;
            zArr4 = zArr14;
            iM56534g4 = i90;
            iM56533f9 = i91;
            i81 = 2;
        }
        boolean[][] zArr15 = zArr4;
        if (i83 == 0) {
            return new c24(ts3Var4, null, vu3Var, null, null);
        }
        ts3 ts3Var6 = ts3Var4;
        int iM56534g6 = ud4Var.m56534g();
        int i92 = iM56534g6 + 1;
        i94 i94VarM52734E = m94.m52734E(i92);
        int[] iArr34 = new int[i24];
        int i93 = 0;
        while (i93 < i92) {
            int iM56533f10 = ud4Var.m56533f(16);
            int iM56533f11 = ud4Var.m56533f(16);
            if (ud4Var.m56532e()) {
                iM56533f2 = ud4Var.m56533f(2);
                if (iM56533f2 == 3) {
                    ud4Var.m56528a();
                }
                iM56533f3 = ud4Var.m56533f(4);
                iM56533f4 = ud4Var.m56533f(4);
            } else {
                iM56533f2 = 0;
                iM56533f3 = 0;
                iM56533f4 = 0;
            }
            if (ud4Var.m56532e()) {
                int iM56534g7 = ud4Var.m56534g();
                int iM56534g8 = ud4Var.m56534g();
                int iM56534g9 = ud4Var.m56534g();
                int iM56534g10 = ud4Var.m56534g();
                iM56533f10 = m49622n(iM56533f10, iM56533f2, iM56534g7, iM56534g8);
                iM56533f11 -= (iM56533f2 == 1 ? 2 : 1) * (iM56534g9 + iM56534g10);
            }
            i94VarM52734E.m50653g(new wv3(iM56533f2, iM56533f3, iM56533f4, iM56533f10, iM56533f11));
            i93++;
            m94VarM50656j = m94VarM50656j;
            ts3Var6 = ts3Var6;
        }
        m94 m94Var = m94VarM50656j;
        ts3 ts3Var7 = ts3Var6;
        if (i92 <= 1 || !ud4Var.m56532e()) {
            for (int i94 = 1; i94 < i24; i94++) {
                iArr34[i94] = Math.min(i94, iM56534g6);
            }
        } else {
            int iM56522c2 = uc4.m56522c(i92, RoundingMode.CEILING);
            for (int i95 = 1; i95 < i24; i95++) {
                iArr34[i95] = ud4Var.m56533f(iM56522c2);
            }
        }
        xw3 xw3Var = new xw3(i94VarM52734E.m50656j(), iArr34);
        ud4Var.m56529b(2);
        for (int i96 = 1; i96 < i24; i96++) {
            if (iArr23[iArr28[i96]] == 0) {
                ud4Var.m56528a();
            }
        }
        for (int i97 = 1; i97 < iM56534g5; i97++) {
            boolean zM56532e10 = ud4Var.m56532e();
            int i98 = 0;
            while (i98 < iArr25[i97]) {
                if ((i98 <= 0 || !zM56532e10) ? i98 == 0 : ud4Var.m56532e()) {
                    for (int i99 = 0; i99 < iArr4[i97]; i99++) {
                        if (zArr13[i97][i99]) {
                            ud4Var.m56534g();
                        }
                    }
                    ud4Var.m56534g();
                    ud4Var.m56534g();
                }
                i98++;
            }
        }
        int iM56534g11 = ud4Var.m56534g() + 2;
        if (ud4Var.m56532e()) {
            ud4Var.m56529b(iM56534g11);
        } else {
            for (int i100 = 1; i100 < i24; i100++) {
                for (int i101 = 0; i101 < i100; i101++) {
                    if (zArr15[i100][i101]) {
                        ud4Var.m56529b(iM56534g11);
                    }
                }
            }
        }
        int iM56534g12 = ud4Var.m56534g();
        for (int i102 = 1; i102 <= iM56534g12; i102++) {
            ud4Var.m56529b(8);
        }
        if (ud4Var.m56532e()) {
            ud4Var.m56530c();
            if (ud4Var.m56532e() || ud4Var.m56532e()) {
                ud4Var.m56528a();
            }
            boolean zM56532e11 = ud4Var.m56532e();
            boolean zM56532e12 = ud4Var.m56532e();
            if (zM56532e11 || zM56532e12) {
                for (int i103 = 0; i103 < iM56534g2; i103++) {
                    for (int i104 = 0; i104 < iArr25[i103]; i104++) {
                        boolean zM56532e13 = zM56532e11 ? ud4Var.m56532e() : false;
                        boolean zM56532e14 = zM56532e12 ? ud4Var.m56532e() : false;
                        if (zM56532e13) {
                            ud4Var.m56529b(32);
                        }
                        if (zM56532e14) {
                            ud4Var.m56529b(18);
                        }
                    }
                }
            }
            boolean zM56532e15 = ud4Var.m56532e();
            if (zM56532e15) {
                z10 = true;
                iM56533f = ud4Var.m56533f(4) + 1;
            } else {
                z10 = true;
                iM56533f = i24;
            }
            i94 i94VarM52734E2 = m94.m52734E(iM56533f);
            int[] iArr35 = new int[i24];
            int i105 = 0;
            while (i105 < iM56533f) {
                ud4Var.m56529b(3);
                int i106 = z10 != ud4Var.m56532e() ? 2 : 1;
                int iM58064b = y15.m58064b(ud4Var.m56533f(8));
                int iM58065c = y15.m58065c(ud4Var.m56533f(8));
                ud4Var.m56529b(8);
                i94VarM52734E2.m50653g(new a04(iM58064b, i106, iM58065c));
                i105++;
                z10 = true;
            }
            if (zM56532e15 && iM56533f > 1) {
                for (int i107 = 0; i107 < i24; i107++) {
                    iArr35[i107] = ud4Var.m56533f(4);
                }
            }
            b14Var = new b14(i94VarM52734E2.m50656j(), iArr35);
        } else {
            b14Var = null;
        }
        return new c24(ts3Var7, m94Var, new vu3(m94VarM50656j2, iArr32), xw3Var, b14Var);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x004a  */
    /* JADX WARN: Code duplicated, block: B:199:0x03ce  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ad  */
    /* JADX INFO: renamed from: g */
    public static zy3 m49615g(byte[] bArr, int i10, int i11, c24 c24Var) {
        boolean z10;
        int i12;
        int i13;
        int i14;
        int iM49622n;
        int i15;
        int i16;
        int i17;
        int iM56534g;
        int i18;
        int iM56534g2;
        int i19;
        int iMax;
        float f10;
        int i20;
        int i21;
        int i22;
        int iM58064b;
        int iM58065c;
        int i23;
        b14 b14Var;
        int i24;
        xw3 xw3Var;
        ts3 ts3VarM49620l = m49620l(new ud4(bArr, i10, i11));
        ud4 ud4Var = new ud4(bArr, i10 + 2, i11);
        ud4Var.m56529b(4);
        int iM56533f = ud4Var.m56533f(3);
        int i25 = ts3VarM49620l.f57358b;
        int i26 = 1;
        if (i25 == 0 || iM56533f != 7) {
            z10 = false;
        } else {
            iM56533f = 7;
            z10 = true;
        }
        if (c24Var != null) {
            m94 m94Var = c24Var.f45055a;
            if (m94Var.isEmpty()) {
                i12 = 0;
            } else {
                i12 = ((sr3) m94Var.get(Math.min(i25, m94Var.size() - 1))).f56560a;
            }
        } else {
            i12 = 0;
        }
        ut3 ut3VarM49621m = null;
        if (!z10) {
            ud4Var.m56528a();
            ut3VarM49621m = m49621m(ud4Var, true, iM56533f, null);
        } else if (c24Var != null) {
            vu3 vu3Var = c24Var.f45056b;
            int i27 = vu3Var.f58767b[i12];
            m94 m94Var2 = vu3Var.f58766a;
            if (m94Var2.size() > i27) {
                ut3VarM49621m = (ut3) m94Var2.get(i27);
            }
        }
        int iM56534g3 = ud4Var.m56534g();
        if (z10) {
            int iM56533f2 = ud4Var.m56532e() ? ud4Var.m56533f(8) : -1;
            if (c24Var == null || (xw3Var = c24Var.f45057c) == null) {
                i16 = 0;
                iM56534g = 0;
                i18 = 0;
                iM56534g2 = 0;
                i17 = 0;
                i15 = 0;
                i19 = 0;
            } else {
                if (iM56533f2 == -1) {
                    iM56533f2 = xw3Var.f59947b[i12];
                }
                if (iM56533f2 != -1) {
                    m94 m94Var3 = xw3Var.f59946a;
                    if (m94Var3.size() > iM56533f2) {
                        wv3 wv3Var = (wv3) m94Var3.get(iM56533f2);
                        int i28 = wv3Var.f59387a;
                        i15 = wv3Var.f59390d;
                        i17 = wv3Var.f59391e;
                        iM56534g = wv3Var.f59388b;
                        iM56534g2 = wv3Var.f59389c;
                        i18 = i28;
                        i16 = i17;
                        i19 = i15;
                    } else {
                        i16 = 0;
                        iM56534g = 0;
                        i18 = 0;
                        iM56534g2 = 0;
                        i17 = 0;
                        i15 = 0;
                        i19 = 0;
                    }
                } else {
                    i16 = 0;
                    iM56534g = 0;
                    i18 = 0;
                    iM56534g2 = 0;
                    i17 = 0;
                    i15 = 0;
                    i19 = 0;
                }
            }
        } else {
            int iM56534g4 = ud4Var.m56534g();
            if (iM56534g4 == 3) {
                ud4Var.m56528a();
                i13 = 3;
            } else {
                i13 = iM56534g4;
            }
            int iM56534g5 = ud4Var.m56534g();
            int iM56534g6 = ud4Var.m56534g();
            if (ud4Var.m56532e()) {
                int iM56534g7 = ud4Var.m56534g();
                int iM56534g8 = ud4Var.m56534g();
                int iM56534g9 = ud4Var.m56534g();
                int iM56534g10 = ud4Var.m56534g();
                iM49622n = m49622n(iM56534g5, i13, iM56534g7, iM56534g8);
                i14 = iM56534g6 - ((i13 == 1 ? 2 : 1) * (iM56534g9 + iM56534g10));
            } else {
                i14 = iM56534g6;
                iM49622n = iM56534g5;
            }
            i15 = iM49622n;
            i16 = iM56534g6;
            i17 = i14;
            iM56534g = ud4Var.m56534g();
            i18 = iM56534g4;
            iM56534g2 = ud4Var.m56534g();
            i19 = iM56534g5;
        }
        int iM56534g11 = ud4Var.m56534g();
        if (z10) {
            iMax = -1;
        } else {
            iMax = -1;
            for (int i29 = true != ud4Var.m56532e() ? iM56533f : 0; i29 <= iM56533f; i29++) {
                ud4Var.m56534g();
                iMax = Math.max(ud4Var.m56534g(), iMax);
                ud4Var.m56534g();
            }
        }
        ud4Var.m56534g();
        ud4Var.m56534g();
        ud4Var.m56534g();
        ud4Var.m56534g();
        ud4Var.m56534g();
        ud4Var.m56534g();
        if (ud4Var.m56532e()) {
            if (z10 && ud4Var.m56532e()) {
                ud4Var.m56529b(6);
            } else if (ud4Var.m56532e()) {
                int i30 = 4;
                int i31 = 0;
                while (i31 < i30) {
                    int i32 = i30;
                    int i33 = i16;
                    int i34 = 0;
                    while (i34 < 6) {
                        if (ud4Var.m56532e()) {
                            int iMin = Math.min(64, i26 << ((i31 + i31) + 4));
                            if (i31 > i26) {
                                ud4Var.m56535h();
                            }
                            for (int i35 = 0; i35 < iMin; i35++) {
                                ud4Var.m56535h();
                            }
                        } else {
                            ud4Var.m56534g();
                        }
                        i34 += i31 == 3 ? 3 : 1;
                        i26 = 1;
                    }
                    i31++;
                    i16 = i33;
                    i30 = i32;
                    i26 = 1;
                }
            }
        }
        int i36 = i16;
        ud4Var.m56529b(2);
        if (ud4Var.m56532e()) {
            ud4Var.m56529b(8);
            ud4Var.m56534g();
            ud4Var.m56534g();
            ud4Var.m56528a();
        }
        int iM56534g12 = ud4Var.m56534g();
        int i37 = 0;
        int[] iArr = new int[0];
        int i38 = iM56533f;
        int[] iArrCopyOf = new int[0];
        int i39 = iM56534g;
        int i40 = -1;
        int i41 = -1;
        while (i37 < iM56534g12) {
            if (i37 == 0 || !ud4Var.m56532e()) {
                int iM56534g13 = ud4Var.m56534g();
                int iM56534g14 = ud4Var.m56534g();
                int[] iArr2 = new int[iM56534g13];
                int i42 = 0;
                while (i42 < iM56534g13) {
                    iArr2[i42] = (i42 > 0 ? iArr2[i42 - 1] : 0) - (ud4Var.m56534g() + 1);
                    ud4Var.m56528a();
                    i42++;
                }
                int[] iArr3 = new int[iM56534g14];
                int i43 = 0;
                while (i43 < iM56534g14) {
                    iArr3[i43] = (i43 > 0 ? iArr3[i43 - 1] : 0) + ud4Var.m56534g() + 1;
                    ud4Var.m56528a();
                    i43++;
                }
                iArr = iArr2;
                iArrCopyOf = iArr3;
                i40 = iM56534g13;
                i41 = iM56534g14;
            } else {
                int i44 = i40 + i41;
                boolean zM56532e = ud4Var.m56532e();
                boolean z11 = true;
                int iM56534g15 = ud4Var.m56534g() + 1;
                int i45 = 1 - ((zM56532e ? 1 : 0) + (zM56532e ? 1 : 0));
                int i46 = i44 + 1;
                boolean[] zArr = new boolean[i46];
                int i47 = 0;
                while (i47 <= i44) {
                    if (ud4Var.m56532e()) {
                        zArr[i47] = z11;
                    } else {
                        zArr[i47] = ud4Var.m56532e();
                    }
                    i47++;
                    z11 = true;
                }
                int i48 = i41 - 1;
                int[] iArr4 = new int[i46];
                int[] iArr5 = new int[i46];
                int i49 = 0;
                while (true) {
                    i24 = i45 * iM56534g15;
                    if (i48 < 0) {
                        break;
                    }
                    int i50 = iArrCopyOf[i48] + i24;
                    if (i50 < 0 && zArr[i40 + i48]) {
                        iArr4[i49] = i50;
                        i49++;
                    }
                    i48--;
                }
                if (i24 < 0 && zArr[i44]) {
                    iArr4[i49] = i24;
                    i49++;
                }
                int i51 = i49;
                for (int i52 = 0; i52 < i40; i52++) {
                    int i53 = iArr[i52] + i24;
                    if (i53 < 0 && zArr[i52]) {
                        iArr4[i51] = i53;
                        i51++;
                    }
                }
                int[] iArrCopyOf2 = Arrays.copyOf(iArr4, i51);
                int i54 = 0;
                for (int i55 = i40 - 1; i55 >= 0; i55--) {
                    int i56 = iArr[i55] + i24;
                    if (i56 > 0 && zArr[i55]) {
                        iArr5[i54] = i56;
                        i54++;
                    }
                }
                if (i24 > 0 && zArr[i44]) {
                    iArr5[i54] = i24;
                    i54++;
                }
                int i57 = i54;
                for (int i58 = 0; i58 < i41; i58++) {
                    int i59 = iArrCopyOf[i58] + i24;
                    if (i59 > 0 && zArr[i40 + i58]) {
                        iArr5[i57] = i59;
                        i57++;
                    }
                }
                iArr = iArrCopyOf2;
                iArrCopyOf = Arrays.copyOf(iArr5, i57);
                i40 = i51;
                i41 = i57;
            }
            i37++;
            iM56534g12 = iM56534g12;
            i12 = i12;
            ts3VarM49620l = ts3VarM49620l;
        }
        ts3 ts3Var = ts3VarM49620l;
        int i60 = i12;
        if (ud4Var.m56532e()) {
            int iM56534g16 = ud4Var.m56534g();
            for (int i61 = 0; i61 < iM56534g16; i61++) {
                ud4Var.m56529b(iM56534g11 + 5);
            }
        }
        ud4Var.m56529b(2);
        float f11 = 1.0f;
        if (ud4Var.m56532e()) {
            if (ud4Var.m56532e()) {
                int iM56533f3 = ud4Var.m56533f(8);
                if (iM56533f3 == 255) {
                    int iM56533f4 = ud4Var.m56533f(16);
                    int iM56533f5 = ud4Var.m56533f(16);
                    if (iM56533f4 != 0 && iM56533f5 != 0) {
                        f11 = iM56533f4 / iM56533f5;
                    }
                } else if (iM56533f3 < 17) {
                    f11 = f48159b[iM56533f3];
                } else {
                    StringBuilder sb2 = new StringBuilder(String.valueOf(iM56533f3).length() + 35);
                    sb2.append("Unexpected aspect_ratio_idc value: ");
                    sb2.append(iM56533f3);
                    t82.m56035c("NalUnitUtil", sb2.toString());
                }
            }
            if (ud4Var.m56532e()) {
                ud4Var.m56528a();
            }
            if (ud4Var.m56532e()) {
                ud4Var.m56529b(3);
                i23 = true != ud4Var.m56532e() ? 2 : 1;
                if (ud4Var.m56532e()) {
                    int iM56533f6 = ud4Var.m56533f(8);
                    int iM56533f7 = ud4Var.m56533f(8);
                    ud4Var.m56529b(8);
                    iM58064b = y15.m58064b(iM56533f6);
                    iM58065c = y15.m58065c(iM56533f7);
                } else {
                    iM58064b = -1;
                    iM58065c = -1;
                }
            } else if (c24Var == null || (b14Var = c24Var.f45058d) == null) {
                iM58064b = -1;
                iM58065c = -1;
                i23 = -1;
            } else {
                int i62 = b14Var.f43309b[i60];
                m94 m94Var4 = b14Var.f43308a;
                if (m94Var4.size() > i62) {
                    a04 a04Var = (a04) m94Var4.get(i62);
                    int i63 = a04Var.f42476a;
                    int i64 = a04Var.f42477b;
                    iM58065c = a04Var.f42478c;
                    iM58064b = i63;
                    i23 = i64;
                } else {
                    iM58064b = -1;
                    iM58065c = -1;
                    i23 = -1;
                }
            }
            if (ud4Var.m56532e()) {
                ud4Var.m56534g();
                ud4Var.m56534g();
            }
            ud4Var.m56528a();
            if (ud4Var.m56532e()) {
                i17 += i17;
            }
            i20 = iM58064b;
            i22 = iM58065c;
            f10 = f11;
            i21 = i23;
        } else {
            f10 = 1.0f;
            i20 = -1;
            i21 = -1;
            i22 = -1;
        }
        return new zy3(ts3Var, i38, ut3VarM49621m, i18, i39, iM56534g2, iM56534g3, i15, i17, i19, i36, f10, iMax, i20, i21, i22);
    }

    /* JADX INFO: renamed from: h */
    public static e34 m49616h(byte[] bArr, int i10, int i11) {
        ud4 ud4Var = new ud4(bArr, 4, i11);
        int iM56534g = ud4Var.m56534g();
        int iM56534g2 = ud4Var.m56534g();
        ud4Var.m56528a();
        return new e34(iM56534g, iM56534g2, ud4Var.m56532e());
    }

    /* JADX INFO: renamed from: i */
    public static int m49617i(byte[] bArr, int i10, int i11, boolean[] zArr) {
        int i12 = i11 - i10;
        g64.m49637h(i12 >= 0);
        if (i12 == 0) {
            return i11;
        }
        if (zArr[0]) {
            m49618j(zArr);
            return i10 - 3;
        }
        if (i12 > 1 && zArr[1] && bArr[i10] == 1) {
            m49618j(zArr);
            return i10 - 2;
        }
        if (i12 > 2 && zArr[2] && bArr[i10] == 0 && bArr[i10 + 1] == 1) {
            m49618j(zArr);
            return i10 - 1;
        }
        int i13 = i11 - 1;
        int i14 = i10 + 2;
        while (i14 < i13) {
            byte b10 = bArr[i14];
            if ((b10 & 254) == 0) {
                int i15 = i14 - 2;
                if (bArr[i15] == 0 && bArr[i14 - 1] == 0 && b10 == 1) {
                    m49618j(zArr);
                    return i15;
                }
                i14 = i15;
            }
            i14 += 3;
        }
        zArr[0] = i12 <= 2 ? !(i12 != 2 ? !(zArr[1] && bArr[i13] == 1) : !(zArr[2] && bArr[i11 + (-2)] == 0 && bArr[i13] == 1)) : bArr[i11 + (-3)] == 0 && bArr[i11 + (-2)] == 0 && bArr[i13] == 1;
        zArr[1] = i12 <= 1 ? zArr[2] && bArr[i13] == 0 : bArr[i11 + (-2)] == 0 && bArr[i13] == 0;
        zArr[2] = bArr[i13] == 0;
        return i11;
    }

    /* JADX INFO: renamed from: j */
    public static void m49618j(boolean[] zArr) {
        zArr[0] = false;
        zArr[1] = false;
        zArr[2] = false;
    }

    /* JADX INFO: renamed from: k */
    public static String m49619k(List list) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            byte[] bArr = (byte[]) list.get(i10);
            int length = bArr.length;
            if (length > 3) {
                boolean[] zArr = new boolean[3];
                dc4 dc4Var = m94.f52503b;
                i94 i94Var = new i94();
                int i11 = 0;
                while (true) {
                    int length2 = bArr.length;
                    if (i11 >= length2) {
                        break;
                    }
                    int iM49617i = m49617i(bArr, i11, length2, zArr);
                    if (iM49617i != length2) {
                        i94Var.m50653g(Integer.valueOf(iM49617i));
                    }
                    i11 = iM49617i + 3;
                }
                m94 m94VarM50656j = i94Var.m50656j();
                for (int i12 = 0; i12 < m94VarM50656j.size(); i12++) {
                    if (((Integer) m94VarM50656j.get(i12)).intValue() + 3 < length) {
                        ud4 ud4Var = new ud4(bArr, ((Integer) m94VarM50656j.get(i12)).intValue() + 3, length);
                        ts3 ts3VarM49620l = m49620l(ud4Var);
                        if (ts3VarM49620l.f57357a == 33 && ts3VarM49620l.f57358b == 0) {
                            ud4Var.m56529b(4);
                            int iM56533f = ud4Var.m56533f(3);
                            ud4Var.m56528a();
                            ut3 ut3VarM49621m = m49621m(ud4Var, true, iM56533f, null);
                            return bs1.m47252c(ut3VarM49621m.f58091a, ut3VarM49621m.f58092b, ut3VarM49621m.f58093c, ut3VarM49621m.f58094d, ut3VarM49621m.f58095e, ut3VarM49621m.f58096f);
                        }
                    }
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: l */
    public static ts3 m49620l(ud4 ud4Var) {
        ud4Var.m56528a();
        return new ts3(ud4Var.m56533f(6), ud4Var.m56533f(6), ud4Var.m56533f(3) - 1);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005c  */
    /* JADX WARN: Code duplicated, block: B:23:0x0062  */
    /* JADX WARN: Code duplicated, block: B:26:0x006a  */
    /* JADX WARN: Code duplicated, block: B:30:0x0074  */
    /* JADX WARN: Code duplicated, block: B:39:0x006c A[SYNTHETIC] */
    /* JADX INFO: renamed from: m */
    public static ut3 m49621m(ud4 ud4Var, boolean z10, int i10, ut3 ut3Var) {
        int[] iArr;
        int i11;
        boolean z11;
        int i12;
        int i13;
        boolean zM56532e;
        int iM56533f;
        int i14;
        int i15;
        int[] iArr2 = new int[6];
        if (!z10) {
            if (ut3Var != null) {
                int i16 = ut3Var.f58091a;
                zM56532e = ut3Var.f58092b;
                iM56533f = ut3Var.f58093c;
                i14 = ut3Var.f58094d;
                iArr2 = ut3Var.f58095e;
                i11 = i16;
            } else {
                iArr = iArr2;
                i11 = 0;
                z11 = false;
                i12 = 0;
                i13 = 0;
            }
            int iM56533f2 = ud4Var.m56533f(8);
            i15 = 0;
            for (int i17 = 0; i17 < i10; i17++) {
                if (ud4Var.m56532e()) {
                    i15 += 88;
                }
                if (ud4Var.m56532e()) {
                    i15 += 8;
                }
            }
            ud4Var.m56529b(i15);
            if (i10 > 0) {
                int i18 = 8 - i10;
                ud4Var.m56529b(i18 + i18);
            }
            return new ut3(i11, z11, i12, i13, iArr, iM56533f2);
        }
        int iM56533f3 = ud4Var.m56533f(2);
        zM56532e = ud4Var.m56532e();
        iM56533f = ud4Var.m56533f(5);
        i14 = 0;
        for (int i19 = 0; i19 < 32; i19++) {
            if (ud4Var.m56532e()) {
                i14 |= 1 << i19;
            }
        }
        for (int i20 = 0; i20 < 6; i20++) {
            iArr2[i20] = ud4Var.m56533f(8);
        }
        i11 = iM56533f3;
        iArr = iArr2;
        z11 = zM56532e;
        i12 = iM56533f;
        i13 = i14;
        int iM56533f4 = ud4Var.m56533f(8);
        i15 = 0;
        while (i17 < i10) {
            if (ud4Var.m56532e()) {
                i15 += 88;
            }
            if (ud4Var.m56532e()) {
                i15 += 8;
            }
        }
        ud4Var.m56529b(i15);
        if (i10 > 0) {
            int i110 = 8 - i10;
            ud4Var.m56529b(i110 + i110);
        }
        return new ut3(i11, z11, i12, i13, iArr, iM56533f4);
    }

    /* JADX INFO: renamed from: n */
    public static int m49622n(int i10, int i11, int i12, int i13) {
        int i14 = 2;
        if (i11 != 1 && i11 != 2) {
            i14 = 1;
        }
        return i10 - (i14 * (i12 + i13));
    }

    /* JADX INFO: renamed from: o */
    public static void m49623o(ud4 ud4Var) {
        int iM56534g = ud4Var.m56534g() + 1;
        ud4Var.m56529b(8);
        for (int i10 = 0; i10 < iM56534g; i10++) {
            ud4Var.m56534g();
            ud4Var.m56534g();
            ud4Var.m56528a();
        }
        ud4Var.m56529b(20);
    }

    /* JADX INFO: renamed from: p */
    public static String m49624p(lv5 lv5Var) {
        String str;
        String str2 = lv5Var.f52281p;
        if (Objects.equals(str2, "video/dolby-vision") && (str = lv5Var.f52276k) != null) {
            if (str.startsWith("dva1") || str.startsWith("dvav")) {
                return "video/avc";
            }
            if (str.startsWith("dvh1") || str.startsWith("dvhe")) {
                return "video/hevc";
            }
        }
        return str2;
    }
}
