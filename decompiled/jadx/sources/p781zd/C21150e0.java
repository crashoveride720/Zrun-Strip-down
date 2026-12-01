package p781zd;

import com.google.android.gms.common.internal.C8688j;

/* JADX INFO: renamed from: zd.e0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C21150e0 {

    /* JADX INFO: renamed from: a */
    public final String f102794a;

    /* JADX INFO: renamed from: b */
    public final double f102795b;

    /* JADX INFO: renamed from: c */
    public final double f102796c;

    /* JADX INFO: renamed from: d */
    public final double f102797d;

    /* JADX INFO: renamed from: e */
    public final int f102798e;

    public C21150e0(String str, double d10, double d11, double d12, int i10) {
        this.f102794a = str;
        this.f102796c = d10;
        this.f102795b = d11;
        this.f102797d = d12;
        this.f102798e = i10;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C21150e0)) {
            return false;
        }
        C21150e0 c21150e0 = (C21150e0) obj;
        return C8688j.m45785a(this.f102794a, c21150e0.f102794a) && this.f102795b == c21150e0.f102795b && this.f102796c == c21150e0.f102796c && this.f102798e == c21150e0.f102798e && Double.compare(this.f102797d, c21150e0.f102797d) == 0;
    }

    public final int hashCode() {
        return C8688j.m45786b(this.f102794a, Double.valueOf(this.f102795b), Double.valueOf(this.f102796c), Double.valueOf(this.f102797d), Integer.valueOf(this.f102798e));
    }

    public final String toString() {
        return C8688j.m45787c(this).m45788a("name", this.f102794a).m45788a("minBound", Double.valueOf(this.f102796c)).m45788a("maxBound", Double.valueOf(this.f102795b)).m45788a("percent", Double.valueOf(this.f102797d)).m45788a("count", Integer.valueOf(this.f102798e)).toString();
    }
}
