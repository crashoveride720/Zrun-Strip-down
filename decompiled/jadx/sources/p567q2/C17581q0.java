package p567q2;

/* JADX INFO: renamed from: q2.q0 */
/* JADX INFO: loaded from: classes.dex */
public final class C17581q0 extends Exception {

    /* JADX INFO: renamed from: a */
    public final long f89703a;

    public C17581q0(String str) {
        this(str, -9223372036854775807L);
    }

    /* JADX INFO: renamed from: a */
    public static C17581q0 m85838a(Exception exc) {
        return m85839b(exc, -9223372036854775807L);
    }

    /* JADX INFO: renamed from: b */
    public static C17581q0 m85839b(Exception exc, long j10) {
        return exc instanceof C17581q0 ? (C17581q0) exc : new C17581q0(exc, j10);
    }

    public C17581q0(String str, long j10) {
        super(str);
        this.f89703a = j10;
    }

    public C17581q0(Throwable th2) {
        this(th2, -9223372036854775807L);
    }

    public C17581q0(Throwable th2, long j10) {
        super(th2);
        this.f89703a = j10;
    }
}
