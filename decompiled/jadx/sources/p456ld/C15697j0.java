package p456ld;

/* JADX INFO: renamed from: ld.j0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C15697j0 {

    /* JADX INFO: renamed from: a */
    public long f83814a;

    /* JADX INFO: renamed from: b */
    public long f83815b;

    /* JADX INFO: renamed from: c */
    public long f83816c;

    /* JADX INFO: renamed from: d */
    public final ThreadLocal<Long> f83817d = new ThreadLocal<>();

    public C15697j0(long j10) {
        m80558g(j10);
    }

    /* JADX INFO: renamed from: f */
    public static long m80551f(long j10) {
        return (j10 * 1000000) / 90000;
    }

    /* JADX INFO: renamed from: h */
    public static long m80552h(long j10) {
        return (j10 * 90000) / 1000000;
    }

    /* JADX INFO: renamed from: a */
    public synchronized long m80553a(long j10) {
        if (j10 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        try {
            if (this.f83815b == -9223372036854775807L) {
                long jLongValue = this.f83814a;
                if (jLongValue == 9223372036854775806L) {
                    jLongValue = ((Long) C15678a.m80393e(this.f83817d.get())).longValue();
                }
                this.f83815b = jLongValue - j10;
                notifyAll();
            }
            this.f83816c = j10;
            return j10 + this.f83815b;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: b */
    public synchronized long m80554b(long j10) {
        if (j10 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        try {
            long j11 = this.f83816c;
            if (j11 != -9223372036854775807L) {
                long jM80552h = m80552h(j11);
                long j12 = (4294967296L + jM80552h) / 8589934592L;
                long j13 = ((j12 - 1) * 8589934592L) + j10;
                j10 += j12 * 8589934592L;
                if (Math.abs(j13 - jM80552h) < Math.abs(j10 - jM80552h)) {
                    j10 = j13;
                }
            }
            return m80553a(m80551f(j10));
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: c */
    public synchronized long m80555c() {
        long j10;
        j10 = this.f83814a;
        if (j10 == Long.MAX_VALUE || j10 == 9223372036854775806L) {
            j10 = -9223372036854775807L;
        }
        return j10;
    }

    /* JADX INFO: renamed from: d */
    public synchronized long m80556d() {
        long j10;
        try {
            j10 = this.f83816c;
        } catch (Throwable th2) {
            throw th2;
        }
        return j10 != -9223372036854775807L ? j10 + this.f83815b : m80555c();
    }

    /* JADX INFO: renamed from: e */
    public synchronized long m80557e() {
        return this.f83815b;
    }

    /* JADX INFO: renamed from: g */
    public synchronized void m80558g(long j10) {
        this.f83814a = j10;
        this.f83815b = j10 == Long.MAX_VALUE ? 0L : -9223372036854775807L;
        this.f83816c = -9223372036854775807L;
    }
}
