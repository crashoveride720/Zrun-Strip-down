package p428k3;

import p567q2.C17587t0;
import p614rp.C18248r0;
import p631t2.C18598a;
import p631t2.C18625n0;
import p631t2.C18646y;
import p631t2.InterfaceC18614i;
import p745y2.C20471p0;

/* JADX INFO: renamed from: k3.a0 */
/* JADX INFO: loaded from: classes.dex */
public final class C15192a0 {

    /* JADX INFO: renamed from: a */
    public final a f82013a;

    /* JADX INFO: renamed from: b */
    public final C15226w f82014b;

    /* JADX INFO: renamed from: k */
    public long f82023k;

    /* JADX INFO: renamed from: c */
    public final C15226w.a f82015c = new C15226w.a();

    /* JADX INFO: renamed from: d */
    public final C18625n0<C17587t0> f82016d = new C18625n0<>();

    /* JADX INFO: renamed from: e */
    public final C18625n0<Long> f82017e = new C18625n0<>();

    /* JADX INFO: renamed from: f */
    public final C18646y f82018f = new C18646y();

    /* JADX INFO: renamed from: g */
    public long f82019g = -9223372036854775807L;

    /* JADX INFO: renamed from: j */
    public C17587t0 f82022j = C17587t0.f89713e;

    /* JADX INFO: renamed from: h */
    public long f82020h = -9223372036854775807L;

    /* JADX INFO: renamed from: i */
    public long f82021i = -9223372036854775807L;

    /* JADX INFO: renamed from: k3.a0$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo78460a();

        /* JADX INFO: renamed from: b */
        void mo78461b(long j10, long j11, boolean z10);

        /* JADX INFO: renamed from: c */
        void mo78462c(C17587t0 c17587t0);
    }

    public C15192a0(a aVar, C15226w c15226w) {
        this.f82013a = aVar;
        this.f82014b = c15226w;
    }

    /* JADX INFO: renamed from: c */
    public static <T> T m78448c(C18625n0<T> c18625n0) {
        C18598a.m90012a(c18625n0.m90218k() > 0);
        while (c18625n0.m90218k() > 1) {
            c18625n0.m90215h();
        }
        return (T) C18598a.m90016e(c18625n0.m90215h());
    }

    /* JADX INFO: renamed from: a */
    public final void m78449a() {
        this.f82018f.m90476f();
        this.f82013a.mo78460a();
    }

    /* JADX INFO: renamed from: b */
    public void m78450b() {
        this.f82018f.m90472b();
        this.f82019g = -9223372036854775807L;
        this.f82020h = -9223372036854775807L;
        this.f82021i = -9223372036854775807L;
        if (this.f82017e.m90218k() > 0) {
            this.f82023k = ((Long) m78448c(this.f82017e)).longValue();
        }
        if (this.f82016d.m90218k() > 0) {
            this.f82016d.m90209a(0L, (C17587t0) m78448c(this.f82016d));
        }
    }

    /* JADX INFO: renamed from: d */
    public boolean m78451d() {
        long j10 = this.f82021i;
        return j10 != -9223372036854775807L && this.f82020h == j10;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m78452e(long j10) {
        Long lM90216i = this.f82017e.m90216i(j10);
        if (lM90216i == null || lM90216i.longValue() == this.f82023k) {
            return false;
        }
        this.f82023k = lM90216i.longValue();
        return true;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m78453f(long j10) {
        C17587t0 c17587t0M90216i = this.f82016d.m90216i(j10);
        if (c17587t0M90216i == null || c17587t0M90216i.equals(C17587t0.f89713e) || c17587t0M90216i.equals(this.f82022j)) {
            return false;
        }
        this.f82022j = c17587t0M90216i;
        return true;
    }

    /* JADX INFO: renamed from: g */
    public void m78454g(long j10) {
        this.f82018f.m90471a(j10);
        this.f82019g = j10;
        this.f82021i = -9223372036854775807L;
    }

    /* JADX INFO: renamed from: h */
    public void m78455h(int i10, long j10) {
        if (this.f82018f.m90475e()) {
            this.f82014b.m78723j(i10);
            this.f82023k = j10;
        } else {
            C18625n0<Long> c18625n0 = this.f82017e;
            long j11 = this.f82019g;
            c18625n0.m90209a(j11 == -9223372036854775807L ? -4611686018427387904L : j11 + 1, Long.valueOf(j10));
        }
    }

    /* JADX INFO: renamed from: i */
    public void m78456i(int i10, int i11) {
        C18625n0<C17587t0> c18625n0 = this.f82016d;
        long j10 = this.f82019g;
        c18625n0.m90209a(j10 == -9223372036854775807L ? 0L : j10 + 1, new C17587t0(i10, i11));
    }

    /* JADX INFO: renamed from: j */
    public void m78457j(long j10, long j11) throws C20471p0 {
        while (!this.f82018f.m90475e()) {
            long jM90474d = this.f82018f.m90474d();
            if (m78452e(jM90474d)) {
                this.f82014b.m78723j(2);
            }
            int iM78716c = this.f82014b.m78716c(jM90474d, j10, j11, this.f82023k, false, false, this.f82015c);
            if (iM78716c == 0 || iM78716c == 1) {
                this.f82020h = jM90474d;
                m78458k(iM78716c == 0);
            } else if (iM78716c == 2 || iM78716c == 3) {
                this.f82020h = jM90474d;
                m78449a();
            } else {
                if (iM78716c != 4) {
                    if (iM78716c == 5) {
                        return;
                    }
                    C18248r0.m88772a(String.valueOf(iM78716c));
                    return;
                }
                this.f82020h = jM90474d;
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m78458k(boolean z10) {
        long jM90476f = this.f82018f.m90476f();
        if (m78453f(jM90476f)) {
            this.f82013a.mo78462c(this.f82022j);
        }
        this.f82013a.mo78461b(z10 ? InterfaceC18614i.f94451a.nanoTime() : this.f82015c.m78737g(), jM90476f, this.f82014b.m78720g());
    }

    /* JADX INFO: renamed from: l */
    public void m78459l() {
        if (this.f82019g == -9223372036854775807L) {
            this.f82019g = Long.MIN_VALUE;
            this.f82020h = Long.MIN_VALUE;
        }
        this.f82021i = this.f82019g;
    }
}
