package p363h7;

import p029b7.C1525f;
import p029b7.C1536q;
import p490n6.C16412h0;
import p490n6.C16418l;
import p490n6.C16419m;

/* JADX INFO: renamed from: h7.a */
/* JADX INFO: loaded from: classes.dex */
public final class C14177a {

    /* JADX INFO: renamed from: a */
    public static final C16418l.c<Integer> f78277a = new C16418l.c<>(-1);

    /* JADX INFO: renamed from: b */
    public static final C16418l.c<Long> f78278b = new C16418l.c<>(-1L);

    /* JADX INFO: renamed from: c */
    public static final C16418l.c<Double> f78279c = new C16418l.c<>(Double.valueOf(-1.0d));

    /* JADX INFO: renamed from: d */
    public static final C16418l.c<Integer> f78280d = new C16418l.c<>(2);

    /* JADX INFO: renamed from: a */
    public static final int m74602a(C1536q c1536q) {
        return ((Number) C16419m.m82638b(c1536q, f78277a)).intValue();
    }

    /* JADX INFO: renamed from: b */
    public static final long m74603b(C1536q c1536q) {
        return ((Number) C16419m.m82638b(c1536q, f78278b)).longValue();
    }

    /* JADX INFO: renamed from: c */
    public static final int m74604c(C1536q c1536q) {
        return ((Number) C16419m.m82638b(c1536q, f78280d)).intValue();
    }

    /* JADX INFO: renamed from: d */
    public static final double m74605d(C1536q c1536q) {
        return ((Number) C16419m.m82638b(c1536q, f78279c)).doubleValue();
    }

    /* JADX INFO: renamed from: e */
    public static final C1525f.a m74606e(C1525f.a aVar, long j10) {
        if (j10 < 0) {
            C16412h0.m82600a("frameMicros must be >= 0.");
            return null;
        }
        aVar.m8046h("coil#videoFrameMicros", String.valueOf(j10));
        aVar.m8044f().m82635b(f78278b, Long.valueOf(j10));
        return aVar;
    }

    /* JADX INFO: renamed from: f */
    public static final C1525f.a m74607f(C1525f.a aVar, long j10) {
        return m74606e(aVar, ((long) 1000) * j10);
    }
}
