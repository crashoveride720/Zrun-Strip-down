package p614rp;

/* JADX INFO: renamed from: rp.n0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C18240n0 implements InterfaceC18262y0 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC18235l f93352a;

    /* JADX INFO: renamed from: b */
    public final C18231j f93353b;

    /* JADX INFO: renamed from: c */
    public C18250s0 f93354c;

    /* JADX INFO: renamed from: d */
    public int f93355d;

    /* JADX INFO: renamed from: e */
    public boolean f93356e;

    /* JADX INFO: renamed from: f */
    public long f93357f;

    public C18240n0(InterfaceC18235l interfaceC18235l) {
        interfaceC18235l.getClass();
        this.f93352a = interfaceC18235l;
        C18231j c18231jMo88656q = interfaceC18235l.mo88656q();
        this.f93353b = c18231jMo88656q;
        C18250s0 c18250s0 = c18231jMo88656q.f93333a;
        this.f93354c = c18250s0;
        this.f93355d = c18250s0 != null ? c18250s0.f93394b : -1;
    }

    @Override // p614rp.InterfaceC18262y0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f93356e = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001e, code lost:
    
        if (r3 == r4.f93394b) goto L16;
     */
    @Override // p614rp.InterfaceC18262y0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long read(C18231j c18231j, long j10) {
        C18250s0 c18250s0;
        c18231j.getClass();
        if (j10 < 0) {
            C18224g.m88587a("byteCount < 0: ", j10);
            return 0L;
        }
        if (this.f93356e) {
            C18248r0.m88772a("closed");
            return 0L;
        }
        C18250s0 c18250s1 = this.f93354c;
        if (c18250s1 != null) {
            C18250s0 c18250s2 = this.f93353b.f93333a;
            if (c18250s1 == c18250s2) {
                int i10 = this.f93355d;
                c18250s2.getClass();
            }
            C18248r0.m88772a("Peek source is invalid because upstream source was used");
            return 0L;
        }
        if (j10 == 0) {
            return 0L;
        }
        if (!this.f93352a.mo88625X(this.f93357f + 1)) {
            return -1L;
        }
        if (this.f93354c == null && (c18250s0 = this.f93353b.f93333a) != null) {
            this.f93354c = c18250s0;
            c18250s0.getClass();
            this.f93355d = c18250s0.f93394b;
        }
        long jMin = Math.min(j10, this.f93353b.size() - this.f93357f);
        this.f93353b.m88651m(c18231j, this.f93357f, jMin);
        this.f93357f += jMin;
        return jMin;
    }

    @Override // p614rp.InterfaceC18262y0
    public C18264z0 timeout() {
        return this.f93352a.timeout();
    }
}
