package p603rc;

/* JADX INFO: renamed from: rc.q */
/* JADX INFO: loaded from: classes3.dex */
public class C18080q {

    /* JADX INFO: renamed from: a */
    public final Object f92961a;

    /* JADX INFO: renamed from: b */
    public final int f92962b;

    /* JADX INFO: renamed from: c */
    public final int f92963c;

    /* JADX INFO: renamed from: d */
    public final long f92964d;

    /* JADX INFO: renamed from: e */
    public final int f92965e;

    public C18080q(C18080q c18080q) {
        this.f92961a = c18080q.f92961a;
        this.f92962b = c18080q.f92962b;
        this.f92963c = c18080q.f92963c;
        this.f92964d = c18080q.f92964d;
        this.f92965e = c18080q.f92965e;
    }

    /* JADX INFO: renamed from: a */
    public C18080q m88220a(Object obj) {
        return this.f92961a.equals(obj) ? this : new C18080q(obj, this.f92962b, this.f92963c, this.f92964d, this.f92965e);
    }

    /* JADX INFO: renamed from: b */
    public boolean m88221b() {
        return this.f92962b != -1;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C18080q)) {
            return false;
        }
        C18080q c18080q = (C18080q) obj;
        return this.f92961a.equals(c18080q.f92961a) && this.f92962b == c18080q.f92962b && this.f92963c == c18080q.f92963c && this.f92964d == c18080q.f92964d && this.f92965e == c18080q.f92965e;
    }

    public int hashCode() {
        return ((((((((527 + this.f92961a.hashCode()) * 31) + this.f92962b) * 31) + this.f92963c) * 31) + ((int) this.f92964d)) * 31) + this.f92965e;
    }

    public C18080q(Object obj, long j10) {
        this(obj, -1, -1, j10, -1);
    }

    public C18080q(Object obj, long j10, int i10) {
        this(obj, -1, -1, j10, i10);
    }

    public C18080q(Object obj, int i10, int i11, long j10) {
        this(obj, i10, i11, j10, -1);
    }

    public C18080q(Object obj) {
        this(obj, -1L);
    }

    public C18080q(Object obj, int i10, int i11, long j10, int i12) {
        this.f92961a = obj;
        this.f92962b = i10;
        this.f92963c = i11;
        this.f92964d = j10;
        this.f92965e = i12;
    }
}
