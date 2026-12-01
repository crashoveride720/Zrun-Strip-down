package p640tb;

import android.os.SystemClock;
import com.zijun.voicelib.llm.LlmConfig;
import ng.C16477h;
import p456ld.C15703m0;

/* JADX INFO: renamed from: tb.k */
/* JADX INFO: loaded from: classes3.dex */
public final class C18800k implements InterfaceC18851u1 {

    /* JADX INFO: renamed from: a */
    public final float f95422a;

    /* JADX INFO: renamed from: b */
    public final float f95423b;

    /* JADX INFO: renamed from: c */
    public final long f95424c;

    /* JADX INFO: renamed from: d */
    public final float f95425d;

    /* JADX INFO: renamed from: e */
    public final long f95426e;

    /* JADX INFO: renamed from: f */
    public final long f95427f;

    /* JADX INFO: renamed from: g */
    public final float f95428g;

    /* JADX INFO: renamed from: h */
    public long f95429h;

    /* JADX INFO: renamed from: i */
    public long f95430i;

    /* JADX INFO: renamed from: j */
    public long f95431j;

    /* JADX INFO: renamed from: k */
    public long f95432k;

    /* JADX INFO: renamed from: l */
    public long f95433l;

    /* JADX INFO: renamed from: m */
    public long f95434m;

    /* JADX INFO: renamed from: n */
    public float f95435n;

    /* JADX INFO: renamed from: o */
    public float f95436o;

    /* JADX INFO: renamed from: p */
    public float f95437p;

    /* JADX INFO: renamed from: q */
    public long f95438q;

    /* JADX INFO: renamed from: r */
    public long f95439r;

    /* JADX INFO: renamed from: s */
    public long f95440s;

    /* JADX INFO: renamed from: tb.k$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public float f95441a = 0.97f;

        /* JADX INFO: renamed from: b */
        public float f95442b = 1.03f;

        /* JADX INFO: renamed from: c */
        public long f95443c = 1000;

        /* JADX INFO: renamed from: d */
        public float f95444d = 1.0E-7f;

        /* JADX INFO: renamed from: e */
        public long f95445e = C15703m0.m80659v0(20);

        /* JADX INFO: renamed from: f */
        public long f95446f = C15703m0.m80659v0(500);

        /* JADX INFO: renamed from: g */
        public float f95447g = 0.999f;

        /* JADX INFO: renamed from: a */
        public C18800k m91199a() {
            return new C18800k(this.f95441a, this.f95442b, this.f95443c, this.f95444d, this.f95445e, this.f95446f, this.f95447g);
        }
    }

    public C18800k(float f10, float f11, long j10, float f12, long j11, long j12, float f13) {
        this.f95422a = f10;
        this.f95423b = f11;
        this.f95424c = j10;
        this.f95425d = f12;
        this.f95426e = j11;
        this.f95427f = j12;
        this.f95428g = f13;
        this.f95429h = -9223372036854775807L;
        this.f95430i = -9223372036854775807L;
        this.f95432k = -9223372036854775807L;
        this.f95433l = -9223372036854775807L;
        this.f95436o = f10;
        this.f95435n = f11;
        this.f95437p = 1.0f;
        this.f95438q = -9223372036854775807L;
        this.f95431j = -9223372036854775807L;
        this.f95434m = -9223372036854775807L;
        this.f95439r = -9223372036854775807L;
        this.f95440s = -9223372036854775807L;
    }

    /* JADX INFO: renamed from: h */
    public static long m91190h(long j10, long j11, float f10) {
        return (long) ((j10 * f10) + ((1.0f - f10) * j11));
    }

    @Override // p640tb.InterfaceC18851u1
    /* JADX INFO: renamed from: a */
    public float mo91191a(long j10, long j11) {
        if (this.f95429h == -9223372036854775807L) {
            return 1.0f;
        }
        m91198i(j10, j11);
        if (this.f95438q != -9223372036854775807L && SystemClock.elapsedRealtime() - this.f95438q < this.f95424c) {
            return this.f95437p;
        }
        this.f95438q = SystemClock.elapsedRealtime();
        m91196f(j10);
        long j12 = j10 - this.f95434m;
        if (Math.abs(j12) < this.f95426e) {
            this.f95437p = 1.0f;
        } else {
            this.f95437p = C15703m0.m80644o((this.f95425d * j12) + 1.0f, this.f95436o, this.f95435n);
        }
        return this.f95437p;
    }

    @Override // p640tb.InterfaceC18851u1
    /* JADX INFO: renamed from: b */
    public long mo91192b() {
        return this.f95434m;
    }

    @Override // p640tb.InterfaceC18851u1
    /* JADX INFO: renamed from: c */
    public void mo91193c() {
        long j10 = this.f95434m;
        if (j10 == -9223372036854775807L) {
            return;
        }
        long j11 = j10 + this.f95427f;
        this.f95434m = j11;
        long j12 = this.f95433l;
        if (j12 != -9223372036854775807L && j11 > j12) {
            this.f95434m = j12;
        }
        this.f95438q = -9223372036854775807L;
    }

    @Override // p640tb.InterfaceC18851u1
    /* JADX INFO: renamed from: d */
    public void mo91194d(long j10) {
        this.f95430i = j10;
        m91197g();
    }

    @Override // p640tb.InterfaceC18851u1
    /* JADX INFO: renamed from: e */
    public void mo91195e(C18863x1.g gVar) {
        this.f95429h = C15703m0.m80659v0(gVar.f95854a);
        this.f95432k = C15703m0.m80659v0(gVar.f95855b);
        this.f95433l = C15703m0.m80659v0(gVar.f95856c);
        float f10 = gVar.f95857d;
        if (f10 == -3.4028235E38f) {
            f10 = this.f95422a;
        }
        this.f95436o = f10;
        float f11 = gVar.f95858e;
        if (f11 == -3.4028235E38f) {
            f11 = this.f95423b;
        }
        this.f95435n = f11;
        if (f10 == 1.0f && f11 == 1.0f) {
            this.f95429h = -9223372036854775807L;
        }
        m91197g();
    }

    /* JADX INFO: renamed from: f */
    public final void m91196f(long j10) {
        long j11 = this.f95439r + (this.f95440s * 3);
        if (this.f95434m > j11) {
            float fM80659v0 = C15703m0.m80659v0(this.f95424c);
            this.f95434m = C16477h.m82800d(j11, this.f95431j, this.f95434m - (((long) ((this.f95437p - 1.0f) * fM80659v0)) + ((long) ((this.f95435n - 1.0f) * fM80659v0))));
            return;
        }
        long jM80648q = C15703m0.m80648q(j10 - ((long) (Math.max(LlmConfig.TEMPERATURE_MIN, this.f95437p - 1.0f) / this.f95425d)), this.f95434m, j11);
        this.f95434m = jM80648q;
        long j12 = this.f95433l;
        if (j12 == -9223372036854775807L || jM80648q <= j12) {
            return;
        }
        this.f95434m = j12;
    }

    /* JADX INFO: renamed from: g */
    public final void m91197g() {
        long j10 = this.f95429h;
        if (j10 != -9223372036854775807L) {
            long j11 = this.f95430i;
            if (j11 != -9223372036854775807L) {
                j10 = j11;
            }
            long j12 = this.f95432k;
            if (j12 != -9223372036854775807L && j10 < j12) {
                j10 = j12;
            }
            long j13 = this.f95433l;
            if (j13 != -9223372036854775807L && j10 > j13) {
                j10 = j13;
            }
        } else {
            j10 = -9223372036854775807L;
        }
        if (this.f95431j == j10) {
            return;
        }
        this.f95431j = j10;
        this.f95434m = j10;
        this.f95439r = -9223372036854775807L;
        this.f95440s = -9223372036854775807L;
        this.f95438q = -9223372036854775807L;
    }

    /* JADX INFO: renamed from: i */
    public final void m91198i(long j10, long j11) {
        long j12 = j10 - j11;
        long j13 = this.f95439r;
        if (j13 == -9223372036854775807L) {
            this.f95439r = j12;
            this.f95440s = 0L;
        } else {
            long jMax = Math.max(j12, m91190h(j13, j12, this.f95428g));
            this.f95439r = jMax;
            this.f95440s = m91190h(this.f95440s, Math.abs(j12 - jMax), this.f95428g);
        }
    }
}
