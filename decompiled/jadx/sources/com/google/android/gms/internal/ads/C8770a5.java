package com.google.android.gms.internal.ads;

import com.baidu.navisdk.comapi.mapcontrol.BNMapObserver;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.p259uc.crashsdk.export.LogType;
import com.qix.library.command.CommandCode;
import com.umeng.commonsdk.statistics.UMErrorCode;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.a5 */
/* JADX INFO: loaded from: classes4.dex */
public final class C8770a5 {

    /* JADX INFO: renamed from: a */
    public static final int[] f42575a = {1, 2, 3, 6};

    /* JADX INFO: renamed from: b */
    public static final int[] f42576b = {48000, 44100, LogType.UNEXP_KNOWN_REASON};

    /* JADX INFO: renamed from: c */
    public static final int[] f42577c = {24000, 22050, 16000};

    /* JADX INFO: renamed from: d */
    public static final int[] f42578d = {2, 1, 2, 3, 3, 4, 4, 5};

    /* JADX INFO: renamed from: e */
    public static final int[] f42579e = {32, 40, 48, 56, 64, 80, 96, 112, 128, 160, 192, 224, 256, 320, 384, 448, 512, 576, ScreenUtil.SCREEN_SIZE_Y_LARGE};

    /* JADX INFO: renamed from: f */
    public static final int[] f42580f = {69, 87, 104, UMErrorCode.E_UM_BE_EMPTY_URL_PATH, 139, 174, 208, 243, BNMapObserver.EventMapView.EVENT_CLICKED_ROUTE_SPEC_LAYER, 348, 417, 487, 557, 696, 835, 975, 1114, 1253, 1393};

    /* JADX INFO: renamed from: a */
    public static lv5 m46020a(rq2 rq2Var, String str, String str2, zzq zzqVar) {
        gl2 gl2Var = new gl2();
        gl2Var.m49757a(rq2Var);
        int i10 = f42576b[gl2Var.m49766j(2)];
        gl2Var.m49764h(8);
        int i11 = f42578d[gl2Var.m49766j(3)];
        if (gl2Var.m49766j(1) != 0) {
            i11++;
        }
        int i12 = f42579e[gl2Var.m49766j(5)] * 1000;
        gl2Var.m49769m();
        rq2Var.m55238G(gl2Var.m49761e());
        gt5 gt5Var = new gt5();
        gt5Var.m49949A(str);
        gt5Var.m50022u0("audio/ac3");
        gt5Var.m49995h(i11);
        gt5Var.m49999j(i10);
        gt5Var.m50030y0(zzqVar);
        gt5Var.m50002k0(str2);
        gt5Var.m50010o0(i12);
        gt5Var.m50012p0(i12);
        return gt5Var.m50013q();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0062  */
    /* JADX INFO: renamed from: b */
    public static lv5 m46021b(rq2 rq2Var, String str, String str2, zzq zzqVar) {
        String str3;
        gl2 gl2Var = new gl2();
        gl2Var.m49757a(rq2Var);
        int iM49766j = gl2Var.m49766j(13) * 1000;
        gl2Var.m49764h(3);
        int i10 = f42576b[gl2Var.m49766j(2)];
        gl2Var.m49764h(10);
        int i11 = f42578d[gl2Var.m49766j(3)];
        if (gl2Var.m49766j(1) != 0) {
            i11++;
        }
        gl2Var.m49764h(3);
        int iM49766j2 = gl2Var.m49766j(4);
        gl2Var.m49764h(1);
        if (iM49766j2 > 0) {
            gl2Var.m49764h(6);
            if (gl2Var.m49766j(1) != 0) {
                i11 += 2;
            }
            gl2Var.m49764h(1);
        }
        if (gl2Var.m49759c() > 7) {
            gl2Var.m49764h(7);
            if (gl2Var.m49766j(1) != 0) {
                str3 = "audio/eac3-joc";
            } else {
                str3 = "audio/eac3";
            }
        } else {
            str3 = "audio/eac3";
        }
        gl2Var.m49769m();
        rq2Var.m55238G(gl2Var.m49761e());
        gt5 gt5Var = new gt5();
        gt5Var.m49949A(str);
        gt5Var.m50022u0(str3);
        gt5Var.m49995h(i11);
        gt5Var.m49999j(i10);
        gt5Var.m50030y0(zzqVar);
        gt5Var.m50002k0(str2);
        gt5Var.m50012p0(iM49766j);
        return gt5Var.m50013q();
    }

    /* JADX INFO: renamed from: c */
    public static C9700z4 m46022c(gl2 gl2Var) {
        int iM46025f;
        int i10;
        int i11;
        int i12;
        String str;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int iM49760d = gl2Var.m49760d();
        gl2Var.m49764h(40);
        int iM49766j = gl2Var.m49766j(5);
        gl2Var.m49762f(iM49760d);
        int i18 = -1;
        if (iM49766j > 10) {
            gl2Var.m49764h(16);
            int iM49766j2 = gl2Var.m49766j(2);
            if (iM49766j2 == 0) {
                i18 = 0;
            } else if (iM49766j2 == 1) {
                i18 = 1;
            } else if (iM49766j2 == 2) {
                i18 = 2;
            }
            gl2Var.m49764h(3);
            int iM49766j3 = gl2Var.m49766j(11) + 1;
            int iM49766j4 = gl2Var.m49766j(2);
            if (iM49766j4 == 3) {
                i10 = f42577c[gl2Var.m49766j(2)];
                i15 = 6;
                i14 = 3;
            } else {
                int iM49766j5 = gl2Var.m49766j(2);
                int i19 = f42575a[iM49766j5];
                i14 = iM49766j5;
                i10 = f42576b[iM49766j4];
                i15 = i19;
            }
            iM46025f = iM49766j3 + iM49766j3;
            int i20 = (iM46025f * i10) / (i15 * 32);
            int iM49766j6 = gl2Var.m49766j(3);
            boolean zM49765i = gl2Var.m49765i();
            i11 = f42578d[iM49766j6] + (zM49765i ? 1 : 0);
            gl2Var.m49764h(10);
            if (gl2Var.m49765i()) {
                gl2Var.m49764h(8);
            }
            if (iM49766j6 == 0) {
                gl2Var.m49764h(5);
                if (gl2Var.m49765i()) {
                    gl2Var.m49764h(8);
                }
                i16 = 0;
                iM49766j6 = 0;
            } else {
                i16 = iM49766j6;
            }
            if (i18 == 1) {
                if (gl2Var.m49765i()) {
                    gl2Var.m49764h(16);
                }
                i17 = 1;
            } else {
                i17 = i18;
            }
            if (gl2Var.m49765i()) {
                if (i16 > 2) {
                    gl2Var.m49764h(2);
                }
                if ((i16 & 1) != 0 && i16 > 2) {
                    gl2Var.m49764h(6);
                }
                if ((i16 & 4) != 0) {
                    gl2Var.m49764h(6);
                }
                if (zM49765i && gl2Var.m49765i()) {
                    gl2Var.m49764h(5);
                }
                if (i17 == 0) {
                    if (gl2Var.m49765i()) {
                        gl2Var.m49764h(6);
                    }
                    if (i16 == 0 && gl2Var.m49765i()) {
                        gl2Var.m49764h(6);
                    }
                    if (gl2Var.m49765i()) {
                        gl2Var.m49764h(6);
                    }
                    int iM49766j7 = gl2Var.m49766j(2);
                    if (iM49766j7 == 1) {
                        gl2Var.m49764h(5);
                    } else if (iM49766j7 == 2) {
                        gl2Var.m49764h(12);
                    } else if (iM49766j7 == 3) {
                        int iM49766j8 = gl2Var.m49766j(5);
                        if (gl2Var.m49765i()) {
                            gl2Var.m49764h(5);
                            if (gl2Var.m49765i()) {
                                gl2Var.m49764h(4);
                            }
                            if (gl2Var.m49765i()) {
                                gl2Var.m49764h(4);
                            }
                            if (gl2Var.m49765i()) {
                                gl2Var.m49764h(4);
                            }
                            if (gl2Var.m49765i()) {
                                gl2Var.m49764h(4);
                            }
                            if (gl2Var.m49765i()) {
                                gl2Var.m49764h(4);
                            }
                            if (gl2Var.m49765i()) {
                                gl2Var.m49764h(4);
                            }
                            if (gl2Var.m49765i()) {
                                gl2Var.m49764h(4);
                            }
                            if (gl2Var.m49765i()) {
                                if (gl2Var.m49765i()) {
                                    gl2Var.m49764h(4);
                                }
                                if (gl2Var.m49765i()) {
                                    gl2Var.m49764h(4);
                                }
                            }
                        }
                        if (gl2Var.m49765i()) {
                            gl2Var.m49764h(5);
                            if (gl2Var.m49765i()) {
                                gl2Var.m49764h(7);
                                if (gl2Var.m49765i()) {
                                    gl2Var.m49764h(8);
                                }
                            }
                        }
                        gl2Var.m49764h((iM49766j8 + 2) * 8);
                        gl2Var.m49769m();
                    }
                    if (i16 < 2) {
                        if (gl2Var.m49765i()) {
                            gl2Var.m49764h(14);
                        }
                        if (iM49766j6 == 0 && gl2Var.m49765i()) {
                            gl2Var.m49764h(14);
                        }
                    }
                    if (!gl2Var.m49765i()) {
                        i17 = 0;
                    } else if (i14 == 0) {
                        gl2Var.m49764h(5);
                        i17 = 0;
                        i14 = 0;
                    } else {
                        for (int i21 = 0; i21 < i15; i21++) {
                            if (gl2Var.m49765i()) {
                                gl2Var.m49764h(5);
                            }
                        }
                        i17 = 0;
                    }
                }
            }
            if (gl2Var.m49765i()) {
                gl2Var.m49764h(5);
                if (i16 == 2) {
                    gl2Var.m49764h(4);
                    i16 = 2;
                }
                if (i16 >= 6) {
                    gl2Var.m49764h(2);
                }
                if (gl2Var.m49765i()) {
                    gl2Var.m49764h(8);
                }
                if (i16 == 0 && gl2Var.m49765i()) {
                    gl2Var.m49764h(8);
                }
                if (iM49766j4 < 3) {
                    gl2Var.m49763g();
                }
            }
            if (i17 == 0 && i14 != 3) {
                gl2Var.m49763g();
            }
            if (i17 == 2 && (i14 == 3 || gl2Var.m49765i())) {
                gl2Var.m49764h(6);
            }
            i12 = i15 * 256;
            str = (gl2Var.m49765i() && gl2Var.m49766j(6) == 1 && gl2Var.m49766j(8) == 1) ? "audio/eac3-joc" : "audio/eac3";
            i13 = i20;
        } else {
            gl2Var.m49764h(32);
            int iM49766j9 = gl2Var.m49766j(2);
            String str2 = iM49766j9 == 3 ? null : "audio/ac3";
            int iM49766j10 = gl2Var.m49766j(6);
            int i22 = f42579e[iM49766j10 / 2] * 1000;
            iM46025f = m46025f(iM49766j9, iM49766j10);
            gl2Var.m49764h(8);
            int iM49766j11 = gl2Var.m49766j(3);
            if ((iM49766j11 & 1) != 0 && iM49766j11 != 1) {
                gl2Var.m49764h(2);
            }
            if ((iM49766j11 & 4) != 0) {
                gl2Var.m49764h(2);
            }
            if (iM49766j11 == 2) {
                gl2Var.m49764h(2);
            }
            i10 = iM49766j9 < 3 ? f42576b[iM49766j9] : -1;
            i11 = f42578d[iM49766j11] + (gl2Var.m49765i() ? 1 : 0);
            i12 = 1536;
            str = str2;
            i13 = i22;
        }
        return new C9700z4(str, i18, i11, i10, iM46025f, i12, i13, null);
    }

    /* JADX INFO: renamed from: d */
    public static int m46023d(byte[] bArr) {
        if (bArr.length < 6) {
            return -1;
        }
        if (((bArr[5] & 248) >> 3) <= 10) {
            byte b10 = bArr[4];
            return m46025f((b10 & CommandCode.COMMAND_REQ_UPDATE) >> 6, b10 & 63);
        }
        int i10 = bArr[2] & 7;
        int i11 = ((bArr[3] & 255) | (i10 << 8)) + 1;
        return i11 + i11;
    }

    /* JADX INFO: renamed from: e */
    public static int m46024e(ByteBuffer byteBuffer) {
        if (((byteBuffer.get(byteBuffer.position() + 5) & 248) >> 3) > 10) {
            return f42575a[((byteBuffer.get(byteBuffer.position() + 4) & CommandCode.COMMAND_REQ_UPDATE) >> 6) != 3 ? (byteBuffer.get(byteBuffer.position() + 4) & 48) >> 4 : 3] * 256;
        }
        return 1536;
    }

    /* JADX INFO: renamed from: f */
    public static int m46025f(int i10, int i11) {
        int i12;
        if (i10 < 0 || i10 >= 3 || i11 < 0 || (i12 = i11 >> 1) >= 19) {
            return -1;
        }
        int i13 = f42576b[i10];
        if (i13 == 44100) {
            int i14 = f42580f[i12] + (i11 & 1);
            return i14 + i14;
        }
        int i15 = f42579e[i12];
        return i13 == 32000 ? i15 * 6 : i15 * 4;
    }
}
