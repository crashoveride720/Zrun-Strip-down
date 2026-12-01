package com.google.android.gms.internal.ads;

import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import com.iflytek.sparkchain.utils.constants.ErrorCode;
import com.jieli.jl_filebrowse.FileBrowseManager;
import com.p259uc.crashsdk.export.LogType;
import java.io.IOException;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.a6 */
/* JADX INFO: loaded from: classes4.dex */
public final class C8771a6 {

    /* JADX INFO: renamed from: a */
    public static final int[] f42590a = {1, 2, 2, 2, 2, 3, 3, 4, 4, 5, 6, 6, 6, 7, 8, 8};

    /* JADX INFO: renamed from: b */
    public static final int[] f42591b = {-1, 8000, 16000, LogType.UNEXP_KNOWN_REASON, -1, -1, 11025, 22050, 44100, -1, -1, ErrorCode.MSP_ERROR_HTTP_BASE, 24000, 48000, -1, -1};

    /* JADX INFO: renamed from: c */
    public static final int[] f42592c = {64, 112, 128, 192, 224, 256, 384, 448, 512, ScreenUtil.SCREEN_SIZE_Y_LARGE, LogType.UNEXP_OTHER, 896, 1024, 1152, 1280, 1536, ScreenUtil.DEFAULT_HEIGHT, 2048, 2304, 2560, 2688, 2816, 2823, 2944, FileBrowseManager.f64829y, 3840, 4096, BmLocated.HALF_LEFT_BOTTOM, 7680};

    /* JADX INFO: renamed from: d */
    public static final int[] f42593d = {8000, 16000, LogType.UNEXP_KNOWN_REASON, 64000, 128000, 22050, 44100, 88200, 176400, 352800, ErrorCode.MSP_ERROR_HTTP_BASE, 24000, 48000, 96000, 192000, 384000};

    /* JADX INFO: renamed from: e */
    public static final int[] f42594e = {5, 8, 10, 12};

    /* JADX INFO: renamed from: f */
    public static final int[] f42595f = {6, 9, 12, 15};

    /* JADX INFO: renamed from: g */
    public static final int[] f42596g = {2, 4, 6, 8};

    /* JADX INFO: renamed from: h */
    public static final int[] f42597h = {9, 11, 13, 16};

    /* JADX INFO: renamed from: i */
    public static final int[] f42598i = {5, 8, 10, 12};

    /* JADX INFO: renamed from: a */
    public static boolean m46028a(String str) {
        return Objects.equals(str, "audio/vnd.dts") || Objects.equals(str, "audio/vnd.dts.hd");
    }

    /* JADX INFO: renamed from: b */
    public static int m46029b(int i10) {
        if (i10 == 2147385345 || i10 == -25230976 || i10 == 536864768 || i10 == -14745368) {
            return 1;
        }
        if (i10 == 1683496997 || i10 == 622876772) {
            return 2;
        }
        if (i10 == 1078008818 || i10 == -233094848) {
            return 3;
        }
        return (i10 == 1908687592 || i10 == -398277519) ? 4 : 0;
    }

    /* JADX INFO: renamed from: c */
    public static lv5 m46030c(byte[] bArr, String str, String str2, int i10, String str3, zzq zzqVar) {
        gl2 gl2VarM46039l = m46039l(bArr);
        gl2VarM46039l.m49764h(60);
        int i11 = f42590a[gl2VarM46039l.m49766j(6)];
        int i12 = f42591b[gl2VarM46039l.m49766j(4)];
        int iM49766j = gl2VarM46039l.m49766j(5);
        int i13 = iM49766j >= 29 ? -1 : (f42592c[iM49766j] * 1000) / 2;
        gl2VarM46039l.m49764h(10);
        int i14 = i11 + (gl2VarM46039l.m49766j(2) > 0 ? 1 : 0);
        gt5 gt5Var = new gt5();
        gt5Var.m49949A(str);
        gt5Var.m50020t0("video/mp2t");
        gt5Var.m50022u0("audio/vnd.dts");
        gt5Var.m50010o0(i13);
        gt5Var.m49995h(i14);
        gt5Var.m49999j(i12);
        gt5Var.m50030y0(null);
        gt5Var.m50002k0(str2);
        gt5Var.m50006m0(i10);
        return gt5Var.m50013q();
    }

    /* JADX WARN: Code duplicated, block: B:15:0x005e  */
    /* JADX WARN: Code duplicated, block: B:17:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: d */
    public static int m46031d(byte[] bArr) {
        int i10;
        int i11;
        byte b10;
        int i12;
        int i13;
        int i14;
        byte b11;
        boolean z10 = false;
        byte b12 = bArr[0];
        if (b12 != -2) {
            if (b12 == -1) {
                i13 = (bArr[7] & 3) << 12;
                i14 = (bArr[6] & 255) << 4;
                b11 = bArr[9];
            } else if (b12 != 31) {
                i10 = (bArr[5] & 3) << 12;
                i11 = (bArr[6] & 255) << 4;
                b10 = bArr[7];
            } else {
                i13 = (bArr[6] & 3) << 12;
                i14 = (bArr[7] & 255) << 4;
                b11 = bArr[8];
            }
            i12 = (((b11 & 60) >> 2) | i13 | i14) + 1;
            z10 = true;
            if (z10) {
                return (i12 * 16) / 14;
            }
            return i12;
        }
        i10 = (bArr[4] & 3) << 12;
        i11 = (bArr[7] & 255) << 4;
        b10 = bArr[6];
        i12 = (((b10 & 240) >> 4) | i10 | i11) + 1;
        if (z10) {
            return (i12 * 16) / 14;
        }
        return i12;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r19v0 */
    /* JADX WARN: Type inference failed for: r19v1 */
    /* JADX WARN: Type inference failed for: r19v4 */
    /* JADX WARN: Type inference failed for: r19v5 */
    /* JADX WARN: Type inference failed for: r19v7 */
    /* JADX WARN: Type inference failed for: r19v8 */
    /* JADX INFO: renamed from: e */
    public static C9701z5 m46032e(byte[] bArr) throws C8896dj {
        int i10;
        boolean zM49765i;
        int i11;
        int iM49766j;
        int[] iArr;
        int i12;
        String str;
        int i13;
        long jM52702W;
        int i14;
        int i15;
        ?? r19;
        ?? r11;
        int i16;
        int i17;
        int iM49766j2;
        gl2 gl2VarM46039l = m46039l(bArr);
        gl2VarM46039l.m49764h(40);
        int iM49766j3 = gl2VarM46039l.m49766j(2);
        boolean zM49765i2 = gl2VarM46039l.m49765i();
        int i18 = 1;
        int i19 = true != zM49765i2 ? 16 : 20;
        gl2VarM46039l.m49764h(true != zM49765i2 ? 8 : 12);
        int iM49766j4 = gl2VarM46039l.m49766j(i19) + 1;
        boolean zM49765i3 = gl2VarM46039l.m49765i();
        if (zM49765i3) {
            iM49766j = gl2VarM46039l.m49766j(2);
            int iM49766j5 = gl2VarM46039l.m49766j(3) + 1;
            if (gl2VarM46039l.m49765i()) {
                gl2VarM46039l.m49764h(36);
            }
            int iM49766j6 = gl2VarM46039l.m49766j(3) + 1;
            int iM49766j7 = gl2VarM46039l.m49766j(3) + 1;
            if (iM49766j6 != 1 || iM49766j7 != 1) {
                throw C8896dj.m48238c("Multiple audio presentations or assets not supported");
            }
            int i20 = iM49766j3 + 1;
            int iM49766j8 = gl2VarM46039l.m49766j(i20);
            for (int i21 = 0; i21 < i20; i21++) {
                if (((iM49766j8 >> i21) & 1) == 1) {
                    gl2VarM46039l.m49764h(8);
                }
            }
            i10 = 0;
            zM49765i = gl2VarM46039l.m49765i();
            if (zM49765i) {
                gl2VarM46039l.m49764h(2);
                int iM49766j9 = (gl2VarM46039l.m49766j(2) + 1) << 2;
                int iM49766j10 = gl2VarM46039l.m49766j(2) + 1;
                iArr = new int[iM49766j10];
                for (int i22 = 0; i22 < iM49766j10; i22++) {
                    iArr[i22] = m46037j(gl2VarM46039l.m49766j(iM49766j9));
                }
            } else {
                iArr = null;
            }
            i11 = iM49766j5 * 512;
        } else {
            i10 = 0;
            zM49765i = false;
            i11 = 0;
            iM49766j = -1;
            iArr = null;
        }
        gl2VarM46039l.m49764h(i19);
        gl2VarM46039l.m49764h(12);
        if (zM49765i3) {
            if (gl2VarM46039l.m49765i()) {
                gl2VarM46039l.m49764h(4);
            }
            if (gl2VarM46039l.m49765i()) {
                gl2VarM46039l.m49764h(24);
            }
            if (gl2VarM46039l.m49765i()) {
                gl2VarM46039l.m49771o(gl2VarM46039l.m49766j(10) + 1);
            }
            int i23 = 5;
            gl2VarM46039l.m49764h(5);
            i12 = f42593d[gl2VarM46039l.m49766j(4)];
            int iM49766j11 = gl2VarM46039l.m49766j(8) + 1;
            int i24 = 6;
            if (gl2VarM46039l.m49765i()) {
                ?? M49765i = iM49766j11 > 2 ? gl2VarM46039l.m49765i() : i10;
                ?? M49765i2 = iM49766j11 > 6 ? gl2VarM46039l.m49765i() : i10;
                if (gl2VarM46039l.m49765i()) {
                    iM49766j2 = (gl2VarM46039l.m49766j(2) + 1) << 2;
                    gl2VarM46039l.m49764h(iM49766j2);
                } else {
                    iM49766j2 = i10;
                }
                int iM49766j12 = gl2VarM46039l.m49766j(3);
                int[] iArr2 = new int[iM49766j12];
                for (int i25 = i10; i25 < iM49766j12; i25++) {
                    iArr2[i25] = gl2VarM46039l.m49766j(iM49766j2);
                }
                int i26 = i10;
                while (i26 < iM49766j12) {
                    int iM46037j = m46037j(iArr2[i26]);
                    int i27 = i23;
                    int iM49766j13 = gl2VarM46039l.m49766j(i23) + 1;
                    int i28 = i10;
                    while (i28 < iM46037j) {
                        gl2VarM46039l.m49764h(Integer.bitCount(gl2VarM46039l.m49766j(iM49766j13)) * 5);
                        i28++;
                        iArr2 = iArr2;
                    }
                    i26++;
                    i23 = i27;
                }
                i15 = i23;
                r11 = M49765i;
                r19 = M49765i2;
            } else {
                i18 = 1;
                i15 = 5;
                gl2VarM46039l.m49764h(3);
                int i29 = i10;
                r19 = i29 == true ? 1 : 0;
                r11 = i29;
            }
            boolean zM49765i4 = gl2VarM46039l.m49765i();
            if (zM49765i4) {
                gl2VarM46039l.m49764h(8);
            }
            if (gl2VarM46039l.m49765i()) {
                gl2VarM46039l.m49764h(i15);
            }
            if (zM49765i4 && r11 != 0) {
                gl2VarM46039l.m49764h(8);
            }
            if (zM49765i && gl2VarM46039l.m49765i()) {
                iArr.getClass();
                gl2VarM46039l.m49764h(7);
                if (gl2VarM46039l.m49766j(2) < 3) {
                    gl2VarM46039l.m49764h(3);
                } else {
                    gl2VarM46039l.m49764h(8);
                }
                boolean zM49765i5 = gl2VarM46039l.m49765i();
                int length = iArr.length;
                int i30 = i10;
                while (i30 < length) {
                    int i31 = iArr[i30];
                    if (zM49765i5) {
                        gl2VarM46039l.m49764h(i31 * 6);
                        i17 = i24;
                    } else {
                        i17 = i24;
                        gl2VarM46039l.m49764h(i17);
                    }
                    i30++;
                    i24 = i17;
                }
                int i32 = i24;
                int[] iArr3 = new int[3];
                iArr3[i10] = iM49766j11;
                if (r19 != 0) {
                    iArr3[i18] = i32;
                    i16 = 2;
                } else {
                    i16 = i18;
                }
                if (r11 != 0) {
                    iArr3[i16] = 2;
                    i16++;
                }
                int length2 = iArr.length;
                for (int i33 = i10; i33 < length2; i33++) {
                    int i34 = iArr[i33];
                    for (int i35 = i10; i35 < i16; i35++) {
                        int i36 = iArr3[i35];
                        int i37 = i10;
                        while (i37 < i36) {
                            gl2VarM46039l.m49764h(Integer.bitCount(gl2VarM46039l.m49766j(i34)) * 6);
                            i37++;
                            iArr3 = iArr3;
                        }
                    }
                }
            }
            int iM49766j14 = gl2VarM46039l.m49766j(2);
            String str2 = "audio/vnd.dts.hd";
            if (iM49766j14 != 0) {
                if (iM49766j14 != i18) {
                    if (iM49766j14 != 2) {
                        StringBuilder sb2 = new StringBuilder(String.valueOf(iM49766j14).length() + 42);
                        sb2.append("Unsupported coding mode in DTS HD header: ");
                        sb2.append(iM49766j14);
                        throw C8896dj.m48237b(sb2.toString(), null);
                    }
                    str2 = "audio/vnd.dts.hd;profile=lbr";
                }
            } else if ((gl2VarM46039l.m49766j(12) & 256) != 0) {
                str2 = "audio/vnd.dts.hd;profile=lbr";
            }
            i13 = iM49766j11;
            str = str2;
        } else {
            i12 = -2147483647;
            str = null;
            i13 = -1;
        }
        int i38 = i12;
        if (zM49765i3) {
            if (iM49766j == 0) {
                i14 = LogType.UNEXP_KNOWN_REASON;
            } else if (iM49766j == 1) {
                i14 = 44100;
            } else {
                if (iM49766j != 2) {
                    StringBuilder sb3 = new StringBuilder(String.valueOf(iM49766j).length() + 51);
                    sb3.append("Unsupported reference clock code in DTS HD header: ");
                    sb3.append(iM49766j);
                    throw C8896dj.m48237b(sb3.toString(), null);
                }
                i14 = 48000;
            }
            jM52702W = m93.m52702W(i11, 1000000L, i14, RoundingMode.DOWN);
        } else {
            jM52702W = -9223372036854775807L;
        }
        return new C9701z5(str, i13, i38, iM49766j4, jM52702W, 0, null);
    }

    /* JADX INFO: renamed from: f */
    public static int m46033f(byte[] bArr) {
        gl2 gl2VarM46039l = m46039l(bArr);
        gl2VarM46039l.m49764h(42);
        return gl2VarM46039l.m49766j(true != gl2VarM46039l.m49765i() ? 8 : 12) + 1;
    }

    /* JADX INFO: renamed from: g */
    public static C9701z5 m46034g(byte[] bArr, AtomicInteger atomicInteger) throws C8896dj {
        long jM52702W;
        int iM49766j;
        AtomicInteger atomicInteger2;
        int i10;
        int i11;
        gl2 gl2VarM46039l = m46039l(bArr);
        int iM49766j2 = gl2VarM46039l.m49766j(32);
        int iM46038k = m46038k(gl2VarM46039l, f42594e, true);
        int i12 = iM46038k + 1;
        char c10 = iM49766j2 == 1078008818 ? (char) 1 : (char) 0;
        if (c10 == 0) {
            jM52702W = -9223372036854775807L;
            iM49766j = -2147483647;
        } else {
            if (!gl2VarM46039l.m49765i()) {
                throw C8896dj.m48238c("Only supports full channel mask-based audio presentation");
            }
            int i13 = iM46038k - 1;
            if (((bArr[iM46038k] & 255) | ((char) (bArr[i13] << 8))) != m93.m52718m(bArr, 0, i13, 65535)) {
                throw C8896dj.m48237b("CRC check failed", null);
            }
            int iM49766j3 = gl2VarM46039l.m49766j(2);
            if (iM49766j3 == 0) {
                i10 = 512;
            } else if (iM49766j3 == 1) {
                i10 = 480;
            } else {
                if (iM49766j3 != 2) {
                    StringBuilder sb2 = new StringBuilder(String.valueOf(iM49766j3).length() + 51);
                    sb2.append("Unsupported base duration index in DTS UHD header: ");
                    sb2.append(iM49766j3);
                    throw C8896dj.m48237b(sb2.toString(), null);
                }
                i10 = 384;
            }
            int iM49766j4 = gl2VarM46039l.m49766j(3) + 1;
            int iM49766j5 = gl2VarM46039l.m49766j(2);
            if (iM49766j5 == 0) {
                i11 = LogType.UNEXP_KNOWN_REASON;
            } else if (iM49766j5 == 1) {
                i11 = 44100;
            } else {
                if (iM49766j5 != 2) {
                    StringBuilder sb3 = new StringBuilder(String.valueOf(iM49766j5).length() + 48);
                    sb3.append("Unsupported clock rate index in DTS UHD header: ");
                    sb3.append(iM49766j5);
                    throw C8896dj.m48237b(sb3.toString(), null);
                }
                i11 = 48000;
            }
            if (gl2VarM46039l.m49765i()) {
                gl2VarM46039l.m49764h(36);
            }
            iM49766j = (1 << gl2VarM46039l.m49766j(2)) * i11;
            jM52702W = m93.m52702W(i10 * iM49766j4, 1000000L, i11, RoundingMode.DOWN);
        }
        int i14 = iM49766j;
        long j10 = jM52702W;
        int iM46038k2 = 0;
        for (char c11 = 0; c11 < c10; c11 = 1) {
            iM46038k2 += m46038k(gl2VarM46039l, f42595f, true);
        }
        for (int i15 = 0; i15 <= 0; i15++) {
            if (c10 != 0) {
                atomicInteger2 = atomicInteger;
                atomicInteger2.set(m46038k(gl2VarM46039l, f42596g, true));
            } else {
                atomicInteger2 = atomicInteger;
            }
            iM46038k2 += atomicInteger2.get() != 0 ? m46038k(gl2VarM46039l, f42597h, true) : 0;
        }
        return new C9701z5("audio/vnd.dts.uhd;profile=p2", 2, i14, i12 + iM46038k2, j10, 0, null);
    }

    /* JADX INFO: renamed from: h */
    public static int m46035h(byte[] bArr) {
        gl2 gl2VarM46039l = m46039l(bArr);
        gl2VarM46039l.m49764h(32);
        return m46038k(gl2VarM46039l, f42598i, true) + 1;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0075  */
    /* JADX WARN: Code duplicated, block: B:25:0x007d  */
    /* JADX INFO: renamed from: i */
    public static lv5 m46036i(InterfaceC8845c6 interfaceC8845c6, int i10, lv5 lv5Var) throws IOException {
        int iM46033f;
        String str;
        String str2;
        rq2 rq2Var = new rq2(i10);
        if (interfaceC8845c6.mo47649W0(rq2Var.m55239H(), 0, i10, true)) {
            interfaceC8845c6.mo47642K0();
            int iM55248Q = rq2Var.m55248Q();
            if (m46029b(iM55248Q) != 1) {
                if (m46029b(iM55248Q) == 2 && rq2Var.m55234C() >= 7) {
                    int iM55237F = rq2Var.m55237F();
                    byte[] bArr = new byte[7];
                    rq2Var.m55243L(bArr, 0, 7);
                    rq2Var.m55238G(iM55237F);
                    iM46033f = m46033f(bArr);
                    if (iM46033f > 0 && rq2Var.m55234C() >= iM46033f) {
                        byte[] bArr2 = new byte[iM46033f];
                        rq2Var.m55243L(bArr2, 0, iM46033f);
                        str = m46032e(bArr2).f60802a;
                        str2 = lv5Var.f52281p;
                        if (str == null) {
                            str = "audio/vnd.dts.hd";
                        }
                        if (!Objects.equals(str2, str)) {
                            gt5 gt5VarM52485a = lv5Var.m52485a();
                            gt5VarM52485a.m50022u0(str);
                            return gt5VarM52485a.m50013q();
                        }
                    }
                }
            } else if (rq2Var.m55234C() >= 10) {
                byte[] bArr3 = new byte[10];
                rq2Var.m55243L(bArr3, 0, 10);
                int iM46031d = m46031d(bArr3);
                if (rq2Var.m55235D() >= iM46031d + 4) {
                    rq2Var.m55238G(iM46031d);
                    iM55248Q = rq2Var.m55248Q();
                    if (m46029b(iM55248Q) == 2) {
                        int iM55237F2 = rq2Var.m55237F();
                        byte[] bArr4 = new byte[7];
                        rq2Var.m55243L(bArr4, 0, 7);
                        rq2Var.m55238G(iM55237F2);
                        iM46033f = m46033f(bArr4);
                        if (iM46033f > 0) {
                            byte[] bArr5 = new byte[iM46033f];
                            rq2Var.m55243L(bArr5, 0, iM46033f);
                            str = m46032e(bArr5).f60802a;
                            str2 = lv5Var.f52281p;
                            if (str == null) {
                                str = "audio/vnd.dts.hd";
                            }
                            if (!Objects.equals(str2, str)) {
                                gt5 gt5VarM52485a2 = lv5Var.m52485a();
                                gt5VarM52485a2.m50022u0(str);
                                return gt5VarM52485a2.m50013q();
                            }
                        }
                    }
                }
            }
        }
        return lv5Var;
    }

    /* JADX INFO: renamed from: j */
    public static int m46037j(int i10) {
        int i11 = i10 & 1;
        if ((i10 & 2) != 0) {
            i11 += 2;
        }
        if ((i10 & 4) != 0) {
            i11 += 2;
        }
        if ((i10 & 8) != 0) {
            i11++;
        }
        if ((i10 & 16) != 0) {
            i11++;
        }
        if ((i10 & 32) != 0) {
            i11 += 2;
        }
        if ((i10 & 64) != 0) {
            i11 += 2;
        }
        if ((i10 & 128) != 0) {
            i11++;
        }
        if ((i10 & 256) != 0) {
            i11++;
        }
        if ((i10 & 512) != 0) {
            i11 += 2;
        }
        if ((i10 & 1024) != 0) {
            i11 += 2;
        }
        if ((i10 & 2048) != 0) {
            i11 += 2;
        }
        if ((i10 & 4096) != 0) {
            i11++;
        }
        if ((i10 & 8192) != 0) {
            i11 += 2;
        }
        if ((i10 & 16384) != 0) {
            i11++;
        }
        return (i10 & 32768) != 0 ? i11 + 2 : i11;
    }

    /* JADX INFO: renamed from: k */
    public static int m46038k(gl2 gl2Var, int[] iArr, boolean z10) {
        int i10 = 0;
        for (int i11 = 0; i11 < 3 && gl2Var.m49765i(); i11++) {
            i10++;
        }
        int i12 = 0;
        for (int i13 = 0; i13 < i10; i13++) {
            i12 += 1 << iArr[i13];
        }
        return i12 + gl2Var.m49766j(iArr[i10]);
    }

    /* JADX INFO: renamed from: l */
    public static gl2 m46039l(byte[] bArr) {
        byte b10 = bArr[0];
        if (b10 == 127 || b10 == 100 || b10 == 64 || b10 == 113) {
            return new gl2(bArr, bArr.length);
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        byte b11 = bArrCopyOf[0];
        if (b11 == -2 || b11 == -1 || b11 == 37 || b11 == -14 || b11 == -24) {
            for (int i10 = 0; i10 < bArrCopyOf.length - 1; i10 += 2) {
                byte b12 = bArrCopyOf[i10];
                int i11 = i10 + 1;
                bArrCopyOf[i10] = bArrCopyOf[i11];
                bArrCopyOf[i11] = b12;
            }
        }
        int length = bArrCopyOf.length;
        gl2 gl2Var = new gl2(bArrCopyOf, length);
        if (bArrCopyOf[0] == 31) {
            gl2 gl2Var2 = new gl2(bArrCopyOf, length);
            while (gl2Var2.m49759c() >= 16) {
                gl2Var2.m49764h(2);
                gl2Var.m49772p(gl2Var2.m49766j(14), 14);
            }
        }
        gl2Var.m49758b(bArrCopyOf, bArrCopyOf.length);
        return gl2Var;
    }
}
