package p640tb;

import android.os.Handler;
import android.util.Pair;
import id.AbstractC14586a0;
import id.C14588b0;
import kg.AbstractC15407z;
import p438kd.InterfaceC15294b;
import p456ld.C15678a;
import p603rc.InterfaceC18078p;
import p603rc.InterfaceC18082r;
import p655ub.InterfaceC18983a;

/* JADX INFO: renamed from: tb.f2 */
/* JADX INFO: loaded from: classes3.dex */
public final class C18778f2 {

    /* JADX INFO: renamed from: a */
    public final AbstractC18809l3.b f95351a = new AbstractC18809l3.b();

    /* JADX INFO: renamed from: b */
    public final AbstractC18809l3.d f95352b = new AbstractC18809l3.d();

    /* JADX INFO: renamed from: c */
    public final InterfaceC18983a f95353c;

    /* JADX INFO: renamed from: d */
    public final Handler f95354d;

    /* JADX INFO: renamed from: e */
    public long f95355e;

    /* JADX INFO: renamed from: f */
    public int f95356f;

    /* JADX INFO: renamed from: g */
    public boolean f95357g;

    /* JADX INFO: renamed from: h */
    public C18763c2 f95358h;

    /* JADX INFO: renamed from: i */
    public C18763c2 f95359i;

    /* JADX INFO: renamed from: j */
    public C18763c2 f95360j;

    /* JADX INFO: renamed from: k */
    public int f95361k;

    /* JADX INFO: renamed from: l */
    public Object f95362l;

    /* JADX INFO: renamed from: m */
    public long f95363m;

    public C18778f2(InterfaceC18983a interfaceC18983a, Handler handler) {
        this.f95353c = interfaceC18983a;
        this.f95354d = handler;
    }

    /* JADX INFO: renamed from: z */
    public static InterfaceC18082r.b m91100z(AbstractC18809l3 abstractC18809l3, Object obj, long j10, long j11, AbstractC18809l3.d dVar, AbstractC18809l3.b bVar) {
        abstractC18809l3.mo90918l(obj, bVar);
        abstractC18809l3.m91353r(bVar.f95541c, dVar);
        int iMo88169f = abstractC18809l3.mo88169f(obj);
        while (bVar.f95542d == 0 && bVar.m91362f() > 0 && bVar.m91376t(bVar.m91374r()) && bVar.m91364h(0L) == -1) {
            int i10 = iMo88169f + 1;
            if (iMo88169f >= dVar.f95569p) {
                break;
            }
            abstractC18809l3.mo88086k(i10, bVar, true);
            obj = C15678a.m80393e(bVar.f95540b);
            iMo88169f = i10;
        }
        abstractC18809l3.mo90918l(obj, bVar);
        int iM91364h = bVar.m91364h(j10);
        return iM91364h == -1 ? new InterfaceC18082r.b(obj, j11, bVar.m91363g(j10)) : new InterfaceC18082r.b(obj, iM91364h, bVar.m91370n(iM91364h), j11);
    }

    /* JADX INFO: renamed from: A */
    public InterfaceC18082r.b m91101A(AbstractC18809l3 abstractC18809l3, Object obj, long j10) {
        long jM91102B = m91102B(abstractC18809l3, obj);
        abstractC18809l3.mo90918l(obj, this.f95351a);
        abstractC18809l3.m91353r(this.f95351a.f95541c, this.f95352b);
        boolean z10 = false;
        for (int iMo88169f = abstractC18809l3.mo88169f(obj); iMo88169f >= this.f95352b.f95568o; iMo88169f--) {
            abstractC18809l3.mo88086k(iMo88169f, this.f95351a, true);
            boolean z11 = this.f95351a.m91362f() > 0;
            z10 |= z11;
            AbstractC18809l3.b bVar = this.f95351a;
            if (bVar.m91364h(bVar.f95542d) != -1) {
                obj = C15678a.m80393e(this.f95351a.f95540b);
            }
            if (z10 && (!z11 || this.f95351a.f95542d != 0)) {
                break;
            }
        }
        return m91100z(abstractC18809l3, obj, j10, jM91102B, this.f95352b, this.f95351a);
    }

    /* JADX INFO: renamed from: B */
    public final long m91102B(AbstractC18809l3 abstractC18809l3, Object obj) {
        int iMo88169f;
        int i10 = abstractC18809l3.mo90918l(obj, this.f95351a).f95541c;
        Object obj2 = this.f95362l;
        if (obj2 != null && (iMo88169f = abstractC18809l3.mo88169f(obj2)) != -1 && abstractC18809l3.m91350j(iMo88169f, this.f95351a).f95541c == i10) {
            return this.f95363m;
        }
        for (C18763c2 c18763c2M91017j = this.f95358h; c18763c2M91017j != null; c18763c2M91017j = c18763c2M91017j.m91017j()) {
            if (c18763c2M91017j.f95286b.equals(obj)) {
                return c18763c2M91017j.f95290f.f95315a.f92964d;
            }
        }
        for (C18763c2 c18763c2M91017j2 = this.f95358h; c18763c2M91017j2 != null; c18763c2M91017j2 = c18763c2M91017j2.m91017j()) {
            int iMo88169f2 = abstractC18809l3.mo88169f(c18763c2M91017j2.f95286b);
            if (iMo88169f2 != -1 && abstractC18809l3.m91350j(iMo88169f2, this.f95351a).f95541c == i10) {
                return c18763c2M91017j2.f95290f.f95315a.f92964d;
            }
        }
        long j10 = this.f95355e;
        this.f95355e = 1 + j10;
        if (this.f95358h == null) {
            this.f95362l = obj;
            this.f95363m = j10;
        }
        return j10;
    }

    /* JADX INFO: renamed from: C */
    public boolean m91103C() {
        C18763c2 c18763c2 = this.f95360j;
        if (c18763c2 != null) {
            return !c18763c2.f95290f.f95323i && c18763c2.m91024q() && this.f95360j.f95290f.f95319e != -9223372036854775807L && this.f95361k < 100;
        }
        return true;
    }

    /* JADX INFO: renamed from: D */
    public final boolean m91104D(AbstractC18809l3 abstractC18809l3) {
        AbstractC18809l3 abstractC18809l4;
        C18763c2 c18763c2M91017j = this.f95358h;
        if (c18763c2M91017j == null) {
            return true;
        }
        int iMo88169f = abstractC18809l3.mo88169f(c18763c2M91017j.f95286b);
        while (true) {
            abstractC18809l4 = abstractC18809l3;
            iMo88169f = abstractC18809l4.m91349h(iMo88169f, this.f95351a, this.f95352b, this.f95356f, this.f95357g);
            while (c18763c2M91017j.m91017j() != null && !c18763c2M91017j.f95290f.f95321g) {
                c18763c2M91017j = c18763c2M91017j.m91017j();
            }
            C18763c2 c18763c2M91017j2 = c18763c2M91017j.m91017j();
            if (iMo88169f == -1 || c18763c2M91017j2 == null || abstractC18809l4.mo88169f(c18763c2M91017j2.f95286b) != iMo88169f) {
                break;
            }
            c18763c2M91017j = c18763c2M91017j2;
            abstractC18809l3 = abstractC18809l4;
        }
        boolean zM91131y = m91131y(c18763c2M91017j);
        c18763c2M91017j.f95290f = m91124r(abstractC18809l4, c18763c2M91017j.f95290f);
        return !zM91131y;
    }

    /* JADX INFO: renamed from: E */
    public boolean m91105E(AbstractC18809l3 abstractC18809l3, long j10, long j11) {
        boolean zM91131y;
        C18768d2 c18768d2M91124r;
        C18763c2 c18763c2M91017j = this.f95358h;
        C18763c2 c18763c2 = null;
        while (c18763c2M91017j != null) {
            C18768d2 c18768d2 = c18763c2M91017j.f95290f;
            if (c18763c2 != null) {
                C18768d2 c18768d2M91115i = m91115i(abstractC18809l3, c18763c2, j10);
                if (c18768d2M91115i == null) {
                    zM91131y = m91131y(c18763c2);
                } else if (m91111e(c18768d2, c18768d2M91115i)) {
                    c18768d2M91124r = c18768d2M91115i;
                } else {
                    zM91131y = m91131y(c18763c2);
                }
                return !zM91131y;
            }
            c18768d2M91124r = m91124r(abstractC18809l3, c18768d2);
            c18763c2M91017j.f95290f = c18768d2M91124r.m91054a(c18768d2.f95317c);
            if (!m91110d(c18768d2.f95319e, c18768d2M91124r.f95319e)) {
                c18763c2M91017j.m91008A();
                long j12 = c18768d2M91124r.f95319e;
                return (m91131y(c18763c2M91017j) || (c18763c2M91017j == this.f95359i && !c18763c2M91017j.f95290f.f95320f && ((j11 > Long.MIN_VALUE ? 1 : (j11 == Long.MIN_VALUE ? 0 : -1)) == 0 || (j11 > ((j12 > (-9223372036854775807L) ? 1 : (j12 == (-9223372036854775807L) ? 0 : -1)) == 0 ? Long.MAX_VALUE : c18763c2M91017j.m91032z(j12)) ? 1 : (j11 == ((j12 > (-9223372036854775807L) ? 1 : (j12 == (-9223372036854775807L) ? 0 : -1)) == 0 ? Long.MAX_VALUE : c18763c2M91017j.m91032z(j12)) ? 0 : -1)) >= 0))) ? false : true;
            }
            c18763c2 = c18763c2M91017j;
            c18763c2M91017j = c18763c2M91017j.m91017j();
        }
        return true;
    }

    /* JADX INFO: renamed from: F */
    public boolean m91106F(AbstractC18809l3 abstractC18809l3, int i10) {
        this.f95356f = i10;
        return m91104D(abstractC18809l3);
    }

    /* JADX INFO: renamed from: G */
    public boolean m91107G(AbstractC18809l3 abstractC18809l3, boolean z10) {
        this.f95357g = z10;
        return m91104D(abstractC18809l3);
    }

    /* JADX INFO: renamed from: b */
    public C18763c2 m91108b() {
        C18763c2 c18763c2 = this.f95358h;
        if (c18763c2 == null) {
            return null;
        }
        if (c18763c2 == this.f95359i) {
            this.f95359i = c18763c2.m91017j();
        }
        this.f95358h.m91027t();
        int i10 = this.f95361k - 1;
        this.f95361k = i10;
        if (i10 == 0) {
            this.f95360j = null;
            C18763c2 c18763c3 = this.f95358h;
            this.f95362l = c18763c3.f95286b;
            this.f95363m = c18763c3.f95290f.f95315a.f92964d;
        }
        this.f95358h = this.f95358h.m91017j();
        m91129w();
        return this.f95358h;
    }

    /* JADX INFO: renamed from: c */
    public C18763c2 m91109c() {
        C18763c2 c18763c2 = this.f95359i;
        C15678a.m80394f((c18763c2 == null || c18763c2.m91017j() == null) ? false : true);
        this.f95359i = this.f95359i.m91017j();
        m91129w();
        return this.f95359i;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m91110d(long j10, long j11) {
        return j10 == -9223372036854775807L || j10 == j11;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m91111e(C18768d2 c18768d2, C18768d2 c18768d3) {
        return c18768d2.f95316b == c18768d3.f95316b && c18768d2.f95315a.equals(c18768d3.f95315a);
    }

    /* JADX INFO: renamed from: f */
    public void m91112f() {
        if (this.f95361k == 0) {
            return;
        }
        C18763c2 c18763c2M91017j = (C18763c2) C15678a.m80396h(this.f95358h);
        this.f95362l = c18763c2M91017j.f95286b;
        this.f95363m = c18763c2M91017j.f95290f.f95315a.f92964d;
        while (c18763c2M91017j != null) {
            c18763c2M91017j.m91027t();
            c18763c2M91017j = c18763c2M91017j.m91017j();
        }
        this.f95358h = null;
        this.f95360j = null;
        this.f95359i = null;
        this.f95361k = 0;
        m91129w();
    }

    /* JADX INFO: renamed from: g */
    public C18763c2 m91113g(InterfaceC18754a3[] interfaceC18754a3Arr, AbstractC14586a0 abstractC14586a0, InterfaceC15294b interfaceC15294b, C18793i2 c18793i2, C18768d2 c18768d2, C14588b0 c14588b0) {
        C18768d2 c18768d3;
        long jM91019l;
        C18763c2 c18763c2 = this.f95360j;
        if (c18763c2 == null) {
            jM91019l = 1000000000000L;
            c18768d3 = c18768d2;
        } else {
            c18768d3 = c18768d2;
            jM91019l = (c18763c2.m91019l() + this.f95360j.f95290f.f95319e) - c18768d3.f95316b;
        }
        C18763c2 c18763c3 = new C18763c2(interfaceC18754a3Arr, jM91019l, abstractC14586a0, interfaceC15294b, c18793i2, c18768d3, c14588b0);
        C18763c2 c18763c4 = this.f95360j;
        if (c18763c4 != null) {
            c18763c4.m91029w(c18763c3);
        } else {
            this.f95358h = c18763c3;
            this.f95359i = c18763c3;
        }
        this.f95362l = null;
        this.f95360j = c18763c3;
        this.f95361k++;
        m91129w();
        return c18763c3;
    }

    /* JADX INFO: renamed from: h */
    public final C18768d2 m91114h(C18823o2 c18823o2) {
        return m91117k(c18823o2.f95660a, c18823o2.f95661b, c18823o2.f95662c, c18823o2.f95678s);
    }

    /* JADX INFO: renamed from: i */
    public final C18768d2 m91115i(AbstractC18809l3 abstractC18809l3, C18763c2 c18763c2, long j10) {
        AbstractC18809l3 abstractC18809l4;
        long j11;
        long j12;
        Object obj;
        long j13;
        long j14;
        long j15;
        C18768d2 c18768d2 = c18763c2.f95290f;
        long jM91019l = (c18763c2.m91019l() + c18768d2.f95319e) - j10;
        boolean z10 = c18768d2.f95321g;
        InterfaceC18082r.b bVar = c18768d2.f95315a;
        boolean z11 = false;
        if (!z10) {
            abstractC18809l3.mo90918l(bVar.f92961a, this.f95351a);
            if (!bVar.m88221b()) {
                int iM91370n = this.f95351a.m91370n(bVar.f92965e);
                if (this.f95351a.m91376t(bVar.f92965e) && this.f95351a.m91367k(bVar.f92965e, iM91370n) == 3) {
                    z11 = true;
                }
                if (iM91370n != this.f95351a.m91360d(bVar.f92965e) && !z11) {
                    return m91118l(abstractC18809l3, bVar.f92961a, bVar.f92965e, iM91370n, c18768d2.f95319e, bVar.f92964d);
                }
                return m91119m(abstractC18809l3, bVar.f92961a, m91120n(abstractC18809l3, bVar.f92961a, bVar.f92965e), c18768d2.f95319e, bVar.f92964d);
            }
            int i10 = bVar.f92962b;
            int iM91360d = this.f95351a.m91360d(i10);
            if (iM91360d == -1) {
                return null;
            }
            int iM91371o = this.f95351a.m91371o(i10, bVar.f92963c);
            if (iM91371o < iM91360d) {
                return m91118l(abstractC18809l3, bVar.f92961a, i10, iM91371o, c18768d2.f95317c, bVar.f92964d);
            }
            long jLongValue = c18768d2.f95317c;
            if (jLongValue == -9223372036854775807L) {
                AbstractC18809l3.d dVar = this.f95352b;
                AbstractC18809l3.b bVar2 = this.f95351a;
                Pair<Object, Long> pairM91352o = abstractC18809l3.m91352o(dVar, bVar2, bVar2.f95541c, -9223372036854775807L, Math.max(0L, jM91019l));
                abstractC18809l4 = abstractC18809l3;
                if (pairM91352o == null) {
                    return null;
                }
                jLongValue = ((Long) pairM91352o.second).longValue();
            } else {
                abstractC18809l4 = abstractC18809l3;
            }
            return m91119m(abstractC18809l3, bVar.f92961a, Math.max(m91120n(abstractC18809l4, bVar.f92961a, bVar.f92962b), jLongValue), c18768d2.f95317c, bVar.f92964d);
        }
        int iM91349h = abstractC18809l3.m91349h(abstractC18809l3.mo88169f(bVar.f92961a), this.f95351a, this.f95352b, this.f95356f, this.f95357g);
        if (iM91349h == -1) {
            return null;
        }
        int i11 = abstractC18809l3.mo88086k(iM91349h, this.f95351a, true).f95541c;
        Object objM80393e = C15678a.m80393e(this.f95351a.f95540b);
        long j16 = c18768d2.f95315a.f92964d;
        if (abstractC18809l3.m91353r(i11, this.f95352b).f95568o == iM91349h) {
            Pair<Object, Long> pairM91352o2 = abstractC18809l3.m91352o(this.f95352b, this.f95351a, i11, -9223372036854775807L, Math.max(0L, jM91019l));
            if (pairM91352o2 == null) {
                return null;
            }
            Object obj2 = pairM91352o2.first;
            long jLongValue2 = ((Long) pairM91352o2.second).longValue();
            C18763c2 c18763c2M91017j = c18763c2.m91017j();
            if (c18763c2M91017j == null || !c18763c2M91017j.f95286b.equals(obj2)) {
                j12 = this.f95355e;
                this.f95355e = 1 + j12;
            } else {
                j12 = c18763c2M91017j.f95290f.f95315a.f92964d;
            }
            obj = obj2;
            j13 = jLongValue2;
            j11 = -9223372036854775807L;
        } else {
            j11 = 0;
            j12 = j16;
            obj = objM80393e;
            j13 = 0;
        }
        InterfaceC18082r.b bVarM91100z = m91100z(abstractC18809l3, obj, j13, j12, this.f95352b, this.f95351a);
        if (j11 == -9223372036854775807L || c18768d2.f95317c == -9223372036854775807L) {
            j14 = j13;
            j15 = j11;
        } else {
            if (abstractC18809l3.mo90918l(c18768d2.f95315a.f92961a, this.f95351a).m91362f() > 0) {
                AbstractC18809l3.b bVar3 = this.f95351a;
                if (bVar3.m91376t(bVar3.m91374r())) {
                    z11 = true;
                }
            }
            if (bVarM91100z.m88221b() && z11) {
                j14 = j13;
                j15 = c18768d2.f95317c;
            } else {
                if (z11) {
                    j13 = c18768d2.f95317c;
                }
                j14 = j13;
                j15 = j11;
            }
        }
        return m91117k(abstractC18809l3, bVarM91100z, j15, j14);
    }

    /* JADX INFO: renamed from: j */
    public C18763c2 m91116j() {
        return this.f95360j;
    }

    /* JADX INFO: renamed from: k */
    public final C18768d2 m91117k(AbstractC18809l3 abstractC18809l3, InterfaceC18082r.b bVar, long j10, long j11) {
        abstractC18809l3.mo90918l(bVar.f92961a, this.f95351a);
        boolean zM88221b = bVar.m88221b();
        Object obj = bVar.f92961a;
        return zM88221b ? m91118l(abstractC18809l3, obj, bVar.f92962b, bVar.f92963c, j10, bVar.f92964d) : m91119m(abstractC18809l3, obj, j11, j10, bVar.f92964d);
    }

    /* JADX INFO: renamed from: l */
    public final C18768d2 m91118l(AbstractC18809l3 abstractC18809l3, Object obj, int i10, int i11, long j10, long j11) {
        InterfaceC18082r.b bVar = new InterfaceC18082r.b(obj, i10, i11, j11);
        long jM91361e = abstractC18809l3.mo90918l(bVar.f92961a, this.f95351a).m91361e(bVar.f92962b, bVar.f92963c);
        long jM91366j = i11 == this.f95351a.m91370n(i10) ? this.f95351a.m91366j() : 0L;
        boolean zM91376t = this.f95351a.m91376t(bVar.f92962b);
        if (jM91361e != -9223372036854775807L && jM91366j >= jM91361e) {
            jM91366j = Math.max(0L, jM91361e - 1);
        }
        return new C18768d2(bVar, jM91366j, j10, -9223372036854775807L, jM91361e, zM91376t, false, false, false);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x004b  */
    /* JADX WARN: Code duplicated, block: B:36:0x0095  */
    /* JADX INFO: renamed from: m */
    public final C18768d2 m91119m(AbstractC18809l3 abstractC18809l3, Object obj, long j10, long j11, long j12) {
        boolean z10;
        long j13;
        long jM91365i;
        long j14;
        long jMax = j10;
        abstractC18809l3.mo90918l(obj, this.f95351a);
        int iM91363g = this.f95351a.m91363g(jMax);
        AbstractC18809l3.b bVar = this.f95351a;
        if (iM91363g == -1) {
            if (bVar.m91362f() > 0) {
                AbstractC18809l3.b bVar2 = this.f95351a;
                if (bVar2.m91376t(bVar2.m91374r())) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            } else {
                z10 = false;
            }
        } else if (bVar.m91376t(iM91363g)) {
            long jM91365i2 = this.f95351a.m91365i(iM91363g);
            AbstractC18809l3.b bVar3 = this.f95351a;
            if (jM91365i2 == bVar3.f95542d && bVar3.m91375s(iM91363g)) {
                z10 = true;
                iM91363g = -1;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        InterfaceC18082r.b bVar4 = new InterfaceC18082r.b(obj, j12, iM91363g);
        boolean zM91125s = m91125s(bVar4);
        boolean zM91127u = m91127u(abstractC18809l3, bVar4);
        boolean zM91126t = m91126t(abstractC18809l3, bVar4, zM91125s);
        boolean z11 = iM91363g != -1 && this.f95351a.m91376t(iM91363g);
        if (iM91363g == -1) {
            if (z10) {
                jM91365i = this.f95351a.f95542d;
            } else {
                j13 = -9223372036854775807L;
            }
            if (j13 != -9223372036854775807L || j13 == Long.MIN_VALUE) {
                j14 = this.f95351a.f95542d;
            } else {
                j14 = j13;
            }
            if (j14 != -9223372036854775807L && jMax >= j14) {
                jMax = Math.max(0L, j14 - 1);
            }
            return new C18768d2(bVar4, jMax, j11, j13, j14, z11, zM91125s, zM91127u, zM91126t);
        }
        jM91365i = this.f95351a.m91365i(iM91363g);
        j13 = jM91365i;
        if (j13 != -9223372036854775807L) {
            j14 = this.f95351a.f95542d;
        } else {
            j14 = this.f95351a.f95542d;
        }
        if (j14 != -9223372036854775807L) {
            jMax = Math.max(0L, j14 - 1);
        }
        return new C18768d2(bVar4, jMax, j11, j13, j14, z11, zM91125s, zM91127u, zM91126t);
    }

    /* JADX INFO: renamed from: n */
    public final long m91120n(AbstractC18809l3 abstractC18809l3, Object obj, int i10) {
        abstractC18809l3.mo90918l(obj, this.f95351a);
        long jM91365i = this.f95351a.m91365i(i10);
        AbstractC18809l3.b bVar = this.f95351a;
        return jM91365i == Long.MIN_VALUE ? bVar.f95542d : jM91365i + bVar.m91368l(i10);
    }

    /* JADX INFO: renamed from: o */
    public C18768d2 m91121o(long j10, C18823o2 c18823o2) {
        C18763c2 c18763c2 = this.f95360j;
        return c18763c2 == null ? m91114h(c18823o2) : m91115i(c18823o2.f95660a, c18763c2, j10);
    }

    /* JADX INFO: renamed from: p */
    public C18763c2 m91122p() {
        return this.f95358h;
    }

    /* JADX INFO: renamed from: q */
    public C18763c2 m91123q() {
        return this.f95359i;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0060  */
    /* JADX WARN: Code duplicated, block: B:24:0x006a  */
    /* JADX WARN: Code duplicated, block: B:29:0x0078  */
    /* JADX INFO: renamed from: r */
    public C18768d2 m91124r(AbstractC18809l3 abstractC18809l3, C18768d2 c18768d2) {
        long jM91369m;
        long j10;
        int i10;
        boolean zM91376t;
        int i11;
        InterfaceC18082r.b bVar = c18768d2.f95315a;
        boolean zM91125s = m91125s(bVar);
        boolean zM91127u = m91127u(abstractC18809l3, bVar);
        boolean zM91126t = m91126t(abstractC18809l3, bVar, zM91125s);
        abstractC18809l3.mo90918l(c18768d2.f95315a.f92961a, this.f95351a);
        long jM91365i = (bVar.m88221b() || (i11 = bVar.f92965e) == -1) ? -9223372036854775807L : this.f95351a.m91365i(i11);
        if (!bVar.m88221b()) {
            if (jM91365i == -9223372036854775807L || jM91365i == Long.MIN_VALUE) {
                jM91369m = this.f95351a.m91369m();
            } else {
                j10 = jM91365i;
            }
            if (bVar.m88221b()) {
                zM91376t = this.f95351a.m91376t(bVar.f92962b);
            } else {
                i10 = bVar.f92965e;
                if (i10 == -1 && this.f95351a.m91376t(i10)) {
                    zM91376t = true;
                } else {
                    zM91376t = false;
                }
            }
            return new C18768d2(bVar, c18768d2.f95316b, c18768d2.f95317c, jM91365i, j10, zM91376t, zM91125s, zM91127u, zM91126t);
        }
        jM91369m = this.f95351a.m91361e(bVar.f92962b, bVar.f92963c);
        j10 = jM91369m;
        if (bVar.m88221b()) {
            zM91376t = this.f95351a.m91376t(bVar.f92962b);
        } else {
            i10 = bVar.f92965e;
            if (i10 == -1) {
                zM91376t = false;
            } else {
                zM91376t = false;
            }
        }
        return new C18768d2(bVar, c18768d2.f95316b, c18768d2.f95317c, jM91365i, j10, zM91376t, zM91125s, zM91127u, zM91126t);
    }

    /* JADX INFO: renamed from: s */
    public final boolean m91125s(InterfaceC18082r.b bVar) {
        return !bVar.m88221b() && bVar.f92965e == -1;
    }

    /* JADX INFO: renamed from: t */
    public final boolean m91126t(AbstractC18809l3 abstractC18809l3, InterfaceC18082r.b bVar, boolean z10) {
        int iMo88169f = abstractC18809l3.mo88169f(bVar.f92961a);
        return !abstractC18809l3.m91353r(abstractC18809l3.m91350j(iMo88169f, this.f95351a).f95541c, this.f95352b).f95562i && abstractC18809l3.m91355v(iMo88169f, this.f95351a, this.f95352b, this.f95356f, this.f95357g) && z10;
    }

    /* JADX INFO: renamed from: u */
    public final boolean m91127u(AbstractC18809l3 abstractC18809l3, InterfaceC18082r.b bVar) {
        if (m91125s(bVar)) {
            return abstractC18809l3.m91353r(abstractC18809l3.mo90918l(bVar.f92961a, this.f95351a).f95541c, this.f95352b).f95569p == abstractC18809l3.mo88169f(bVar.f92961a);
        }
        return false;
    }

    /* JADX INFO: renamed from: v */
    public boolean m91128v(InterfaceC18078p interfaceC18078p) {
        C18763c2 c18763c2 = this.f95360j;
        return c18763c2 != null && c18763c2.f95285a == interfaceC18078p;
    }

    /* JADX INFO: renamed from: w */
    public final void m91129w() {
        final AbstractC15407z.a aVarM79731s = AbstractC15407z.m79731s();
        for (C18763c2 c18763c2M91017j = this.f95358h; c18763c2M91017j != null; c18763c2M91017j = c18763c2M91017j.m91017j()) {
            aVarM79731s.mo79454a(c18763c2M91017j.f95290f.f95315a);
        }
        C18763c2 c18763c2 = this.f95359i;
        final InterfaceC18082r.b bVar = c18763c2 == null ? null : c18763c2.f95290f.f95315a;
        this.f95354d.post(new Runnable() { // from class: tb.e2
            @Override // java.lang.Runnable
            public final void run() {
                this.f95334a.f95353c.mo92216G(aVarM79731s.m79747m(), bVar);
            }
        });
    }

    /* JADX INFO: renamed from: x */
    public void m91130x(long j10) {
        C18763c2 c18763c2 = this.f95360j;
        if (c18763c2 != null) {
            c18763c2.m91026s(j10);
        }
    }

    /* JADX INFO: renamed from: y */
    public boolean m91131y(C18763c2 c18763c2) {
        boolean z10 = false;
        C15678a.m80394f(c18763c2 != null);
        if (c18763c2.equals(this.f95360j)) {
            return false;
        }
        this.f95360j = c18763c2;
        while (c18763c2.m91017j() != null) {
            c18763c2 = c18763c2.m91017j();
            if (c18763c2 == this.f95359i) {
                this.f95359i = this.f95358h;
                z10 = true;
            }
            c18763c2.m91027t();
            this.f95361k--;
        }
        this.f95360j.m91029w(null);
        m91129w();
        return z10;
    }
}
