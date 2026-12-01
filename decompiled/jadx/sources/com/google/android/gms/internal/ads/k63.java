package com.google.android.gms.internal.ads;

import java.math.RoundingMode;

/* JADX INFO: loaded from: classes4.dex */
public final class k63 {

    /* JADX INFO: renamed from: a */
    public long f51189a;

    /* JADX INFO: renamed from: b */
    public long f51190b;

    /* JADX INFO: renamed from: c */
    public long f51191c;

    /* JADX INFO: renamed from: d */
    public final ThreadLocal f51192d = new ThreadLocal();

    public k63(long j10) {
        m51672d(0L);
    }

    /* JADX INFO: renamed from: i */
    public static long m51667i(long j10) {
        return m93.m52702W(j10, 1000000L, 90000L, RoundingMode.DOWN);
    }

    /* JADX INFO: renamed from: j */
    public static long m51668j(long j10) {
        return m93.m52702W(j10, 90000L, 1000000L, RoundingMode.DOWN);
    }

    /* JADX INFO: renamed from: a */
    public final synchronized long m51669a() {
        long j10 = this.f51189a;
        if (j10 == Long.MAX_VALUE || j10 == 9223372036854775806L) {
            return -9223372036854775807L;
        }
        return j10;
    }

    /* JADX INFO: renamed from: b */
    public final synchronized long m51670b() {
        long j10;
        try {
            j10 = this.f51191c;
        } catch (Throwable th2) {
            throw th2;
        }
        return j10 != -9223372036854775807L ? j10 + this.f51190b : m51669a();
    }

    /* JADX INFO: renamed from: c */
    public final synchronized long m51671c() {
        return this.f51190b;
    }

    /* JADX INFO: renamed from: d */
    public final synchronized void m51672d(long j10) {
        this.f51189a = j10;
        this.f51190b = j10 == Long.MAX_VALUE ? 0L : -9223372036854775807L;
        this.f51191c = -9223372036854775807L;
    }

    /* JADX INFO: renamed from: e */
    public final synchronized long m51673e(long j10) {
        if (j10 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        try {
            long j11 = this.f51191c;
            if (j11 != -9223372036854775807L) {
                long jM51668j = m51668j(j11);
                long j12 = (4294967296L + jM51668j) / 8589934592L;
                long j13 = (((-1) + j12) * 8589934592L) + j10;
                j10 += j12 * 8589934592L;
                if (Math.abs(j13 - jM51668j) < Math.abs(j10 - jM51668j)) {
                    j10 = j13;
                }
            }
            return m51675g(m51667i(j10));
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: f */
    public final synchronized long m51674f(long j10) {
        if (j10 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        try {
            long j11 = this.f51191c;
            if (j11 != -9223372036854775807L) {
                long jM51668j = m51668j(j11);
                long j12 = jM51668j / 8589934592L;
                long j13 = (j12 * 8589934592L) + j10;
                j10 += (j12 + 1) * 8589934592L;
                if (j13 >= jM51668j) {
                    j10 = j13;
                }
            }
            return m51675g(m51667i(j10));
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: g */
    public final synchronized long m51675g(long j10) {
        if (j10 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        try {
            if (!m51676h()) {
                long jLongValue = this.f51189a;
                if (jLongValue == 9223372036854775806L) {
                    Long l10 = (Long) this.f51192d.get();
                    if (l10 == null) {
                        throw null;
                    }
                    jLongValue = l10.longValue();
                }
                this.f51190b = jLongValue - j10;
                notifyAll();
            }
            this.f51191c = j10;
            return j10 + this.f51190b;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: h */
    public final synchronized boolean m51676h() {
        return this.f51190b != -9223372036854775807L;
    }
}
