package p472m3;

import androidx.media3.common.C1072a;
import androidx.media3.common.DrmInitData;
import com.baidu.navisdk.comapi.mapcontrol.BNMapObserver;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.p259uc.crashsdk.export.LogType;
import com.qix.library.command.CommandCode;
import com.umeng.commonsdk.statistics.UMErrorCode;
import java.nio.ByteBuffer;
import p631t2.C18613h0;
import p631t2.C18615i0;
import p631t2.C18643w0;

/* JADX INFO: renamed from: m3.b */
/* JADX INFO: loaded from: classes.dex */
public final class C15861b {

    /* JADX INFO: renamed from: a */
    public static final int[] f84142a = {1, 2, 3, 6};

    /* JADX INFO: renamed from: b */
    public static final int[] f84143b = {48000, 44100, LogType.UNEXP_KNOWN_REASON};

    /* JADX INFO: renamed from: c */
    public static final int[] f84144c = {24000, 22050, 16000};

    /* JADX INFO: renamed from: d */
    public static final int[] f84145d = {2, 1, 2, 3, 3, 4, 4, 5};

    /* JADX INFO: renamed from: e */
    public static final int[] f84146e = {32, 40, 48, 56, 64, 80, 96, 112, 128, 160, 192, 224, 256, 320, 384, 448, 512, 576, ScreenUtil.SCREEN_SIZE_Y_LARGE};

    /* JADX INFO: renamed from: f */
    public static final int[] f84147f = {69, 87, 104, UMErrorCode.E_UM_BE_EMPTY_URL_PATH, 139, 174, 208, 243, BNMapObserver.EventMapView.EVENT_CLICKED_ROUTE_SPEC_LAYER, 348, 417, 487, 557, 696, 835, 975, 1114, 1253, 1393};

    /* JADX INFO: renamed from: m3.b$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final String f84148a;

        /* JADX INFO: renamed from: b */
        public final int f84149b;

        /* JADX INFO: renamed from: c */
        public final int f84150c;

        /* JADX INFO: renamed from: d */
        public final int f84151d;

        /* JADX INFO: renamed from: e */
        public final int f84152e;

        /* JADX INFO: renamed from: f */
        public final int f84153f;

        /* JADX INFO: renamed from: g */
        public final int f84154g;

        public b(String str, int i10, int i11, int i12, int i13, int i14, int i15) {
            this.f84148a = str;
            this.f84149b = i10;
            this.f84151d = i11;
            this.f84150c = i12;
            this.f84152e = i13;
            this.f84153f = i14;
            this.f84154g = i15;
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m81106a(int i10, int i11, int i12) {
        return (i10 * i11) / (i12 * 32);
    }

    /* JADX INFO: renamed from: b */
    public static int m81107b(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit() - 10;
        for (int i10 = iPosition; i10 <= iLimit; i10++) {
            if ((C18643w0.m90376N(byteBuffer, i10 + 4) & (-2)) == -126718022) {
                return i10 - iPosition;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: c */
    public static int m81108c(int i10, int i11) {
        int i12 = i11 / 2;
        if (i10 < 0) {
            return -1;
        }
        int[] iArr = f84143b;
        if (i10 >= iArr.length || i11 < 0) {
            return -1;
        }
        int[] iArr2 = f84147f;
        if (i12 >= iArr2.length) {
            return -1;
        }
        int i13 = iArr[i10];
        if (i13 == 44100) {
            return (iArr2[i12] + (i11 % 2)) * 2;
        }
        int i14 = f84146e[i12];
        return i13 == 32000 ? i14 * 6 : i14 * 4;
    }

    /* JADX INFO: renamed from: d */
    public static C1072a m81109d(C18615i0 c18615i0, String str, String str2, DrmInitData drmInitData) {
        C18613h0 c18613h0 = new C18613h0();
        c18613h0.m90070m(c18615i0);
        int i10 = f84143b[c18613h0.m90065h(2)];
        c18613h0.m90075r(8);
        int i11 = f84145d[c18613h0.m90065h(3)];
        if (c18613h0.m90065h(1) != 0) {
            i11++;
        }
        int i12 = f84146e[c18613h0.m90065h(5)] * 1000;
        c18613h0.m90060c();
        c18615i0.m90112a0(c18613h0.m90061d());
        return new C1072a.b().m5474j0(str).m5489y0("audio/ac3").m5458T(i11).m5490z0(i10).m5467c0(drmInitData).m5478n0(str2).m5457S(i12).m5484t0(i12).m5454P();
    }

    /* JADX INFO: renamed from: e */
    public static int m81110e(ByteBuffer byteBuffer) {
        if (((byteBuffer.get(byteBuffer.position() + 5) & 248) >> 3) > 10) {
            return f84142a[((byteBuffer.get(byteBuffer.position() + 4) & CommandCode.COMMAND_REQ_UPDATE) >> 6) != 3 ? (byteBuffer.get(byteBuffer.position() + 4) & 48) >> 4 : 3] * 256;
        }
        return 1536;
    }

    /* JADX INFO: renamed from: f */
    public static b m81111f(C18613h0 c18613h0) {
        int iM81108c;
        int i10;
        int i11;
        int i12;
        String str;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int iM90062e = c18613h0.m90062e();
        c18613h0.m90075r(40);
        boolean z10 = c18613h0.m90065h(5) > 10;
        c18613h0.m90073p(iM90062e);
        int i19 = -1;
        if (z10) {
            c18613h0.m90075r(16);
            int iM90065h = c18613h0.m90065h(2);
            if (iM90065h == 0) {
                i19 = 0;
            } else if (iM90065h == 1) {
                i19 = 1;
            } else if (iM90065h == 2) {
                i19 = 2;
            }
            c18613h0.m90075r(3);
            iM81108c = (c18613h0.m90065h(11) + 1) * 2;
            int iM90065h2 = c18613h0.m90065h(2);
            if (iM90065h2 == 3) {
                i10 = f84144c[c18613h0.m90065h(2)];
                i14 = 3;
                i15 = 6;
            } else {
                int iM90065h3 = c18613h0.m90065h(2);
                int i20 = f84142a[iM90065h3];
                i14 = iM90065h3;
                i10 = f84143b[iM90065h2];
                i15 = i20;
            }
            i12 = i15 * 256;
            int iM81106a = m81106a(iM81108c, i10, i15);
            int iM90065h4 = c18613h0.m90065h(3);
            boolean zM90064g = c18613h0.m90064g();
            i11 = f84145d[iM90065h4] + (zM90064g ? 1 : 0);
            c18613h0.m90075r(10);
            if (c18613h0.m90064g()) {
                c18613h0.m90075r(8);
            }
            if (iM90065h4 == 0) {
                c18613h0.m90075r(5);
                if (c18613h0.m90064g()) {
                    c18613h0.m90075r(8);
                }
            }
            if (i19 == 1 && c18613h0.m90064g()) {
                c18613h0.m90075r(16);
            }
            if (c18613h0.m90064g()) {
                if (iM90065h4 > 2) {
                    c18613h0.m90075r(2);
                }
                if ((iM90065h4 & 1) == 0 || iM90065h4 <= 2) {
                    i17 = 6;
                } else {
                    i17 = 6;
                    c18613h0.m90075r(6);
                }
                if ((iM90065h4 & 4) != 0) {
                    c18613h0.m90075r(i17);
                }
                if (zM90064g && c18613h0.m90064g()) {
                    c18613h0.m90075r(5);
                }
                if (i19 == 0) {
                    if (c18613h0.m90064g()) {
                        i18 = 6;
                        c18613h0.m90075r(6);
                    } else {
                        i18 = 6;
                    }
                    if (iM90065h4 == 0 && c18613h0.m90064g()) {
                        c18613h0.m90075r(i18);
                    }
                    if (c18613h0.m90064g()) {
                        c18613h0.m90075r(i18);
                    }
                    int iM90065h5 = c18613h0.m90065h(2);
                    if (iM90065h5 == 1) {
                        c18613h0.m90075r(5);
                    } else if (iM90065h5 == 2) {
                        c18613h0.m90075r(12);
                    } else if (iM90065h5 == 3) {
                        int iM90065h6 = c18613h0.m90065h(5);
                        if (c18613h0.m90064g()) {
                            c18613h0.m90075r(5);
                            if (c18613h0.m90064g()) {
                                c18613h0.m90075r(4);
                            }
                            if (c18613h0.m90064g()) {
                                c18613h0.m90075r(4);
                            }
                            if (c18613h0.m90064g()) {
                                c18613h0.m90075r(4);
                            }
                            if (c18613h0.m90064g()) {
                                c18613h0.m90075r(4);
                            }
                            if (c18613h0.m90064g()) {
                                c18613h0.m90075r(4);
                            }
                            if (c18613h0.m90064g()) {
                                c18613h0.m90075r(4);
                            }
                            if (c18613h0.m90064g()) {
                                c18613h0.m90075r(4);
                            }
                            if (c18613h0.m90064g()) {
                                if (c18613h0.m90064g()) {
                                    c18613h0.m90075r(4);
                                }
                                if (c18613h0.m90064g()) {
                                    c18613h0.m90075r(4);
                                }
                            }
                        }
                        if (c18613h0.m90064g()) {
                            c18613h0.m90075r(5);
                            if (c18613h0.m90064g()) {
                                c18613h0.m90075r(7);
                                if (c18613h0.m90064g()) {
                                    c18613h0.m90075r(8);
                                }
                            }
                        }
                        c18613h0.m90075r((iM90065h6 + 2) * 8);
                        c18613h0.m90060c();
                    }
                    if (iM90065h4 < 2) {
                        if (c18613h0.m90064g()) {
                            c18613h0.m90075r(14);
                        }
                        if (iM90065h4 == 0 && c18613h0.m90064g()) {
                            c18613h0.m90075r(14);
                        }
                    }
                    if (c18613h0.m90064g()) {
                        if (i14 == 0) {
                            c18613h0.m90075r(5);
                        } else {
                            for (int i21 = 0; i21 < i15; i21++) {
                                if (c18613h0.m90064g()) {
                                    c18613h0.m90075r(5);
                                }
                            }
                        }
                    }
                }
            }
            if (c18613h0.m90064g()) {
                c18613h0.m90075r(5);
                if (iM90065h4 == 2) {
                    c18613h0.m90075r(4);
                }
                if (iM90065h4 >= 6) {
                    c18613h0.m90075r(2);
                }
                if (c18613h0.m90064g()) {
                    c18613h0.m90075r(8);
                }
                if (iM90065h4 == 0 && c18613h0.m90064g()) {
                    c18613h0.m90075r(8);
                }
                if (iM90065h2 < 3) {
                    c18613h0.m90074q();
                }
            }
            if (i19 == 0 && i14 != 3) {
                c18613h0.m90074q();
            }
            if (i19 == 2 && (i14 == 3 || c18613h0.m90064g())) {
                i16 = 6;
                c18613h0.m90075r(6);
            } else {
                i16 = 6;
            }
            str = (c18613h0.m90064g() && c18613h0.m90065h(i16) == 1 && c18613h0.m90065h(8) == 1) ? "audio/eac3-joc" : "audio/eac3";
            i13 = iM81106a;
        } else {
            c18613h0.m90075r(32);
            int iM90065h7 = c18613h0.m90065h(2);
            String str2 = iM90065h7 == 3 ? null : "audio/ac3";
            int iM90065h8 = c18613h0.m90065h(6);
            int i22 = f84146e[iM90065h8 / 2] * 1000;
            iM81108c = m81108c(iM90065h7, iM90065h8);
            c18613h0.m90075r(8);
            int iM90065h9 = c18613h0.m90065h(3);
            if ((iM90065h9 & 1) != 0 && iM90065h9 != 1) {
                c18613h0.m90075r(2);
            }
            if ((iM90065h9 & 4) != 0) {
                c18613h0.m90075r(2);
            }
            if (iM90065h9 == 2) {
                c18613h0.m90075r(2);
            }
            int[] iArr = f84143b;
            i10 = iM90065h7 < iArr.length ? iArr[iM90065h7] : -1;
            i11 = f84145d[iM90065h9] + (c18613h0.m90064g() ? 1 : 0);
            i12 = 1536;
            str = str2;
            i13 = i22;
        }
        return new b(str, i19, i11, i10, iM81108c, i12, i13);
    }

    /* JADX INFO: renamed from: g */
    public static int m81112g(byte[] bArr) {
        if (bArr.length < 6) {
            return -1;
        }
        if (((bArr[5] & 248) >> 3) > 10) {
            return (((bArr[3] & 255) | ((bArr[2] & 7) << 8)) + 1) * 2;
        }
        byte b10 = bArr[4];
        return m81108c((b10 & CommandCode.COMMAND_REQ_UPDATE) >> 6, b10 & 63);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0062  */
    /* JADX INFO: renamed from: h */
    public static C1072a m81113h(C18615i0 c18615i0, String str, String str2, DrmInitData drmInitData) {
        String str3;
        C18613h0 c18613h0 = new C18613h0();
        c18613h0.m90070m(c18615i0);
        int iM90065h = c18613h0.m90065h(13) * 1000;
        c18613h0.m90075r(3);
        int i10 = f84143b[c18613h0.m90065h(2)];
        c18613h0.m90075r(10);
        int i11 = f84145d[c18613h0.m90065h(3)];
        if (c18613h0.m90065h(1) != 0) {
            i11++;
        }
        c18613h0.m90075r(3);
        int iM90065h2 = c18613h0.m90065h(4);
        c18613h0.m90075r(1);
        if (iM90065h2 > 0) {
            c18613h0.m90075r(6);
            if (c18613h0.m90065h(1) != 0) {
                i11 += 2;
            }
            c18613h0.m90075r(1);
        }
        if (c18613h0.m90059b() > 7) {
            c18613h0.m90075r(7);
            if (c18613h0.m90065h(1) != 0) {
                str3 = "audio/eac3-joc";
            } else {
                str3 = "audio/eac3";
            }
        } else {
            str3 = "audio/eac3";
        }
        c18613h0.m90060c();
        c18615i0.m90112a0(c18613h0.m90061d());
        return new C1072a.b().m5474j0(str).m5489y0(str3).m5458T(i11).m5490z0(i10).m5467c0(drmInitData).m5478n0(str2).m5484t0(iM90065h).m5454P();
    }

    /* JADX INFO: renamed from: i */
    public static int m81114i(ByteBuffer byteBuffer, int i10) {
        return 40 << ((byteBuffer.get((byteBuffer.position() + i10) + ((byteBuffer.get((byteBuffer.position() + i10) + 7) & 255) == 187 ? 9 : 8)) >> 4) & 7);
    }

    /* JADX INFO: renamed from: j */
    public static int m81115j(byte[] bArr) {
        if (bArr[4] == -8 && bArr[5] == 114 && bArr[6] == 111) {
            byte b10 = bArr[7];
            if ((b10 & 254) == 186) {
                return 40 << ((bArr[(b10 & 255) == 187 ? '\t' : '\b'] >> 4) & 7);
            }
        }
        return 0;
    }
}
