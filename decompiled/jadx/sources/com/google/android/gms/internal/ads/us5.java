package com.google.android.gms.internal.ads;

import android.media.AudioTrack;
import java.util.HashSet;

/* JADX INFO: loaded from: classes4.dex */
public final class us5 {

    /* JADX INFO: renamed from: a */
    public final ts5 f58065a;

    /* JADX INFO: renamed from: b */
    public final int f58066b;

    /* JADX INFO: renamed from: c */
    public final vt5 f58067c;

    /* JADX INFO: renamed from: d */
    public int f58068d;

    /* JADX INFO: renamed from: e */
    public long f58069e;

    /* JADX INFO: renamed from: f */
    public long f58070f;

    /* JADX INFO: renamed from: g */
    public long f58071g;

    /* JADX INFO: renamed from: h */
    public long f58072h;

    /* JADX INFO: renamed from: i */
    public long f58073i;

    public us5(AudioTrack audioTrack, vt5 vt5Var) {
        this.f58065a = new ts5(audioTrack);
        this.f58066b = audioTrack.getSampleRate();
        this.f58067c = vt5Var;
        m56690f(0);
    }

    /* JADX INFO: renamed from: a */
    public final void m56685a(long j10, float f10, long j11, boolean z10) {
        boolean z11;
        int i10;
        if (z10 || j10 - this.f58071g >= this.f58070f) {
            this.f58071g = j10;
            ts5 ts5Var = this.f58065a;
            boolean zM56332a = ts5Var.m56332a();
            if (zM56332a) {
                long jM56333b = ts5Var.m56333b();
                long jM56691g = m56691g(j10, f10);
                i10 = 2;
                if (Math.abs(jM56333b - j10) > 5000000) {
                    vt5 vt5Var = this.f58067c;
                    long jM56334c = ts5Var.m56334c();
                    long jM54013f = ((ht5) vt5Var).f49484a.m54013f();
                    int length = String.valueOf(jM56334c).length();
                    int length2 = String.valueOf(jM56333b).length();
                    int length3 = String.valueOf(j10).length();
                    StringBuilder sb2 = new StringBuilder(length + 52 + length2 + 2 + length3 + 2 + String.valueOf(j11).length() + 2 + String.valueOf(jM54013f).length());
                    sb2.append("Spurious audio timestamp (system clock mismatch): ");
                    sb2.append(jM56334c);
                    sb2.append(", ");
                    sb2.append(jM56333b);
                    sb2.append(", ");
                    sb2.append(j10);
                    sb2.append(", ");
                    sb2.append(j11);
                    sb2.append(", ");
                    sb2.append(jM54013f);
                    String string = sb2.toString();
                    HashSet hashSet = C9371qa.f54885a;
                    t82.m56035c("AudioTrackAudioOutput", string);
                    m56690f(4);
                    z11 = zM56332a;
                } else if (Math.abs(jM56691g - j11) > 5000000) {
                    vt5 vt5Var2 = this.f58067c;
                    long jM56334c2 = ts5Var.m56334c();
                    long jM54013f2 = ((ht5) vt5Var2).f49484a.m54013f();
                    int length4 = String.valueOf(jM56334c2).length();
                    int length5 = String.valueOf(jM56333b).length();
                    int length6 = String.valueOf(j10).length();
                    int length7 = length4 + 54 + length5 + 2 + length6 + 2 + String.valueOf(j11).length() + 2;
                    z11 = zM56332a;
                    StringBuilder sb3 = new StringBuilder(length7 + String.valueOf(jM54013f2).length());
                    sb3.append("Spurious audio timestamp (frame position mismatch): ");
                    sb3.append(jM56334c2);
                    sb3.append(", ");
                    sb3.append(jM56333b);
                    sb3.append(", ");
                    sb3.append(j10);
                    sb3.append(", ");
                    sb3.append(j11);
                    sb3.append(", ");
                    sb3.append(jM54013f2);
                    String string2 = sb3.toString();
                    HashSet hashSet2 = C9371qa.f54885a;
                    t82.m56035c("AudioTrackAudioOutput", string2);
                    m56690f(4);
                } else {
                    z11 = zM56332a;
                    if (this.f58068d == 4) {
                        m56690f(0);
                    }
                }
            } else {
                z11 = zM56332a;
                i10 = 2;
            }
            int i11 = this.f58068d;
            if (i11 == 0) {
                if (!z11) {
                    if (j10 - this.f58069e > 500000) {
                        m56690f(3);
                        return;
                    }
                    return;
                } else {
                    if (ts5Var.m56333b() >= this.f58069e) {
                        this.f58072h = ts5Var.m56334c();
                        this.f58073i = ts5Var.m56333b();
                        m56690f(1);
                        return;
                    }
                    return;
                }
            }
            if (i11 != 1) {
                if (i11 == i10) {
                    if (z11) {
                        return;
                    }
                    m56690f(0);
                    return;
                } else {
                    if (i11 == 3 && z11) {
                        m56690f(0);
                        return;
                    }
                    return;
                }
            }
            if (!z11) {
                m56690f(0);
                return;
            }
            long jM56334c3 = ts5Var.m56334c();
            long j12 = this.f58072h;
            if (jM56334c3 > j12) {
                if (Math.abs(m56691g(j10, f10) - m56692h(j12, this.f58073i, j10, f10)) < 1000) {
                    m56690f(2);
                    return;
                }
            }
            if (j10 - this.f58069e > 2000000) {
                m56690f(3);
            } else {
                this.f58072h = ts5Var.m56334c();
                this.f58073i = ts5Var.m56333b();
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m56686b() {
        return this.f58068d == 2;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m56687c() {
        int i10 = this.f58068d;
        return i10 == 0 || i10 == 1;
    }

    /* JADX INFO: renamed from: d */
    public final void m56688d() {
        m56690f(0);
    }

    /* JADX INFO: renamed from: e */
    public final long m56689e(long j10, float f10) {
        return m56691g(j10, f10);
    }

    /* JADX INFO: renamed from: f */
    public final void m56690f(int i10) {
        this.f58068d = i10;
        long j10 = 10000;
        if (i10 == 0) {
            this.f58071g = 0L;
            this.f58072h = -1L;
            this.f58073i = -9223372036854775807L;
            this.f58069e = System.nanoTime() / 1000;
        } else {
            if (i10 == 1) {
                this.f58070f = 10000L;
                return;
            }
            j10 = (i10 == 2 || i10 == 3) ? 10000000L : 500000L;
        }
        this.f58070f = j10;
    }

    /* JADX INFO: renamed from: g */
    public final long m56691g(long j10, float f10) {
        ts5 ts5Var = this.f58065a;
        return m56692h(ts5Var.m56334c(), ts5Var.m56333b(), j10, f10);
    }

    /* JADX INFO: renamed from: h */
    public final long m56692h(long j10, long j11, long j12, float f10) {
        return m93.m52700U(j10, this.f58066b) + m93.m52704Y(j12 - j11, f10);
    }
}
