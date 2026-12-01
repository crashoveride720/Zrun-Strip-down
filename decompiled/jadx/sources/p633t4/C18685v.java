package p633t4;

import com.iflytek.sparkchain.utils.constants.ErrorCode;
import com.p259uc.crashsdk.export.LogType;
import mg.C15987c;
import mg.C15988d;
import p567q2.C17555d0;
import p631t2.C18598a;
import p631t2.C18613h0;

/* JADX INFO: renamed from: t4.v */
/* JADX INFO: loaded from: classes.dex */
public final class C18685v {

    /* JADX INFO: renamed from: t4.v$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        public int f94967a;

        /* JADX INFO: renamed from: b */
        public long f94968b;

        /* JADX INFO: renamed from: c */
        public int f94969c;
    }

    /* JADX INFO: renamed from: t4.v$c */
    public static class c {

        /* JADX INFO: renamed from: a */
        public final int f94970a;

        /* JADX INFO: renamed from: b */
        public final int f94971b;

        /* JADX INFO: renamed from: c */
        public final int f94972c;

        /* JADX INFO: renamed from: d */
        public final byte[] f94973d;

        public c(int i10, int i11, int i12, byte[] bArr) {
            this.f94970a = i10;
            this.f94971b = i11;
            this.f94972c = i12;
            this.f94973d = bArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m90684a(int i10) throws C17555d0 {
        if (i10 == 0) {
            return LogType.UNEXP_OTHER;
        }
        if (i10 == 1) {
            return 1024;
        }
        if (i10 == 2 || i10 == 3) {
            return 2048;
        }
        if (i10 == 4) {
            return 4096;
        }
        throw C17555d0.m85646c("Unsupported coreSbrFrameLengthIndex " + i10);
    }

    /* JADX INFO: renamed from: b */
    public static double m90685b(int i10) throws C17555d0 {
        switch (i10) {
            case 14700:
            case 16000:
                return 3.0d;
            case 22050:
            case 24000:
                return 2.0d;
            case 29400:
            case LogType.UNEXP_KNOWN_REASON /* 32000 */:
            case 58800:
            case 64000:
                return 1.5d;
            case 44100:
            case 48000:
            case 88200:
            case 96000:
                return 1.0d;
            default:
                throw C17555d0.m85646c("Unsupported sampling rate " + i10);
        }
    }

    /* JADX INFO: renamed from: c */
    public static int m90686c(int i10) throws C17555d0 {
        switch (i10) {
            case 0:
                return 96000;
            case 1:
                return 88200;
            case 2:
                return 64000;
            case 3:
                return 48000;
            case 4:
                return 44100;
            case 5:
                return LogType.UNEXP_KNOWN_REASON;
            case 6:
                return 24000;
            case 7:
                return 22050;
            case 8:
                return 16000;
            case 9:
                return ErrorCode.MSP_ERROR_HTTP_BASE;
            case 10:
                return 11025;
            case 11:
                return 8000;
            case 12:
                return 7350;
            case 13:
            case 14:
            default:
                throw C17555d0.m85646c("Unsupported sampling rate index " + i10);
            case 15:
                return 57600;
            case 16:
                return 51200;
            case 17:
                return 40000;
            case 18:
                return 38400;
            case 19:
                return 34150;
            case 20:
                return 28800;
            case 21:
                return 25600;
            case 22:
                return 20000;
            case 23:
                return 19200;
            case 24:
                return 17075;
            case 25:
                return 14400;
            case 26:
                return 12800;
            case 27:
                return 9600;
        }
    }

    /* JADX INFO: renamed from: d */
    public static int m90687d(int i10) throws C17555d0 {
        if (i10 == 0 || i10 == 1) {
            return 0;
        }
        int i11 = 2;
        if (i10 != 2) {
            i11 = 3;
            if (i10 != 3) {
                if (i10 == 4) {
                    return 1;
                }
                throw C17555d0.m85646c("Unsupported coreSbrFrameLengthIndex " + i10);
            }
        }
        return i11;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m90688e(int i10) {
        return (i10 & 16777215) == 12583333;
    }

    /* JADX INFO: renamed from: f */
    public static int m90689f(C18613h0 c18613h0) {
        if (!c18613h0.m90064g()) {
            return 0;
        }
        c18613h0.m90075r(2);
        return c18613h0.m90065h(13);
    }

    /* JADX INFO: renamed from: g */
    public static boolean m90690g(C18613h0 c18613h0, b bVar) throws C17555d0 {
        c18613h0.m90061d();
        int iM90694k = m90694k(c18613h0, 3, 8, 8);
        bVar.f94967a = iM90694k;
        if (iM90694k == -1) {
            return false;
        }
        long jM90695l = m90695l(c18613h0, 2, 8, 32);
        bVar.f94968b = jM90695l;
        if (jM90695l == -1) {
            return false;
        }
        if (jM90695l > 16) {
            throw C17555d0.m85646c("Contains sub-stream with an invalid packet label " + bVar.f94968b);
        }
        if (jM90695l == 0) {
            int i10 = bVar.f94967a;
            if (i10 == 1) {
                throw C17555d0.m85644a("Mpegh3daConfig packet with invalid packet label 0", null);
            }
            if (i10 == 2) {
                throw C17555d0.m85644a("Mpegh3daFrame packet with invalid packet label 0", null);
            }
            if (i10 == 17) {
                throw C17555d0.m85644a("AudioTruncation packet with invalid packet label 0", null);
            }
        }
        int iM90694k2 = m90694k(c18613h0, 11, 24, 24);
        bVar.f94969c = iM90694k2;
        return iM90694k2 != -1;
    }

    /* JADX INFO: renamed from: h */
    public static c m90691h(C18613h0 c18613h0) throws C17555d0 {
        int iM90065h = c18613h0.m90065h(8);
        int iM90065h2 = c18613h0.m90065h(5);
        int iM90065h3 = iM90065h2 == 31 ? c18613h0.m90065h(24) : m90686c(iM90065h2);
        int iM90065h4 = c18613h0.m90065h(3);
        int iM90684a = m90684a(iM90065h4);
        int iM90687d = m90687d(iM90065h4);
        c18613h0.m90075r(2);
        m90699p(c18613h0);
        m90696m(c18613h0, m90693j(c18613h0), iM90687d);
        byte[] bArr = null;
        if (c18613h0.m90064g()) {
            int iM90694k = m90694k(c18613h0, 2, 4, 8) + 1;
            for (int i10 = 0; i10 < iM90694k; i10++) {
                int iM90694k2 = m90694k(c18613h0, 4, 8, 16);
                int iM90694k3 = m90694k(c18613h0, 4, 8, 16);
                if (iM90694k2 == 7) {
                    int iM90065h5 = c18613h0.m90065h(4) + 1;
                    c18613h0.m90075r(4);
                    byte[] bArr2 = new byte[iM90065h5];
                    for (int i11 = 0; i11 < iM90065h5; i11++) {
                        bArr2[i11] = (byte) c18613h0.m90065h(8);
                    }
                    bArr = bArr2;
                } else {
                    c18613h0.m90075r(iM90694k3 * 8);
                }
            }
        }
        byte[] bArr3 = bArr;
        double dM90685b = m90685b(iM90065h3);
        return new c(iM90065h, (int) (((double) iM90065h3) * dM90685b), (int) (((double) iM90684a) * dM90685b), bArr3);
    }

    /* JADX INFO: renamed from: i */
    public static boolean m90692i(C18613h0 c18613h0) {
        c18613h0.m90075r(3);
        boolean zM90064g = c18613h0.m90064g();
        if (zM90064g) {
            c18613h0.m90075r(13);
        }
        return zM90064g;
    }

    /* JADX INFO: renamed from: j */
    public static int m90693j(C18613h0 c18613h0) {
        int iM90065h = c18613h0.m90065h(5);
        int iM90694k = 0;
        for (int i10 = 0; i10 < iM90065h + 1; i10++) {
            int iM90065h2 = c18613h0.m90065h(3);
            iM90694k += m90694k(c18613h0, 5, 8, 16) + 1;
            if ((iM90065h2 == 0 || iM90065h2 == 2) && c18613h0.m90064g()) {
                m90699p(c18613h0);
            }
        }
        return iM90694k;
    }

    /* JADX INFO: renamed from: k */
    public static int m90694k(C18613h0 c18613h0, int i10, int i11, int i12) {
        C18598a.m90012a(Math.max(Math.max(i10, i11), i12) <= 31);
        int i13 = (1 << i10) - 1;
        int i14 = (1 << i11) - 1;
        C15987c.m81615a(C15987c.m81615a(i13, i14), 1 << i12);
        if (c18613h0.m90059b() < i10) {
            return -1;
        }
        int iM90065h = c18613h0.m90065h(i10);
        if (iM90065h != i13) {
            return iM90065h;
        }
        if (c18613h0.m90059b() < i11) {
            return -1;
        }
        int iM90065h2 = c18613h0.m90065h(i11);
        int i15 = iM90065h + iM90065h2;
        if (iM90065h2 != i14) {
            return i15;
        }
        if (c18613h0.m90059b() < i12) {
            return -1;
        }
        return i15 + c18613h0.m90065h(i12);
    }

    /* JADX INFO: renamed from: l */
    public static long m90695l(C18613h0 c18613h0, int i10, int i11, int i12) {
        C18598a.m90012a(Math.max(Math.max(i10, i11), i12) <= 63);
        long j10 = (1 << i10) - 1;
        long j11 = (1 << i11) - 1;
        C15988d.m81618a(C15988d.m81618a(j10, j11), 1 << i12);
        if (c18613h0.m90059b() < i10) {
            return -1L;
        }
        long jM90067j = c18613h0.m90067j(i10);
        if (jM90067j != j10) {
            return jM90067j;
        }
        if (c18613h0.m90059b() < i11) {
            return -1L;
        }
        long jM90067j2 = c18613h0.m90067j(i11);
        long j12 = jM90067j + jM90067j2;
        if (jM90067j2 != j11) {
            return j12;
        }
        if (c18613h0.m90059b() < i12) {
            return -1L;
        }
        return j12 + c18613h0.m90067j(i12);
    }

    /* JADX INFO: renamed from: m */
    public static void m90696m(C18613h0 c18613h0, int i10, int i11) {
        int iM90065h;
        int iM90694k = m90694k(c18613h0, 4, 8, 16) + 1;
        c18613h0.m90074q();
        for (int i12 = 0; i12 < iM90694k; i12++) {
            int iM90065h2 = c18613h0.m90065h(2);
            if (iM90065h2 == 0) {
                m90692i(c18613h0);
                if (i11 > 0) {
                    m90698o(c18613h0);
                }
            } else if (iM90065h2 == 1) {
                if (m90692i(c18613h0)) {
                    c18613h0.m90074q();
                }
                if (i11 > 0) {
                    m90698o(c18613h0);
                    iM90065h = c18613h0.m90065h(2);
                } else {
                    iM90065h = 0;
                }
                if (iM90065h > 0) {
                    c18613h0.m90075r(6);
                    int iM90065h3 = c18613h0.m90065h(2);
                    c18613h0.m90075r(4);
                    if (c18613h0.m90064g()) {
                        c18613h0.m90075r(5);
                    }
                    if (iM90065h == 2 || iM90065h == 3) {
                        c18613h0.m90075r(6);
                    }
                    if (iM90065h3 == 2) {
                        c18613h0.m90074q();
                    }
                }
                int iFloor = ((int) Math.floor(Math.log(i10 - 1) / Math.log(2.0d))) + 1;
                int iM90065h4 = c18613h0.m90065h(2);
                if (iM90065h4 > 0 && c18613h0.m90064g()) {
                    c18613h0.m90075r(iFloor);
                }
                if (c18613h0.m90064g()) {
                    c18613h0.m90075r(iFloor);
                }
                if (i11 == 0 && iM90065h4 == 0) {
                    c18613h0.m90074q();
                }
            } else if (iM90065h2 == 3) {
                m90694k(c18613h0, 4, 8, 16);
                int iM90694k2 = m90694k(c18613h0, 4, 8, 16);
                if (c18613h0.m90064g()) {
                    m90694k(c18613h0, 8, 16, 0);
                }
                c18613h0.m90074q();
                if (iM90694k2 > 0) {
                    c18613h0.m90075r(iM90694k2 * 8);
                }
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public static void m90697n(C18613h0 c18613h0, int i10) {
        int iM90065h;
        boolean zM90064g = c18613h0.m90064g();
        int i11 = zM90064g ? 1 : 5;
        int i12 = zM90064g ? 7 : 5;
        int i13 = zM90064g ? 8 : 6;
        int i14 = 0;
        while (i14 < i10) {
            if (c18613h0.m90064g()) {
                c18613h0.m90075r(7);
                iM90065h = 0;
            } else {
                if (c18613h0.m90065h(2) == 3 && c18613h0.m90065h(i12) * i11 != 0) {
                    c18613h0.m90074q();
                }
                iM90065h = c18613h0.m90065h(i13) * i11;
                if (iM90065h != 0 && iM90065h != 180) {
                    c18613h0.m90074q();
                }
                c18613h0.m90074q();
            }
            if (iM90065h != 0 && iM90065h != 180 && c18613h0.m90064g()) {
                i14++;
            }
            i14++;
        }
    }

    /* JADX INFO: renamed from: o */
    public static void m90698o(C18613h0 c18613h0) {
        c18613h0.m90075r(3);
        c18613h0.m90075r(8);
        boolean zM90064g = c18613h0.m90064g();
        boolean zM90064g2 = c18613h0.m90064g();
        if (zM90064g) {
            c18613h0.m90075r(5);
        }
        if (zM90064g2) {
            c18613h0.m90075r(6);
        }
    }

    /* JADX INFO: renamed from: p */
    public static void m90699p(C18613h0 c18613h0) {
        int iM90065h = c18613h0.m90065h(2);
        if (iM90065h == 0) {
            c18613h0.m90075r(6);
            return;
        }
        int iM90694k = m90694k(c18613h0, 5, 8, 16) + 1;
        if (iM90065h == 1) {
            c18613h0.m90075r(iM90694k * 7);
        } else if (iM90065h == 2) {
            m90697n(c18613h0, iM90694k);
        }
    }
}
