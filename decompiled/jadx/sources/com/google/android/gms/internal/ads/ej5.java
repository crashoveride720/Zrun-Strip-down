package com.google.android.gms.internal.ads;

import android.os.SystemClock;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: loaded from: classes4.dex */
public final class ej5 {

    /* JADX INFO: renamed from: a */
    public final long f46980a;

    /* JADX INFO: renamed from: b */
    public final long f46981b;

    /* JADX INFO: renamed from: c */
    public long f46982c = -9223372036854775807L;

    /* JADX INFO: renamed from: d */
    public long f46983d = -9223372036854775807L;

    /* JADX INFO: renamed from: f */
    public long f46985f = -9223372036854775807L;

    /* JADX INFO: renamed from: g */
    public long f46986g = -9223372036854775807L;

    /* JADX INFO: renamed from: j */
    public float f46989j = 0.97f;

    /* JADX INFO: renamed from: i */
    public float f46988i = 1.03f;

    /* JADX INFO: renamed from: k */
    public float f46990k = 1.0f;

    /* JADX INFO: renamed from: l */
    public long f46991l = -9223372036854775807L;

    /* JADX INFO: renamed from: e */
    public long f46984e = -9223372036854775807L;

    /* JADX INFO: renamed from: h */
    public long f46987h = -9223372036854775807L;

    /* JADX INFO: renamed from: m */
    public long f46992m = -9223372036854775807L;

    /* JADX INFO: renamed from: n */
    public long f46993n = -9223372036854775807L;

    public /* synthetic */ ej5(float f10, float f11, long j10, float f12, long j11, long j12, float f13, byte[] bArr) {
        this.f46980a = j11;
        this.f46981b = j12;
    }

    /* JADX INFO: renamed from: g */
    public static long m48745g(long j10, long j11, float f10) {
        return (long) ((j10 * 0.999f) + (j11 * 9.999871E-4f));
    }

    /* JADX INFO: renamed from: a */
    public final void m48746a(C9178l4 c9178l4) {
        long j10 = c9178l4.f51814a;
        this.f46982c = m93.m52699T(-9223372036854775807L);
        this.f46985f = m93.m52699T(-9223372036854775807L);
        this.f46986g = m93.m52699T(-9223372036854775807L);
        this.f46989j = 0.97f;
        this.f46988i = 1.03f;
        m48751f();
    }

    /* JADX INFO: renamed from: b */
    public final void m48747b(long j10) {
        this.f46983d = j10;
        m48751f();
    }

    /* JADX INFO: renamed from: c */
    public final void m48748c() {
        long j10 = this.f46987h;
        if (j10 == -9223372036854775807L) {
            return;
        }
        long j11 = j10 + this.f46981b;
        this.f46987h = j11;
        long j12 = this.f46986g;
        if (j12 != -9223372036854775807L && j11 > j12) {
            this.f46987h = j12;
        }
        this.f46991l = -9223372036854775807L;
    }

    /* JADX INFO: renamed from: d */
    public final float m48749d(long j10, long j11) {
        long j12;
        if (this.f46982c == -9223372036854775807L) {
            return 1.0f;
        }
        long j13 = j10 - j11;
        long j14 = this.f46992m;
        if (j14 == -9223372036854775807L) {
            this.f46992m = j13;
            this.f46993n = 0L;
        } else {
            long jMax = Math.max(j13, m48745g(j14, j13, 0.999f));
            this.f46992m = jMax;
            this.f46993n = m48745g(this.f46993n, Math.abs(j13 - jMax), 0.999f);
        }
        if (this.f46991l != -9223372036854775807L && SystemClock.elapsedRealtime() - this.f46991l < 1000) {
            return this.f46990k;
        }
        this.f46991l = SystemClock.elapsedRealtime();
        long j15 = this.f46992m + (this.f46993n * 3);
        if (this.f46987h > j15) {
            float fM52699T = m93.m52699T(1000L);
            long[] jArr = {j15, this.f46984e, this.f46987h - (((long) ((this.f46990k - 1.0f) * fM52699T)) + ((long) ((this.f46988i - 1.0f) * fM52699T)))};
            j12 = jArr[0];
            for (int i10 = 1; i10 < 3; i10++) {
                long j16 = jArr[i10];
                if (j16 > j12) {
                    j12 = j16;
                }
            }
            this.f46987h = j12;
        } else {
            long jMax2 = j10 - ((long) (Math.max(LlmConfig.TEMPERATURE_MIN, this.f46990k - 1.0f) / 1.0E-7f));
            long j17 = this.f46987h;
            String str = m93.f52494a;
            long jMax3 = Math.max(j17, Math.min(jMax2, j15));
            this.f46987h = jMax3;
            long j18 = this.f46986g;
            if (j18 == -9223372036854775807L || jMax3 <= j18) {
                j12 = jMax3;
            } else {
                this.f46987h = j18;
                j12 = j18;
            }
        }
        long j19 = j10 - j12;
        if (Math.abs(j19) < this.f46980a) {
            this.f46990k = 1.0f;
            return 1.0f;
        }
        float fMax = Math.max(this.f46989j, Math.min((j19 * 1.0E-7f) + 1.0f, this.f46988i));
        this.f46990k = fMax;
        return fMax;
    }

    /* JADX INFO: renamed from: e */
    public final long m48750e() {
        return this.f46987h;
    }

    /* JADX INFO: renamed from: f */
    public final void m48751f() {
        long j10;
        long j11 = this.f46982c;
        if (j11 != -9223372036854775807L) {
            j10 = this.f46983d;
            if (j10 == -9223372036854775807L) {
                long j12 = this.f46985f;
                if (j12 != -9223372036854775807L && j11 < j12) {
                    j11 = j12;
                }
                j10 = this.f46986g;
                if (j10 == -9223372036854775807L || j11 <= j10) {
                    j10 = j11;
                }
            }
        } else {
            j10 = -9223372036854775807L;
        }
        if (this.f46984e == j10) {
            return;
        }
        this.f46984e = j10;
        this.f46987h = j10;
        this.f46992m = -9223372036854775807L;
        this.f46993n = -9223372036854775807L;
        this.f46991l = -9223372036854775807L;
    }
}
