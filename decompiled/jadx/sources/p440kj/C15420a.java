package p440kj;

/* JADX INFO: renamed from: kj.a */
/* JADX INFO: loaded from: classes3.dex */
public class C15420a {

    /* JADX INFO: renamed from: c */
    public static final C15420a f83179c;

    /* JADX INFO: renamed from: d */
    public static final C15420a f83180d;

    /* JADX INFO: renamed from: e */
    public static final C15420a f83181e;

    /* JADX INFO: renamed from: f */
    public static final C15420a f83182f;

    /* JADX INFO: renamed from: g */
    public static final C15420a f83183g;

    /* JADX INFO: renamed from: h */
    public static final C15420a f83184h;

    /* JADX INFO: renamed from: i */
    public static final C15420a f83185i;

    /* JADX INFO: renamed from: j */
    public static final C15420a f83186j;

    /* JADX INFO: renamed from: k */
    public static final C15420a f83187k;

    /* JADX INFO: renamed from: l */
    public static final C15420a f83188l;

    /* JADX INFO: renamed from: m */
    public static final C15420a f83189m;

    /* JADX INFO: renamed from: n */
    public static final C15420a f83190n;

    /* JADX INFO: renamed from: o */
    public static final C15420a[] f83191o;

    /* JADX INFO: renamed from: a */
    public final int f83192a;

    /* JADX INFO: renamed from: b */
    public final boolean f83193b;

    static {
        C15420a c15420a = new C15420a(0, false);
        f83179c = c15420a;
        C15420a c15420a2 = new C15420a(1, true);
        f83180d = c15420a2;
        C15420a c15420a3 = new C15420a(2, false);
        f83181e = c15420a3;
        C15420a c15420a4 = new C15420a(3, true);
        f83182f = c15420a4;
        C15420a c15420a5 = new C15420a(4, false);
        f83183g = c15420a5;
        C15420a c15420a6 = new C15420a(5, true);
        f83184h = c15420a6;
        C15420a c15420a7 = new C15420a(6, false);
        f83185i = c15420a7;
        C15420a c15420a8 = new C15420a(7, true);
        f83186j = c15420a8;
        C15420a c15420a9 = new C15420a(8, false);
        f83187k = c15420a9;
        C15420a c15420a10 = new C15420a(9, true);
        f83188l = c15420a10;
        C15420a c15420a11 = new C15420a(10, false);
        f83189m = c15420a11;
        C15420a c15420a12 = new C15420a(10, true);
        f83190n = c15420a12;
        f83191o = new C15420a[]{c15420a, c15420a2, c15420a3, c15420a4, c15420a5, c15420a6, c15420a7, c15420a8, c15420a9, c15420a10, c15420a11, c15420a12};
    }

    public C15420a(int i10, boolean z10) {
        this.f83192a = i10;
        this.f83193b = z10;
    }

    /* JADX INFO: renamed from: a */
    public boolean m79821a(C15420a c15420a) {
        int i10 = this.f83192a;
        int i11 = c15420a.f83192a;
        if (i10 >= i11) {
            return (!this.f83193b || f83188l == this) && i10 == i11;
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public C15420a m79822b() {
        return !this.f83193b ? f83191o[this.f83192a + 1] : this;
    }
}
