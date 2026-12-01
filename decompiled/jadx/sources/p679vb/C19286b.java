package p679vb;

import com.baidu.navisdk.comapi.mapcontrol.BNMapObserver;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.p259uc.crashsdk.export.LogType;
import com.qix.library.command.CommandCode;
import com.umeng.commonsdk.statistics.UMErrorCode;
import java.nio.ByteBuffer;
import p456ld.C15679a0;
import p456ld.C15681b0;
import p456ld.C15703m0;
import p640tb.C18822o1;

/* JADX INFO: renamed from: vb.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C19286b {

    /* JADX INFO: renamed from: a */
    public static final int[] f97429a = {1, 2, 3, 6};

    /* JADX INFO: renamed from: b */
    public static final int[] f97430b = {48000, 44100, LogType.UNEXP_KNOWN_REASON};

    /* JADX INFO: renamed from: c */
    public static final int[] f97431c = {24000, 22050, 16000};

    /* JADX INFO: renamed from: d */
    public static final int[] f97432d = {2, 1, 2, 3, 3, 4, 4, 5};

    /* JADX INFO: renamed from: e */
    public static final int[] f97433e = {32, 40, 48, 56, 64, 80, 96, 112, 128, 160, 192, 224, 256, 320, 384, 448, 512, 576, ScreenUtil.SCREEN_SIZE_Y_LARGE};

    /* JADX INFO: renamed from: f */
    public static final int[] f97434f = {69, 87, 104, UMErrorCode.E_UM_BE_EMPTY_URL_PATH, 139, 174, 208, 243, BNMapObserver.EventMapView.EVENT_CLICKED_ROUTE_SPEC_LAYER, 348, 417, 487, 557, 696, 835, 975, 1114, 1253, 1393};

    /* JADX INFO: renamed from: vb.b$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final String f97435a;

        /* JADX INFO: renamed from: b */
        public final int f97436b;

        /* JADX INFO: renamed from: c */
        public final int f97437c;

        /* JADX INFO: renamed from: d */
        public final int f97438d;

        /* JADX INFO: renamed from: e */
        public final int f97439e;

        /* JADX INFO: renamed from: f */
        public final int f97440f;

        public b(String str, int i10, int i11, int i12, int i13, int i14) {
            this.f97435a = str;
            this.f97436b = i10;
            this.f97438d = i11;
            this.f97437c = i12;
            this.f97439e = i13;
            this.f97440f = i14;
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m93158a(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit() - 10;
        for (int i10 = iPosition; i10 <= iLimit; i10++) {
            if ((C15703m0.m80585F(byteBuffer, i10 + 4) & (-2)) == -126718022) {
                return i10 - iPosition;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: b */
    public static int m93159b(int i10, int i11) {
        int i12 = i11 / 2;
        if (i10 < 0) {
            return -1;
        }
        int[] iArr = f97430b;
        if (i10 >= iArr.length || i11 < 0) {
            return -1;
        }
        int[] iArr2 = f97434f;
        if (i12 >= iArr2.length) {
            return -1;
        }
        int i13 = iArr[i10];
        if (i13 == 44100) {
            return (iArr2[i12] + (i11 % 2)) * 2;
        }
        int i14 = f97433e[i12];
        return i13 == 32000 ? i14 * 6 : i14 * 4;
    }

    /* JADX INFO: renamed from: c */
    public static C18822o1 m93160c(C15681b0 c15681b0, String str, String str2, DrmInitData drmInitData) {
        int i10 = f97430b[(c15681b0.m80422D() & 192) >> 6];
        int iM80422D = c15681b0.m80422D();
        int i11 = f97432d[(iM80422D & 56) >> 3];
        if ((iM80422D & 4) != 0) {
            i11++;
        }
        return new C18822o1.b().m91462S(str).m91474e0("audio/ac3").m91451H(i11).m91475f0(i10).m91456M(drmInitData).m91465V(str2).m91448E();
    }

    /* JADX INFO: renamed from: d */
    public static int m93161d(ByteBuffer byteBuffer) {
        if (((byteBuffer.get(byteBuffer.position() + 5) & 248) >> 3) > 10) {
            return f97429a[((byteBuffer.get(byteBuffer.position() + 4) & CommandCode.COMMAND_REQ_UPDATE) >> 6) != 3 ? (byteBuffer.get(byteBuffer.position() + 4) & 48) >> 4 : 3] * 256;
        }
        return 1536;
    }

    /* JADX INFO: renamed from: e */
    public static b m93162e(C15679a0 c15679a0) {
        int iM93159b;
        int i10;
        int i11;
        int i12;
        String str;
        int iM80405h;
        int i13;
        int i14;
        int i15;
        int i16;
        int iM80402e = c15679a0.m80402e();
        c15679a0.m80415r(40);
        boolean z10 = c15679a0.m80405h(5) > 10;
        c15679a0.m80413p(iM80402e);
        int i17 = -1;
        if (z10) {
            c15679a0.m80415r(16);
            int iM80405h2 = c15679a0.m80405h(2);
            if (iM80405h2 == 0) {
                i17 = 0;
            } else if (iM80405h2 == 1) {
                i17 = 1;
            } else if (iM80405h2 == 2) {
                i17 = 2;
            }
            c15679a0.m80415r(3);
            iM93159b = (c15679a0.m80405h(11) + 1) * 2;
            int iM80405h3 = c15679a0.m80405h(2);
            if (iM80405h3 == 3) {
                i10 = f97431c[c15679a0.m80405h(2)];
                i13 = 6;
                iM80405h = 3;
            } else {
                iM80405h = c15679a0.m80405h(2);
                i13 = f97429a[iM80405h];
                i10 = f97430b[iM80405h3];
            }
            i12 = i13 * 256;
            int iM80405h4 = c15679a0.m80405h(3);
            boolean zM80404g = c15679a0.m80404g();
            i11 = f97432d[iM80405h4] + (zM80404g ? 1 : 0);
            c15679a0.m80415r(10);
            if (c15679a0.m80404g()) {
                c15679a0.m80415r(8);
            }
            if (iM80405h4 == 0) {
                c15679a0.m80415r(5);
                if (c15679a0.m80404g()) {
                    c15679a0.m80415r(8);
                }
            }
            if (i17 == 1 && c15679a0.m80404g()) {
                c15679a0.m80415r(16);
            }
            if (c15679a0.m80404g()) {
                if (iM80405h4 > 2) {
                    c15679a0.m80415r(2);
                }
                if ((iM80405h4 & 1) == 0 || iM80405h4 <= 2) {
                    i15 = 6;
                } else {
                    i15 = 6;
                    c15679a0.m80415r(6);
                }
                if ((iM80405h4 & 4) != 0) {
                    c15679a0.m80415r(i15);
                }
                if (zM80404g && c15679a0.m80404g()) {
                    c15679a0.m80415r(5);
                }
                if (i17 == 0) {
                    if (c15679a0.m80404g()) {
                        i16 = 6;
                        c15679a0.m80415r(6);
                    } else {
                        i16 = 6;
                    }
                    if (iM80405h4 == 0 && c15679a0.m80404g()) {
                        c15679a0.m80415r(i16);
                    }
                    if (c15679a0.m80404g()) {
                        c15679a0.m80415r(i16);
                    }
                    int iM80405h5 = c15679a0.m80405h(2);
                    if (iM80405h5 == 1) {
                        c15679a0.m80415r(5);
                    } else if (iM80405h5 == 2) {
                        c15679a0.m80415r(12);
                    } else if (iM80405h5 == 3) {
                        int iM80405h6 = c15679a0.m80405h(5);
                        if (c15679a0.m80404g()) {
                            c15679a0.m80415r(5);
                            if (c15679a0.m80404g()) {
                                c15679a0.m80415r(4);
                            }
                            if (c15679a0.m80404g()) {
                                c15679a0.m80415r(4);
                            }
                            if (c15679a0.m80404g()) {
                                c15679a0.m80415r(4);
                            }
                            if (c15679a0.m80404g()) {
                                c15679a0.m80415r(4);
                            }
                            if (c15679a0.m80404g()) {
                                c15679a0.m80415r(4);
                            }
                            if (c15679a0.m80404g()) {
                                c15679a0.m80415r(4);
                            }
                            if (c15679a0.m80404g()) {
                                c15679a0.m80415r(4);
                            }
                            if (c15679a0.m80404g()) {
                                if (c15679a0.m80404g()) {
                                    c15679a0.m80415r(4);
                                }
                                if (c15679a0.m80404g()) {
                                    c15679a0.m80415r(4);
                                }
                            }
                        }
                        if (c15679a0.m80404g()) {
                            c15679a0.m80415r(5);
                            if (c15679a0.m80404g()) {
                                c15679a0.m80415r(7);
                                if (c15679a0.m80404g()) {
                                    c15679a0.m80415r(8);
                                }
                            }
                        }
                        c15679a0.m80415r((iM80405h6 + 2) * 8);
                        c15679a0.m80400c();
                    }
                    if (iM80405h4 < 2) {
                        if (c15679a0.m80404g()) {
                            c15679a0.m80415r(14);
                        }
                        if (iM80405h4 == 0 && c15679a0.m80404g()) {
                            c15679a0.m80415r(14);
                        }
                    }
                    if (c15679a0.m80404g()) {
                        if (iM80405h == 0) {
                            c15679a0.m80415r(5);
                        } else {
                            for (int i18 = 0; i18 < i13; i18++) {
                                if (c15679a0.m80404g()) {
                                    c15679a0.m80415r(5);
                                }
                            }
                        }
                    }
                }
            }
            if (c15679a0.m80404g()) {
                c15679a0.m80415r(5);
                if (iM80405h4 == 2) {
                    c15679a0.m80415r(4);
                }
                if (iM80405h4 >= 6) {
                    c15679a0.m80415r(2);
                }
                if (c15679a0.m80404g()) {
                    c15679a0.m80415r(8);
                }
                if (iM80405h4 == 0 && c15679a0.m80404g()) {
                    c15679a0.m80415r(8);
                }
                if (iM80405h3 < 3) {
                    c15679a0.m80414q();
                }
            }
            if (i17 == 0 && iM80405h != 3) {
                c15679a0.m80414q();
            }
            if (i17 == 2 && (iM80405h == 3 || c15679a0.m80404g())) {
                i14 = 6;
                c15679a0.m80415r(6);
            } else {
                i14 = 6;
            }
            str = (c15679a0.m80404g() && c15679a0.m80405h(i14) == 1 && c15679a0.m80405h(8) == 1) ? "audio/eac3-joc" : "audio/eac3";
        } else {
            c15679a0.m80415r(32);
            int iM80405h7 = c15679a0.m80405h(2);
            String str2 = iM80405h7 == 3 ? null : "audio/ac3";
            iM93159b = m93159b(iM80405h7, c15679a0.m80405h(6));
            c15679a0.m80415r(8);
            int iM80405h8 = c15679a0.m80405h(3);
            if ((iM80405h8 & 1) != 0 && iM80405h8 != 1) {
                c15679a0.m80415r(2);
            }
            if ((iM80405h8 & 4) != 0) {
                c15679a0.m80415r(2);
            }
            if (iM80405h8 == 2) {
                c15679a0.m80415r(2);
            }
            int[] iArr = f97430b;
            i10 = iM80405h7 < iArr.length ? iArr[iM80405h7] : -1;
            i11 = f97432d[iM80405h8] + (c15679a0.m80404g() ? 1 : 0);
            i12 = 1536;
            str = str2;
        }
        return new b(str, i17, i11, i10, iM93159b, i12);
    }

    /* JADX INFO: renamed from: f */
    public static int m93163f(byte[] bArr) {
        if (bArr.length < 6) {
            return -1;
        }
        if (((bArr[5] & 248) >> 3) > 10) {
            return (((bArr[3] & 255) | ((bArr[2] & 7) << 8)) + 1) * 2;
        }
        byte b10 = bArr[4];
        return m93159b((b10 & CommandCode.COMMAND_REQ_UPDATE) >> 6, b10 & 63);
    }

    /* JADX INFO: renamed from: g */
    public static C18822o1 m93164g(C15681b0 c15681b0, String str, String str2, DrmInitData drmInitData) {
        c15681b0.m80435Q(2);
        int i10 = f97430b[(c15681b0.m80422D() & 192) >> 6];
        int iM80422D = c15681b0.m80422D();
        int i11 = f97432d[(iM80422D & 14) >> 1];
        if ((iM80422D & 1) != 0) {
            i11++;
        }
        if (((c15681b0.m80422D() & 30) >> 1) > 0 && (2 & c15681b0.m80422D()) != 0) {
            i11 += 2;
        }
        return new C18822o1.b().m91462S(str).m91474e0((c15681b0.m80436a() <= 0 || (c15681b0.m80422D() & 1) == 0) ? "audio/eac3" : "audio/eac3-joc").m91451H(i11).m91475f0(i10).m91456M(drmInitData).m91465V(str2).m91448E();
    }

    /* JADX INFO: renamed from: h */
    public static int m93165h(ByteBuffer byteBuffer, int i10) {
        return 40 << ((byteBuffer.get((byteBuffer.position() + i10) + ((byteBuffer.get((byteBuffer.position() + i10) + 7) & 255) == 187 ? 9 : 8)) >> 4) & 7);
    }

    /* JADX INFO: renamed from: i */
    public static int m93166i(byte[] bArr) {
        if (bArr[4] == -8 && bArr[5] == 114 && bArr[6] == 111) {
            byte b10 = bArr[7];
            if ((b10 & 254) == 186) {
                return 40 << ((bArr[(b10 & 255) == 187 ? '\t' : '\b'] >> 4) & 7);
            }
        }
        return 0;
    }
}
