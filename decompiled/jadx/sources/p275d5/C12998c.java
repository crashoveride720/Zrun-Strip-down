package p275d5;

/* JADX INFO: renamed from: d5.c */
/* JADX INFO: loaded from: classes.dex */
public final class C12998c {

    /* JADX INFO: renamed from: a */
    public final long f73473a;

    /* JADX INFO: renamed from: b */
    public final long f73474b;

    /* JADX INFO: renamed from: c */
    public final int f73475c;

    public C12998c(long j10, long j11, int i10) {
        this.f73473a = j10;
        this.f73474b = j11;
        this.f73475c = i10;
    }

    /* JADX INFO: renamed from: a */
    public final long m70132a() {
        return this.f73474b;
    }

    /* JADX INFO: renamed from: b */
    public final long m70133b() {
        return this.f73473a;
    }

    /* JADX INFO: renamed from: c */
    public final int m70134c() {
        return this.f73475c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C12998c)) {
            return false;
        }
        C12998c c12998c = (C12998c) obj;
        return this.f73473a == c12998c.f73473a && this.f73474b == c12998c.f73474b && this.f73475c == c12998c.f73475c;
    }

    public int hashCode() {
        return (((Long.hashCode(this.f73473a) * 31) + Long.hashCode(this.f73474b)) * 31) + Integer.hashCode(this.f73475c);
    }

    public String toString() {
        return "Topic { ".concat("TaxonomyVersion=" + this.f73473a + ", ModelVersion=" + this.f73474b + ", TopicCode=" + this.f73475c + " }");
    }
}
