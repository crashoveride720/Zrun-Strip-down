package p472m3;

/* JADX INFO: renamed from: m3.i */
/* JADX INFO: loaded from: classes.dex */
public class C15875i implements InterfaceC15878j0 {

    /* JADX INFO: renamed from: a */
    public final long f84248a;

    /* JADX INFO: renamed from: b */
    public final long f84249b;

    /* JADX INFO: renamed from: c */
    public final int f84250c;

    /* JADX INFO: renamed from: d */
    public final long f84251d;

    /* JADX INFO: renamed from: e */
    public final int f84252e;

    /* JADX INFO: renamed from: f */
    public final long f84253f;

    /* JADX INFO: renamed from: g */
    public final boolean f84254g;

    public C15875i(long j10, long j11, int i10, int i11, boolean z10) {
        this.f84248a = j10;
        this.f84249b = j11;
        this.f84250c = i11 == -1 ? 1 : i11;
        this.f84252e = i10;
        this.f84254g = z10;
        if (j10 == -1) {
            this.f84251d = -1L;
            this.f84253f = -9223372036854775807L;
        } else {
            this.f84251d = j10 - j11;
            this.f84253f = m81214i(j10, j11, i10);
        }
    }

    /* JADX INFO: renamed from: i */
    public static long m81214i(long j10, long j11, int i10) {
        return (Math.max(0L, j10 - j11) * 8000000) / ((long) i10);
    }

    /* JADX INFO: renamed from: a */
    public final long m81215a(long j10) {
        long j11 = (j10 * ((long) this.f84252e)) / 8000000;
        int i10 = this.f84250c;
        long jMin = (j11 / ((long) i10)) * ((long) i10);
        long j12 = this.f84251d;
        if (j12 != -1) {
            jMin = Math.min(jMin, j12 - ((long) i10));
        }
        return this.f84249b + Math.max(jMin, 0L);
    }

    @Override // p472m3.InterfaceC15878j0
    /* JADX INFO: renamed from: b */
    public InterfaceC15878j0.a mo72628b(long j10) {
        if (this.f84251d == -1 && !this.f84254g) {
            return new InterfaceC15878j0.a(new C15880k0(0L, this.f84249b));
        }
        long jM81215a = m81215a(j10);
        long jM81216g = m81216g(jM81215a);
        C15880k0 c15880k0 = new C15880k0(jM81216g, jM81215a);
        if (this.f84251d != -1 && jM81216g < j10) {
            int i10 = this.f84250c;
            if (((long) i10) + jM81215a < this.f84248a) {
                long j11 = jM81215a + ((long) i10);
                return new InterfaceC15878j0.a(c15880k0, new C15880k0(m81216g(j11), j11));
            }
        }
        return new InterfaceC15878j0.a(c15880k0);
    }

    @Override // p472m3.InterfaceC15878j0
    /* JADX INFO: renamed from: d */
    public boolean mo72629d() {
        return this.f84251d != -1 || this.f84254g;
    }

    @Override // p472m3.InterfaceC15878j0
    /* JADX INFO: renamed from: f */
    public long mo72506f() {
        return this.f84253f;
    }

    /* JADX INFO: renamed from: g */
    public long m81216g(long j10) {
        return m81214i(j10, this.f84249b, this.f84252e);
    }
}
