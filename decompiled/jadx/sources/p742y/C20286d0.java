package p742y;

/* JADX INFO: renamed from: y.d0 */
/* JADX INFO: loaded from: classes.dex */
public final class C20286d0 {

    /* JADX INFO: renamed from: c */
    public static final C20286d0 f100102c = new C20286d0(0, 0);

    /* JADX INFO: renamed from: d */
    public static final C20286d0 f100103d = new C20286d0(1, 8);

    /* JADX INFO: renamed from: e */
    public static final C20286d0 f100104e = new C20286d0(2, 10);

    /* JADX INFO: renamed from: f */
    public static final C20286d0 f100105f = new C20286d0(3, 10);

    /* JADX INFO: renamed from: g */
    public static final C20286d0 f100106g = new C20286d0(4, 10);

    /* JADX INFO: renamed from: h */
    public static final C20286d0 f100107h = new C20286d0(5, 10);

    /* JADX INFO: renamed from: i */
    public static final C20286d0 f100108i = new C20286d0(6, 10);

    /* JADX INFO: renamed from: j */
    public static final C20286d0 f100109j = new C20286d0(6, 8);

    /* JADX INFO: renamed from: a */
    public final int f100110a;

    /* JADX INFO: renamed from: b */
    public final int f100111b;

    public C20286d0(int i10, int i11) {
        this.f100110a = i10;
        this.f100111b = i11;
    }

    /* JADX INFO: renamed from: c */
    public static String m95754c(int i10) {
        switch (i10) {
            case 0:
                return "UNSPECIFIED";
            case 1:
                return "SDR";
            case 2:
                return "HDR_UNSPECIFIED";
            case 3:
                return "HLG";
            case 4:
                return "HDR10";
            case 5:
                return "HDR10_PLUS";
            case 6:
                return "DOLBY_VISION";
            default:
                return "<Unknown>";
        }
    }

    /* JADX INFO: renamed from: a */
    public int m95755a() {
        return this.f100111b;
    }

    /* JADX INFO: renamed from: b */
    public int m95756b() {
        return this.f100110a;
    }

    /* JADX INFO: renamed from: d */
    public boolean m95757d() {
        return m95758e() && m95756b() != 1 && m95755a() == 10;
    }

    /* JADX INFO: renamed from: e */
    public boolean m95758e() {
        return (m95756b() == 0 || m95756b() == 2 || m95755a() == 0) ? false : true;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C20286d0) {
            C20286d0 c20286d0 = (C20286d0) obj;
            if (this.f100110a == c20286d0.m95756b() && this.f100111b == c20286d0.m95755a()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f100110a ^ 1000003) * 1000003) ^ this.f100111b;
    }

    public String toString() {
        return "DynamicRange@" + Integer.toHexString(System.identityHashCode(this)) + "{encoding=" + m95754c(this.f100110a) + ", bitDepth=" + this.f100111b + "}";
    }
}
