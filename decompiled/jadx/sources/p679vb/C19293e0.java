package p679vb;

import com.p259uc.crashsdk.export.LogType;
import p614rp.C18246q0;

/* JADX INFO: renamed from: vb.e0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C19293e0 {

    /* JADX INFO: renamed from: a */
    public static final String[] f97477a = {"audio/mpeg-L1", "audio/mpeg-L2", "audio/mpeg"};

    /* JADX INFO: renamed from: b */
    public static final int[] f97478b = {44100, 48000, LogType.UNEXP_KNOWN_REASON};

    /* JADX INFO: renamed from: c */
    public static final int[] f97479c = {LogType.UNEXP_KNOWN_REASON, 64000, 96000, 128000, 160000, 192000, 224000, 256000, 288000, 320000, 352000, 384000, 416000, 448000};

    /* JADX INFO: renamed from: d */
    public static final int[] f97480d = {LogType.UNEXP_KNOWN_REASON, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000, 176000, 192000, 224000, 256000};

    /* JADX INFO: renamed from: e */
    public static final int[] f97481e = {LogType.UNEXP_KNOWN_REASON, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000, 384000};

    /* JADX INFO: renamed from: f */
    public static final int[] f97482f = {LogType.UNEXP_KNOWN_REASON, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000};

    /* JADX INFO: renamed from: g */
    public static final int[] f97483g = {8000, 16000, 24000, LogType.UNEXP_KNOWN_REASON, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000};

    /* JADX INFO: renamed from: vb.e0$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public int f97484a;

        /* JADX INFO: renamed from: b */
        public String f97485b;

        /* JADX INFO: renamed from: c */
        public int f97486c;

        /* JADX INFO: renamed from: d */
        public int f97487d;

        /* JADX INFO: renamed from: e */
        public int f97488e;

        /* JADX INFO: renamed from: f */
        public int f97489f;

        /* JADX INFO: renamed from: g */
        public int f97490g;

        /* JADX INFO: renamed from: a */
        public boolean m93223a(int i10) {
            int i11;
            int i12;
            int i13;
            int i14;
            if (!C19293e0.m93221l(i10) || (i11 = (i10 >>> 19) & 3) == 1 || (i12 = (i10 >>> 17) & 3) == 0 || (i13 = (i10 >>> 12) & 15) == 0 || i13 == 15 || (i14 = (i10 >>> 10) & 3) == 3) {
                return false;
            }
            this.f97484a = i11;
            this.f97485b = C19293e0.f97477a[3 - i12];
            int i15 = C19293e0.f97478b[i14];
            this.f97487d = i15;
            if (i11 == 2) {
                this.f97487d = i15 / 2;
            } else if (i11 == 0) {
                this.f97487d = i15 / 4;
            }
            int i16 = (i10 >>> 9) & 1;
            this.f97490g = C19293e0.m93220k(i11, i12);
            if (i12 == 3) {
                int i17 = i11 == 3 ? C19293e0.f97479c[i13 - 1] : C19293e0.f97480d[i13 - 1];
                this.f97489f = i17;
                this.f97486c = (((i17 * 12) / this.f97487d) + i16) * 4;
            } else {
                if (i11 == 3) {
                    int i18 = i12 == 2 ? C19293e0.f97481e[i13 - 1] : C19293e0.f97482f[i13 - 1];
                    this.f97489f = i18;
                    this.f97486c = ((i18 * 144) / this.f97487d) + i16;
                } else {
                    int i19 = C19293e0.f97483g[i13 - 1];
                    this.f97489f = i19;
                    this.f97486c = (((i12 == 1 ? 72 : 144) * i19) / this.f97487d) + i16;
                }
            }
            this.f97488e = ((i10 >> 6) & 3) == 3 ? 1 : 2;
            return true;
        }
    }

    /* JADX INFO: renamed from: j */
    public static int m93219j(int i10) {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        if (!m93221l(i10) || (i11 = (i10 >>> 19) & 3) == 1 || (i12 = (i10 >>> 17) & 3) == 0 || (i13 = (i10 >>> 12) & 15) == 0 || i13 == 15 || (i14 = (i10 >>> 10) & 3) == 3) {
            return -1;
        }
        int i16 = f97478b[i14];
        if (i11 == 2) {
            i16 /= 2;
        } else if (i11 == 0) {
            i16 /= 4;
        }
        int i17 = (i10 >>> 9) & 1;
        if (i12 == 3) {
            return ((((i11 == 3 ? f97479c[i13 - 1] : f97480d[i13 - 1]) * 12) / i16) + i17) * 4;
        }
        if (i11 == 3) {
            i15 = i12 == 2 ? f97481e[i13 - 1] : f97482f[i13 - 1];
        } else {
            i15 = f97483g[i13 - 1];
        }
        if (i11 == 3) {
            return ((i15 * 144) / i16) + i17;
        }
        return (((i12 == 1 ? 72 : 144) * i15) / i16) + i17;
    }

    /* JADX INFO: renamed from: k */
    public static int m93220k(int i10, int i11) {
        if (i11 == 1) {
            return i10 == 3 ? 1152 : 576;
        }
        if (i11 == 2) {
            return 1152;
        }
        if (i11 == 3) {
            return 384;
        }
        C18246q0.m88765a();
        return 0;
    }

    /* JADX INFO: renamed from: l */
    public static boolean m93221l(int i10) {
        return (i10 & (-2097152)) == -2097152;
    }

    /* JADX INFO: renamed from: m */
    public static int m93222m(int i10) {
        int i11;
        int i12;
        if (!m93221l(i10) || (i11 = (i10 >>> 19) & 3) == 1 || (i12 = (i10 >>> 17) & 3) == 0) {
            return -1;
        }
        int i13 = (i10 >>> 12) & 15;
        int i14 = (i10 >>> 10) & 3;
        if (i13 == 0 || i13 == 15 || i14 == 3) {
            return -1;
        }
        return m93220k(i11, i12);
    }
}
