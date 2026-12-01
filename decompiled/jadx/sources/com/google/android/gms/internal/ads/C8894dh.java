package com.google.android.gms.internal.ads;

import com.iflytek.sparkchain.utils.constants.ErrorCode;
import com.p259uc.crashsdk.export.LogType;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.dh */
/* JADX INFO: loaded from: classes4.dex */
public final class C8894dh {
    /* JADX WARN: Code duplicated, block: B:10:0x0044  */
    /* JADX INFO: renamed from: a */
    public static boolean m48213a(gl2 gl2Var, C8820bh c8820bh) throws C8896dj {
        long jM49767k;
        gl2Var.m49761e();
        int iM48218f = m48218f(gl2Var, 3, 8, 8);
        c8820bh.f44456a = iM48218f;
        if (iM48218f == -1) {
            return false;
        }
        g64.m49630a(Math.max(Math.max(2, 8), 32) <= 63);
        Math.addExact(Math.addExact(3L, 255L), 4294967296L);
        if (gl2Var.m49759c() < 2) {
            jM49767k = -1;
        } else {
            jM49767k = gl2Var.m49767k(2);
            if (jM49767k == 3) {
                if (gl2Var.m49759c() < 8) {
                    jM49767k = -1;
                } else {
                    long jM49767k2 = gl2Var.m49767k(8);
                    long j10 = jM49767k2 + 3;
                    if (jM49767k2 != 255) {
                        jM49767k = j10;
                    } else if (gl2Var.m49759c() < 32) {
                        jM49767k = -1;
                    } else {
                        jM49767k = j10 + gl2Var.m49767k(32);
                    }
                }
            }
        }
        c8820bh.f44457b = jM49767k;
        if (jM49767k == -1) {
            return false;
        }
        if (jM49767k > 16) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(jM49767k).length() + 49);
            sb2.append("Contains sub-stream with an invalid packet label ");
            sb2.append(jM49767k);
            throw C8896dj.m48238c(sb2.toString());
        }
        if (jM49767k == 0) {
            int i10 = c8820bh.f44456a;
            if (i10 == 1) {
                throw C8896dj.m48237b("Mpegh3daConfig packet with invalid packet label 0", null);
            }
            if (i10 == 2) {
                throw C8896dj.m48237b("Mpegh3daFrame packet with invalid packet label 0", null);
            }
            if (i10 == 17) {
                throw C8896dj.m48237b("AudioTruncation packet with invalid packet label 0", null);
            }
        }
        int iM48218f2 = m48218f(gl2Var, 11, 24, 24);
        c8820bh.f44458c = iM48218f2;
        return iM48218f2 != -1;
    }

    /* JADX INFO: renamed from: b */
    public static C8856ch m48214b(gl2 gl2Var) throws C8896dj {
        int iM49766j;
        int i10;
        char c10;
        int i11;
        int i12;
        int iM49766j2;
        char c11;
        int iM49766j3 = gl2Var.m49766j(8);
        int i13 = 5;
        int iM49766j4 = gl2Var.m49766j(5);
        if (iM49766j4 != 31) {
            switch (iM49766j4) {
                case 0:
                    iM49766j = 96000;
                    break;
                case 1:
                    iM49766j = 88200;
                    break;
                case 2:
                    iM49766j = 64000;
                    break;
                case 3:
                    iM49766j = 48000;
                    break;
                case 4:
                    iM49766j = 44100;
                    break;
                case 5:
                    iM49766j = LogType.UNEXP_KNOWN_REASON;
                    break;
                case 6:
                    iM49766j = 24000;
                    break;
                case 7:
                    iM49766j = 22050;
                    break;
                case 8:
                    iM49766j = 16000;
                    break;
                case 9:
                    iM49766j = ErrorCode.MSP_ERROR_HTTP_BASE;
                    break;
                case 10:
                    iM49766j = 11025;
                    break;
                case 11:
                    iM49766j = 8000;
                    break;
                case 12:
                    iM49766j = 7350;
                    break;
                case 13:
                case 14:
                default:
                    StringBuilder sb2 = new StringBuilder(String.valueOf(iM49766j4).length() + 32);
                    sb2.append("Unsupported sampling rate index ");
                    sb2.append(iM49766j4);
                    throw C8896dj.m48238c(sb2.toString());
                case 15:
                    iM49766j = 57600;
                    break;
                case 16:
                    iM49766j = 51200;
                    break;
                case 17:
                    iM49766j = 40000;
                    break;
                case 18:
                    iM49766j = 38400;
                    break;
                case 19:
                    iM49766j = 34150;
                    break;
                case 20:
                    iM49766j = 28800;
                    break;
                case 21:
                    iM49766j = 25600;
                    break;
                case 22:
                    iM49766j = 20000;
                    break;
                case 23:
                    iM49766j = 19200;
                    break;
                case 24:
                    iM49766j = 17075;
                    break;
                case 25:
                    iM49766j = 14400;
                    break;
                case 26:
                    iM49766j = 12800;
                    break;
                case 27:
                    iM49766j = 9600;
                    break;
            }
        } else {
            iM49766j = gl2Var.m49766j(24);
        }
        int iM49766j5 = gl2Var.m49766j(3);
        int i14 = 1;
        if (iM49766j5 == 0) {
            i10 = LogType.UNEXP_OTHER;
        } else if (iM49766j5 == 1) {
            i10 = 1024;
        } else if (iM49766j5 == 2 || iM49766j5 == 3) {
            i10 = 2048;
        } else {
            if (iM49766j5 != 4) {
                StringBuilder sb3 = new StringBuilder(String.valueOf(iM49766j5).length() + 36);
                sb3.append("Unsupported coreSbrFrameLengthIndex ");
                sb3.append(iM49766j5);
                throw C8896dj.m48238c(sb3.toString());
            }
            i10 = 4096;
        }
        if (iM49766j5 == 0 || iM49766j5 == 1) {
            c10 = 0;
        } else if (iM49766j5 == 2) {
            c10 = 2;
        } else if (iM49766j5 == 3) {
            c10 = 3;
        } else {
            if (iM49766j5 != 4) {
                StringBuilder sb4 = new StringBuilder(String.valueOf(iM49766j5).length() + 36);
                sb4.append("Unsupported coreSbrFrameLengthIndex ");
                sb4.append(iM49766j5);
                throw C8896dj.m48238c(sb4.toString());
            }
            c10 = 1;
        }
        gl2Var.m49764h(2);
        m48215c(gl2Var);
        int iM49766j6 = gl2Var.m49766j(5);
        int i15 = 0;
        int iM48218f = 0;
        while (true) {
            int i16 = 16;
            if (i15 < iM49766j6 + 1) {
                int iM49766j7 = gl2Var.m49766j(3);
                iM48218f += m48218f(gl2Var, 5, 8, 16) + 1;
                if ((iM49766j7 == 0 || iM49766j7 == 2) && gl2Var.m49765i()) {
                    m48215c(gl2Var);
                }
                i15++;
            } else {
                int iM48218f2 = m48218f(gl2Var, 4, 8, 16) + 1;
                gl2Var.m49763g();
                int i17 = 0;
                while (true) {
                    double d10 = 2.0d;
                    if (i17 >= iM48218f2) {
                        int i18 = iM49766j3;
                        byte[] bArr = null;
                        if (gl2Var.m49765i()) {
                            int iM48218f3 = m48218f(gl2Var, 2, 4, 8) + 1;
                            for (int i19 = 0; i19 < iM48218f3; i19++) {
                                int iM48218f4 = m48218f(gl2Var, 4, 8, 16);
                                int iM48218f5 = m48218f(gl2Var, 4, 8, 16);
                                if (iM48218f4 == 7) {
                                    int iM49766j8 = gl2Var.m49766j(4) + 1;
                                    gl2Var.m49764h(4);
                                    byte[] bArr2 = new byte[iM49766j8];
                                    for (int i20 = 0; i20 < iM49766j8; i20++) {
                                        bArr2[i20] = (byte) gl2Var.m49766j(8);
                                    }
                                    bArr = bArr2;
                                } else {
                                    gl2Var.m49764h(iM48218f5 * 8);
                                }
                            }
                        }
                        byte[] bArr3 = bArr;
                        switch (iM49766j) {
                            case 14700:
                            case 16000:
                                d10 = 3.0d;
                                break;
                            case 22050:
                            case 24000:
                                break;
                            case 29400:
                            case LogType.UNEXP_KNOWN_REASON /* 32000 */:
                            case 58800:
                            case 64000:
                                d10 = 1.5d;
                                break;
                            case 44100:
                            case 48000:
                            case 88200:
                            case 96000:
                                d10 = 1.0d;
                                break;
                            default:
                                StringBuilder sb5 = new StringBuilder(String.valueOf(iM49766j).length() + 26);
                                sb5.append("Unsupported sampling rate ");
                                sb5.append(iM49766j);
                                throw C8896dj.m48238c(sb5.toString());
                        }
                        return new C8856ch(i18, (int) (((double) iM49766j) * d10), (int) (((double) i10) * d10), bArr3, null);
                    }
                    int iM49766j9 = gl2Var.m49766j(2);
                    if (iM49766j9 == 0) {
                        i11 = iM49766j3;
                        i12 = i14;
                        m48216d(gl2Var);
                        if (c10 > 0) {
                            m48217e(gl2Var);
                        }
                    } else if (iM49766j9 == i14) {
                        i12 = i14;
                        if (m48216d(gl2Var)) {
                            gl2Var.m49763g();
                        }
                        if (c10 > 0) {
                            m48217e(gl2Var);
                            iM49766j2 = gl2Var.m49766j(2);
                            c11 = c10;
                        } else {
                            iM49766j2 = 0;
                            c11 = 0;
                        }
                        if (iM49766j2 > 0) {
                            gl2Var.m49764h(6);
                            int iM49766j10 = gl2Var.m49766j(2);
                            gl2Var.m49764h(4);
                            if (gl2Var.m49765i()) {
                                gl2Var.m49764h(i13);
                            }
                            if (iM49766j2 == 2 || iM49766j2 == 3) {
                                gl2Var.m49764h(6);
                            }
                            if (iM49766j10 == 2) {
                                gl2Var.m49763g();
                            }
                        }
                        i11 = iM49766j3;
                        int iFloor = ((int) Math.floor(Math.log(iM48218f - 1) / Math.log(2.0d))) + 1;
                        int iM49766j11 = gl2Var.m49766j(2);
                        if (iM49766j11 > 0 && gl2Var.m49765i()) {
                            gl2Var.m49764h(iFloor);
                        }
                        if (gl2Var.m49765i()) {
                            gl2Var.m49764h(iFloor);
                        }
                        if (c11 == 0 && iM49766j11 == 0) {
                            gl2Var.m49763g();
                        }
                    } else if (iM49766j9 != 3) {
                        i11 = iM49766j3;
                        i12 = i14;
                    } else {
                        m48218f(gl2Var, 4, 8, i16);
                        int iM48218f6 = m48218f(gl2Var, 4, 8, i16);
                        i12 = i14;
                        if (gl2Var.m49765i()) {
                            m48218f(gl2Var, 8, i16, 0);
                        }
                        gl2Var.m49763g();
                        if (iM48218f6 > 0) {
                            gl2Var.m49764h(iM48218f6 * 8);
                        }
                        i11 = iM49766j3;
                    }
                    i17++;
                    iM49766j3 = i11;
                    i14 = i12;
                    i13 = 5;
                    i16 = 16;
                }
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m48215c(gl2 gl2Var) {
        int iM49766j;
        int iM49766j2 = gl2Var.m49766j(2);
        if (iM49766j2 == 0) {
            gl2Var.m49764h(6);
            return;
        }
        int iM48218f = m48218f(gl2Var, 5, 8, 16) + 1;
        if (iM49766j2 == 1) {
            gl2Var.m49764h(iM48218f * 7);
            return;
        }
        if (iM49766j2 == 2) {
            boolean zM49765i = gl2Var.m49765i();
            int i10 = true != zM49765i ? 5 : 1;
            int i11 = true == zM49765i ? 7 : 5;
            int i12 = true == zM49765i ? 8 : 6;
            int i13 = 0;
            while (i13 < iM48218f) {
                if (gl2Var.m49765i()) {
                    gl2Var.m49764h(7);
                    iM49766j = 0;
                } else {
                    if (gl2Var.m49766j(2) == 3 && gl2Var.m49766j(i11) * i10 != 0) {
                        gl2Var.m49763g();
                    }
                    iM49766j = gl2Var.m49766j(i12) * i10;
                    if (iM49766j != 0 && iM49766j != 180) {
                        gl2Var.m49763g();
                    }
                    gl2Var.m49763g();
                }
                if (iM49766j != 0 && iM49766j != 180 && gl2Var.m49765i()) {
                    i13++;
                }
                i13++;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public static boolean m48216d(gl2 gl2Var) {
        gl2Var.m49764h(3);
        boolean zM49765i = gl2Var.m49765i();
        if (zM49765i) {
            gl2Var.m49764h(13);
        }
        return zM49765i;
    }

    /* JADX INFO: renamed from: e */
    public static void m48217e(gl2 gl2Var) {
        gl2Var.m49764h(3);
        gl2Var.m49764h(8);
        boolean zM49765i = gl2Var.m49765i();
        boolean zM49765i2 = gl2Var.m49765i();
        if (zM49765i) {
            gl2Var.m49764h(5);
        }
        if (zM49765i2) {
            gl2Var.m49764h(6);
        }
    }

    /* JADX INFO: renamed from: f */
    public static int m48218f(gl2 gl2Var, int i10, int i11, int i12) {
        g64.m49630a(Math.max(Math.max(i10, i11), i12) <= 31);
        int i13 = (1 << i10) - 1;
        int i14 = (1 << i11) - 1;
        Math.addExact(Math.addExact(i13, i14), 1 << i12);
        if (gl2Var.m49759c() < i10) {
            return -1;
        }
        int iM49766j = gl2Var.m49766j(i10);
        if (iM49766j != i13) {
            return iM49766j;
        }
        if (gl2Var.m49759c() < i11) {
            return -1;
        }
        int iM49766j2 = gl2Var.m49766j(i11);
        int i15 = iM49766j + iM49766j2;
        if (iM49766j2 != i14) {
            return i15;
        }
        if (gl2Var.m49759c() < i12) {
            return -1;
        }
        return i15 + gl2Var.m49766j(i12);
    }
}
