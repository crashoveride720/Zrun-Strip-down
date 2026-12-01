package sb;

/* JADX INFO: renamed from: sb.d */
/* JADX INFO: loaded from: classes3.dex */
public class C18448d extends C18450f.a {

    /* JADX INFO: renamed from: e */
    public static C18450f<C18448d> f94073e;

    /* JADX INFO: renamed from: c */
    public double f94074c;

    /* JADX INFO: renamed from: d */
    public double f94075d;

    static {
        C18450f<C18448d> c18450fM89496a = C18450f.m89496a(64, new C18448d(0.0d, 0.0d));
        f94073e = c18450fM89496a;
        c18450fM89496a.m89502g(0.5f);
    }

    public C18448d(double d10, double d11) {
        this.f94074c = d10;
        this.f94075d = d11;
    }

    /* JADX INFO: renamed from: b */
    public static C18448d m89487b(double d10, double d11) {
        C18448d c18448d = (C18448d) f94073e.m89497b();
        c18448d.f94074c = d10;
        c18448d.f94075d = d11;
        return c18448d;
    }

    /* JADX INFO: renamed from: c */
    public static void m89488c(C18448d c18448d) {
        f94073e.m89498c(c18448d);
    }

    @Override // sb.C18450f.a
    /* JADX INFO: renamed from: a */
    public C18450f.a mo89486a() {
        return new C18448d(0.0d, 0.0d);
    }

    public String toString() {
        return "MPPointD, x: " + this.f94074c + ", y: " + this.f94075d;
    }
}
