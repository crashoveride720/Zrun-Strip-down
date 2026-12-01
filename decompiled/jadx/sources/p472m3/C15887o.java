package p472m3;

import androidx.media3.common.C1072a;
import androidx.media3.common.DrmInitData;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import com.iflytek.sparkchain.utils.constants.ErrorCode;
import com.jieli.jl_filebrowse.FileBrowseManager;
import com.p259uc.crashsdk.export.LogType;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;
import p567q2.C17555d0;
import p631t2.C18613h0;
import p631t2.C18643w0;

/* JADX INFO: renamed from: m3.o */
/* JADX INFO: loaded from: classes.dex */
public final class C15887o {

    /* JADX INFO: renamed from: a */
    public static final int[] f84303a = {1, 2, 2, 2, 2, 3, 3, 4, 4, 5, 6, 6, 6, 7, 8, 8};

    /* JADX INFO: renamed from: b */
    public static final int[] f84304b = {-1, 8000, 16000, LogType.UNEXP_KNOWN_REASON, -1, -1, 11025, 22050, 44100, -1, -1, ErrorCode.MSP_ERROR_HTTP_BASE, 24000, 48000, -1, -1};

    /* JADX INFO: renamed from: c */
    public static final int[] f84305c = {64, 112, 128, 192, 224, 256, 384, 448, 512, ScreenUtil.SCREEN_SIZE_Y_LARGE, LogType.UNEXP_OTHER, 896, 1024, 1152, 1280, 1536, ScreenUtil.DEFAULT_HEIGHT, 2048, 2304, 2560, 2688, 2816, 2823, 2944, FileBrowseManager.f64829y, 3840, 4096, BmLocated.HALF_LEFT_BOTTOM, 7680};

    /* JADX INFO: renamed from: d */
    public static final int[] f84306d = {8000, 16000, LogType.UNEXP_KNOWN_REASON, 64000, 128000, 22050, 44100, 88200, 176400, 352800, ErrorCode.MSP_ERROR_HTTP_BASE, 24000, 48000, 96000, 192000, 384000};

    /* JADX INFO: renamed from: e */
    public static final int[] f84307e = {5, 8, 10, 12};

    /* JADX INFO: renamed from: f */
    public static final int[] f84308f = {6, 9, 12, 15};

    /* JADX INFO: renamed from: g */
    public static final int[] f84309g = {2, 4, 6, 8};

    /* JADX INFO: renamed from: h */
    public static final int[] f84310h = {9, 11, 13, 16};

    /* JADX INFO: renamed from: i */
    public static final int[] f84311i = {5, 8, 10, 12};

    /* JADX INFO: renamed from: m3.o$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final String f84312a;

        /* JADX INFO: renamed from: b */
        public final int f84313b;

        /* JADX INFO: renamed from: c */
        public final int f84314c;

        /* JADX INFO: renamed from: d */
        public final int f84315d;

        /* JADX INFO: renamed from: e */
        public final long f84316e;

        /* JADX INFO: renamed from: f */
        public final int f84317f;

        public b(String str, int i10, int i11, int i12, long j10, int i13) {
            this.f84312a = str;
            this.f84314c = i10;
            this.f84313b = i11;
            this.f84315d = i12;
            this.f84316e = j10;
            this.f84317f = i13;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m81253a(byte[] bArr, int i10) throws C17555d0 {
        int i11 = i10 - 2;
        if (((bArr[i10 - 1] & 255) | ((bArr[i11] << 8) & 65535)) != C18643w0.m90448t(bArr, 0, i11, 65535)) {
            throw C17555d0.m85644a("CRC check failed", null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0060  */
    /* JADX WARN: Code duplicated, block: B:17:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: b */
    public static int m81254b(byte[] bArr) {
        int i10;
        byte b10;
        int i11;
        int i12;
        byte b11;
        boolean z10 = false;
        byte b12 = bArr[0];
        if (b12 != -2) {
            if (b12 == -1) {
                i12 = ((bArr[7] & 3) << 12) | ((bArr[6] & 255) << 4);
                b11 = bArr[9];
            } else if (b12 != 31) {
                i10 = ((bArr[5] & 3) << 12) | ((bArr[6] & 255) << 4);
                b10 = bArr[7];
            } else {
                i12 = ((bArr[6] & 3) << 12) | ((bArr[7] & 255) << 4);
                b11 = bArr[8];
            }
            i11 = (((b11 & 60) >> 2) | i12) + 1;
            z10 = true;
            if (z10) {
                return (i11 * 16) / 14;
            }
            return i11;
        }
        i10 = ((bArr[4] & 3) << 12) | ((bArr[7] & 255) << 4);
        b10 = bArr[6];
        i11 = (((b10 & 240) >> 4) | i10) + 1;
        if (z10) {
            return (i11 * 16) / 14;
        }
        return i11;
    }

    /* JADX INFO: renamed from: c */
    public static int m81255c(int i10) {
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

    /* JADX INFO: renamed from: d */
    public static C18613h0 m81256d(byte[] bArr) {
        byte b10 = bArr[0];
        if (b10 == 127 || b10 == 100 || b10 == 64 || b10 == 113) {
            return new C18613h0(bArr);
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        if (m81257e(bArrCopyOf)) {
            for (int i10 = 0; i10 < bArrCopyOf.length - 1; i10 += 2) {
                byte b11 = bArrCopyOf[i10];
                int i11 = i10 + 1;
                bArrCopyOf[i10] = bArrCopyOf[i11];
                bArrCopyOf[i11] = b11;
            }
        }
        C18613h0 c18613h0 = new C18613h0(bArrCopyOf);
        if (bArrCopyOf[0] == 31) {
            C18613h0 c18613h1 = new C18613h0(bArrCopyOf);
            while (c18613h1.m90059b() >= 16) {
                c18613h1.m90075r(2);
                c18613h0.m90063f(c18613h1.m90065h(14), 14);
            }
        }
        c18613h0.m90071n(bArrCopyOf);
        return c18613h0;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m81257e(byte[] bArr) {
        byte b10 = bArr[0];
        return b10 == -2 || b10 == -1 || b10 == 37 || b10 == -14 || b10 == -24;
    }

    /* JADX INFO: renamed from: f */
    public static int m81258f(ByteBuffer byteBuffer) {
        int i10;
        byte b10;
        int i11;
        byte b11;
        if (byteBuffer.getInt(0) == -233094848 || byteBuffer.getInt(0) == -398277519) {
            return 1024;
        }
        if (byteBuffer.getInt(0) == 622876772) {
            return 4096;
        }
        int iPosition = byteBuffer.position();
        byte b12 = byteBuffer.get(iPosition);
        if (b12 != -2) {
            if (b12 == -1) {
                i10 = (byteBuffer.get(iPosition + 4) & 7) << 4;
                b11 = byteBuffer.get(iPosition + 7);
            } else if (b12 != 31) {
                i10 = (byteBuffer.get(iPosition + 4) & 1) << 6;
                b10 = byteBuffer.get(iPosition + 5);
            } else {
                i10 = (byteBuffer.get(iPosition + 5) & 7) << 4;
                b11 = byteBuffer.get(iPosition + 6);
            }
            i11 = b11 & 60;
            return (((i11 >> 2) | i10) + 1) * 32;
        }
        i10 = (byteBuffer.get(iPosition + 5) & 1) << 6;
        b10 = byteBuffer.get(iPosition + 4);
        i11 = b10 & 252;
        return (((i11 >> 2) | i10) + 1) * 32;
    }

    /* JADX INFO: renamed from: g */
    public static int m81259g(byte[] bArr) {
        int i10;
        byte b10;
        int i11;
        byte b11;
        byte b12 = bArr[0];
        if (b12 != -2) {
            if (b12 == -1) {
                i10 = (bArr[4] & 7) << 4;
                b11 = bArr[7];
            } else if (b12 != 31) {
                i10 = (bArr[4] & 1) << 6;
                b10 = bArr[5];
            } else {
                i10 = (bArr[5] & 7) << 4;
                b11 = bArr[6];
            }
            i11 = b11 & 60;
            return (((i11 >> 2) | i10) + 1) * 32;
        }
        i10 = (bArr[5] & 1) << 6;
        b10 = bArr[4];
        i11 = b10 & 252;
        return (((i11 >> 2) | i10) + 1) * 32;
    }

    /* JADX INFO: renamed from: h */
    public static C1072a m81260h(byte[] bArr, String str, String str2, int i10, String str3, DrmInitData drmInitData) {
        C18613h0 c18613h0M81256d = m81256d(bArr);
        c18613h0M81256d.m90075r(60);
        int i11 = f84303a[c18613h0M81256d.m90065h(6)];
        int i12 = f84304b[c18613h0M81256d.m90065h(4)];
        int iM90065h = c18613h0M81256d.m90065h(5);
        int[] iArr = f84305c;
        int i13 = iM90065h >= iArr.length ? -1 : (iArr[iM90065h] * 1000) / 2;
        c18613h0M81256d.m90075r(10);
        return new C1072a.b().m5474j0(str).m5461W(str3).m5489y0("audio/vnd.dts").m5457S(i13).m5458T(i11 + (c18613h0M81256d.m90065h(2) > 0 ? 1 : 0)).m5490z0(i12).m5467c0(drmInitData).m5478n0(str2).m5487w0(i10).m5454P();
    }

    /* JADX INFO: renamed from: i */
    public static b m81261i(byte[] bArr) throws C17555d0 {
        int i10;
        int i11;
        int iM90065h;
        int i12;
        long jM90393V0;
        int i13;
        C18613h0 c18613h0M81256d = m81256d(bArr);
        c18613h0M81256d.m90075r(40);
        int iM90065h2 = c18613h0M81256d.m90065h(2);
        if (c18613h0M81256d.m90064g()) {
            i10 = 20;
            i11 = 12;
        } else {
            i10 = 16;
            i11 = 8;
        }
        c18613h0M81256d.m90075r(i11);
        int iM90065h3 = c18613h0M81256d.m90065h(i10) + 1;
        boolean zM90064g = c18613h0M81256d.m90064g();
        int iM90065h4 = -1;
        int i14 = 0;
        if (zM90064g) {
            iM90065h = c18613h0M81256d.m90065h(2);
            int iM90065h5 = (c18613h0M81256d.m90065h(3) + 1) * 512;
            if (c18613h0M81256d.m90064g()) {
                c18613h0M81256d.m90075r(36);
            }
            int iM90065h6 = c18613h0M81256d.m90065h(3) + 1;
            int iM90065h7 = c18613h0M81256d.m90065h(3) + 1;
            if (iM90065h6 != 1 || iM90065h7 != 1) {
                throw C17555d0.m85646c("Multiple audio presentations or assets not supported");
            }
            int i15 = iM90065h2 + 1;
            int iM90065h8 = c18613h0M81256d.m90065h(i15);
            for (int i16 = 0; i16 < i15; i16++) {
                if (((iM90065h8 >> i16) & 1) == 1) {
                    c18613h0M81256d.m90075r(8);
                }
            }
            if (c18613h0M81256d.m90064g()) {
                c18613h0M81256d.m90075r(2);
                int iM90065h9 = (c18613h0M81256d.m90065h(2) + 1) << 2;
                int iM90065h10 = c18613h0M81256d.m90065h(2) + 1;
                while (i14 < iM90065h10) {
                    c18613h0M81256d.m90075r(iM90065h9);
                    i14++;
                }
            }
            i14 = iM90065h5;
        } else {
            iM90065h = -1;
        }
        c18613h0M81256d.m90075r(i10);
        c18613h0M81256d.m90075r(12);
        if (zM90064g) {
            if (c18613h0M81256d.m90064g()) {
                c18613h0M81256d.m90075r(4);
            }
            if (c18613h0M81256d.m90064g()) {
                c18613h0M81256d.m90075r(24);
            }
            if (c18613h0M81256d.m90064g()) {
                c18613h0M81256d.m90076s(c18613h0M81256d.m90065h(10) + 1);
            }
            c18613h0M81256d.m90075r(5);
            i12 = f84306d[c18613h0M81256d.m90065h(4)];
            iM90065h4 = c18613h0M81256d.m90065h(8) + 1;
        } else {
            i12 = -2147483647;
        }
        int i17 = i12;
        if (zM90064g) {
            if (iM90065h == 0) {
                i13 = LogType.UNEXP_KNOWN_REASON;
            } else if (iM90065h == 1) {
                i13 = 44100;
            } else {
                if (iM90065h != 2) {
                    throw C17555d0.m85644a("Unsupported reference clock code in DTS HD header: " + iM90065h, null);
                }
                i13 = 48000;
            }
            jM90393V0 = C18643w0.m90393V0(i14, 1000000L, i13);
        } else {
            jM90393V0 = -9223372036854775807L;
        }
        return new b("audio/vnd.dts.hd;profile=lbr", iM90065h4, i17, iM90065h3, jM90393V0, 0);
    }

    /* JADX INFO: renamed from: j */
    public static int m81262j(byte[] bArr) {
        C18613h0 c18613h0M81256d = m81256d(bArr);
        c18613h0M81256d.m90075r(42);
        return c18613h0M81256d.m90065h(c18613h0M81256d.m90064g() ? 12 : 8) + 1;
    }

    /* JADX INFO: renamed from: k */
    public static b m81263k(byte[] bArr, AtomicInteger atomicInteger) throws C17555d0 {
        int iM90065h;
        long jM90393V0;
        AtomicInteger atomicInteger2;
        int i10;
        int i11;
        C18613h0 c18613h0M81256d = m81256d(bArr);
        int i12 = c18613h0M81256d.m90065h(32) == 1078008818 ? 1 : 0;
        int iM81265m = m81265m(c18613h0M81256d, f84307e, true) + 1;
        if (i12 == 0) {
            iM90065h = -2147483647;
            jM90393V0 = -9223372036854775807L;
        } else {
            if (!c18613h0M81256d.m90064g()) {
                throw C17555d0.m85646c("Only supports full channel mask-based audio presentation");
            }
            m81253a(bArr, iM81265m);
            int iM90065h2 = c18613h0M81256d.m90065h(2);
            if (iM90065h2 == 0) {
                i10 = 512;
            } else if (iM90065h2 == 1) {
                i10 = 480;
            } else {
                if (iM90065h2 != 2) {
                    throw C17555d0.m85644a("Unsupported base duration index in DTS UHD header: " + iM90065h2, null);
                }
                i10 = 384;
            }
            int iM90065h3 = i10 * (c18613h0M81256d.m90065h(3) + 1);
            int iM90065h4 = c18613h0M81256d.m90065h(2);
            if (iM90065h4 == 0) {
                i11 = LogType.UNEXP_KNOWN_REASON;
            } else if (iM90065h4 == 1) {
                i11 = 44100;
            } else {
                if (iM90065h4 != 2) {
                    throw C17555d0.m85644a("Unsupported clock rate index in DTS UHD header: " + iM90065h4, null);
                }
                i11 = 48000;
            }
            if (c18613h0M81256d.m90064g()) {
                c18613h0M81256d.m90075r(36);
            }
            iM90065h = (1 << c18613h0M81256d.m90065h(2)) * i11;
            jM90393V0 = C18643w0.m90393V0(iM90065h3, 1000000L, i11);
        }
        int i13 = iM90065h;
        long j10 = jM90393V0;
        int iM81265m2 = 0;
        for (int i14 = 0; i14 < i12; i14++) {
            iM81265m2 += m81265m(c18613h0M81256d, f84308f, true);
        }
        if (i12 != 0) {
            atomicInteger2 = atomicInteger;
            atomicInteger2.set(m81265m(c18613h0M81256d, f84309g, true));
        } else {
            atomicInteger2 = atomicInteger;
        }
        return new b("audio/vnd.dts.uhd;profile=p2", 2, i13, iM81265m + iM81265m2 + (atomicInteger2.get() != 0 ? m81265m(c18613h0M81256d, f84310h, true) : 0), j10, 0);
    }

    /* JADX INFO: renamed from: l */
    public static int m81264l(byte[] bArr) {
        C18613h0 c18613h0M81256d = m81256d(bArr);
        c18613h0M81256d.m90075r(32);
        return m81265m(c18613h0M81256d, f84311i, true) + 1;
    }

    /* JADX INFO: renamed from: m */
    public static int m81265m(C18613h0 c18613h0, int[] iArr, boolean z10) {
        int i10 = 0;
        int i11 = 0;
        for (int i12 = 0; i12 < 3 && c18613h0.m90064g(); i12++) {
            i11++;
        }
        if (z10) {
            int i13 = 0;
            while (i10 < i11) {
                i13 += 1 << iArr[i10];
                i10++;
            }
            i10 = i13;
        }
        return i10 + c18613h0.m90065h(iArr[i11]);
    }
}
