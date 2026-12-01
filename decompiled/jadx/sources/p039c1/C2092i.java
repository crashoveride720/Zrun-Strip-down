package p039c1;

/* JADX INFO: renamed from: c1.i */
/* JADX INFO: loaded from: classes.dex */
public class C2092i extends C2086c {

    /* JADX INFO: renamed from: d */
    public double f9638d;

    /* JADX INFO: renamed from: e */
    public double f9639e;

    public C2092i(String str) {
        this.f9583a = str;
        int iIndexOf = str.indexOf(40);
        int iIndexOf2 = str.indexOf(44, iIndexOf);
        this.f9638d = Double.parseDouble(str.substring(iIndexOf + 1, iIndexOf2).trim());
        int i10 = iIndexOf2 + 1;
        this.f9639e = Double.parseDouble(str.substring(i10, str.indexOf(44, i10)).trim());
    }

    @Override // p039c1.C2086c
    /* JADX INFO: renamed from: a */
    public double mo8977a(double d10) {
        return m9006e(d10);
    }

    @Override // p039c1.C2086c
    /* JADX INFO: renamed from: b */
    public double mo8978b(double d10) {
        return m9005d(d10);
    }

    /* JADX INFO: renamed from: d */
    public final double m9005d(double d10) {
        double d11 = this.f9639e;
        double d12 = this.f9638d;
        return d10 < d11 ? ((d12 * d11) * d11) / ((((d11 - d10) * d12) + d10) * ((d12 * (d11 - d10)) + d10)) : (((d11 - 1.0d) * d12) * (d11 - 1.0d)) / (((((-d12) * (d11 - d10)) - d10) + 1.0d) * ((((-d12) * (d11 - d10)) - d10) + 1.0d));
    }

    /* JADX INFO: renamed from: e */
    public final double m9006e(double d10) {
        double d11 = this.f9639e;
        double d12 = this.f9638d;
        return d10 < d11 ? (d11 * d10) / (d10 + (d12 * (d11 - d10))) : ((1.0d - d11) * (d10 - 1.0d)) / ((1.0d - d10) - (d12 * (d11 - d10)));
    }
}
