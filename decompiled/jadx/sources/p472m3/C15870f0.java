package p472m3;

import com.p259uc.crashsdk.export.LogType;
import p614rp.C18246q0;

/* JADX INFO: renamed from: m3.f0 */
/* JADX INFO: loaded from: classes.dex */
public final class C15870f0 {

    /* JADX INFO: renamed from: a */
    public static final String[] f84227a = {"audio/mpeg-L1", "audio/mpeg-L2", "audio/mpeg"};

    /* JADX INFO: renamed from: b */
    public static final int[] f84228b = {44100, 48000, LogType.UNEXP_KNOWN_REASON};

    /* JADX INFO: renamed from: c */
    public static final int[] f84229c = {LogType.UNEXP_KNOWN_REASON, 64000, 96000, 128000, 160000, 192000, 224000, 256000, 288000, 320000, 352000, 384000, 416000, 448000};

    /* JADX INFO: renamed from: d */
    public static final int[] f84230d = {LogType.UNEXP_KNOWN_REASON, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000, 176000, 192000, 224000, 256000};

    /* JADX INFO: renamed from: e */
    public static final int[] f84231e = {LogType.UNEXP_KNOWN_REASON, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000, 384000};

    /* JADX INFO: renamed from: f */
    public static final int[] f84232f = {LogType.UNEXP_KNOWN_REASON, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000};

    /* JADX INFO: renamed from: g */
    public static final int[] f84233g = {8000, 16000, 24000, LogType.UNEXP_KNOWN_REASON, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000};

    /* JADX INFO: renamed from: j */
    public static int m81194j(int i10) {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        if (!m81196l(i10) || (i11 = (i10 >>> 19) & 3) == 1 || (i12 = (i10 >>> 17) & 3) == 0 || (i13 = (i10 >>> 12) & 15) == 0 || i13 == 15 || (i14 = (i10 >>> 10) & 3) == 3) {
            return -1;
        }
        int i16 = f84228b[i14];
        if (i11 == 2) {
            i16 /= 2;
        } else if (i11 == 0) {
            i16 /= 4;
        }
        int i17 = (i10 >>> 9) & 1;
        if (i12 == 3) {
            return ((((i11 == 3 ? f84229c[i13 - 1] : f84230d[i13 - 1]) * 12) / i16) + i17) * 4;
        }
        if (i11 == 3) {
            i15 = i12 == 2 ? f84231e[i13 - 1] : f84232f[i13 - 1];
        } else {
            i15 = f84233g[i13 - 1];
        }
        if (i11 == 3) {
            return ((i15 * 144) / i16) + i17;
        }
        return (((i12 == 1 ? 72 : 144) * i15) / i16) + i17;
    }

    /* JADX INFO: renamed from: k */
    public static int m81195k(int i10, int i11) {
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
    public static boolean m81196l(int i10) {
        return (i10 & (-2097152)) == -2097152;
    }

    /* JADX INFO: renamed from: m */
    public static int m81197m(int i10) {
        int i11;
        int i12;
        if (!m81196l(i10) || (i11 = (i10 >>> 19) & 3) == 1 || (i12 = (i10 >>> 17) & 3) == 0) {
            return -1;
        }
        int i13 = (i10 >>> 12) & 15;
        int i14 = (i10 >>> 10) & 3;
        if (i13 == 0 || i13 == 15 || i14 == 3) {
            return -1;
        }
        return m81195k(i11, i12);
    }

    /* JADX INFO: renamed from: m3.f0$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public int f84234a;

        /* JADX INFO: renamed from: b */
        public String f84235b;

        /* JADX INFO: renamed from: c */
        public int f84236c;

        /* JADX INFO: renamed from: d */
        public int f84237d;

        /* JADX INFO: renamed from: e */
        public int f84238e;

        /* JADX INFO: renamed from: f */
        public int f84239f;

        /* JADX INFO: renamed from: g */
        public int f84240g;

        public a(a aVar) {
            this.f84234a = aVar.f84234a;
            this.f84235b = aVar.f84235b;
            this.f84236c = aVar.f84236c;
            this.f84237d = aVar.f84237d;
            this.f84238e = aVar.f84238e;
            this.f84239f = aVar.f84239f;
            this.f84240g = aVar.f84240g;
        }

        /* JADX INFO: renamed from: a */
        public boolean m81198a(int i10) {
            int i11;
            int i12;
            int i13;
            int i14;
            if (!C15870f0.m81196l(i10) || (i11 = (i10 >>> 19) & 3) == 1 || (i12 = (i10 >>> 17) & 3) == 0 || (i13 = (i10 >>> 12) & 15) == 0 || i13 == 15 || (i14 = (i10 >>> 10) & 3) == 3) {
                return false;
            }
            this.f84234a = i11;
            this.f84235b = C15870f0.f84227a[3 - i12];
            int i15 = C15870f0.f84228b[i14];
            this.f84237d = i15;
            if (i11 == 2) {
                this.f84237d = i15 / 2;
            } else if (i11 == 0) {
                this.f84237d = i15 / 4;
            }
            int i16 = (i10 >>> 9) & 1;
            this.f84240g = C15870f0.m81195k(i11, i12);
            if (i12 == 3) {
                int i17 = i11 == 3 ? C15870f0.f84229c[i13 - 1] : C15870f0.f84230d[i13 - 1];
                this.f84239f = i17;
                this.f84236c = (((i17 * 12) / this.f84237d) + i16) * 4;
            } else {
                if (i11 == 3) {
                    int i18 = i12 == 2 ? C15870f0.f84231e[i13 - 1] : C15870f0.f84232f[i13 - 1];
                    this.f84239f = i18;
                    this.f84236c = ((i18 * 144) / this.f84237d) + i16;
                } else {
                    int i19 = C15870f0.f84233g[i13 - 1];
                    this.f84239f = i19;
                    this.f84236c = (((i12 == 1 ? 72 : 144) * i19) / this.f84237d) + i16;
                }
            }
            this.f84238e = ((i10 >> 6) & 3) == 3 ? 1 : 2;
            return true;
        }

        public a() {
        }
    }
}
