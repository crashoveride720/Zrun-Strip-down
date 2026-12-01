package mk;

import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: mk.g */
/* JADX INFO: loaded from: classes5.dex */
public final class C16013g {

    /* JADX INFO: renamed from: a */
    public final long f84752a;

    /* JADX INFO: renamed from: b */
    public final String f84753b;

    /* JADX INFO: renamed from: c */
    public final String f84754c;

    /* JADX INFO: renamed from: d */
    public final double f84755d;

    /* JADX INFO: renamed from: e */
    public final double f84756e;

    /* JADX INFO: renamed from: f */
    public final long f84757f;

    public C16013g(long j10, String str, String str2, double d10, double d11, long j11) {
        str.getClass();
        str2.getClass();
        this.f84752a = j10;
        this.f84753b = str;
        this.f84754c = str2;
        this.f84755d = d10;
        this.f84756e = d11;
        this.f84757f = j11;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ C16013g m81675b(C16013g c16013g, long j10, String str, String str2, double d10, double d11, long j11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = c16013g.f84752a;
        }
        long j12 = j10;
        if ((i10 & 2) != 0) {
            str = c16013g.f84753b;
        }
        String str3 = str;
        if ((i10 & 4) != 0) {
            str2 = c16013g.f84754c;
        }
        return c16013g.m81676a(j12, str3, str2, (i10 & 8) != 0 ? c16013g.f84755d : d10, (i10 & 16) != 0 ? c16013g.f84756e : d11, (i10 & 32) != 0 ? c16013g.f84757f : j11);
    }

    /* JADX INFO: renamed from: a */
    public final C16013g m81676a(long j10, String str, String str2, double d10, double d11, long j11) {
        str.getClass();
        str2.getClass();
        return new C16013g(j10, str, str2, d10, d11, j11);
    }

    /* JADX INFO: renamed from: c */
    public final String m81677c() {
        return this.f84754c;
    }

    /* JADX INFO: renamed from: d */
    public final long m81678d() {
        return this.f84752a;
    }

    /* JADX INFO: renamed from: e */
    public final double m81679e() {
        return this.f84755d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C16013g)) {
            return false;
        }
        C16013g c16013g = (C16013g) obj;
        return this.f84752a == c16013g.f84752a && C15526s.m79938b(this.f84753b, c16013g.f84753b) && C15526s.m79938b(this.f84754c, c16013g.f84754c) && Double.compare(this.f84755d, c16013g.f84755d) == 0 && Double.compare(this.f84756e, c16013g.f84756e) == 0 && this.f84757f == c16013g.f84757f;
    }

    /* JADX INFO: renamed from: f */
    public final double m81680f() {
        return this.f84756e;
    }

    /* JADX INFO: renamed from: g */
    public final String m81681g() {
        return this.f84753b;
    }

    /* JADX INFO: renamed from: h */
    public final long m81682h() {
        return this.f84757f;
    }

    public int hashCode() {
        return (((((((((Long.hashCode(this.f84752a) * 31) + this.f84753b.hashCode()) * 31) + this.f84754c.hashCode()) * 31) + Double.hashCode(this.f84755d)) * 31) + Double.hashCode(this.f84756e)) * 31) + Long.hashCode(this.f84757f);
    }

    public String toString() {
        return "NavigationHistoryEntity(id=" + this.f84752a + ", name=" + this.f84753b + ", address=" + this.f84754c + ", latitude=" + this.f84755d + ", longitude=" + this.f84756e + ", timestamp=" + this.f84757f + ")";
    }

    public /* synthetic */ C16013g(long j10, String str, String str2, double d10, double d11, long j11, int i10, C15509j c15509j) {
        this((i10 & 1) != 0 ? 0L : j10, str, str2, d10, d11, j11);
    }
}
