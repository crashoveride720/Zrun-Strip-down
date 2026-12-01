package p679vb;

import android.media.AudioTrack;
import android.os.SystemClock;
import java.lang.reflect.Method;
import p456ld.C15678a;
import p456ld.C15703m0;

/* JADX INFO: renamed from: vb.u */
/* JADX INFO: loaded from: classes3.dex */
public final class C19316u {

    /* JADX INFO: renamed from: A */
    public long f97605A;

    /* JADX INFO: renamed from: B */
    public long f97606B;

    /* JADX INFO: renamed from: C */
    public long f97607C;

    /* JADX INFO: renamed from: D */
    public boolean f97608D;

    /* JADX INFO: renamed from: E */
    public long f97609E;

    /* JADX INFO: renamed from: F */
    public long f97610F;

    /* JADX INFO: renamed from: a */
    public final a f97611a;

    /* JADX INFO: renamed from: b */
    public final long[] f97612b;

    /* JADX INFO: renamed from: c */
    public AudioTrack f97613c;

    /* JADX INFO: renamed from: d */
    public int f97614d;

    /* JADX INFO: renamed from: e */
    public int f97615e;

    /* JADX INFO: renamed from: f */
    public C19315t f97616f;

    /* JADX INFO: renamed from: g */
    public int f97617g;

    /* JADX INFO: renamed from: h */
    public boolean f97618h;

    /* JADX INFO: renamed from: i */
    public long f97619i;

    /* JADX INFO: renamed from: j */
    public float f97620j;

    /* JADX INFO: renamed from: k */
    public boolean f97621k;

    /* JADX INFO: renamed from: l */
    public long f97622l;

    /* JADX INFO: renamed from: m */
    public long f97623m;

    /* JADX INFO: renamed from: n */
    public Method f97624n;

    /* JADX INFO: renamed from: o */
    public long f97625o;

    /* JADX INFO: renamed from: p */
    public boolean f97626p;

    /* JADX INFO: renamed from: q */
    public boolean f97627q;

    /* JADX INFO: renamed from: r */
    public long f97628r;

    /* JADX INFO: renamed from: s */
    public long f97629s;

    /* JADX INFO: renamed from: t */
    public long f97630t;

    /* JADX INFO: renamed from: u */
    public long f97631u;

    /* JADX INFO: renamed from: v */
    public int f97632v;

    /* JADX INFO: renamed from: w */
    public int f97633w;

    /* JADX INFO: renamed from: x */
    public long f97634x;

    /* JADX INFO: renamed from: y */
    public long f97635y;

    /* JADX INFO: renamed from: z */
    public long f97636z;

    /* JADX INFO: renamed from: vb.u$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo93359a(int i10, long j10);

        /* JADX INFO: renamed from: b */
        void mo93360b(long j10);

        /* JADX INFO: renamed from: c */
        void mo93361c(long j10);

        /* JADX INFO: renamed from: d */
        void mo93362d(long j10, long j11, long j12, long j13);

        /* JADX INFO: renamed from: e */
        void mo93363e(long j10, long j11, long j12, long j13);
    }

    public C19316u(a aVar) {
        this.f97611a = (a) C15678a.m80393e(aVar);
        if (C15703m0.f83822a >= 18) {
            try {
                this.f97624n = AudioTrack.class.getMethod("getLatency", null);
            } catch (NoSuchMethodException unused) {
            }
        }
        this.f97612b = new long[10];
    }

    /* JADX INFO: renamed from: p */
    public static boolean m93337p(int i10) {
        if (C15703m0.f83822a < 23) {
            return i10 == 5 || i10 == 6;
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m93338a() {
        return this.f97618h && ((AudioTrack) C15678a.m80393e(this.f97613c)).getPlayState() == 2 && m93343f() == 0;
    }

    /* JADX INFO: renamed from: b */
    public final long m93339b(long j10) {
        return (j10 * 1000000) / ((long) this.f97617g);
    }

    /* JADX INFO: renamed from: c */
    public int m93340c(long j10) {
        return this.f97615e - ((int) (j10 - (m93343f() * ((long) this.f97614d))));
    }

    /* JADX INFO: renamed from: d */
    public long m93341d(boolean z10) {
        long jM93344g;
        if (((AudioTrack) C15678a.m80393e(this.f97613c)).getPlayState() == 3) {
            m93351n();
        }
        long jNanoTime = System.nanoTime() / 1000;
        C19315t c19315t = (C19315t) C15678a.m80393e(this.f97616f);
        boolean zM93329d = c19315t.m93329d();
        if (zM93329d) {
            jM93344g = m93339b(c19315t.m93327b()) + C15703m0.m80610U(jNanoTime - c19315t.m93328c(), this.f97620j);
        } else {
            jM93344g = this.f97633w == 0 ? m93344g() : this.f97622l + jNanoTime;
            if (!z10) {
                jM93344g = Math.max(0L, jM93344g - this.f97625o);
            }
        }
        if (this.f97608D != zM93329d) {
            this.f97610F = this.f97607C;
            this.f97609E = this.f97606B;
        }
        long j10 = jNanoTime - this.f97610F;
        if (j10 < 1000000) {
            long jM80610U = this.f97609E + C15703m0.m80610U(j10, this.f97620j);
            long j11 = (j10 * 1000) / 1000000;
            jM93344g = ((jM93344g * j11) + ((1000 - j11) * jM80610U)) / 1000;
        }
        if (!this.f97621k) {
            long j12 = this.f97606B;
            if (jM93344g > j12) {
                this.f97621k = true;
                this.f97611a.mo93360b(System.currentTimeMillis() - C15703m0.m80602N0(C15703m0.m80615Z(C15703m0.m80602N0(jM93344g - j12), this.f97620j)));
            }
        }
        this.f97607C = jNanoTime;
        this.f97606B = jM93344g;
        this.f97608D = zM93329d;
        return jM93344g;
    }

    /* JADX INFO: renamed from: e */
    public long m93342e(long j10) {
        return C15703m0.m80602N0(m93339b(j10 - m93343f()));
    }

    /* JADX INFO: renamed from: f */
    public final long m93343f() {
        AudioTrack audioTrack = (AudioTrack) C15678a.m80393e(this.f97613c);
        if (this.f97634x != -9223372036854775807L) {
            return Math.min(this.f97605A, this.f97636z + ((((SystemClock.elapsedRealtime() * 1000) - this.f97634x) * ((long) this.f97617g)) / 1000000));
        }
        int playState = audioTrack.getPlayState();
        if (playState == 1) {
            return 0L;
        }
        long playbackHeadPosition = ((long) audioTrack.getPlaybackHeadPosition()) & 4294967295L;
        if (this.f97618h) {
            if (playState == 2 && playbackHeadPosition == 0) {
                this.f97631u = this.f97629s;
            }
            playbackHeadPosition += this.f97631u;
        }
        if (C15703m0.f83822a <= 29) {
            if (playbackHeadPosition == 0 && this.f97629s > 0 && playState == 3) {
                if (this.f97635y == -9223372036854775807L) {
                    this.f97635y = SystemClock.elapsedRealtime();
                }
                return this.f97629s;
            }
            this.f97635y = -9223372036854775807L;
        }
        if (this.f97629s > playbackHeadPosition) {
            this.f97630t++;
        }
        this.f97629s = playbackHeadPosition;
        return playbackHeadPosition + (this.f97630t << 32);
    }

    /* JADX INFO: renamed from: g */
    public final long m93344g() {
        return m93339b(m93343f());
    }

    /* JADX INFO: renamed from: h */
    public void m93345h(long j10) {
        this.f97636z = m93343f();
        this.f97634x = SystemClock.elapsedRealtime() * 1000;
        this.f97605A = j10;
    }

    /* JADX INFO: renamed from: i */
    public boolean m93346i(long j10) {
        return j10 > m93343f() || m93338a();
    }

    /* JADX INFO: renamed from: j */
    public boolean m93347j() {
        return ((AudioTrack) C15678a.m80393e(this.f97613c)).getPlayState() == 3;
    }

    /* JADX INFO: renamed from: k */
    public boolean m93348k(long j10) {
        return this.f97635y != -9223372036854775807L && j10 > 0 && SystemClock.elapsedRealtime() - this.f97635y >= 200;
    }

    /* JADX INFO: renamed from: l */
    public boolean m93349l(long j10) {
        int playState = ((AudioTrack) C15678a.m80393e(this.f97613c)).getPlayState();
        if (this.f97618h) {
            if (playState == 2) {
                this.f97626p = false;
                return false;
            }
            if (playState == 1 && m93343f() == 0) {
                return false;
            }
        }
        boolean z10 = this.f97626p;
        boolean zM93346i = m93346i(j10);
        this.f97626p = zM93346i;
        if (z10 && !zM93346i && playState != 1) {
            this.f97611a.mo93359a(this.f97615e, C15703m0.m80602N0(this.f97619i));
        }
        return true;
    }

    /* JADX INFO: renamed from: m */
    public final void m93350m(long j10, long j11) {
        C19315t c19315t = (C19315t) C15678a.m80393e(this.f97616f);
        if (c19315t.m93330e(j10)) {
            long jM93328c = c19315t.m93328c();
            long jM93327b = c19315t.m93327b();
            if (Math.abs(jM93328c - j10) > 5000000) {
                this.f97611a.mo93363e(jM93327b, jM93328c, j10, j11);
                c19315t.m93331f();
            } else if (Math.abs(m93339b(jM93327b) - j11) <= 5000000) {
                c19315t.m93326a();
            } else {
                this.f97611a.mo93362d(jM93327b, jM93328c, j10, j11);
                c19315t.m93331f();
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m93351n() {
        long jM93344g = m93344g();
        if (jM93344g == 0) {
            return;
        }
        long jNanoTime = System.nanoTime() / 1000;
        if (jNanoTime - this.f97623m >= 30000) {
            long[] jArr = this.f97612b;
            int i10 = this.f97632v;
            jArr[i10] = jM93344g - jNanoTime;
            this.f97632v = (i10 + 1) % 10;
            int i11 = this.f97633w;
            if (i11 < 10) {
                this.f97633w = i11 + 1;
            }
            this.f97623m = jNanoTime;
            this.f97622l = 0L;
            int i12 = 0;
            while (true) {
                int i13 = this.f97633w;
                if (i12 >= i13) {
                    break;
                }
                this.f97622l += this.f97612b[i12] / ((long) i13);
                i12++;
            }
        }
        if (this.f97618h) {
            return;
        }
        m93350m(jNanoTime, jM93344g);
        m93352o(jNanoTime);
    }

    /* JADX INFO: renamed from: o */
    public final void m93352o(long j10) {
        Method method;
        if (!this.f97627q || (method = this.f97624n) == null || j10 - this.f97628r < 500000) {
            return;
        }
        try {
            long jIntValue = (((long) ((Integer) C15703m0.m80634j((Integer) method.invoke(C15678a.m80393e(this.f97613c), null))).intValue()) * 1000) - this.f97619i;
            this.f97625o = jIntValue;
            long jMax = Math.max(jIntValue, 0L);
            this.f97625o = jMax;
            if (jMax > 5000000) {
                this.f97611a.mo93361c(jMax);
                this.f97625o = 0L;
            }
        } catch (Exception unused) {
            this.f97624n = null;
        }
        this.f97628r = j10;
    }

    /* JADX INFO: renamed from: q */
    public boolean m93353q() {
        m93355s();
        if (this.f97634x != -9223372036854775807L) {
            return false;
        }
        ((C19315t) C15678a.m80393e(this.f97616f)).m93332g();
        return true;
    }

    /* JADX INFO: renamed from: r */
    public void m93354r() {
        m93355s();
        this.f97613c = null;
        this.f97616f = null;
    }

    /* JADX INFO: renamed from: s */
    public final void m93355s() {
        this.f97622l = 0L;
        this.f97633w = 0;
        this.f97632v = 0;
        this.f97623m = 0L;
        this.f97607C = 0L;
        this.f97610F = 0L;
        this.f97621k = false;
    }

    /* JADX INFO: renamed from: t */
    public void m93356t(AudioTrack audioTrack, boolean z10, int i10, int i11, int i12) {
        this.f97613c = audioTrack;
        this.f97614d = i11;
        this.f97615e = i12;
        this.f97616f = new C19315t(audioTrack);
        this.f97617g = audioTrack.getSampleRate();
        this.f97618h = z10 && m93337p(i10);
        boolean zM80645o0 = C15703m0.m80645o0(i10);
        this.f97627q = zM80645o0;
        this.f97619i = zM80645o0 ? m93339b(i12 / i11) : -9223372036854775807L;
        this.f97629s = 0L;
        this.f97630t = 0L;
        this.f97631u = 0L;
        this.f97626p = false;
        this.f97634x = -9223372036854775807L;
        this.f97635y = -9223372036854775807L;
        this.f97628r = 0L;
        this.f97625o = 0L;
        this.f97620j = 1.0f;
    }

    /* JADX INFO: renamed from: u */
    public void m93357u(float f10) {
        this.f97620j = f10;
        C19315t c19315t = this.f97616f;
        if (c19315t != null) {
            c19315t.m93332g();
        }
    }

    /* JADX INFO: renamed from: v */
    public void m93358v() {
        ((C19315t) C15678a.m80393e(this.f97616f)).m93332g();
    }
}
