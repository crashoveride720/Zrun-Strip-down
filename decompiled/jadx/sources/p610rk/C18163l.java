package p610rk;

/* JADX INFO: renamed from: rk.l */
/* JADX INFO: loaded from: classes5.dex */
public final class C18163l {

    /* JADX INFO: renamed from: a */
    public final double f93262a;

    /* JADX INFO: renamed from: b */
    public final double f93263b;

    /* JADX INFO: renamed from: c */
    public final long f93264c;

    public C18163l(double d10, double d11, long j10) {
        this.f93262a = d10;
        this.f93263b = d11;
        this.f93264c = j10;
    }

    /* JADX INFO: renamed from: a */
    public final double m88476a() {
        return this.f93262a;
    }

    /* JADX INFO: renamed from: b */
    public final double m88477b() {
        return this.f93263b;
    }

    /* JADX INFO: renamed from: c */
    public final long m88478c() {
        return this.f93264c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C18163l)) {
            return false;
        }
        C18163l c18163l = (C18163l) obj;
        return Double.compare(this.f93262a, c18163l.f93262a) == 0 && Double.compare(this.f93263b, c18163l.f93263b) == 0 && this.f93264c == c18163l.f93264c;
    }

    public int hashCode() {
        return (((Double.hashCode(this.f93262a) * 31) + Double.hashCode(this.f93263b)) * 31) + Long.hashCode(this.f93264c);
    }

    public String toString() {
        return "SportTrackPoint(latitude=" + this.f93262a + ", longitude=" + this.f93263b + ", time=" + this.f93264c + ")";
    }
}
