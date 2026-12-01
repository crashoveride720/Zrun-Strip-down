package p640tb;

import id.AbstractC14586a0;
import id.C14588b0;
import id.InterfaceC14603q;
import p438kd.InterfaceC15294b;
import p456ld.C15678a;
import p456ld.C15710s;
import p603rc.C18052c;
import p603rc.C18064i;
import p603rc.C18081q0;
import p603rc.InterfaceC18065i0;
import p603rc.InterfaceC18078p;
import p603rc.InterfaceC18082r;

/* JADX INFO: renamed from: tb.c2 */
/* JADX INFO: loaded from: classes3.dex */
public final class C18763c2 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC18078p f95285a;

    /* JADX INFO: renamed from: b */
    public final Object f95286b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC18065i0[] f95287c;

    /* JADX INFO: renamed from: d */
    public boolean f95288d;

    /* JADX INFO: renamed from: e */
    public boolean f95289e;

    /* JADX INFO: renamed from: f */
    public C18768d2 f95290f;

    /* JADX INFO: renamed from: g */
    public boolean f95291g;

    /* JADX INFO: renamed from: h */
    public final boolean[] f95292h;

    /* JADX INFO: renamed from: i */
    public final InterfaceC18754a3[] f95293i;

    /* JADX INFO: renamed from: j */
    public final AbstractC14586a0 f95294j;

    /* JADX INFO: renamed from: k */
    public final C18793i2 f95295k;

    /* JADX INFO: renamed from: l */
    public C18763c2 f95296l;

    /* JADX INFO: renamed from: m */
    public C18081q0 f95297m;

    /* JADX INFO: renamed from: n */
    public C14588b0 f95298n;

    /* JADX INFO: renamed from: o */
    public long f95299o;

    public C18763c2(InterfaceC18754a3[] interfaceC18754a3Arr, long j10, AbstractC14586a0 abstractC14586a0, InterfaceC15294b interfaceC15294b, C18793i2 c18793i2, C18768d2 c18768d2, C14588b0 c14588b0) {
        this.f95293i = interfaceC18754a3Arr;
        this.f95299o = j10;
        this.f95294j = abstractC14586a0;
        this.f95295k = c18793i2;
        InterfaceC18082r.b bVar = c18768d2.f95315a;
        this.f95286b = bVar.f92961a;
        this.f95290f = c18768d2;
        this.f95297m = C18081q0.f92966d;
        this.f95298n = c14588b0;
        this.f95287c = new InterfaceC18065i0[interfaceC18754a3Arr.length];
        this.f95292h = new boolean[interfaceC18754a3Arr.length];
        this.f95285a = m91006e(bVar, c18793i2, interfaceC15294b, c18768d2.f95316b, c18768d2.f95318d);
    }

    /* JADX INFO: renamed from: e */
    public static InterfaceC18078p m91006e(InterfaceC18082r.b bVar, C18793i2 c18793i2, InterfaceC15294b interfaceC15294b, long j10, long j11) {
        InterfaceC18078p interfaceC18078pM91166h = c18793i2.m91166h(bVar, interfaceC15294b, j10);
        return j11 != -9223372036854775807L ? new C18052c(interfaceC18078pM91166h, true, 0L, j11) : interfaceC18078pM91166h;
    }

    /* JADX INFO: renamed from: u */
    public static void m91007u(C18793i2 c18793i2, InterfaceC18078p interfaceC18078p) {
        try {
            if (interfaceC18078p instanceof C18052c) {
                c18793i2.m91178y(((C18052c) interfaceC18078p).f92729a);
            } else {
                c18793i2.m91178y(interfaceC18078p);
            }
        } catch (RuntimeException e10) {
            C15710s.m80712d("MediaPeriodHolder", "Period release failed.", e10);
        }
    }

    /* JADX INFO: renamed from: A */
    public void m91008A() {
        InterfaceC18078p interfaceC18078p = this.f95285a;
        if (interfaceC18078p instanceof C18052c) {
            long j10 = this.f95290f.f95318d;
            if (j10 == -9223372036854775807L) {
                j10 = Long.MIN_VALUE;
            }
            ((C18052c) interfaceC18078p).m88023r(0L, j10);
        }
    }

    /* JADX INFO: renamed from: a */
    public long m91009a(C14588b0 c14588b0, long j10, boolean z10) {
        return m91010b(c14588b0, j10, z10, new boolean[this.f95293i.length]);
    }

    /* JADX INFO: renamed from: b */
    public long m91010b(C14588b0 c14588b0, long j10, boolean z10, boolean[] zArr) {
        int i10 = 0;
        while (true) {
            boolean z11 = true;
            if (i10 >= c14588b0.f79856a) {
                break;
            }
            boolean[] zArr2 = this.f95292h;
            if (z10 || !c14588b0.m75940b(this.f95298n, i10)) {
                z11 = false;
            }
            zArr2[i10] = z11;
            i10++;
        }
        m91014g(this.f95287c);
        m91013f();
        this.f95298n = c14588b0;
        m91015h();
        long jMo88021o = this.f95285a.mo88021o(c14588b0.f79858c, this.f95292h, this.f95287c, zArr, j10);
        m91011c(this.f95287c);
        this.f95289e = false;
        int i11 = 0;
        while (true) {
            InterfaceC18065i0[] interfaceC18065i0Arr = this.f95287c;
            if (i11 >= interfaceC18065i0Arr.length) {
                return jMo88021o;
            }
            if (interfaceC18065i0Arr[i11] != null) {
                C15678a.m80394f(c14588b0.m75941c(i11));
                if (this.f95293i[i11].mo90930f() != -2) {
                    this.f95289e = true;
                }
            } else {
                C15678a.m80394f(c14588b0.f79858c[i11] == null);
            }
            i11++;
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m91011c(InterfaceC18065i0[] interfaceC18065i0Arr) {
        int i10 = 0;
        while (true) {
            InterfaceC18754a3[] interfaceC18754a3Arr = this.f95293i;
            if (i10 >= interfaceC18754a3Arr.length) {
                return;
            }
            if (interfaceC18754a3Arr[i10].mo90930f() == -2 && this.f95298n.m75941c(i10)) {
                interfaceC18065i0Arr[i10] = new C18064i();
            }
            i10++;
        }
    }

    /* JADX INFO: renamed from: d */
    public void m91012d(long j10) {
        C15678a.m80394f(m91025r());
        this.f95285a.mo88024s(m91031y(j10));
    }

    /* JADX INFO: renamed from: f */
    public final void m91013f() {
        if (!m91025r()) {
            return;
        }
        int i10 = 0;
        while (true) {
            C14588b0 c14588b0 = this.f95298n;
            if (i10 >= c14588b0.f79856a) {
                return;
            }
            boolean zM75941c = c14588b0.m75941c(i10);
            InterfaceC14603q interfaceC14603q = this.f95298n.f79858c[i10];
            if (zM75941c && interfaceC14603q != null) {
                interfaceC14603q.mo75924d();
            }
            i10++;
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m91014g(InterfaceC18065i0[] interfaceC18065i0Arr) {
        int i10 = 0;
        while (true) {
            InterfaceC18754a3[] interfaceC18754a3Arr = this.f95293i;
            if (i10 >= interfaceC18754a3Arr.length) {
                return;
            }
            if (interfaceC18754a3Arr[i10].mo90930f() == -2) {
                interfaceC18065i0Arr[i10] = null;
            }
            i10++;
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m91015h() {
        if (!m91025r()) {
            return;
        }
        int i10 = 0;
        while (true) {
            C14588b0 c14588b0 = this.f95298n;
            if (i10 >= c14588b0.f79856a) {
                return;
            }
            boolean zM75941c = c14588b0.m75941c(i10);
            InterfaceC14603q interfaceC14603q = this.f95298n.f79858c[i10];
            if (zM75941c && interfaceC14603q != null) {
                interfaceC14603q.mo75927j();
            }
            i10++;
        }
    }

    /* JADX INFO: renamed from: i */
    public long m91016i() {
        if (!this.f95288d) {
            return this.f95290f.f95316b;
        }
        long jMo88009c = this.f95289e ? this.f95285a.mo88009c() : Long.MIN_VALUE;
        return jMo88009c == Long.MIN_VALUE ? this.f95290f.f95319e : jMo88009c;
    }

    /* JADX INFO: renamed from: j */
    public C18763c2 m91017j() {
        return this.f95296l;
    }

    /* JADX INFO: renamed from: k */
    public long m91018k() {
        if (this.f95288d) {
            return this.f95285a.mo88007a();
        }
        return 0L;
    }

    /* JADX INFO: renamed from: l */
    public long m91019l() {
        return this.f95299o;
    }

    /* JADX INFO: renamed from: m */
    public long m91020m() {
        return this.f95290f.f95316b + this.f95299o;
    }

    /* JADX INFO: renamed from: n */
    public C18081q0 m91021n() {
        return this.f95297m;
    }

    /* JADX INFO: renamed from: o */
    public C14588b0 m91022o() {
        return this.f95298n;
    }

    /* JADX INFO: renamed from: p */
    public void m91023p(float f10, AbstractC18809l3 abstractC18809l3) throws C18835r {
        this.f95288d = true;
        this.f95297m = this.f95285a.mo88017k();
        C14588b0 c14588b0M91028v = m91028v(f10, abstractC18809l3);
        C18768d2 c18768d2 = this.f95290f;
        long jMax = c18768d2.f95316b;
        long j10 = c18768d2.f95319e;
        if (j10 != -9223372036854775807L && jMax >= j10) {
            jMax = Math.max(0L, j10 - 1);
        }
        long jM91009a = m91009a(c14588b0M91028v, jMax, false);
        long j11 = this.f95299o;
        C18768d2 c18768d3 = this.f95290f;
        this.f95299o = j11 + (c18768d3.f95316b - jM91009a);
        this.f95290f = c18768d3.m91055b(jM91009a);
    }

    /* JADX INFO: renamed from: q */
    public boolean m91024q() {
        if (this.f95288d) {
            return !this.f95289e || this.f95285a.mo88009c() == Long.MIN_VALUE;
        }
        return false;
    }

    /* JADX INFO: renamed from: r */
    public final boolean m91025r() {
        return this.f95296l == null;
    }

    /* JADX INFO: renamed from: s */
    public void m91026s(long j10) {
        C15678a.m80394f(m91025r());
        if (this.f95288d) {
            this.f95285a.mo88010d(m91031y(j10));
        }
    }

    /* JADX INFO: renamed from: t */
    public void m91027t() {
        m91013f();
        m91007u(this.f95295k, this.f95285a);
    }

    /* JADX INFO: renamed from: v */
    public C14588b0 m91028v(float f10, AbstractC18809l3 abstractC18809l3) throws C18835r {
        C14588b0 c14588b0Mo75936g = this.f95294j.mo75936g(this.f95293i, m91021n(), this.f95290f.f95315a, abstractC18809l3);
        for (InterfaceC14603q interfaceC14603q : c14588b0Mo75936g.f79858c) {
            if (interfaceC14603q != null) {
                interfaceC14603q.mo75926f(f10);
            }
        }
        return c14588b0Mo75936g;
    }

    /* JADX INFO: renamed from: w */
    public void m91029w(C18763c2 c18763c2) {
        if (c18763c2 == this.f95296l) {
            return;
        }
        m91013f();
        this.f95296l = c18763c2;
        m91015h();
    }

    /* JADX INFO: renamed from: x */
    public void m91030x(long j10) {
        this.f95299o = j10;
    }

    /* JADX INFO: renamed from: y */
    public long m91031y(long j10) {
        return j10 - m91019l();
    }

    /* JADX INFO: renamed from: z */
    public long m91032z(long j10) {
        return j10 + m91019l();
    }
}
