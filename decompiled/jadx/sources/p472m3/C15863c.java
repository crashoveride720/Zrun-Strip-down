package p472m3;

import androidx.media3.common.C1072a;
import androidx.media3.common.DrmInitData;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.p055ar.auth.FeatureCodes;
import com.baidu.platform.comapi.UIMsg;
import com.qix.library.command.CommandCode;
import java.nio.ByteBuffer;
import p567q2.C17555d0;
import p631t2.C18613h0;
import p631t2.C18615i0;
import p631t2.C18642w;
import p631t2.C18643w0;

/* JADX INFO: renamed from: m3.c */
/* JADX INFO: loaded from: classes.dex */
public final class C15863c {

    /* JADX INFO: renamed from: a */
    public static final int[] f84158a = {2002, 2000, ScreenUtil.DEFAULT_HEIGHT, 1601, FeatureCodes.ADVANCE_BEAUTY, 1001, 1000, 960, 800, 800, 480, UIMsg.MsgDefine.RENDER_STATE_FIRST_TILE, UIMsg.MsgDefine.RENDER_STATE_FIRST_TILE, 2048};

    /* JADX INFO: renamed from: m3.c$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public boolean f84159a;

        /* JADX INFO: renamed from: b */
        public int f84160b;

        /* JADX INFO: renamed from: c */
        public int f84161c;

        /* JADX INFO: renamed from: d */
        public boolean f84162d;

        /* JADX INFO: renamed from: e */
        public int f84163e;

        /* JADX INFO: renamed from: f */
        public int f84164f;

        /* JADX INFO: renamed from: g */
        public int f84165g;

        public b() {
            this.f84159a = true;
            this.f84160b = -1;
            this.f84161c = -1;
            this.f84162d = true;
            this.f84163e = 2;
            this.f84164f = 1;
            this.f84165g = 0;
        }
    }

    /* JADX INFO: renamed from: m3.c$c */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public final int f84166a;

        /* JADX INFO: renamed from: b */
        public final int f84167b;

        /* JADX INFO: renamed from: c */
        public final int f84168c;

        /* JADX INFO: renamed from: d */
        public final int f84169d;

        /* JADX INFO: renamed from: e */
        public final int f84170e;

        public c(int i10, int i11, int i12, int i13, int i14) {
            this.f84166a = i10;
            this.f84168c = i11;
            this.f84167b = i12;
            this.f84169d = i13;
            this.f84170e = i14;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m81119a(int i10, int i11, int i12) {
        return C18643w0.m90358E("ac-4.%02d.%02d.%02d", Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12));
    }

    /* JADX INFO: renamed from: b */
    public static void m81120b(int i10, C18615i0 c18615i0) {
        c18615i0.m90107W(7);
        byte[] bArrM90119f = c18615i0.m90119f();
        bArrM90119f[0] = CommandCode.COMMAND_TEST_GET_FLASH_RECORD2;
        bArrM90119f[1] = CommandCode.COMMAND_SET_NOTIFY;
        bArrM90119f[2] = -1;
        bArrM90119f[3] = -1;
        bArrM90119f[4] = (byte) ((i10 >> 16) & 255);
        bArrM90119f[5] = (byte) ((i10 >> 8) & 255);
        bArrM90119f[6] = (byte) (i10 & 255);
    }

    /* JADX INFO: renamed from: c */
    public static int m81121c(int i10, boolean z10, int i11) {
        int iM81122d = m81122d(i10);
        if (i10 != 11 && i10 != 12 && i10 != 13 && i10 != 14) {
            return iM81122d;
        }
        if (!z10) {
            iM81122d -= 2;
        }
        if (i11 != 0) {
            return i11 != 1 ? iM81122d : iM81122d - 2;
        }
        return iM81122d - 4;
    }

    /* JADX INFO: renamed from: d */
    public static int m81122d(int i10) {
        switch (i10) {
            case 0:
                return 1;
            case 1:
                return 2;
            case 2:
                return 3;
            case 3:
                return 5;
            case 4:
                return 6;
            case 5:
            case 7:
            case 9:
                return 7;
            case 6:
            case 8:
            case 10:
                return 8;
            case 11:
                return 11;
            case 12:
                return 12;
            case 13:
                return 13;
            case 14:
                return 14;
            case 15:
                return 24;
            default:
                return -1;
        }
    }

    /* JADX WARN: Code duplicated, block: B:64:0x011b  */
    /* JADX WARN: Code duplicated, block: B:73:0x013c  */
    /* JADX INFO: renamed from: e */
    public static C1072a m81123e(C18615i0 c18615i0, String str, String str2, DrmInitData drmInitData) throws C17555d0 {
        int i10;
        int i11;
        int iM81121c;
        boolean zM90064g;
        int iM90065h;
        int iM90065h2;
        int iM90065h3;
        int i12;
        boolean z10;
        boolean zM90064g2;
        int i13;
        int iM90065h4;
        C18613h0 c18613h0 = new C18613h0();
        c18613h0.m90070m(c18615i0);
        int iM90059b = c18613h0.m90059b();
        int iM90065h5 = c18613h0.m90065h(3);
        if (iM90065h5 > 1) {
            throw C17555d0.m85646c("Unsupported AC-4 DSI version: " + iM90065h5);
        }
        int iM90065h6 = c18613h0.m90065h(7);
        int i14 = c18613h0.m90064g() ? 48000 : 44100;
        c18613h0.m90075r(4);
        int iM90065h7 = c18613h0.m90065h(9);
        if (iM90065h6 > 1) {
            if (iM90065h5 == 0) {
                throw C17555d0.m85646c("Invalid AC-4 DSI version: " + iM90065h5);
            }
            if (c18613h0.m90064g()) {
                c18613h0.m90075r(16);
                if (c18613h0.m90064g()) {
                    c18613h0.m90075r(128);
                }
            }
        }
        if (iM90065h5 == 1) {
            if (!m81130l(c18613h0)) {
                throw C17555d0.m85646c("Invalid AC-4 DSI bitrate.");
            }
            c18613h0.m90060c();
        }
        b bVar = new b();
        int i15 = 0;
        while (true) {
            if (i15 < iM90065h7) {
                if (iM90065h5 == 0) {
                    zM90064g = c18613h0.m90064g();
                    iM90065h = c18613h0.m90065h(5);
                    iM90065h2 = c18613h0.m90065h(5);
                    iM90065h3 = 0;
                    i12 = 0;
                    z10 = false;
                } else {
                    int iM90065h8 = c18613h0.m90065h(8);
                    iM90065h3 = c18613h0.m90065h(8);
                    if (iM90065h3 == 255) {
                        iM90065h3 += c18613h0.m90065h(16);
                    }
                    if (iM90065h8 > 2) {
                        c18613h0.m90075r(iM90065h3 * 8);
                        i15++;
                    } else {
                        int iM90059b2 = (iM90059b - c18613h0.m90059b()) / 8;
                        int iM90065h9 = c18613h0.m90065h(5);
                        iM90065h2 = iM90065h8;
                        iM90065h = iM90065h9;
                        z10 = iM90065h9 == 31;
                        i12 = iM90059b2;
                        zM90064g = false;
                    }
                }
                bVar.f84164f = iM90065h2;
                if (zM90064g || z10 || iM90065h != 6) {
                    bVar.f84165g = c18613h0.m90065h(3);
                    if (c18613h0.m90064g()) {
                        c18613h0.m90075r(5);
                    }
                    c18613h0.m90075r(2);
                    int i16 = 1;
                    if (iM90065h5 == 1 && (iM90065h2 == 1 || iM90065h2 == 2)) {
                        c18613h0.m90075r(2);
                    }
                    c18613h0.m90075r(5);
                    c18613h0.m90075r(10);
                    if (iM90065h5 == 1) {
                        if (iM90065h2 > 0) {
                            bVar.f84159a = c18613h0.m90064g();
                        }
                        if (bVar.f84159a) {
                            if (iM90065h2 != 1) {
                                i13 = 2;
                                if (iM90065h2 == 2) {
                                    iM90065h4 = c18613h0.m90065h(5);
                                    if (iM90065h4 >= 0 && iM90065h4 <= 15) {
                                        bVar.f84160b = iM90065h4;
                                    }
                                    if (iM90065h4 >= 11 || iM90065h4 > 14) {
                                        i13 = 2;
                                    } else {
                                        bVar.f84162d = c18613h0.m90064g();
                                        i13 = 2;
                                        bVar.f84163e = c18613h0.m90065h(2);
                                    }
                                }
                            } else {
                                iM90065h4 = c18613h0.m90065h(5);
                                if (iM90065h4 >= 0) {
                                    bVar.f84160b = iM90065h4;
                                }
                                if (iM90065h4 >= 11) {
                                    i13 = 2;
                                } else {
                                    i13 = 2;
                                }
                            }
                            c18613h0.m90075r(24);
                            i16 = 1;
                        } else {
                            i13 = 2;
                        }
                        if (iM90065h2 == i16 || iM90065h2 == i13) {
                            if (c18613h0.m90064g() && c18613h0.m90064g()) {
                                c18613h0.m90075r(i13);
                            }
                            if (c18613h0.m90064g()) {
                                c18613h0.m90074q();
                                int i17 = 8;
                                int iM90065h10 = c18613h0.m90065h(8);
                                int i18 = 0;
                                while (i18 < iM90065h10) {
                                    c18613h0.m90075r(i17);
                                    i18++;
                                    i17 = 8;
                                }
                            }
                        }
                    }
                    if (!zM90064g && !z10) {
                        c18613h0.m90074q();
                        if (iM90065h == 0 || iM90065h == 1 || iM90065h == 2) {
                            if (iM90065h2 == 0) {
                                for (int i19 = 0; i19 < 2; i19++) {
                                    m81127i(c18613h0, bVar);
                                }
                            } else {
                                for (int i20 = 0; i20 < 2; i20++) {
                                    m81128j(c18613h0, bVar);
                                }
                            }
                        } else if (iM90065h == 3 || iM90065h == 4) {
                            if (iM90065h2 == 0) {
                                for (int i21 = 0; i21 < 3; i21++) {
                                    m81127i(c18613h0, bVar);
                                }
                            } else {
                                for (int i22 = 0; i22 < 3; i22++) {
                                    m81128j(c18613h0, bVar);
                                }
                            }
                        } else if (iM90065h != 5) {
                            int iM90065h11 = c18613h0.m90065h(7);
                            for (int i23 = 0; i23 < iM90065h11; i23++) {
                                c18613h0.m90075r(8);
                            }
                        } else if (iM90065h2 == 0) {
                            m81127i(c18613h0, bVar);
                        } else {
                            int iM90065h12 = c18613h0.m90065h(3);
                            for (int i24 = 0; i24 < iM90065h12 + 2; i24++) {
                                m81128j(c18613h0, bVar);
                            }
                        }
                    } else if (iM90065h2 == 0) {
                        m81127i(c18613h0, bVar);
                    } else {
                        m81128j(c18613h0, bVar);
                    }
                    c18613h0.m90074q();
                    zM90064g2 = c18613h0.m90064g();
                } else {
                    zM90064g2 = true;
                }
                if (zM90064g2) {
                    int iM90065h13 = c18613h0.m90065h(7);
                    for (int i25 = 0; i25 < iM90065h13; i25++) {
                        c18613h0.m90075r(15);
                    }
                }
                if (iM90065h2 > 0) {
                    if (c18613h0.m90064g() && !m81130l(c18613h0)) {
                        throw C17555d0.m85646c("Can't parse bitrate DSI.");
                    }
                    if (c18613h0.m90064g()) {
                        c18613h0.m90060c();
                        c18613h0.m90076s(c18613h0.m90065h(16));
                        int iM90065h14 = c18613h0.m90065h(5);
                        for (int i26 = 0; i26 < iM90065h14; i26++) {
                            c18613h0.m90075r(3);
                            c18613h0.m90075r(8);
                        }
                    }
                }
                i10 = 8;
                c18613h0.m90060c();
                if (iM90065h5 == 1) {
                    int iM90059b3 = ((iM90059b - c18613h0.m90059b()) / 8) - i12;
                    if (iM90065h3 < iM90059b3) {
                        throw C17555d0.m85646c("pres_bytes is smaller than presentation bytes read.");
                    }
                    c18613h0.m90076s(iM90065h3 - iM90059b3);
                }
                if (bVar.f84159a && bVar.f84160b == -1) {
                    throw C17555d0.m85646c("Can't determine channel mode of presentation " + i15);
                }
            } else {
                i10 = 8;
            }
            if (bVar.f84159a) {
                iM81121c = m81121c(bVar.f84160b, bVar.f84162d, bVar.f84163e);
            } else {
                int i27 = bVar.f84161c;
                int i28 = bVar.f84165g;
                if (i27 > 0) {
                    int i29 = i27 + 1;
                    if (i28 == 4 && i29 == 17) {
                        i29 = 21;
                    }
                    iM81121c = i29;
                } else {
                    if (i28 == 0) {
                        i11 = 2;
                    } else if (i28 != 1) {
                        i11 = 2;
                        if (i28 == 2) {
                            iM81121c = i10;
                        } else if (i28 == 3) {
                            iM81121c = 10;
                        } else if (i28 != 4) {
                            C18642w.m90344i("Ac4Util", "AC-4 level " + bVar.f84165g + " has not been defined.");
                        } else {
                            iM81121c = 12;
                        }
                    } else {
                        iM81121c = 6;
                    }
                    iM81121c = i11;
                }
            }
            if (iM81121c > 0) {
                return new C1072a.b().m5474j0(str).m5489y0("audio/ac4").m5458T(iM81121c).m5490z0(i14).m5467c0(drmInitData).m5478n0(str2).m5459U(m81119a(iM90065h6, bVar.f84164f, bVar.f84165g)).m5454P();
            }
            throw C17555d0.m85646c("Cannot determine channel count of presentation.");
        }
    }

    /* JADX INFO: renamed from: f */
    public static int m81124f(ByteBuffer byteBuffer) {
        byte[] bArr = new byte[16];
        int iPosition = byteBuffer.position();
        byteBuffer.get(bArr);
        byteBuffer.position(iPosition);
        return m81125g(new C18613h0(bArr)).f84170e;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0084  */
    /* JADX WARN: Code duplicated, block: B:44:0x008c  */
    /* JADX WARN: Code duplicated, block: B:47:0x0091  */
    /* JADX WARN: Code duplicated, block: B:48:0x0093  */
    /* JADX INFO: renamed from: g */
    public static c m81125g(C18613h0 c18613h0) {
        int i10;
        int i11;
        int i12;
        int iM90065h = c18613h0.m90065h(16);
        int iM90065h2 = c18613h0.m90065h(16);
        if (iM90065h2 == 65535) {
            iM90065h2 = c18613h0.m90065h(24);
            i10 = 7;
        } else {
            i10 = 4;
        }
        int i13 = iM90065h2 + i10;
        if (iM90065h == 44097) {
            i13 += 2;
        }
        int i14 = i13;
        int iM90065h3 = c18613h0.m90065h(2);
        if (iM90065h3 == 3) {
            iM90065h3 += m81129k(c18613h0, 2);
        }
        int i15 = iM90065h3;
        int iM90065h4 = c18613h0.m90065h(10);
        if (c18613h0.m90064g() && c18613h0.m90065h(3) > 0) {
            c18613h0.m90075r(2);
        }
        int i16 = 48000;
        if (!c18613h0.m90064g()) {
            i16 = 44100;
        }
        int iM90065h5 = c18613h0.m90065h(4);
        if (i16 != 44100 || iM90065h5 != 13) {
            if (i16 == 48000) {
                int[] iArr = f84158a;
                if (iM90065h5 < iArr.length) {
                    int i17 = iArr[iM90065h5];
                    int i18 = iM90065h4 % 5;
                    if (i18 == 1) {
                        if (iM90065h5 != 3 || iM90065h5 == 8) {
                            i11 = i17 + 1;
                        } else {
                            i12 = i17;
                        }
                    } else if (i18 != 2) {
                        if (i18 == 3) {
                            if (iM90065h5 != 3) {
                            }
                            i11 = i17 + 1;
                        } else if (i18 == 4 && (iM90065h5 == 3 || iM90065h5 == 8 || iM90065h5 == 11)) {
                            i11 = i17 + 1;
                        } else {
                            i12 = i17;
                        }
                    } else if (iM90065h5 == 8 || iM90065h5 == 11) {
                        i11 = i17 + 1;
                    } else {
                        i12 = i17;
                    }
                } else {
                    i11 = 0;
                }
            } else {
                i11 = 0;
            }
            return new c(i15, 2, i16, i14, i12);
        }
        i11 = f84158a[iM90065h5];
        i12 = i11;
        return new c(i15, 2, i16, i14, i12);
    }

    /* JADX INFO: renamed from: h */
    public static int m81126h(byte[] bArr, int i10) {
        int i11 = 7;
        if (bArr.length < 7) {
            return -1;
        }
        int i12 = ((bArr[2] & 255) << 8) | (bArr[3] & 255);
        if (i12 == 65535) {
            i12 = ((bArr[4] & 255) << 16) | ((bArr[5] & 255) << 8) | (bArr[6] & 255);
        } else {
            i11 = 4;
        }
        if (i10 == 44097) {
            i11 += 2;
        }
        return i12 + i11;
    }

    /* JADX INFO: renamed from: i */
    public static void m81127i(C18613h0 c18613h0, b bVar) throws C17555d0 {
        int iM90065h = c18613h0.m90065h(5);
        c18613h0.m90075r(2);
        if (c18613h0.m90064g()) {
            c18613h0.m90075r(5);
        }
        if (iM90065h >= 7 && iM90065h <= 10) {
            c18613h0.m90074q();
        }
        if (c18613h0.m90064g()) {
            int iM90065h2 = c18613h0.m90065h(3);
            if (bVar.f84160b == -1 && iM90065h >= 0 && iM90065h <= 15 && (iM90065h2 == 0 || iM90065h2 == 1)) {
                bVar.f84160b = iM90065h;
            }
            if (c18613h0.m90064g()) {
                m81131m(c18613h0);
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public static void m81128j(C18613h0 c18613h0, b bVar) throws C17555d0 {
        c18613h0.m90075r(2);
        boolean zM90064g = c18613h0.m90064g();
        int iM90065h = c18613h0.m90065h(8);
        for (int i10 = 0; i10 < iM90065h; i10++) {
            c18613h0.m90075r(2);
            if (c18613h0.m90064g()) {
                c18613h0.m90075r(5);
            }
            if (zM90064g) {
                c18613h0.m90075r(24);
            } else {
                if (c18613h0.m90064g()) {
                    if (!c18613h0.m90064g()) {
                        c18613h0.m90075r(4);
                    }
                    bVar.f84161c = c18613h0.m90065h(6) + 1;
                }
                c18613h0.m90075r(4);
            }
        }
        if (c18613h0.m90064g()) {
            c18613h0.m90075r(3);
            if (c18613h0.m90064g()) {
                m81131m(c18613h0);
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public static int m81129k(C18613h0 c18613h0, int i10) {
        int i11 = 0;
        while (true) {
            int iM90065h = i11 + c18613h0.m90065h(i10);
            if (!c18613h0.m90064g()) {
                return iM90065h;
            }
            i11 = (iM90065h + 1) << i10;
        }
    }

    /* JADX INFO: renamed from: l */
    public static boolean m81130l(C18613h0 c18613h0) {
        if (c18613h0.m90059b() < 66) {
            return false;
        }
        c18613h0.m90075r(66);
        return true;
    }

    /* JADX INFO: renamed from: m */
    public static void m81131m(C18613h0 c18613h0) throws C17555d0 {
        int iM90065h = c18613h0.m90065h(6);
        if (iM90065h < 2 || iM90065h > 42) {
            throw C17555d0.m85646c(String.format("Invalid language tag bytes number: %d. Must be between 2 and 42.", Integer.valueOf(iM90065h)));
        }
        c18613h0.m90075r(iM90065h * 8);
    }
}
