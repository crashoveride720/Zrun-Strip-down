package p004a3;

import android.media.AudioTrack;
import android.os.Build;
import java.lang.reflect.Method;
import p631t2.C18598a;
import p631t2.C18643w0;
import p631t2.InterfaceC18614i;

/* JADX INFO: renamed from: a3.b0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0071b0 {

    /* JADX INFO: renamed from: A */
    public long f211A;

    /* JADX INFO: renamed from: B */
    public long f212B;

    /* JADX INFO: renamed from: C */
    public long f213C;

    /* JADX INFO: renamed from: D */
    public boolean f214D;

    /* JADX INFO: renamed from: E */
    public long f215E;

    /* JADX INFO: renamed from: F */
    public long f216F;

    /* JADX INFO: renamed from: G */
    public boolean f217G;

    /* JADX INFO: renamed from: H */
    public long f218H;

    /* JADX INFO: renamed from: I */
    public InterfaceC18614i f219I;

    /* JADX INFO: renamed from: a */
    public final a f220a;

    /* JADX INFO: renamed from: b */
    public final long[] f221b;

    /* JADX INFO: renamed from: c */
    public AudioTrack f222c;

    /* JADX INFO: renamed from: d */
    public int f223d;

    /* JADX INFO: renamed from: e */
    public C0068a0 f224e;

    /* JADX INFO: renamed from: f */
    public int f225f;

    /* JADX INFO: renamed from: g */
    public boolean f226g;

    /* JADX INFO: renamed from: h */
    public long f227h;

    /* JADX INFO: renamed from: i */
    public float f228i;

    /* JADX INFO: renamed from: j */
    public boolean f229j;

    /* JADX INFO: renamed from: k */
    public long f230k;

    /* JADX INFO: renamed from: l */
    public int f231l;

    /* JADX INFO: renamed from: m */
    public long f232m;

    /* JADX INFO: renamed from: n */
    public long f233n;

    /* JADX INFO: renamed from: o */
    public Method f234o;

    /* JADX INFO: renamed from: p */
    public long f235p;

    /* JADX INFO: renamed from: q */
    public boolean f236q;

    /* JADX INFO: renamed from: r */
    public boolean f237r;

    /* JADX INFO: renamed from: s */
    public long f238s;

    /* JADX INFO: renamed from: t */
    public long f239t;

    /* JADX INFO: renamed from: u */
    public long f240u;

    /* JADX INFO: renamed from: v */
    public long f241v;

    /* JADX INFO: renamed from: w */
    public long f242w;

    /* JADX INFO: renamed from: x */
    public int f243x;

    /* JADX INFO: renamed from: y */
    public int f244y;

    /* JADX INFO: renamed from: z */
    public long f245z;

    /* JADX INFO: renamed from: a3.b0$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo321a(int i10, long j10);

        /* JADX INFO: renamed from: b */
        void mo322b(long j10);

        /* JADX INFO: renamed from: c */
        void mo323c(long j10);

        /* JADX INFO: renamed from: d */
        void mo324d(long j10, long j11, long j12, long j13);

        /* JADX INFO: renamed from: e */
        void mo325e(long j10, long j11, long j12, long j13);
    }

    public C0071b0(a aVar) {
        this.f220a = (a) C18598a.m90016e(aVar);
        try {
            this.f234o = AudioTrack.class.getMethod("getLatency", null);
        } catch (NoSuchMethodException unused) {
        }
        this.f221b = new long[10];
        this.f216F = -9223372036854775807L;
        this.f215E = -9223372036854775807L;
        this.f219I = InterfaceC18614i.f94451a;
    }

    /* JADX INFO: renamed from: q */
    public static boolean m296q(int i10) {
        return false;
    }

    /* JADX INFO: renamed from: a */
    public void m297a() {
        this.f217G = true;
        C0068a0 c0068a0 = this.f224e;
        if (c0068a0 != null) {
            c0068a0.m277d();
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m298b() {
        return this.f226g && ((AudioTrack) C18598a.m90016e(this.f222c)).getPlayState() == 2 && m300d() == 0;
    }

    /* JADX INFO: renamed from: c */
    public long m299c() {
        AudioTrack audioTrack = (AudioTrack) C18598a.m90016e(this.f222c);
        if (audioTrack.getPlayState() == 3) {
            m310n();
        }
        long jNanoTime = this.f219I.nanoTime() / 1000;
        C0068a0 c0068a0 = (C0068a0) C18598a.m90016e(this.f224e);
        boolean zM279f = c0068a0.m279f();
        long jM278e = zM279f ? c0068a0.m278e(jNanoTime, this.f228i) : m301e(jNanoTime);
        int playState = audioTrack.getPlayState();
        if (playState != 3) {
            if (playState == 1) {
                m311o(jM278e);
            }
            return jM278e;
        }
        if (zM279f || !c0068a0.m281h()) {
            m311o(jM278e);
        }
        long j10 = this.f216F;
        if (j10 != -9223372036854775807L) {
            long j11 = jM278e - this.f215E;
            long jM90403a0 = C18643w0.m90403a0(jNanoTime - j10, this.f228i);
            long j12 = this.f215E + jM90403a0;
            long jAbs = Math.abs(j12 - jM278e);
            if (j11 != 0 && jAbs < 1000000) {
                long j13 = (jM90403a0 * 10) / 100;
                jM278e = C18643w0.m90438o(jM278e, j12 - j13, j12 + j13);
            }
        }
        if (!this.f214D && !this.f229j) {
            long j14 = this.f215E;
            if (j14 != -9223372036854775807L && jM278e > j14) {
                this.f229j = true;
                this.f220a.mo322b(this.f219I.mo90078b() - C18643w0.m90425h1(C18643w0.m90421g0(C18643w0.m90425h1(jM278e - j14), this.f228i)));
            }
        }
        this.f216F = jNanoTime;
        this.f215E = jM278e;
        return jM278e;
    }

    /* JADX INFO: renamed from: d */
    public final long m300d() {
        if (this.f245z != -9223372036854775807L) {
            return Math.min(this.f213C, m303g());
        }
        long jMo90077a = this.f219I.mo90077a();
        if (jMo90077a - this.f239t >= 5) {
            m320y(jMo90077a);
            this.f239t = jMo90077a;
        }
        return this.f240u + this.f218H + (this.f241v << 32);
    }

    /* JADX INFO: renamed from: e */
    public final long m301e(long j10) {
        long jM90403a0;
        if (this.f244y == 0) {
            jM90403a0 = this.f245z != -9223372036854775807L ? C18643w0.m90391U0(m303g(), this.f225f) : m302f();
        } else {
            jM90403a0 = C18643w0.m90403a0(j10 + this.f232m, this.f228i);
        }
        long jMax = Math.max(0L, jM90403a0 - this.f235p);
        return this.f245z != -9223372036854775807L ? Math.min(C18643w0.m90391U0(this.f213C, this.f225f), jMax) : jMax;
    }

    /* JADX INFO: renamed from: f */
    public final long m302f() {
        return C18643w0.m90391U0(m300d(), this.f225f);
    }

    /* JADX INFO: renamed from: g */
    public final long m303g() {
        if (((AudioTrack) C18598a.m90016e(this.f222c)).getPlayState() == 2) {
            return this.f212B;
        }
        return this.f212B + C18643w0.m90356D(C18643w0.m90403a0(C18643w0.m90371K0(this.f219I.mo90077a()) - this.f245z, this.f228i), this.f225f);
    }

    /* JADX INFO: renamed from: h */
    public void m304h(long j10) {
        this.f212B = m300d();
        this.f245z = C18643w0.m90371K0(this.f219I.mo90077a());
        this.f213C = j10;
    }

    /* JADX INFO: renamed from: i */
    public final boolean m305i() {
        int underrunCount = ((AudioTrack) C18598a.m90016e(this.f222c)).getUnderrunCount();
        boolean z10 = underrunCount > this.f231l;
        this.f231l = underrunCount;
        return z10;
    }

    /* JADX INFO: renamed from: j */
    public boolean m306j(long j10) {
        return j10 > C18643w0.m90356D(m299c(), this.f225f) || m298b();
    }

    /* JADX INFO: renamed from: k */
    public boolean m307k() {
        return ((AudioTrack) C18598a.m90016e(this.f222c)).getPlayState() == 3;
    }

    /* JADX INFO: renamed from: l */
    public boolean m308l(long j10) {
        return this.f211A != -9223372036854775807L && j10 > 0 && this.f219I.mo90077a() - this.f211A >= 200;
    }

    /* JADX INFO: renamed from: m */
    public boolean m309m(long j10) {
        int playState = ((AudioTrack) C18598a.m90016e(this.f222c)).getPlayState();
        if (this.f226g) {
            if (playState == 2) {
                this.f236q = false;
                return false;
            }
            if (playState == 1 && m300d() == 0) {
                return false;
            }
        }
        if (m305i()) {
            this.f220a.mo321a(this.f223d, C18643w0.m90425h1(this.f227h));
        }
        return true;
    }

    /* JADX INFO: renamed from: n */
    public final void m310n() {
        long jNanoTime = this.f219I.nanoTime() / 1000;
        if (jNanoTime - this.f233n >= 30000) {
            long jM302f = m302f();
            if (jM302f != 0) {
                this.f221b[this.f243x] = C18643w0.m90421g0(jM302f, this.f228i) - jNanoTime;
                this.f243x = (this.f243x + 1) % 10;
                int i10 = this.f244y;
                if (i10 < 10) {
                    this.f244y = i10 + 1;
                }
                this.f233n = jNanoTime;
                this.f232m = 0L;
                int i11 = 0;
                while (true) {
                    int i12 = this.f244y;
                    if (i11 >= i12) {
                        break;
                    }
                    this.f232m += this.f221b[i11] / ((long) i12);
                    i11++;
                }
            } else {
                return;
            }
        }
        if (this.f226g) {
            return;
        }
        m312p(jNanoTime);
        ((C0068a0) C18598a.m90016e(this.f224e)).m282i(jNanoTime, this.f228i, m301e(jNanoTime));
    }

    /* JADX INFO: renamed from: o */
    public final void m311o(long j10) {
        if (this.f214D) {
            long j11 = this.f230k;
            if (j11 == -9223372036854775807L || j10 < j11) {
                return;
            }
            long jMo90078b = this.f219I.mo90078b() - C18643w0.m90425h1(C18643w0.m90421g0(j10 - j11, this.f228i));
            this.f230k = -9223372036854775807L;
            this.f220a.mo322b(jMo90078b);
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m312p(long j10) {
        Method method;
        if (!this.f237r || (method = this.f234o) == null || j10 - this.f238s < 500000) {
            return;
        }
        try {
            long jIntValue = (((long) ((Integer) C18643w0.m90423h((Integer) method.invoke(C18598a.m90016e(this.f222c), null))).intValue()) * 1000) - this.f227h;
            this.f235p = jIntValue;
            long jMax = Math.max(jIntValue, 0L);
            this.f235p = jMax;
            if (jMax > 5000000) {
                this.f220a.mo323c(jMax);
                this.f235p = 0L;
            }
        } catch (Exception unused) {
            this.f234o = null;
        }
        this.f238s = j10;
    }

    /* JADX INFO: renamed from: r */
    public void m313r() {
        m315t();
        if (this.f245z == -9223372036854775807L) {
            ((C0068a0) C18598a.m90016e(this.f224e)).m283j();
        }
        this.f212B = m300d();
    }

    /* JADX INFO: renamed from: s */
    public void m314s() {
        m315t();
        this.f222c = null;
        this.f224e = null;
    }

    /* JADX INFO: renamed from: t */
    public final void m315t() {
        this.f232m = 0L;
        this.f244y = 0;
        this.f243x = 0;
        this.f233n = 0L;
        this.f215E = -9223372036854775807L;
        this.f216F = -9223372036854775807L;
        this.f229j = false;
    }

    /* JADX INFO: renamed from: u */
    public void m316u(AudioTrack audioTrack, boolean z10, int i10, int i11, int i12, boolean z11) {
        this.f222c = audioTrack;
        this.f223d = i12;
        this.f224e = new C0068a0(audioTrack, this.f220a);
        this.f225f = audioTrack.getSampleRate();
        this.f226g = z10 && m296q(i10);
        boolean zM90457x0 = C18643w0.m90457x0(i10);
        this.f237r = zM90457x0;
        this.f227h = zM90457x0 ? C18643w0.m90391U0(i12 / i11, this.f225f) : -9223372036854775807L;
        this.f240u = 0L;
        this.f241v = 0L;
        this.f217G = false;
        this.f218H = 0L;
        this.f242w = 0L;
        this.f236q = false;
        this.f245z = -9223372036854775807L;
        this.f211A = -9223372036854775807L;
        this.f238s = 0L;
        this.f235p = 0L;
        this.f228i = 1.0f;
        this.f231l = 0;
        this.f230k = -9223372036854775807L;
        this.f214D = z11;
    }

    /* JADX INFO: renamed from: v */
    public void m317v(float f10) {
        this.f228i = f10;
        C0068a0 c0068a0 = this.f224e;
        if (c0068a0 != null) {
            c0068a0.m283j();
        }
        m315t();
    }

    /* JADX INFO: renamed from: w */
    public void m318w(InterfaceC18614i interfaceC18614i) {
        this.f219I = interfaceC18614i;
    }

    /* JADX INFO: renamed from: x */
    public void m319x() {
        if (this.f245z != -9223372036854775807L) {
            this.f245z = C18643w0.m90371K0(this.f219I.mo90077a());
        }
        this.f230k = m302f();
        ((C0068a0) C18598a.m90016e(this.f224e)).m283j();
    }

    /* JADX INFO: renamed from: y */
    public final void m320y(long j10) {
        AudioTrack audioTrack = (AudioTrack) C18598a.m90016e(this.f222c);
        int playState = audioTrack.getPlayState();
        if (playState == 1) {
            return;
        }
        long playbackHeadPosition = ((long) audioTrack.getPlaybackHeadPosition()) & 4294967295L;
        if (this.f226g) {
            if (playState == 2 && playbackHeadPosition == 0) {
                this.f242w = this.f240u;
            }
            playbackHeadPosition += this.f242w;
        }
        if (Build.VERSION.SDK_INT <= 29) {
            if (playbackHeadPosition == 0 && this.f240u > 0 && playState == 3) {
                if (this.f211A == -9223372036854775807L) {
                    this.f211A = j10;
                    return;
                }
                return;
            }
            this.f211A = -9223372036854775807L;
        }
        long j11 = this.f240u;
        if (j11 > playbackHeadPosition) {
            if (this.f217G) {
                this.f218H += j11;
                this.f217G = false;
            } else {
                this.f241v++;
            }
        }
        this.f240u = playbackHeadPosition;
    }
}
