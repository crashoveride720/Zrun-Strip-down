package com.google.android.gms.internal.ads;

import android.media.AudioTrack;
import android.os.Build;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes4.dex */
public final class wt5 {

    /* JADX INFO: renamed from: A */
    public boolean f59323A;

    /* JADX INFO: renamed from: B */
    public long f59324B;

    /* JADX INFO: renamed from: a */
    public final vt5 f59325a;

    /* JADX INFO: renamed from: b */
    public final zp1 f59326b;

    /* JADX INFO: renamed from: c */
    public final long[] f59327c;

    /* JADX INFO: renamed from: d */
    public final AudioTrack f59328d;

    /* JADX INFO: renamed from: e */
    public final int f59329e;

    /* JADX INFO: renamed from: f */
    public final long f59330f;

    /* JADX INFO: renamed from: g */
    public final boolean f59331g;

    /* JADX INFO: renamed from: h */
    public final us5 f59332h;

    /* JADX INFO: renamed from: i */
    public float f59333i;

    /* JADX INFO: renamed from: j */
    public long f59334j;

    /* JADX INFO: renamed from: k */
    public long f59335k;

    /* JADX INFO: renamed from: l */
    public long f59336l;

    /* JADX INFO: renamed from: m */
    public Method f59337m;

    /* JADX INFO: renamed from: n */
    public long f59338n;

    /* JADX INFO: renamed from: o */
    public long f59339o;

    /* JADX INFO: renamed from: p */
    public long f59340p;

    /* JADX INFO: renamed from: q */
    public long f59341q;

    /* JADX INFO: renamed from: r */
    public long f59342r;

    /* JADX INFO: renamed from: s */
    public int f59343s;

    /* JADX INFO: renamed from: t */
    public int f59344t;

    /* JADX INFO: renamed from: u */
    public long f59345u;

    /* JADX INFO: renamed from: v */
    public long f59346v;

    /* JADX INFO: renamed from: w */
    public long f59347w;

    /* JADX INFO: renamed from: x */
    public long f59348x;

    /* JADX INFO: renamed from: y */
    public long f59349y;

    /* JADX INFO: renamed from: z */
    public long f59350z;

    public wt5(vt5 vt5Var, zp1 zp1Var, AudioTrack audioTrack, int i10, int i11, int i12) {
        this.f59325a = vt5Var;
        this.f59326b = zp1Var;
        this.f59328d = audioTrack;
        try {
            this.f59337m = AudioTrack.class.getMethod("getLatency", null);
        } catch (NoSuchMethodException unused) {
        }
        this.f59327c = new long[10];
        this.f59350z = -9223372036854775807L;
        this.f59349y = -9223372036854775807L;
        this.f59332h = new us5(audioTrack, vt5Var);
        int sampleRate = audioTrack.getSampleRate();
        this.f59329e = sampleRate;
        boolean zM52710e = m93.m52710e(i10);
        this.f59331g = zM52710e;
        this.f59330f = zM52710e ? m93.m52700U(i12 / i11, sampleRate) : -9223372036854775807L;
        this.f59341q = 0L;
        this.f59342r = 0L;
        this.f59323A = false;
        this.f59324B = 0L;
        this.f59345u = -9223372036854775807L;
        this.f59346v = -9223372036854775807L;
        this.f59339o = 0L;
        this.f59338n = 0L;
        this.f59333i = 1.0f;
        this.f59334j = -9223372036854775807L;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x002d  */
    /* JADX INFO: renamed from: a */
    public final long m57592a(long j10) {
        long j11;
        Method method;
        AudioTrack audioTrack = this.f59328d;
        audioTrack.getClass();
        long j12 = 1000;
        if (audioTrack.getPlayState() == 3) {
            long jZzc = this.f59326b.zzc() / 1000;
            if (jZzc - this.f59336l >= 30000) {
                long jM57601j = m57601j();
                if (jM57601j != 0) {
                    long[] jArr = this.f59327c;
                    jArr[this.f59343s] = m93.m52705Z(jM57601j, this.f59333i) - jZzc;
                    this.f59343s = (this.f59343s + 1) % 10;
                    int i10 = this.f59344t;
                    if (i10 < 10) {
                        this.f59344t = i10 + 1;
                    }
                    this.f59336l = jZzc;
                    this.f59335k = 0L;
                    int i11 = 0;
                    while (true) {
                        int i12 = this.f59344t;
                        if (i11 >= i12) {
                            break;
                        }
                        this.f59335k += jArr[i11] / ((long) i12);
                        i11++;
                        j12 = j12;
                    }
                } else {
                    j11 = 1000;
                }
            }
            j11 = j12;
            long j13 = this.f59338n;
            if (this.f59331g && (method = this.f59337m) != null && jZzc - this.f59339o >= 500000) {
                try {
                    Integer num = (Integer) method.invoke(audioTrack, null);
                    String str = m93.f52494a;
                    long jIntValue = (((long) num.intValue()) * j11) - this.f59330f;
                    this.f59338n = jIntValue;
                    long jMax = Math.max(jIntValue, 0L);
                    this.f59338n = jMax;
                    if (jMax > 10000000) {
                        this.f59325a.mo50438a(jMax);
                        this.f59338n = 0L;
                    }
                } catch (Exception unused) {
                    this.f59337m = null;
                }
                this.f59339o = jZzc;
            }
            this.f59332h.m56685a(jZzc, this.f59333i, m57599h(jZzc), j13 != this.f59338n);
        } else {
            j11 = 1000;
        }
        long jZzc2 = this.f59326b.zzc() / j11;
        us5 us5Var = this.f59332h;
        boolean zM56686b = us5Var.m56686b();
        long jM56689e = zM56686b ? us5Var.m56689e(jZzc2, this.f59333i) : m57599h(jZzc2);
        long jM52700U = m93.m52700U(j10, this.f59329e);
        if (jM56689e >= jM52700U) {
            m57600i();
            us5Var.m56688d();
            return jM52700U;
        }
        int playState = audioTrack.getPlayState();
        if (playState == 3) {
            if (zM56686b || !us5Var.m56687c()) {
                m57598g(jM56689e);
            }
            long j14 = this.f59350z;
            if (j14 != -9223372036854775807L) {
                long j15 = jM56689e - this.f59349y;
                long jM52704Y = m93.m52704Y(jZzc2 - j14, this.f59333i);
                long j16 = this.f59349y + jM52704Y;
                long jAbs = Math.abs(j16 - jM56689e);
                if (j15 != 0 && jAbs < 1000000) {
                    long j17 = (jM52704Y * 10) / 100;
                    jM56689e = Math.max(j16 - j17, Math.min(jM56689e, j16 + j17));
                }
            }
            this.f59350z = jZzc2;
            this.f59349y = jM56689e;
        } else if (playState == 1) {
            m57598g(jM56689e);
            return jM56689e;
        }
        return jM56689e;
    }

    /* JADX INFO: renamed from: b */
    public final void m57593b() {
        if (this.f59345u != -9223372036854775807L) {
            this.f59345u = m93.m52699T(this.f59326b.mo49557p());
        }
        this.f59334j = m57601j();
        this.f59332h.m56688d();
    }

    /* JADX INFO: renamed from: c */
    public final boolean m57594c() {
        AudioTrack audioTrack = this.f59328d;
        audioTrack.getClass();
        return audioTrack.getPlayState() == 3;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m57595d(long j10) {
        return this.f59346v != -9223372036854775807L && j10 > 0 && this.f59326b.mo49557p() - this.f59346v >= 200;
    }

    /* JADX INFO: renamed from: e */
    public final void m57596e(long j10) {
        this.f59347w = m57602k();
        this.f59345u = m93.m52699T(this.f59326b.mo49557p());
        this.f59348x = j10;
    }

    /* JADX INFO: renamed from: f */
    public final void m57597f() {
        m57600i();
        if (this.f59345u == -9223372036854775807L) {
            this.f59332h.m56688d();
        }
        this.f59347w = m57602k();
    }

    /* JADX INFO: renamed from: g */
    public final void m57598g(long j10) {
        long j11 = this.f59334j;
        if (j11 == -9223372036854775807L || j10 < j11) {
            return;
        }
        long jM52705Z = m93.m52705Z(j10 - j11, this.f59333i);
        zp1 zp1Var = this.f59326b;
        long jMo49556k = zp1Var.mo49556k() - m93.m52698S(jM52705Z);
        this.f59334j = -9223372036854775807L;
        this.f59325a.mo50439b(jMo49556k);
    }

    /* JADX INFO: renamed from: h */
    public final long m57599h(long j10) {
        long jM52704Y;
        if (this.f59344t == 0) {
            jM52704Y = this.f59345u != -9223372036854775807L ? m93.m52700U(m57603l(), this.f59329e) : m57601j();
        } else {
            jM52704Y = m93.m52704Y(j10 + this.f59335k, this.f59333i);
        }
        long jMax = Math.max(0L, jM52704Y - this.f59338n);
        return this.f59345u != -9223372036854775807L ? Math.min(m93.m52700U(this.f59348x, this.f59329e), jMax) : jMax;
    }

    /* JADX INFO: renamed from: i */
    public final void m57600i() {
        this.f59335k = 0L;
        this.f59344t = 0;
        this.f59343s = 0;
        this.f59336l = 0L;
        this.f59349y = -9223372036854775807L;
        this.f59350z = -9223372036854775807L;
    }

    /* JADX INFO: renamed from: j */
    public final long m57601j() {
        return m93.m52700U(m57602k(), this.f59329e);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0064  */
    /* JADX INFO: renamed from: k */
    public final long m57602k() {
        if (this.f59345u != -9223372036854775807L) {
            return Math.min(this.f59348x, m57603l());
        }
        long jMo49557p = this.f59326b.mo49557p();
        if (jMo49557p - this.f59340p >= 5) {
            AudioTrack audioTrack = this.f59328d;
            audioTrack.getClass();
            int playState = audioTrack.getPlayState();
            if (playState != 1) {
                long playbackHeadPosition = ((long) audioTrack.getPlaybackHeadPosition()) & 4294967295L;
                if (Build.VERSION.SDK_INT > 29) {
                    if (this.f59341q > playbackHeadPosition) {
                        this.f59342r++;
                    }
                    this.f59341q = playbackHeadPosition;
                } else if (playbackHeadPosition != 0 || this.f59341q <= 0 || playState != 3) {
                    this.f59346v = -9223372036854775807L;
                    if (this.f59341q > playbackHeadPosition) {
                        this.f59342r++;
                    }
                    this.f59341q = playbackHeadPosition;
                } else if (this.f59346v == -9223372036854775807L) {
                    this.f59346v = jMo49557p;
                }
            }
            this.f59340p = jMo49557p;
        }
        return this.f59341q + this.f59324B + (this.f59342r << 32);
    }

    /* JADX INFO: renamed from: l */
    public final long m57603l() {
        AudioTrack audioTrack = this.f59328d;
        audioTrack.getClass();
        if (audioTrack.getPlayState() == 2) {
            return this.f59347w;
        }
        return this.f59347w + m93.m52701V(m93.m52704Y(m93.m52699T(this.f59326b.mo49557p()) - this.f59345u, this.f59333i), this.f59329e);
    }
}
