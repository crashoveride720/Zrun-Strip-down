package p745y2;

import android.os.SystemClock;
import com.zijun.voicelib.llm.LlmConfig;
import ng.C16477h;
import p567q2.C17590w;
import p631t2.C18643w0;

/* JADX INFO: renamed from: y2.l */
/* JADX INFO: loaded from: classes.dex */
public final class C20446l implements InterfaceC20512w2 {

    /* JADX INFO: renamed from: a */
    public final float f100729a;

    /* JADX INFO: renamed from: b */
    public final float f100730b;

    /* JADX INFO: renamed from: c */
    public final long f100731c;

    /* JADX INFO: renamed from: d */
    public final float f100732d;

    /* JADX INFO: renamed from: e */
    public final long f100733e;

    /* JADX INFO: renamed from: f */
    public final long f100734f;

    /* JADX INFO: renamed from: g */
    public final float f100735g;

    /* JADX INFO: renamed from: h */
    public long f100736h;

    /* JADX INFO: renamed from: i */
    public long f100737i;

    /* JADX INFO: renamed from: j */
    public long f100738j;

    /* JADX INFO: renamed from: k */
    public long f100739k;

    /* JADX INFO: renamed from: l */
    public long f100740l;

    /* JADX INFO: renamed from: m */
    public long f100741m;

    /* JADX INFO: renamed from: n */
    public float f100742n;

    /* JADX INFO: renamed from: o */
    public float f100743o;

    /* JADX INFO: renamed from: p */
    public float f100744p;

    /* JADX INFO: renamed from: q */
    public long f100745q;

    /* JADX INFO: renamed from: r */
    public long f100746r;

    /* JADX INFO: renamed from: s */
    public long f100747s;

    /* JADX INFO: renamed from: y2.l$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public float f100748a = 0.97f;

        /* JADX INFO: renamed from: b */
        public float f100749b = 1.03f;

        /* JADX INFO: renamed from: c */
        public long f100750c = 1000;

        /* JADX INFO: renamed from: d */
        public float f100751d = 1.0E-7f;

        /* JADX INFO: renamed from: e */
        public long f100752e = C18643w0.m90371K0(20);

        /* JADX INFO: renamed from: f */
        public long f100753f = C18643w0.m90371K0(500);

        /* JADX INFO: renamed from: g */
        public float f100754g = 0.999f;

        /* JADX INFO: renamed from: a */
        public C20446l m96480a() {
            return new C20446l(this.f100748a, this.f100749b, this.f100750c, this.f100751d, this.f100752e, this.f100753f, this.f100754g);
        }
    }

    public C20446l(float f10, float f11, long j10, float f12, long j11, long j12, float f13) {
        this.f100729a = f10;
        this.f100730b = f11;
        this.f100731c = j10;
        this.f100732d = f12;
        this.f100733e = j11;
        this.f100734f = j12;
        this.f100735g = f13;
        this.f100736h = -9223372036854775807L;
        this.f100737i = -9223372036854775807L;
        this.f100739k = -9223372036854775807L;
        this.f100740l = -9223372036854775807L;
        this.f100743o = f10;
        this.f100742n = f11;
        this.f100744p = 1.0f;
        this.f100745q = -9223372036854775807L;
        this.f100738j = -9223372036854775807L;
        this.f100741m = -9223372036854775807L;
        this.f100746r = -9223372036854775807L;
        this.f100747s = -9223372036854775807L;
    }

    /* JADX INFO: renamed from: h */
    public static long m96471h(long j10, long j11, float f10) {
        return (long) ((j10 * f10) + ((1.0f - f10) * j11));
    }

    @Override // p745y2.InterfaceC20512w2
    /* JADX INFO: renamed from: a */
    public float mo96472a(long j10, long j11) {
        if (this.f100736h == -9223372036854775807L) {
            return 1.0f;
        }
        m96479i(j10, j11);
        if (this.f100745q != -9223372036854775807L && SystemClock.elapsedRealtime() - this.f100745q < this.f100731c) {
            return this.f100744p;
        }
        this.f100745q = SystemClock.elapsedRealtime();
        m96477f(j10);
        long j12 = j10 - this.f100741m;
        if (Math.abs(j12) < this.f100733e) {
            this.f100744p = 1.0f;
        } else {
            this.f100744p = C18643w0.m90434m((this.f100732d * j12) + 1.0f, this.f100743o, this.f100742n);
        }
        return this.f100744p;
    }

    @Override // p745y2.InterfaceC20512w2
    /* JADX INFO: renamed from: b */
    public long mo96473b() {
        return this.f100741m;
    }

    @Override // p745y2.InterfaceC20512w2
    /* JADX INFO: renamed from: c */
    public void mo96474c() {
        long j10 = this.f100741m;
        if (j10 == -9223372036854775807L) {
            return;
        }
        long j11 = j10 + this.f100734f;
        this.f100741m = j11;
        long j12 = this.f100740l;
        if (j12 != -9223372036854775807L && j11 > j12) {
            this.f100741m = j12;
        }
        this.f100745q = -9223372036854775807L;
    }

    @Override // p745y2.InterfaceC20512w2
    /* JADX INFO: renamed from: d */
    public void mo96475d(long j10) {
        this.f100737i = j10;
        m96478g();
    }

    @Override // p745y2.InterfaceC20512w2
    /* JADX INFO: renamed from: e */
    public void mo96476e(C17590w.g gVar) {
        this.f100736h = C18643w0.m90371K0(gVar.f89813a);
        this.f100739k = C18643w0.m90371K0(gVar.f89814b);
        this.f100740l = C18643w0.m90371K0(gVar.f89815c);
        float f10 = gVar.f89816d;
        if (f10 == -3.4028235E38f) {
            f10 = this.f100729a;
        }
        this.f100743o = f10;
        float f11 = gVar.f89817e;
        if (f11 == -3.4028235E38f) {
            f11 = this.f100730b;
        }
        this.f100742n = f11;
        if (f10 == 1.0f && f11 == 1.0f) {
            this.f100736h = -9223372036854775807L;
        }
        m96478g();
    }

    /* JADX INFO: renamed from: f */
    public final void m96477f(long j10) {
        long j11 = this.f100746r + (this.f100747s * 3);
        if (this.f100741m > j11) {
            float fM90371K0 = C18643w0.m90371K0(this.f100731c);
            this.f100741m = C16477h.m82800d(j11, this.f100738j, this.f100741m - (((long) ((this.f100744p - 1.0f) * fM90371K0)) + ((long) ((this.f100742n - 1.0f) * fM90371K0))));
            return;
        }
        long jM90438o = C18643w0.m90438o(j10 - ((long) (Math.max(LlmConfig.TEMPERATURE_MIN, this.f100744p - 1.0f) / this.f100732d)), this.f100741m, j11);
        this.f100741m = jM90438o;
        long j12 = this.f100740l;
        if (j12 == -9223372036854775807L || jM90438o <= j12) {
            return;
        }
        this.f100741m = j12;
    }

    /* JADX INFO: renamed from: g */
    public final void m96478g() {
        long j10;
        long j11 = this.f100736h;
        if (j11 != -9223372036854775807L) {
            j10 = this.f100737i;
            if (j10 == -9223372036854775807L) {
                long j12 = this.f100739k;
                if (j12 != -9223372036854775807L && j11 < j12) {
                    j11 = j12;
                }
                j10 = this.f100740l;
                if (j10 == -9223372036854775807L || j11 <= j10) {
                    j10 = j11;
                }
            }
        } else {
            j10 = -9223372036854775807L;
        }
        if (this.f100738j == j10) {
            return;
        }
        this.f100738j = j10;
        this.f100741m = j10;
        this.f100746r = -9223372036854775807L;
        this.f100747s = -9223372036854775807L;
        this.f100745q = -9223372036854775807L;
    }

    /* JADX INFO: renamed from: i */
    public final void m96479i(long j10, long j11) {
        long j12 = j10 - j11;
        long j13 = this.f100746r;
        if (j13 == -9223372036854775807L) {
            this.f100746r = j12;
            this.f100747s = 0L;
        } else {
            long jMax = Math.max(j12, m96471h(j13, j12, this.f100735g));
            this.f100746r = jMax;
            this.f100747s = m96471h(this.f100747s, Math.abs(j12 - jMax), this.f100735g);
        }
    }
}
