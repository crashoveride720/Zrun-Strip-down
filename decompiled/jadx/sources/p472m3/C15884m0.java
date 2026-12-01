package p472m3;

/* JADX INFO: renamed from: m3.m0 */
/* JADX INFO: loaded from: classes.dex */
public final class C15884m0 implements InterfaceC15878j0 {

    /* JADX INFO: renamed from: a */
    public final long f84300a;

    /* JADX INFO: renamed from: b */
    public final long f84301b;

    public C15884m0(long j10, long j11) {
        this.f84300a = j10;
        this.f84301b = j11;
    }

    @Override // p472m3.InterfaceC15878j0
    /* JADX INFO: renamed from: b */
    public InterfaceC15878j0.a mo72628b(long j10) {
        return new InterfaceC15878j0.a(new C15880k0(j10, this.f84301b));
    }

    @Override // p472m3.InterfaceC15878j0
    /* JADX INFO: renamed from: d */
    public boolean mo72629d() {
        return true;
    }

    @Override // p472m3.InterfaceC15878j0
    /* JADX INFO: renamed from: f */
    public long mo72506f() {
        return this.f84300a;
    }

    public C15884m0(long j10) {
        this(j10, 0L);
    }
}
