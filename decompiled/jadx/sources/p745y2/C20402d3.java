package p745y2;

import android.util.Pair;
import java.util.ArrayList;
import java.util.List;
import kg.AbstractC15407z;
import p321f3.InterfaceC13502b0;
import p321f3.InterfaceC13505c0;
import p567q2.AbstractC17569k0;
import p631t2.C18598a;
import p631t2.InterfaceC18634s;
import p771z2.InterfaceC20937a;

/* JADX INFO: renamed from: y2.d3 */
/* JADX INFO: loaded from: classes.dex */
public final class C20402d3 {

    /* JADX INFO: renamed from: c */
    public final InterfaceC20937a f100607c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC18634s f100608d;

    /* JADX INFO: renamed from: e */
    public final C20384a3.a f100609e;

    /* JADX INFO: renamed from: f */
    public long f100610f;

    /* JADX INFO: renamed from: g */
    public int f100611g;

    /* JADX INFO: renamed from: h */
    public boolean f100612h;

    /* JADX INFO: renamed from: i */
    public InterfaceC20477q0.c f100613i;

    /* JADX INFO: renamed from: j */
    public C20384a3 f100614j;

    /* JADX INFO: renamed from: k */
    public C20384a3 f100615k;

    /* JADX INFO: renamed from: l */
    public C20384a3 f100616l;

    /* JADX INFO: renamed from: m */
    public C20384a3 f100617m;

    /* JADX INFO: renamed from: n */
    public C20384a3 f100618n;

    /* JADX INFO: renamed from: o */
    public int f100619o;

    /* JADX INFO: renamed from: p */
    public Object f100620p;

    /* JADX INFO: renamed from: q */
    public long f100621q;

    /* JADX INFO: renamed from: a */
    public final AbstractC17569k0.b f100605a = new AbstractC17569k0.b();

    /* JADX INFO: renamed from: b */
    public final AbstractC17569k0.c f100606b = new AbstractC17569k0.c();

    /* JADX INFO: renamed from: r */
    public List<C20384a3> f100622r = new ArrayList();

    public C20402d3(InterfaceC20937a interfaceC20937a, InterfaceC18634s interfaceC18634s, C20384a3.a aVar, InterfaceC20477q0.c cVar) {
        this.f100607c = interfaceC20937a;
        this.f100608d = interfaceC18634s;
        this.f100609e = aVar;
        this.f100613i = cVar;
    }

    /* JADX INFO: renamed from: H */
    public static boolean m96335H(AbstractC17569k0.b bVar) {
        int iM85740c = bVar.m85740c();
        if (iM85740c != 0 && ((iM85740c != 1 || !bVar.m85754q(0)) && bVar.m85755r(bVar.m85752o()))) {
            long jM85746i = 0;
            if (bVar.m85742e(0L) == -1) {
                if (bVar.f89517d == 0) {
                    return true;
                }
                int i10 = iM85740c - (bVar.m85754q(iM85740c + (-1)) ? 2 : 1);
                for (int i11 = 0; i11 <= i10; i11++) {
                    jM85746i += bVar.m85746i(i11);
                }
                if (bVar.f89517d <= jM85746i) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: P */
    public static InterfaceC13505c0.b m96336P(AbstractC17569k0 abstractC17569k0, Object obj, long j10, long j11, AbstractC17569k0.c cVar, AbstractC17569k0.b bVar) {
        abstractC17569k0.mo72528h(obj, bVar);
        abstractC17569k0.m85735n(bVar.f89516c, cVar);
        for (int iMo72297b = abstractC17569k0.mo72297b(obj); m96335H(bVar) && iMo72297b <= cVar.f89551o; iMo72297b++) {
            abstractC17569k0.mo72298g(iMo72297b, bVar, true);
            obj = C18598a.m90016e(bVar.f89515b);
        }
        abstractC17569k0.mo72528h(obj, bVar);
        int iM85742e = bVar.m85742e(j10);
        return iM85742e == -1 ? new InterfaceC13505c0.b(obj, j11, bVar.m85741d(j10)) : new InterfaceC13505c0.b(obj, iM85742e, bVar.m85748k(iM85742e), j11);
    }

    /* JADX INFO: renamed from: e */
    public static boolean m96338e(long j10, long j11) {
        return j10 == -9223372036854775807L || j10 == j11;
    }

    /* JADX INFO: renamed from: A */
    public final boolean m96339A(Object obj, AbstractC17569k0 abstractC17569k0) {
        int iM85740c = abstractC17569k0.mo72528h(obj, this.f100605a).m85740c();
        int iM85752o = this.f100605a.m85752o();
        if (iM85740c <= 0 || !this.f100605a.m85755r(iM85752o)) {
            return false;
        }
        return iM85740c > 1 || this.f100605a.m85743f(iM85752o) != Long.MIN_VALUE;
    }

    /* JADX INFO: renamed from: B */
    public void m96340B(AbstractC17569k0 abstractC17569k0) {
        C20384a3 c20384a3;
        if (this.f100613i.f100903a == -9223372036854775807L || (c20384a3 = this.f100617m) == null) {
            m96350M();
            return;
        }
        ArrayList arrayList = new ArrayList();
        Pair<Object, Long> pairM96368i = m96368i(abstractC17569k0, c20384a3.f100462h.f100475a.f75577a, 0L);
        if (pairM96368i != null && !abstractC17569k0.m85735n(abstractC17569k0.mo72528h(pairM96368i.first, this.f100605a).f89516c, this.f100606b).m85763f()) {
            long jM96355S = m96355S(pairM96368i.first);
            if (jM96355S == -1) {
                jM96355S = this.f100610f;
                this.f100610f = 1 + jM96355S;
            }
            C20390b3 c20390b3M96377r = m96377r(abstractC17569k0, pairM96368i.first, ((Long) pairM96368i.second).longValue(), jM96355S);
            C20384a3 c20384a3M96352O = m96352O(c20390b3M96377r);
            if (c20384a3M96352O == null) {
                c20384a3M96352O = this.f100609e.mo96200a(c20390b3M96377r, (c20384a3.m96187m() + c20384a3.f100462h.f100479e) - c20390b3M96377r.f100476b);
            }
            arrayList.add(c20384a3M96352O);
        }
        m96349L(arrayList);
    }

    /* JADX INFO: renamed from: C */
    public final boolean m96341C(InterfaceC13505c0.b bVar) {
        return !bVar.m72295b() && bVar.f75581e == -1;
    }

    /* JADX INFO: renamed from: D */
    public final boolean m96342D(AbstractC17569k0 abstractC17569k0, InterfaceC13505c0.b bVar, boolean z10) {
        int iMo72297b = abstractC17569k0.mo72297b(bVar.f75577a);
        return !abstractC17569k0.m85735n(abstractC17569k0.m85732f(iMo72297b, this.f100605a).f89516c, this.f100606b).f89545i && abstractC17569k0.m85737r(iMo72297b, this.f100605a, this.f100606b, this.f100611g, this.f100612h) && z10;
    }

    /* JADX INFO: renamed from: E */
    public final boolean m96343E(AbstractC17569k0 abstractC17569k0, InterfaceC13505c0.b bVar) {
        if (m96341C(bVar)) {
            return abstractC17569k0.m85735n(abstractC17569k0.mo72528h(bVar.f75577a, this.f100605a).f89516c, this.f100606b).f89551o == abstractC17569k0.mo72297b(bVar.f75577a);
        }
        return false;
    }

    /* JADX INFO: renamed from: F */
    public boolean m96344F(InterfaceC13502b0 interfaceC13502b0) {
        C20384a3 c20384a3 = this.f100617m;
        return c20384a3 != null && c20384a3.f100455a == interfaceC13502b0;
    }

    /* JADX INFO: renamed from: G */
    public boolean m96345G(InterfaceC13502b0 interfaceC13502b0) {
        C20384a3 c20384a3 = this.f100618n;
        return c20384a3 != null && c20384a3.f100455a == interfaceC13502b0;
    }

    /* JADX INFO: renamed from: I */
    public void m96346I() {
        C20384a3 c20384a3 = this.f100618n;
        if (c20384a3 == null || c20384a3.m96194t()) {
            this.f100618n = null;
            for (int i10 = 0; i10 < this.f100622r.size(); i10++) {
                C20384a3 c20384a4 = this.f100622r.get(i10);
                if (!c20384a4.m96194t()) {
                    this.f100618n = c20384a4;
                    return;
                }
            }
        }
    }

    /* JADX INFO: renamed from: J */
    public final void m96347J() {
        final AbstractC15407z.a aVarM79731s = AbstractC15407z.m79731s();
        for (C20384a3 c20384a3M96185k = this.f100614j; c20384a3M96185k != null; c20384a3M96185k = c20384a3M96185k.m96185k()) {
            aVarM79731s.mo79454a(c20384a3M96185k.f100462h.f100475a);
        }
        C20384a3 c20384a3 = this.f100615k;
        final InterfaceC13505c0.b bVar = c20384a3 == null ? null : c20384a3.f100462h.f100475a;
        this.f100608d.mo90197g(new Runnable() { // from class: y2.c3
            @Override // java.lang.Runnable
            public final void run() {
                this.f100589a.f100607c.mo98121Q(aVarM79731s.m79747m(), bVar);
            }
        });
    }

    /* JADX INFO: renamed from: K */
    public void m96348K(long j10) {
        C20384a3 c20384a3 = this.f100617m;
        if (c20384a3 != null) {
            c20384a3.m96197w(j10);
        }
    }

    /* JADX INFO: renamed from: L */
    public final void m96349L(List<C20384a3> list) {
        for (int i10 = 0; i10 < this.f100622r.size(); i10++) {
            this.f100622r.get(i10).m96198x();
        }
        this.f100622r = list;
        this.f100618n = null;
        m96346I();
    }

    /* JADX INFO: renamed from: M */
    public void m96350M() {
        if (this.f100622r.isEmpty()) {
            return;
        }
        m96349L(new ArrayList());
    }

    /* JADX INFO: renamed from: N */
    public int m96351N(C20384a3 c20384a3) {
        C18598a.m90020i(c20384a3);
        int i10 = 0;
        if (c20384a3.equals(this.f100617m)) {
            return 0;
        }
        this.f100617m = c20384a3;
        while (c20384a3.m96185k() != null) {
            c20384a3 = (C20384a3) C18598a.m90016e(c20384a3.m96185k());
            if (c20384a3 == this.f100615k) {
                C20384a3 c20384a4 = this.f100614j;
                this.f100615k = c20384a4;
                this.f100616l = c20384a4;
                i10 = 3;
            }
            if (c20384a3 == this.f100616l) {
                this.f100616l = this.f100615k;
                i10 |= 2;
            }
            c20384a3.m96198x();
            this.f100619o--;
        }
        ((C20384a3) C18598a.m90016e(this.f100617m)).m96171A(null);
        m96347J();
        return i10;
    }

    /* JADX INFO: renamed from: O */
    public final C20384a3 m96352O(C20390b3 c20390b3) {
        for (int i10 = 0; i10 < this.f100622r.size(); i10++) {
            if (this.f100622r.get(i10).m96179d(c20390b3)) {
                return this.f100622r.remove(i10);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: Q */
    public InterfaceC13505c0.b m96353Q(AbstractC17569k0 abstractC17569k0, Object obj, long j10) {
        long jM96354R = m96354R(abstractC17569k0, obj);
        abstractC17569k0.mo72528h(obj, this.f100605a);
        abstractC17569k0.m85735n(this.f100605a.f89516c, this.f100606b);
        boolean z10 = false;
        for (int iMo72297b = abstractC17569k0.mo72297b(obj); iMo72297b >= this.f100606b.f89550n; iMo72297b--) {
            abstractC17569k0.mo72298g(iMo72297b, this.f100605a, true);
            boolean z11 = this.f100605a.m85740c() > 0;
            z10 |= z11;
            AbstractC17569k0.b bVar = this.f100605a;
            if (bVar.m85742e(bVar.f89517d) != -1) {
                obj = C18598a.m90016e(this.f100605a.f89515b);
            }
            if (z10 && (!z11 || this.f100605a.f89517d != 0)) {
                break;
            }
        }
        return m96336P(abstractC17569k0, obj, j10, jM96354R, this.f100606b, this.f100605a);
    }

    /* JADX INFO: renamed from: R */
    public final long m96354R(AbstractC17569k0 abstractC17569k0, Object obj) {
        int iMo72297b;
        int i10 = abstractC17569k0.mo72528h(obj, this.f100605a).f89516c;
        Object obj2 = this.f100620p;
        if (obj2 != null && (iMo72297b = abstractC17569k0.mo72297b(obj2)) != -1 && abstractC17569k0.m85732f(iMo72297b, this.f100605a).f89516c == i10) {
            return this.f100621q;
        }
        for (C20384a3 c20384a3M96185k = this.f100614j; c20384a3M96185k != null; c20384a3M96185k = c20384a3M96185k.m96185k()) {
            if (c20384a3M96185k.f100456b.equals(obj)) {
                return c20384a3M96185k.f100462h.f100475a.f75580d;
            }
        }
        for (C20384a3 c20384a3M96185k2 = this.f100614j; c20384a3M96185k2 != null; c20384a3M96185k2 = c20384a3M96185k2.m96185k()) {
            int iMo72297b2 = abstractC17569k0.mo72297b(c20384a3M96185k2.f100456b);
            if (iMo72297b2 != -1 && abstractC17569k0.m85732f(iMo72297b2, this.f100605a).f89516c == i10) {
                return c20384a3M96185k2.f100462h.f100475a.f75580d;
            }
        }
        long jM96355S = m96355S(obj);
        if (jM96355S != -1) {
            return jM96355S;
        }
        long j10 = this.f100610f;
        this.f100610f = 1 + j10;
        if (this.f100614j == null) {
            this.f100620p = obj;
            this.f100621q = j10;
        }
        return j10;
    }

    /* JADX INFO: renamed from: S */
    public final long m96355S(Object obj) {
        for (int i10 = 0; i10 < this.f100622r.size(); i10++) {
            C20384a3 c20384a3 = this.f100622r.get(i10);
            if (c20384a3.f100456b.equals(obj)) {
                return c20384a3.f100462h.f100475a.f75580d;
            }
        }
        return -1L;
    }

    /* JADX INFO: renamed from: T */
    public boolean m96356T() {
        C20384a3 c20384a3 = this.f100617m;
        if (c20384a3 != null) {
            return !c20384a3.f100462h.f100484j && c20384a3.m96193s() && this.f100617m.f100462h.f100479e != -9223372036854775807L && this.f100619o < 100;
        }
        return true;
    }

    /* JADX INFO: renamed from: U */
    public final int m96357U(AbstractC17569k0 abstractC17569k0) {
        AbstractC17569k0 abstractC17569k1;
        C20384a3 c20384a3M96185k = this.f100614j;
        if (c20384a3M96185k == null) {
            return 0;
        }
        int iMo72297b = abstractC17569k0.mo72297b(c20384a3M96185k.f100456b);
        while (true) {
            abstractC17569k1 = abstractC17569k0;
            iMo72297b = abstractC17569k1.m85731d(iMo72297b, this.f100605a, this.f100606b, this.f100611g, this.f100612h);
            while (((C20384a3) C18598a.m90016e(c20384a3M96185k)).m96185k() != null && !c20384a3M96185k.f100462h.f100482h) {
                c20384a3M96185k = c20384a3M96185k.m96185k();
            }
            C20384a3 c20384a3M96185k2 = c20384a3M96185k.m96185k();
            if (iMo72297b == -1 || c20384a3M96185k2 == null || abstractC17569k1.mo72297b(c20384a3M96185k2.f100456b) != iMo72297b) {
                break;
            }
            c20384a3M96185k = c20384a3M96185k2;
            abstractC17569k0 = abstractC17569k1;
        }
        int iM96351N = m96351N(c20384a3M96185k);
        c20384a3M96185k.f100462h = m96385z(abstractC17569k1, c20384a3M96185k.f100462h);
        return iM96351N;
    }

    /* JADX INFO: renamed from: V */
    public void m96358V(AbstractC17569k0 abstractC17569k0, InterfaceC20477q0.c cVar) {
        this.f100613i = cVar;
        m96340B(abstractC17569k0);
    }

    /* JADX WARN: Code duplicated, block: B:49:0x0094  */
    /* JADX INFO: renamed from: W */
    public int m96359W(AbstractC17569k0 abstractC17569k0, long j10, long j11, long j12) {
        C20390b3 c20390b3M96385z;
        boolean z10;
        C20384a3 c20384a3M96185k = this.f100614j;
        C20384a3 c20384a3 = null;
        while (c20384a3M96185k != null) {
            C20390b3 c20390b3 = c20384a3M96185k.f100462h;
            if (c20384a3 == null) {
                c20390b3M96385z = m96385z(abstractC17569k0, c20390b3);
            } else {
                C20390b3 c20390b3M96371l = m96371l(abstractC17569k0, c20384a3, j10);
                if (c20390b3M96371l == null || !m96365f(c20390b3, c20390b3M96371l)) {
                    return m96351N(c20384a3);
                }
                c20390b3M96385z = c20390b3M96371l;
            }
            c20384a3M96185k.f100462h = c20390b3M96385z.m96203a(c20390b3.f100477c);
            if (c20390b3.f100479e != c20390b3M96385z.f100479e) {
                c20384a3M96185k.m96175E();
                long j13 = c20390b3M96385z.f100479e;
                long jM96174D = j13 == -9223372036854775807L ? Long.MAX_VALUE : c20384a3M96185k.m96174D(j13);
                boolean z11 = c20384a3M96185k == this.f100615k && !c20384a3M96185k.f100462h.f100481g && (j11 == Long.MIN_VALUE || j11 >= jM96174D);
                boolean z12 = c20384a3M96185k == this.f100616l && (j12 == Long.MIN_VALUE || j12 >= jM96174D);
                int iM96351N = m96351N(c20384a3M96185k);
                if (iM96351N != 0) {
                    return iM96351N;
                }
                long j14 = c20390b3.f100479e;
                if (j14 == -9223372036854775807L && c20390b3.f100478d == Long.MIN_VALUE) {
                    long j15 = c20390b3M96385z.f100478d;
                    if (j15 == -9223372036854775807L || j15 == Long.MIN_VALUE) {
                        z10 = false;
                    } else {
                        z10 = true;
                    }
                } else {
                    z10 = false;
                }
                int i10 = (!z11 || (j14 == -9223372036854775807L && !z10)) ? 0 : 1;
                return z12 ? i10 | 2 : i10;
            }
            c20384a3 = c20384a3M96185k;
            c20384a3M96185k = c20384a3M96185k.m96185k();
        }
        return 0;
    }

    /* JADX INFO: renamed from: X */
    public int m96360X(AbstractC17569k0 abstractC17569k0, int i10) {
        this.f100611g = i10;
        return m96357U(abstractC17569k0);
    }

    /* JADX INFO: renamed from: Y */
    public int m96361Y(AbstractC17569k0 abstractC17569k0, boolean z10) {
        this.f100612h = z10;
        return m96357U(abstractC17569k0);
    }

    /* JADX INFO: renamed from: b */
    public C20384a3 m96362b() {
        C20384a3 c20384a3 = this.f100614j;
        if (c20384a3 == null) {
            return null;
        }
        if (c20384a3 == this.f100615k) {
            this.f100615k = c20384a3.m96185k();
        }
        C20384a3 c20384a4 = this.f100614j;
        if (c20384a4 == this.f100616l) {
            this.f100616l = c20384a4.m96185k();
        }
        this.f100614j.m96198x();
        int i10 = this.f100619o - 1;
        this.f100619o = i10;
        if (i10 == 0) {
            this.f100617m = null;
            C20384a3 c20384a5 = this.f100614j;
            this.f100620p = c20384a5.f100456b;
            this.f100621q = c20384a5.f100462h.f100475a.f75580d;
        }
        this.f100614j = this.f100614j.m96185k();
        m96347J();
        return this.f100614j;
    }

    /* JADX INFO: renamed from: c */
    public C20384a3 m96363c() {
        this.f100616l = ((C20384a3) C18598a.m90020i(this.f100616l)).m96185k();
        m96347J();
        return (C20384a3) C18598a.m90020i(this.f100616l);
    }

    /* JADX INFO: renamed from: d */
    public C20384a3 m96364d() {
        C20384a3 c20384a3 = this.f100616l;
        C20384a3 c20384a4 = this.f100615k;
        if (c20384a3 == c20384a4) {
            this.f100616l = ((C20384a3) C18598a.m90020i(c20384a4)).m96185k();
        }
        this.f100615k = ((C20384a3) C18598a.m90020i(this.f100615k)).m96185k();
        m96347J();
        return (C20384a3) C18598a.m90020i(this.f100615k);
    }

    /* JADX INFO: renamed from: f */
    public final boolean m96365f(C20390b3 c20390b3, C20390b3 c20390b4) {
        return c20390b3.f100476b == c20390b4.f100476b && c20390b3.f100475a.equals(c20390b4.f100475a);
    }

    /* JADX INFO: renamed from: g */
    public void m96366g() {
        if (this.f100619o == 0) {
            return;
        }
        C20384a3 c20384a3M96185k = (C20384a3) C18598a.m90020i(this.f100614j);
        this.f100620p = c20384a3M96185k.f100456b;
        this.f100621q = c20384a3M96185k.f100462h.f100475a.f75580d;
        while (c20384a3M96185k != null) {
            c20384a3M96185k.m96198x();
            c20384a3M96185k = c20384a3M96185k.m96185k();
        }
        this.f100614j = null;
        this.f100617m = null;
        this.f100615k = null;
        this.f100616l = null;
        this.f100619o = 0;
        m96347J();
    }

    /* JADX INFO: renamed from: h */
    public C20384a3 m96367h(C20390b3 c20390b3) {
        C20384a3 c20384a3 = this.f100617m;
        long jM96187m = c20384a3 == null ? 1000000000000L : (c20384a3.m96187m() + this.f100617m.f100462h.f100479e) - c20390b3.f100476b;
        C20384a3 c20384a3M96352O = m96352O(c20390b3);
        if (c20384a3M96352O == null) {
            c20384a3M96352O = this.f100609e.mo96200a(c20390b3, jM96187m);
        } else {
            c20384a3M96352O.f100462h = c20390b3;
            c20384a3M96352O.m96172B(jM96187m);
        }
        C20384a3 c20384a4 = this.f100617m;
        if (c20384a4 != null) {
            c20384a4.m96171A(c20384a3M96352O);
        } else {
            this.f100614j = c20384a3M96352O;
            this.f100615k = c20384a3M96352O;
            this.f100616l = c20384a3M96352O;
        }
        this.f100620p = null;
        this.f100617m = c20384a3M96352O;
        this.f100619o++;
        m96347J();
        return c20384a3M96352O;
    }

    /* JADX INFO: renamed from: i */
    public final Pair<Object, Long> m96368i(AbstractC17569k0 abstractC17569k0, Object obj, long j10) {
        int iMo72527e = abstractC17569k0.mo72527e(abstractC17569k0.mo72528h(obj, this.f100605a).f89516c, this.f100611g, this.f100612h);
        if (iMo72527e != -1) {
            return abstractC17569k0.m85734k(this.f100606b, this.f100605a, iMo72527e, -9223372036854775807L, j10);
        }
        return null;
    }

    /* JADX INFO: renamed from: j */
    public final C20390b3 m96369j(C20492s3 c20492s3) {
        return m96374o(c20492s3.f100948a, c20492s3.f100949b, c20492s3.f100950c, c20492s3.f100966s);
    }

    /* JADX INFO: renamed from: k */
    public final C20390b3 m96370k(AbstractC17569k0 abstractC17569k0, C20384a3 c20384a3, long j10) {
        Object obj;
        long j11;
        C20390b3 c20390b3 = c20384a3.f100462h;
        int iM85731d = abstractC17569k0.m85731d(abstractC17569k0.mo72297b(c20390b3.f100475a.f75577a), this.f100605a, this.f100606b, this.f100611g, this.f100612h);
        if (iM85731d == -1) {
            return null;
        }
        int i10 = abstractC17569k0.mo72298g(iM85731d, this.f100605a, true).f89516c;
        Object objM90016e = C18598a.m90016e(this.f100605a.f89515b);
        long j12 = c20390b3.f100475a.f75580d;
        long j13 = 0;
        if (abstractC17569k0.m85735n(i10, this.f100606b).f89550n == iM85731d) {
            Pair<Object, Long> pairM85734k = abstractC17569k0.m85734k(this.f100606b, this.f100605a, i10, -9223372036854775807L, Math.max(0L, j10));
            if (pairM85734k == null) {
                return null;
            }
            Object obj2 = pairM85734k.first;
            long jLongValue = ((Long) pairM85734k.second).longValue();
            C20384a3 c20384a3M96185k = c20384a3.m96185k();
            if (c20384a3M96185k == null || !c20384a3M96185k.f100456b.equals(obj2)) {
                long jM96355S = m96355S(obj2);
                if (jM96355S == -1) {
                    jM96355S = this.f100610f;
                    this.f100610f = 1 + jM96355S;
                }
                j12 = jM96355S;
            } else {
                j12 = c20384a3M96185k.f100462h.f100475a.f75580d;
            }
            obj = obj2;
            j11 = jLongValue;
            j13 = -9223372036854775807L;
        } else {
            obj = objM90016e;
            j11 = 0;
        }
        InterfaceC13505c0.b bVarM96336P = m96336P(abstractC17569k0, obj, j11, j12, this.f100606b, this.f100605a);
        if (j13 != -9223372036854775807L && c20390b3.f100477c != -9223372036854775807L) {
            boolean zM96339A = m96339A(c20390b3.f100475a.f75577a, abstractC17569k0);
            if (bVarM96336P.m72295b() && zM96339A) {
                j13 = c20390b3.f100477c;
            } else if (zM96339A) {
                j11 = c20390b3.f100477c;
            }
        }
        return m96374o(abstractC17569k0, bVarM96336P, j13, j11);
    }

    /* JADX INFO: renamed from: l */
    public final C20390b3 m96371l(AbstractC17569k0 abstractC17569k0, C20384a3 c20384a3, long j10) {
        C20390b3 c20390b3 = c20384a3.f100462h;
        long jM96187m = (c20384a3.m96187m() + c20390b3.f100479e) - j10;
        return c20390b3.f100482h ? m96370k(abstractC17569k0, c20384a3, jM96187m) : m96372m(abstractC17569k0, c20384a3, jM96187m);
    }

    /* JADX INFO: renamed from: m */
    public final C20390b3 m96372m(AbstractC17569k0 abstractC17569k0, C20384a3 c20384a3, long j10) {
        C20390b3 c20390b3 = c20384a3.f100462h;
        InterfaceC13505c0.b bVar = c20390b3.f100475a;
        abstractC17569k0.mo72528h(bVar.f75577a, this.f100605a);
        boolean z10 = c20390b3.f100481g;
        if (!bVar.m72295b()) {
            int i10 = bVar.f75581e;
            if (i10 != -1 && this.f100605a.m85754q(i10)) {
                return m96370k(abstractC17569k0, c20384a3, j10);
            }
            int iM85748k = this.f100605a.m85748k(bVar.f75581e);
            boolean z11 = this.f100605a.m85755r(bVar.f75581e) && this.f100605a.m85745h(bVar.f75581e, iM85748k) == 3;
            if (iM85748k == this.f100605a.m85738a(bVar.f75581e) || z11) {
                return m96376q(abstractC17569k0, bVar.f75577a, m96378s(abstractC17569k0, bVar.f75577a, bVar.f75581e), c20390b3.f100479e, bVar.f75580d, false);
            }
            return m96375p(abstractC17569k0, bVar.f75577a, bVar.f75581e, iM85748k, c20390b3.f100479e, bVar.f75580d, z10);
        }
        int i11 = bVar.f75578b;
        int iM85738a = this.f100605a.m85738a(i11);
        if (iM85738a == -1) {
            return null;
        }
        int iM85749l = this.f100605a.m85749l(i11, bVar.f75579c);
        if (iM85749l < iM85738a) {
            return m96375p(abstractC17569k0, bVar.f75577a, i11, iM85749l, c20390b3.f100477c, bVar.f75580d, z10);
        }
        long jLongValue = c20390b3.f100477c;
        if (jLongValue == -9223372036854775807L) {
            AbstractC17569k0.c cVar = this.f100606b;
            AbstractC17569k0.b bVar2 = this.f100605a;
            Pair<Object, Long> pairM85734k = abstractC17569k0.m85734k(cVar, bVar2, bVar2.f89516c, -9223372036854775807L, Math.max(0L, j10));
            if (pairM85734k == null) {
                return null;
            }
            jLongValue = ((Long) pairM85734k.second).longValue();
        }
        return m96376q(abstractC17569k0, bVar.f75577a, Math.max(m96378s(abstractC17569k0, bVar.f75577a, bVar.f75578b), jLongValue), c20390b3.f100477c, bVar.f75580d, z10);
    }

    /* JADX INFO: renamed from: n */
    public C20384a3 m96373n() {
        return this.f100617m;
    }

    /* JADX INFO: renamed from: o */
    public final C20390b3 m96374o(AbstractC17569k0 abstractC17569k0, InterfaceC13505c0.b bVar, long j10, long j11) {
        abstractC17569k0.mo72528h(bVar.f75577a, this.f100605a);
        boolean zM72295b = bVar.m72295b();
        Object obj = bVar.f75577a;
        return zM72295b ? m96375p(abstractC17569k0, obj, bVar.f75578b, bVar.f75579c, j10, bVar.f75580d, false) : m96376q(abstractC17569k0, obj, j11, j10, bVar.f75580d, false);
    }

    /* JADX INFO: renamed from: p */
    public final C20390b3 m96375p(AbstractC17569k0 abstractC17569k0, Object obj, int i10, int i11, long j10, long j11, boolean z10) {
        InterfaceC13505c0.b bVar = new InterfaceC13505c0.b(obj, i10, i11, j11);
        long jM85739b = abstractC17569k0.mo72528h(bVar.f75577a, this.f100605a).m85739b(bVar.f75578b, bVar.f75579c);
        long jM85744g = i11 == this.f100605a.m85748k(i10) ? this.f100605a.m85744g() : 0L;
        boolean zM85755r = this.f100605a.m85755r(bVar.f75578b);
        if (jM85739b != -9223372036854775807L && jM85744g >= jM85739b) {
            jM85744g = Math.max(0L, jM85739b - 1);
        }
        return new C20390b3(bVar, jM85744g, j10, -9223372036854775807L, jM85739b, z10, zM85755r, false, false, false);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x004b  */
    /* JADX WARN: Code duplicated, block: B:46:0x00b4  */
    /* JADX INFO: renamed from: q */
    public final C20390b3 m96376q(AbstractC17569k0 abstractC17569k0, Object obj, long j10, long j11, long j12, boolean z10) {
        boolean z11;
        long j13;
        long jM85743f;
        long j14;
        long jMax = j10;
        abstractC17569k0.mo72528h(obj, this.f100605a);
        int iM85741d = this.f100605a.m85741d(jMax);
        AbstractC17569k0.b bVar = this.f100605a;
        int i10 = 1;
        if (iM85741d == -1) {
            if (bVar.m85740c() > 0) {
                AbstractC17569k0.b bVar2 = this.f100605a;
                if (bVar2.m85755r(bVar2.m85752o())) {
                    z11 = true;
                } else {
                    z11 = false;
                }
            } else {
                z11 = false;
            }
        } else if (bVar.m85755r(iM85741d)) {
            long jM85743f2 = this.f100605a.m85743f(iM85741d);
            AbstractC17569k0.b bVar3 = this.f100605a;
            if (jM85743f2 == bVar3.f89517d && bVar3.m85753p(iM85741d)) {
                z11 = true;
                iM85741d = -1;
            } else {
                z11 = false;
            }
        } else {
            z11 = false;
        }
        InterfaceC13505c0.b bVar4 = new InterfaceC13505c0.b(obj, j12, iM85741d);
        boolean zM96341C = m96341C(bVar4);
        boolean zM96343E = m96343E(abstractC17569k0, bVar4);
        boolean zM96342D = m96342D(abstractC17569k0, bVar4, zM96341C);
        boolean z12 = (iM85741d == -1 || !this.f100605a.m85755r(iM85741d) || this.f100605a.m85754q(iM85741d)) ? false : true;
        boolean z13 = iM85741d != -1 && this.f100605a.m85754q(iM85741d) && this.f100605a.m85755r(iM85741d);
        if (iM85741d == -1 || z13) {
            if (z11) {
                jM85743f = this.f100605a.f89517d;
            } else {
                j13 = -9223372036854775807L;
            }
            if (j13 != -9223372036854775807L || j13 == Long.MIN_VALUE) {
                j14 = this.f100605a.f89517d;
            } else {
                j14 = j13;
            }
            if (j14 != -9223372036854775807L && jMax >= j14) {
                if (!zM96342D && z11) {
                    i10 = 0;
                }
                jMax = Math.max(0L, j14 - ((long) i10));
            }
            return new C20390b3(bVar4, jMax, j11, j13, j14, z10, z12, zM96341C, zM96343E, zM96342D);
        }
        jM85743f = this.f100605a.m85743f(iM85741d);
        j13 = jM85743f;
        if (j13 != -9223372036854775807L) {
            j14 = this.f100605a.f89517d;
        } else {
            j14 = this.f100605a.f89517d;
        }
        if (j14 != -9223372036854775807L) {
            if (!zM96342D) {
                i10 = 0;
            }
            jMax = Math.max(0L, j14 - ((long) i10));
        }
        return new C20390b3(bVar4, jMax, j11, j13, j14, z10, z12, zM96341C, zM96343E, zM96342D);
    }

    /* JADX INFO: renamed from: r */
    public final C20390b3 m96377r(AbstractC17569k0 abstractC17569k0, Object obj, long j10, long j11) {
        InterfaceC13505c0.b bVarM96336P = m96336P(abstractC17569k0, obj, j10, j11, this.f100606b, this.f100605a);
        boolean zM72295b = bVarM96336P.m72295b();
        Object obj2 = bVarM96336P.f75577a;
        return zM72295b ? m96375p(abstractC17569k0, obj2, bVarM96336P.f75578b, bVarM96336P.f75579c, j10, bVarM96336P.f75580d, false) : m96376q(abstractC17569k0, obj2, j10, -9223372036854775807L, bVarM96336P.f75580d, false);
    }

    /* JADX INFO: renamed from: s */
    public final long m96378s(AbstractC17569k0 abstractC17569k0, Object obj, int i10) {
        abstractC17569k0.mo72528h(obj, this.f100605a);
        long jM85743f = this.f100605a.m85743f(i10);
        AbstractC17569k0.b bVar = this.f100605a;
        return jM85743f == Long.MIN_VALUE ? bVar.f89517d : jM85743f + bVar.m85746i(i10);
    }

    /* JADX INFO: renamed from: t */
    public C20390b3 m96379t(long j10, C20492s3 c20492s3) {
        C20384a3 c20384a3 = this.f100617m;
        return c20384a3 == null ? m96369j(c20492s3) : m96371l(c20492s3.f100948a, c20384a3, j10);
    }

    /* JADX INFO: renamed from: u */
    public C20384a3 m96380u() {
        return this.f100614j;
    }

    /* JADX INFO: renamed from: v */
    public C20384a3 m96381v(InterfaceC13502b0 interfaceC13502b0) {
        for (int i10 = 0; i10 < this.f100622r.size(); i10++) {
            C20384a3 c20384a3 = this.f100622r.get(i10);
            if (c20384a3.f100455a == interfaceC13502b0) {
                return c20384a3;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: w */
    public C20384a3 m96382w() {
        return this.f100618n;
    }

    /* JADX INFO: renamed from: x */
    public C20384a3 m96383x() {
        return this.f100616l;
    }

    /* JADX INFO: renamed from: y */
    public C20384a3 m96384y() {
        return this.f100615k;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0062  */
    /* JADX WARN: Code duplicated, block: B:24:0x006c  */
    /* JADX WARN: Code duplicated, block: B:29:0x007a  */
    /* JADX INFO: renamed from: z */
    public C20390b3 m96385z(AbstractC17569k0 abstractC17569k0, C20390b3 c20390b3) {
        long jM85747j;
        long j10;
        int i10;
        boolean zM85755r;
        int i11;
        InterfaceC13505c0.b bVar = c20390b3.f100475a;
        boolean zM96341C = m96341C(bVar);
        boolean zM96343E = m96343E(abstractC17569k0, bVar);
        boolean zM96342D = m96342D(abstractC17569k0, bVar, zM96341C);
        abstractC17569k0.mo72528h(c20390b3.f100475a.f75577a, this.f100605a);
        long jM85743f = (bVar.m72295b() || (i11 = bVar.f75581e) == -1) ? -9223372036854775807L : this.f100605a.m85743f(i11);
        if (!bVar.m72295b()) {
            if (jM85743f == -9223372036854775807L || jM85743f == Long.MIN_VALUE) {
                jM85747j = this.f100605a.m85747j();
            } else {
                j10 = jM85743f;
            }
            if (bVar.m72295b()) {
                zM85755r = this.f100605a.m85755r(bVar.f75578b);
            } else {
                i10 = bVar.f75581e;
                if (i10 == -1 && this.f100605a.m85755r(i10)) {
                    zM85755r = true;
                } else {
                    zM85755r = false;
                }
            }
            return new C20390b3(bVar, c20390b3.f100476b, c20390b3.f100477c, jM85743f, j10, c20390b3.f100480f, zM85755r, zM96341C, zM96343E, zM96342D);
        }
        jM85747j = this.f100605a.m85739b(bVar.f75578b, bVar.f75579c);
        j10 = jM85747j;
        if (bVar.m72295b()) {
            zM85755r = this.f100605a.m85755r(bVar.f75578b);
        } else {
            i10 = bVar.f75581e;
            if (i10 == -1) {
                zM85755r = false;
            } else {
                zM85755r = false;
            }
        }
        return new C20390b3(bVar, c20390b3.f100476b, c20390b3.f100477c, jM85743f, j10, c20390b3.f100480f, zM85755r, zM96341C, zM96343E, zM96342D);
    }
}
