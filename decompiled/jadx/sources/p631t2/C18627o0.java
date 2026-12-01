package p631t2;

/* JADX INFO: renamed from: t2.o0 */
/* JADX INFO: loaded from: classes.dex */
public final class C18627o0 {

    /* JADX INFO: renamed from: a */
    public long f94489a;

    /* JADX INFO: renamed from: b */
    public long f94490b;

    /* JADX INFO: renamed from: c */
    public long f94491c;

    /* JADX INFO: renamed from: d */
    public final ThreadLocal<Long> f94492d = new ThreadLocal<>();

    public C18627o0(long j10) {
        m90232i(j10);
    }

    /* JADX INFO: renamed from: h */
    public static long m90223h(long j10) {
        return C18643w0.m90393V0(j10, 1000000L, 90000L);
    }

    /* JADX INFO: renamed from: j */
    public static long m90224j(long j10) {
        return C18643w0.m90393V0(j10, 90000L, 1000000L);
    }

    /* JADX INFO: renamed from: a */
    public synchronized long m90225a(long j10) {
        if (j10 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        try {
            if (!m90231g()) {
                long jLongValue = this.f94489a;
                if (jLongValue == 9223372036854775806L) {
                    jLongValue = ((Long) C18598a.m90016e(this.f94492d.get())).longValue();
                }
                this.f94490b = jLongValue - j10;
                notifyAll();
            }
            this.f94491c = j10;
            return j10 + this.f94490b;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: b */
    public synchronized long m90226b(long j10) {
        if (j10 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        try {
            long j11 = this.f94491c;
            if (j11 != -9223372036854775807L) {
                long jM90224j = m90224j(j11);
                long j12 = (4294967296L + jM90224j) / 8589934592L;
                long j13 = ((j12 - 1) * 8589934592L) + j10;
                j10 += j12 * 8589934592L;
                if (Math.abs(j13 - jM90224j) < Math.abs(j10 - jM90224j)) {
                    j10 = j13;
                }
            }
            return m90225a(m90223h(j10));
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: c */
    public synchronized long m90227c(long j10) {
        if (j10 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        try {
            long j11 = this.f94491c;
            if (j11 != -9223372036854775807L) {
                long jM90224j = m90224j(j11);
                long j12 = jM90224j / 8589934592L;
                long j13 = (j12 * 8589934592L) + j10;
                j10 += (j12 + 1) * 8589934592L;
                if (j13 >= jM90224j) {
                    j10 = j13;
                }
            }
            return m90225a(m90223h(j10));
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: d */
    public synchronized long m90228d() {
        long j10;
        j10 = this.f94489a;
        if (j10 == Long.MAX_VALUE || j10 == 9223372036854775806L) {
            j10 = -9223372036854775807L;
        }
        return j10;
    }

    /* JADX INFO: renamed from: e */
    public synchronized long m90229e() {
        long j10;
        try {
            j10 = this.f94491c;
        } catch (Throwable th2) {
            throw th2;
        }
        return j10 != -9223372036854775807L ? j10 + this.f94490b : m90228d();
    }

    /* JADX INFO: renamed from: f */
    public synchronized long m90230f() {
        return this.f94490b;
    }

    /* JADX INFO: renamed from: g */
    public synchronized boolean m90231g() {
        return this.f94490b != -9223372036854775807L;
    }

    /* JADX INFO: renamed from: i */
    public synchronized void m90232i(long j10) {
        this.f94489a = j10;
        this.f94490b = j10 == Long.MAX_VALUE ? 0L : -9223372036854775807L;
        this.f94491c = -9223372036854775807L;
    }
}
