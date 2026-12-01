package p567q2;

import com.jieli.jl_rcsp.constant.WatchConstant;
import java.util.Arrays;
import p631t2.C18643w0;

/* JADX INFO: renamed from: q2.i */
/* JADX INFO: loaded from: classes.dex */
public final class C17564i {

    /* JADX INFO: renamed from: h */
    public static final C17564i f89479h = new b().m85726d(1).m85725c(2).m85727e(3).m85723a();

    /* JADX INFO: renamed from: i */
    public static final C17564i f89480i = new b().m85726d(1).m85725c(1).m85727e(2).m85723a();

    /* JADX INFO: renamed from: j */
    public static final String f89481j = C18643w0.m90449t0(0);

    /* JADX INFO: renamed from: k */
    public static final String f89482k = C18643w0.m90449t0(1);

    /* JADX INFO: renamed from: l */
    public static final String f89483l = C18643w0.m90449t0(2);

    /* JADX INFO: renamed from: m */
    public static final String f89484m = C18643w0.m90449t0(3);

    /* JADX INFO: renamed from: n */
    public static final String f89485n = C18643w0.m90449t0(4);

    /* JADX INFO: renamed from: o */
    public static final String f89486o = C18643w0.m90449t0(5);

    /* JADX INFO: renamed from: a */
    public final int f89487a;

    /* JADX INFO: renamed from: b */
    public final int f89488b;

    /* JADX INFO: renamed from: c */
    public final int f89489c;

    /* JADX INFO: renamed from: d */
    public final byte[] f89490d;

    /* JADX INFO: renamed from: e */
    public final int f89491e;

    /* JADX INFO: renamed from: f */
    public final int f89492f;

    /* JADX INFO: renamed from: g */
    public int f89493g;

    public C17564i(int i10, int i11, int i12, byte[] bArr, int i13, int i14) {
        this.f89487a = i10;
        this.f89488b = i11;
        this.f89489c = i12;
        this.f89490d = bArr;
        this.f89491e = i13;
        this.f89492f = i14;
    }

    /* JADX INFO: renamed from: b */
    public static String m85709b(int i10) {
        if (i10 == -1) {
            return "NA";
        }
        return i10 + "bit Chroma";
    }

    /* JADX INFO: renamed from: c */
    public static String m85710c(int i10) {
        if (i10 == -1) {
            return "Unset color range";
        }
        if (i10 == 1) {
            return "Full range";
        }
        if (i10 == 2) {
            return "Limited range";
        }
        return "Undefined color range " + i10;
    }

    /* JADX INFO: renamed from: d */
    public static String m85711d(int i10) {
        if (i10 == -1) {
            return "Unset color space";
        }
        if (i10 == 6) {
            return "BT2020";
        }
        if (i10 == 1) {
            return "BT709";
        }
        if (i10 == 2) {
            return "BT601";
        }
        return "Undefined color space " + i10;
    }

    /* JADX INFO: renamed from: e */
    public static String m85712e(int i10) {
        if (i10 == -1) {
            return "Unset color transfer";
        }
        if (i10 == 10) {
            return "Gamma 2.2";
        }
        if (i10 == 1) {
            return "Linear";
        }
        if (i10 == 2) {
            return "sRGB";
        }
        if (i10 == 3) {
            return "SDR SMPTE 170M";
        }
        if (i10 == 6) {
            return "ST2084 PQ";
        }
        if (i10 == 7) {
            return "HLG";
        }
        return "Undefined color transfer " + i10;
    }

    /* JADX INFO: renamed from: h */
    public static boolean m85713h(C17564i c17564i) {
        if (c17564i == null) {
            return true;
        }
        int i10 = c17564i.f89487a;
        if (i10 != -1 && i10 != 1 && i10 != 2) {
            return false;
        }
        int i11 = c17564i.f89488b;
        if (i11 != -1 && i11 != 2) {
            return false;
        }
        int i12 = c17564i.f89489c;
        if ((i12 != -1 && i12 != 3) || c17564i.f89490d != null) {
            return false;
        }
        int i13 = c17564i.f89492f;
        if (i13 != -1 && i13 != 8) {
            return false;
        }
        int i14 = c17564i.f89491e;
        return i14 == -1 || i14 == 8;
    }

    /* JADX INFO: renamed from: i */
    public static boolean m85714i(C17564i c17564i) {
        if (c17564i == null) {
            return false;
        }
        int i10 = c17564i.f89489c;
        return i10 == 7 || i10 == 6;
    }

    /* JADX INFO: renamed from: k */
    public static int m85715k(int i10) {
        if (i10 == 1) {
            return 1;
        }
        if (i10 != 9) {
            return (i10 == 4 || i10 == 5 || i10 == 6 || i10 == 7) ? 2 : -1;
        }
        return 6;
    }

    /* JADX INFO: renamed from: l */
    public static int m85716l(int i10) {
        if (i10 == 1) {
            return 3;
        }
        if (i10 == 4) {
            return 10;
        }
        if (i10 == 13) {
            return 2;
        }
        if (i10 == 16) {
            return 6;
        }
        if (i10 != 18) {
            return (i10 == 6 || i10 == 7) ? 3 : -1;
        }
        return 7;
    }

    /* JADX INFO: renamed from: m */
    public static String m85717m(int i10) {
        if (i10 == -1) {
            return "NA";
        }
        return i10 + "bit Luma";
    }

    /* JADX INFO: renamed from: a */
    public b m85718a() {
        return new b();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C17564i.class == obj.getClass()) {
            C17564i c17564i = (C17564i) obj;
            if (this.f89487a == c17564i.f89487a && this.f89488b == c17564i.f89488b && this.f89489c == c17564i.f89489c && Arrays.equals(this.f89490d, c17564i.f89490d) && this.f89491e == c17564i.f89491e && this.f89492f == c17564i.f89492f) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public boolean m85719f() {
        return (this.f89491e == -1 || this.f89492f == -1) ? false : true;
    }

    /* JADX INFO: renamed from: g */
    public boolean m85720g() {
        return (this.f89487a == -1 || this.f89488b == -1 || this.f89489c == -1) ? false : true;
    }

    public int hashCode() {
        if (this.f89493g == 0) {
            this.f89493g = ((((((((((527 + this.f89487a) * 31) + this.f89488b) * 31) + this.f89489c) * 31) + Arrays.hashCode(this.f89490d)) * 31) + this.f89491e) * 31) + this.f89492f;
        }
        return this.f89493g;
    }

    /* JADX INFO: renamed from: j */
    public boolean m85721j() {
        return m85719f() || m85720g();
    }

    /* JADX INFO: renamed from: n */
    public String m85722n() {
        String str;
        String strM90358E = m85720g() ? C18643w0.m90358E("%s/%s/%s", m85711d(this.f89487a), m85710c(this.f89488b), m85712e(this.f89489c)) : "NA/NA/NA";
        if (m85719f()) {
            str = this.f89491e + WatchConstant.FAT_FS_ROOT + this.f89492f;
        } else {
            str = "NA/NA";
        }
        return strM90358E + WatchConstant.FAT_FS_ROOT + str;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("ColorInfo(");
        sb2.append(m85711d(this.f89487a));
        sb2.append(", ");
        sb2.append(m85710c(this.f89488b));
        sb2.append(", ");
        sb2.append(m85712e(this.f89489c));
        sb2.append(", ");
        sb2.append(this.f89490d != null);
        sb2.append(", ");
        sb2.append(m85717m(this.f89491e));
        sb2.append(", ");
        sb2.append(m85709b(this.f89492f));
        sb2.append(")");
        return sb2.toString();
    }

    /* JADX INFO: renamed from: q2.i$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public int f89494a;

        /* JADX INFO: renamed from: b */
        public int f89495b;

        /* JADX INFO: renamed from: c */
        public int f89496c;

        /* JADX INFO: renamed from: d */
        public byte[] f89497d;

        /* JADX INFO: renamed from: e */
        public int f89498e;

        /* JADX INFO: renamed from: f */
        public int f89499f;

        public b(C17564i c17564i) {
            this.f89494a = c17564i.f89487a;
            this.f89495b = c17564i.f89488b;
            this.f89496c = c17564i.f89489c;
            this.f89497d = c17564i.f89490d;
            this.f89498e = c17564i.f89491e;
            this.f89499f = c17564i.f89492f;
        }

        /* JADX INFO: renamed from: a */
        public C17564i m85723a() {
            return new C17564i(this.f89494a, this.f89495b, this.f89496c, this.f89497d, this.f89498e, this.f89499f);
        }

        /* JADX INFO: renamed from: b */
        public b m85724b(int i10) {
            this.f89499f = i10;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public b m85725c(int i10) {
            this.f89495b = i10;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public b m85726d(int i10) {
            this.f89494a = i10;
            return this;
        }

        /* JADX INFO: renamed from: e */
        public b m85727e(int i10) {
            this.f89496c = i10;
            return this;
        }

        /* JADX INFO: renamed from: f */
        public b m85728f(byte[] bArr) {
            this.f89497d = bArr;
            return this;
        }

        /* JADX INFO: renamed from: g */
        public b m85729g(int i10) {
            this.f89498e = i10;
            return this;
        }

        public b() {
            this.f89494a = -1;
            this.f89495b = -1;
            this.f89496c = -1;
            this.f89498e = -1;
            this.f89499f = -1;
        }
    }
}
