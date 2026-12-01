package p754yb;

/* JADX INFO: renamed from: yb.d */
/* JADX INFO: loaded from: classes3.dex */
public class C20585d implements InterfaceC20604w {

    /* JADX INFO: renamed from: a */
    public final long f101309a;

    /* JADX INFO: renamed from: b */
    public final long f101310b;

    /* JADX INFO: renamed from: c */
    public final int f101311c;

    /* JADX INFO: renamed from: d */
    public final long f101312d;

    /* JADX INFO: renamed from: e */
    public final int f101313e;

    /* JADX INFO: renamed from: f */
    public final long f101314f;

    /* JADX INFO: renamed from: g */
    public final boolean f101315g;

    public C20585d(long j10, long j11, int i10, int i11, boolean z10) {
        this.f101309a = j10;
        this.f101310b = j11;
        this.f101311c = i11 == -1 ? 1 : i11;
        this.f101313e = i10;
        this.f101315g = z10;
        if (j10 == -1) {
            this.f101312d = -1L;
            this.f101314f = -9223372036854775807L;
        } else {
            this.f101312d = j10 - j11;
            this.f101314f = m97085h(j10, j11, i10);
        }
    }

    /* JADX INFO: renamed from: h */
    public static long m97085h(long j10, long j11, int i10) {
        return (Math.max(0L, j10 - j11) * 8000000) / ((long) i10);
    }

    /* JADX INFO: renamed from: a */
    public final long m97086a(long j10) {
        long j11 = (j10 * ((long) this.f101313e)) / 8000000;
        int i10 = this.f101311c;
        long jMin = (j11 / ((long) i10)) * ((long) i10);
        long j12 = this.f101312d;
        if (j12 != -1) {
            jMin = Math.min(jMin, j12 - ((long) i10));
        }
        return this.f101310b + Math.max(jMin, 0L);
    }

    @Override // p754yb.InterfaceC20604w
    /* JADX INFO: renamed from: b */
    public InterfaceC20604w.a mo9217b(long j10) {
        if (this.f101312d == -1 && !this.f101315g) {
            return new InterfaceC20604w.a(new C20605x(0L, this.f101310b));
        }
        long jM97086a = m97086a(j10);
        long jM97087g = m97087g(jM97086a);
        C20605x c20605x = new C20605x(jM97087g, jM97086a);
        if (this.f101312d != -1 && jM97087g < j10) {
            int i10 = this.f101311c;
            if (((long) i10) + jM97086a < this.f101309a) {
                long j11 = jM97086a + ((long) i10);
                return new InterfaceC20604w.a(c20605x, new C20605x(m97087g(j11), j11));
            }
        }
        return new InterfaceC20604w.a(c20605x);
    }

    @Override // p754yb.InterfaceC20604w
    /* JADX INFO: renamed from: d */
    public boolean mo9218d() {
        return this.f101312d != -1 || this.f101315g;
    }

    @Override // p754yb.InterfaceC20604w
    /* JADX INFO: renamed from: f */
    public long mo9219f() {
        return this.f101314f;
    }

    /* JADX INFO: renamed from: g */
    public long m97087g(long j10) {
        return m97085h(j10, this.f101310b, this.f101313e);
    }
}
