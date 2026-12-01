package pa;

/* JADX INFO: renamed from: pa.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C17433b {

    /* JADX INFO: renamed from: a */
    public final long f88991a;

    public /* synthetic */ C17433b(long j10) {
        this.f88991a = j10;
    }

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ C17433b m85254a(long j10) {
        return new C17433b(j10);
    }

    /* JADX INFO: renamed from: b */
    public static long m85255b(long j10) {
        return j10;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m85256c(long j10, Object obj) {
        return (obj instanceof C17433b) && j10 == ((C17433b) obj).m85259f();
    }

    /* JADX INFO: renamed from: d */
    public static int m85257d(long j10) {
        return Long.hashCode(j10);
    }

    /* JADX INFO: renamed from: e */
    public static String m85258e(long j10) {
        return "CacheValidTime(value=" + j10 + ')';
    }

    public boolean equals(Object obj) {
        return m85256c(this.f88991a, obj);
    }

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ long m85259f() {
        return this.f88991a;
    }

    public int hashCode() {
        return m85257d(this.f88991a);
    }

    public String toString() {
        return m85258e(this.f88991a);
    }
}
