package p610rk;

import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: rk.g */
/* JADX INFO: loaded from: classes5.dex */
public final class C18158g {

    /* JADX INFO: renamed from: a */
    public final boolean f93252a;

    /* JADX INFO: renamed from: b */
    public final double f93253b;

    /* JADX INFO: renamed from: c */
    public final double f93254c;

    /* JADX INFO: renamed from: d */
    public final double f93255d;

    /* JADX INFO: renamed from: e */
    public final String f93256e;

    /* JADX INFO: renamed from: f */
    public final String f93257f;

    /* JADX INFO: renamed from: g */
    public final int f93258g;

    /* JADX INFO: renamed from: h */
    public final String f93259h;

    public /* synthetic */ C18158g(boolean z10, double d10, double d11, double d12, String str, String str2, int i10, String str3, int i11, C15509j c15509j) {
        this(z10, (i11 & 2) != 0 ? 0.0d : d10, (i11 & 4) != 0 ? 0.0d : d11, (i11 & 8) != 0 ? 0.0d : d12, (i11 & 16) != 0 ? "" : str, (i11 & 32) != 0 ? "" : str2, (i11 & 64) != 0 ? 0 : i10, (i11 & 128) != 0 ? "" : str3);
    }

    /* JADX INFO: renamed from: a */
    public final String m88466a() {
        return this.f93257f;
    }

    /* JADX INFO: renamed from: b */
    public final double m88467b() {
        return this.f93255d;
    }

    /* JADX INFO: renamed from: c */
    public final String m88468c() {
        return this.f93256e;
    }

    /* JADX INFO: renamed from: d */
    public final String m88469d() {
        return this.f93259h;
    }

    /* JADX INFO: renamed from: e */
    public final double m88470e() {
        return this.f93253b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C18158g)) {
            return false;
        }
        C18158g c18158g = (C18158g) obj;
        return this.f93252a == c18158g.f93252a && Double.compare(this.f93253b, c18158g.f93253b) == 0 && Double.compare(this.f93254c, c18158g.f93254c) == 0 && Double.compare(this.f93255d, c18158g.f93255d) == 0 && C15526s.m79938b(this.f93256e, c18158g.f93256e) && C15526s.m79938b(this.f93257f, c18158g.f93257f) && this.f93258g == c18158g.f93258g && C15526s.m79938b(this.f93259h, c18158g.f93259h);
    }

    /* JADX INFO: renamed from: f */
    public final double m88471f() {
        return this.f93254c;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m88472g() {
        return this.f93252a;
    }

    public int hashCode() {
        return (((((((((((((Boolean.hashCode(this.f93252a) * 31) + Double.hashCode(this.f93253b)) * 31) + Double.hashCode(this.f93254c)) * 31) + Double.hashCode(this.f93255d)) * 31) + this.f93256e.hashCode()) * 31) + this.f93257f.hashCode()) * 31) + Integer.hashCode(this.f93258g)) * 31) + this.f93259h.hashCode();
    }

    public String toString() {
        return "LocationResult(success=" + this.f93252a + ", latitude=" + this.f93253b + ", longitude=" + this.f93254c + ", altitude=" + this.f93255d + ", city=" + this.f93256e + ", address=" + this.f93257f + ", errorCode=" + this.f93258g + ", errorMessage=" + this.f93259h + ")";
    }

    public C18158g(boolean z10, double d10, double d11, double d12, String str, String str2, int i10, String str3) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        this.f93252a = z10;
        this.f93253b = d10;
        this.f93254c = d11;
        this.f93255d = d12;
        this.f93256e = str;
        this.f93257f = str2;
        this.f93258g = i10;
        this.f93259h = str3;
    }
}
