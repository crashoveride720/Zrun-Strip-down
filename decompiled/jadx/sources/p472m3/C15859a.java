package p472m3;

import com.iflytek.sparkchain.utils.constants.ErrorCode;
import com.p259uc.crashsdk.export.LogType;
import com.umeng.commonsdk.statistics.UMErrorCode;
import p567q2.C17555d0;
import p631t2.C18613h0;
import p631t2.C18642w;

/* JADX INFO: renamed from: m3.a */
/* JADX INFO: loaded from: classes.dex */
public final class C15859a {

    /* JADX INFO: renamed from: a */
    public static final int[] f84136a = {96000, 88200, 64000, 48000, 44100, LogType.UNEXP_KNOWN_REASON, 24000, 22050, 16000, ErrorCode.MSP_ERROR_HTTP_BASE, 11025, 8000, 7350};

    /* JADX INFO: renamed from: b */
    public static final int[] f84137b = {0, 1, 2, 3, 4, 5, 6, 8, -1, -1, -1, 7, 8, -1, 8, -1};

    /* JADX INFO: renamed from: m3.a$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final int f84138a;

        /* JADX INFO: renamed from: b */
        public final int f84139b;

        /* JADX INFO: renamed from: c */
        public final String f84140c;

        public b(int i10, int i11, String str) {
            this.f84138a = i10;
            this.f84139b = i11;
            this.f84140c = str;
        }
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m81100a(int i10, int i11, int i12) {
        return new byte[]{(byte) (((i10 << 3) & 248) | ((i11 >> 1) & 7)), (byte) (((i11 << 7) & 128) | ((i12 << 3) & UMErrorCode.E_UM_BE_NOT_MAINPROCESS))};
    }

    /* JADX INFO: renamed from: b */
    public static int m81101b(C18613h0 c18613h0) {
        int iM90065h = c18613h0.m90065h(5);
        return iM90065h == 31 ? c18613h0.m90065h(6) + 32 : iM90065h;
    }

    /* JADX INFO: renamed from: c */
    public static int m81102c(C18613h0 c18613h0) throws C17555d0 {
        int iM90065h = c18613h0.m90065h(4);
        if (iM90065h == 15) {
            if (c18613h0.m90059b() >= 24) {
                return c18613h0.m90065h(24);
            }
            throw C17555d0.m85644a("AAC header insufficient data", null);
        }
        if (iM90065h < 13) {
            return f84136a[iM90065h];
        }
        throw C17555d0.m85644a("AAC header wrong Sampling Frequency Index", null);
    }

    /* JADX INFO: renamed from: d */
    public static b m81103d(C18613h0 c18613h0, boolean z10) throws C17555d0 {
        int iM81101b = m81101b(c18613h0);
        int iM81102c = m81102c(c18613h0);
        int iM90065h = c18613h0.m90065h(4);
        String str = "mp4a.40." + iM81101b;
        if (iM81101b == 5 || iM81101b == 29) {
            iM81102c = m81102c(c18613h0);
            iM81101b = m81101b(c18613h0);
            if (iM81101b == 22) {
                iM90065h = c18613h0.m90065h(4);
            }
        }
        if (z10) {
            if (iM81101b != 1 && iM81101b != 2 && iM81101b != 3 && iM81101b != 4 && iM81101b != 6 && iM81101b != 7 && iM81101b != 17) {
                switch (iM81101b) {
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                        break;
                    default:
                        throw C17555d0.m85646c("Unsupported audio object type: " + iM81101b);
                }
            }
            m81105f(c18613h0, iM81101b, iM90065h);
            switch (iM81101b) {
                case 17:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                    int iM90065h2 = c18613h0.m90065h(2);
                    if (iM90065h2 == 2 || iM90065h2 == 3) {
                        throw C17555d0.m85646c("Unsupported epConfig: " + iM90065h2);
                    }
                    break;
            }
        }
        int i10 = f84137b[iM90065h];
        if (i10 != -1) {
            return new b(iM81102c, i10, str);
        }
        throw C17555d0.m85644a(null, null);
    }

    /* JADX INFO: renamed from: e */
    public static b m81104e(byte[] bArr) throws C17555d0 {
        return m81103d(new C18613h0(bArr), false);
    }

    /* JADX INFO: renamed from: f */
    public static void m81105f(C18613h0 c18613h0, int i10, int i11) {
        if (c18613h0.m90064g()) {
            C18642w.m90344i("AacUtil", "Unexpected frameLengthFlag = 1");
        }
        if (c18613h0.m90064g()) {
            c18613h0.m90075r(14);
        }
        boolean zM90064g = c18613h0.m90064g();
        if (i11 == 0) {
            throw new UnsupportedOperationException();
        }
        if (i10 == 6 || i10 == 20) {
            c18613h0.m90075r(3);
        }
        if (zM90064g) {
            if (i10 == 22) {
                c18613h0.m90075r(16);
            }
            if (i10 == 17 || i10 == 19 || i10 == 20 || i10 == 23) {
                c18613h0.m90075r(3);
            }
            c18613h0.m90075r(1);
        }
    }
}
