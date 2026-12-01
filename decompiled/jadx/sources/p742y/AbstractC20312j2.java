package p742y;

import android.annotation.SuppressLint;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import p022b0.AbstractC1418s2;
import p022b0.AbstractC1440y0;
import p022b0.C1398n2;
import p022b0.C1425u1;
import p022b0.InterfaceC1349c0;
import p022b0.InterfaceC1357d3;
import p022b0.InterfaceC1362e3;
import p022b0.InterfaceC1364f0;
import p022b0.InterfaceC1368g0;
import p022b0.InterfaceC1385k1;
import p022b0.InterfaceC1420t0;
import p038c0.C2083q;
import p318f0.InterfaceC13467m;
import p425k0.C15174z0;
import p484n0.C16373c;
import p614rp.C18237m;
import p630t1.C18595i;

/* JADX INFO: renamed from: y.j2 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC20312j2 {

    /* JADX INFO: renamed from: d */
    public InterfaceC1357d3<?> f100189d;

    /* JADX INFO: renamed from: e */
    public InterfaceC1357d3<?> f100190e;

    /* JADX INFO: renamed from: f */
    public InterfaceC1357d3<?> f100191f;

    /* JADX INFO: renamed from: g */
    public AbstractC1418s2 f100192g;

    /* JADX INFO: renamed from: h */
    public InterfaceC1357d3<?> f100193h;

    /* JADX INFO: renamed from: i */
    public Rect f100194i;

    /* JADX INFO: renamed from: k */
    public InterfaceC1368g0 f100196k;

    /* JADX INFO: renamed from: l */
    public InterfaceC1368g0 f100197l;

    /* JADX INFO: renamed from: m */
    public AbstractC20324n f100198m;

    /* JADX INFO: renamed from: n */
    public String f100199n;

    /* JADX INFO: renamed from: a */
    public final Set<b> f100186a = new HashSet();

    /* JADX INFO: renamed from: b */
    public final Object f100187b = new Object();

    /* JADX INFO: renamed from: c */
    public a f100188c = a.INACTIVE;

    /* JADX INFO: renamed from: j */
    public Matrix f100195j = new Matrix();

    /* JADX INFO: renamed from: o */
    public C1398n2 f100200o = C1398n2.m7432b();

    /* JADX INFO: renamed from: p */
    public C1398n2 f100201p = C1398n2.m7432b();

    /* JADX INFO: renamed from: y.j2$a */
    public enum a {
        ACTIVE,
        INACTIVE
    }

    /* JADX INFO: renamed from: y.j2$b */
    public interface b {
        /* JADX INFO: renamed from: c */
        void mo83379c(AbstractC20312j2 abstractC20312j2);

        /* JADX INFO: renamed from: d */
        void mo83380d(AbstractC20312j2 abstractC20312j2);

        /* JADX INFO: renamed from: l */
        void mo83381l(AbstractC20312j2 abstractC20312j2);

        /* JADX INFO: renamed from: q */
        void mo83382q(AbstractC20312j2 abstractC20312j2);
    }

    public AbstractC20312j2(InterfaceC1357d3<?> interfaceC1357d3) {
        this.f100190e = interfaceC1357d3;
        this.f100191f = interfaceC1357d3;
    }

    /* JADX INFO: renamed from: A */
    public Rect m95835A() {
        return this.f100194i;
    }

    /* JADX INFO: renamed from: B */
    public boolean m95836B(int i10) {
        Iterator<Integer> it = mo3032x().iterator();
        while (it.hasNext()) {
            if (C15174z0.m78323c(i10, it.next().intValue())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: C */
    public boolean m95837C(InterfaceC1368g0 interfaceC1368g0) {
        int iM95863n = m95863n();
        if (iM95863n == -1 || iM95863n == 0) {
            return false;
        }
        if (iM95863n == 1) {
            return true;
        }
        if (iM95863n == 2) {
            return interfaceC1368g0.m7300m();
        }
        throw new AssertionError("Unknown mirrorMode: " + iM95863n);
    }

    /* JADX INFO: renamed from: D */
    public InterfaceC1357d3<?> m95838D(InterfaceC1364f0 interfaceC1364f0, InterfaceC1357d3<?> interfaceC1357d3, InterfaceC1357d3<?> interfaceC1357d4) {
        C1425u1 c1425u1M7593b0;
        if (interfaceC1357d4 != null) {
            c1425u1M7593b0 = C1425u1.m7594c0(interfaceC1357d4);
            c1425u1M7593b0.m7595d0(InterfaceC13467m.f75433F);
        } else {
            c1425u1M7593b0 = C1425u1.m7593b0();
        }
        if (this.f100190e.mo7350e(InterfaceC1385k1.f6385j) || this.f100190e.mo7350e(InterfaceC1385k1.f6389n)) {
            InterfaceC1420t0.a<C16373c> aVar = InterfaceC1385k1.f6393r;
            if (c1425u1M7593b0.mo7350e(aVar)) {
                c1425u1M7593b0.m7595d0(aVar);
            }
        }
        InterfaceC1357d3<?> interfaceC1357d5 = this.f100190e;
        InterfaceC1420t0.a<C16373c> aVar2 = InterfaceC1385k1.f6393r;
        if (interfaceC1357d5.mo7350e(aVar2)) {
            InterfaceC1420t0.a<Size> aVar3 = InterfaceC1385k1.f6391p;
            if (c1425u1M7593b0.mo7350e(aVar3) && ((C16373c) this.f100190e.mo7351f(aVar2)).m82470d() != null) {
                c1425u1M7593b0.m7595d0(aVar3);
            }
        }
        Iterator<InterfaceC1420t0.a<?>> it = this.f100190e.mo7347a().iterator();
        while (it.hasNext()) {
            InterfaceC1420t0.m7578Q(c1425u1M7593b0, c1425u1M7593b0, this.f100190e, it.next());
        }
        if (interfaceC1357d3 != null) {
            for (InterfaceC1420t0.a<?> aVar4 : interfaceC1357d3.mo7347a()) {
                if (!aVar4.mo7242c().equals(InterfaceC13467m.f75433F.mo7242c())) {
                    InterfaceC1420t0.m7578Q(c1425u1M7593b0, c1425u1M7593b0, interfaceC1357d3, aVar4);
                }
            }
        }
        if (c1425u1M7593b0.mo7350e(InterfaceC1385k1.f6389n)) {
            InterfaceC1420t0.a<Integer> aVar5 = InterfaceC1385k1.f6385j;
            if (c1425u1M7593b0.mo7350e(aVar5)) {
                c1425u1M7593b0.m7595d0(aVar5);
            }
        }
        InterfaceC1420t0.a<C16373c> aVar6 = InterfaceC1385k1.f6393r;
        if (c1425u1M7593b0.mo7350e(aVar6) && ((C16373c) c1425u1M7593b0.mo7351f(aVar6)).m82467a() != 0) {
            c1425u1M7593b0.mo7586v(InterfaceC1357d3.f6285z, Boolean.TRUE);
        }
        return mo3009K(interfaceC1364f0, mo3035z(c1425u1M7593b0));
    }

    /* JADX INFO: renamed from: E */
    public final void m95839E() {
        this.f100188c = a.ACTIVE;
        m95842H();
    }

    /* JADX INFO: renamed from: F */
    public final void m95840F() {
        this.f100188c = a.INACTIVE;
        m95842H();
    }

    /* JADX INFO: renamed from: G */
    public final void m95841G() {
        Iterator<b> it = this.f100186a.iterator();
        while (it.hasNext()) {
            it.next().mo83380d(this);
        }
    }

    /* JADX INFO: renamed from: H */
    public final void m95842H() {
        int iOrdinal = this.f100188c.ordinal();
        if (iOrdinal == 0) {
            Iterator<b> it = this.f100186a.iterator();
            while (it.hasNext()) {
                it.next().mo83382q(this);
            }
        } else {
            if (iOrdinal != 1) {
                return;
            }
            Iterator<b> it2 = this.f100186a.iterator();
            while (it2.hasNext()) {
                it2.next().mo83379c(this);
            }
        }
    }

    /* JADX INFO: renamed from: I */
    public void mo3007I() {
    }

    /* JADX INFO: renamed from: J */
    public void mo3008J() {
    }

    /* JADX INFO: renamed from: K */
    public InterfaceC1357d3<?> mo3009K(InterfaceC1364f0 interfaceC1364f0, InterfaceC1357d3.a<?, ?, ?> aVar) {
        return aVar.mo3050b();
    }

    /* JADX INFO: renamed from: L */
    public void mo83359L() {
    }

    /* JADX INFO: renamed from: M */
    public void mo3010M() {
    }

    /* JADX INFO: renamed from: N */
    public AbstractC1418s2 mo3011N(InterfaceC1420t0 interfaceC1420t0) {
        AbstractC1418s2 abstractC1418s2 = this.f100192g;
        if (abstractC1418s2 != null) {
            return abstractC1418s2.mo7360g().mo7364d(interfaceC1420t0).mo7361a();
        }
        C18237m.m88688a("Attempt to update the implementation options for a use case without attached stream specifications.");
        return null;
    }

    /* JADX INFO: renamed from: O */
    public AbstractC1418s2 mo3012O(AbstractC1418s2 abstractC1418s2, AbstractC1418s2 abstractC1418s3) {
        return abstractC1418s2;
    }

    /* JADX INFO: renamed from: P */
    public void mo3013P() {
    }

    /* JADX INFO: renamed from: Q */
    public final void m95843Q(b bVar) {
        this.f100186a.remove(bVar);
    }

    /* JADX INFO: renamed from: R */
    public void m95844R(AbstractC20324n abstractC20324n) {
        C18595i.m90001a(abstractC20324n == null || m95836B(abstractC20324n.m95918g()));
        this.f100198m = abstractC20324n;
    }

    /* JADX INFO: renamed from: S */
    public void mo95845S(Matrix matrix) {
        this.f100195j = new Matrix(matrix);
    }

    /* JADX INFO: renamed from: T */
    public void mo95846T(Rect rect) {
        this.f100194i = rect;
    }

    /* JADX INFO: renamed from: U */
    public final void m95847U(InterfaceC1368g0 interfaceC1368g0) {
        mo3013P();
        synchronized (this.f100187b) {
            try {
                InterfaceC1368g0 interfaceC1368g1 = this.f100196k;
                if (interfaceC1368g0 == interfaceC1368g1) {
                    m95843Q(interfaceC1368g1);
                    this.f100196k = null;
                }
                InterfaceC1368g0 interfaceC1368g2 = this.f100197l;
                if (interfaceC1368g0 == interfaceC1368g2) {
                    m95843Q(interfaceC1368g2);
                    this.f100197l = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f100192g = null;
        this.f100194i = null;
        this.f100191f = this.f100190e;
        this.f100189d = null;
        this.f100193h = null;
    }

    /* JADX INFO: renamed from: V */
    public void m95848V(List<C1398n2> list) {
        if (list.isEmpty()) {
            return;
        }
        this.f100200o = list.get(0);
        if (list.size() > 1) {
            this.f100201p = list.get(1);
        }
        Iterator<C1398n2> it = list.iterator();
        while (it.hasNext()) {
            for (AbstractC1440y0 abstractC1440y0 : it.next().m7445o()) {
                if (abstractC1440y0.m7634g() == null) {
                    abstractC1440y0.m7642p(getClass());
                }
            }
        }
    }

    /* JADX INFO: renamed from: W */
    public void m95849W(AbstractC1418s2 abstractC1418s2, AbstractC1418s2 abstractC1418s3) {
        this.f100192g = mo3012O(abstractC1418s2, abstractC1418s3);
    }

    /* JADX INFO: renamed from: X */
    public void m95850X(InterfaceC1420t0 interfaceC1420t0) {
        this.f100192g = mo3011N(interfaceC1420t0);
    }

    /* JADX INFO: renamed from: a */
    public final void m95851a(b bVar) {
        this.f100186a.add(bVar);
    }

    @SuppressLint({"WrongConstant"})
    /* JADX INFO: renamed from: b */
    public final void m95852b(InterfaceC1368g0 interfaceC1368g0, InterfaceC1368g0 interfaceC1368g1, InterfaceC1357d3<?> interfaceC1357d3, InterfaceC1357d3<?> interfaceC1357d4) {
        synchronized (this.f100187b) {
            try {
                this.f100196k = interfaceC1368g0;
                this.f100197l = interfaceC1368g1;
                m95851a(interfaceC1368g0);
                if (interfaceC1368g1 != null) {
                    m95851a(interfaceC1368g1);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f100189d = interfaceC1357d3;
        this.f100193h = interfaceC1357d4;
        this.f100191f = m95838D(interfaceC1368g0.mo7299k(), this.f100189d, this.f100193h);
        mo3007I();
    }

    /* JADX INFO: renamed from: c */
    public InterfaceC1357d3<?> m95853c() {
        return this.f100190e;
    }

    /* JADX INFO: renamed from: d */
    public int m95854d() {
        return ((InterfaceC1385k1) this.f100191f).m7392s(-1);
    }

    /* JADX INFO: renamed from: e */
    public AbstractC1418s2 m95855e() {
        return this.f100192g;
    }

    /* JADX INFO: renamed from: f */
    public Size m95856f() {
        AbstractC1418s2 abstractC1418s2 = this.f100192g;
        if (abstractC1418s2 != null) {
            return abstractC1418s2.mo7358e();
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public InterfaceC1368g0 m95857g() {
        InterfaceC1368g0 interfaceC1368g0;
        synchronized (this.f100187b) {
            interfaceC1368g0 = this.f100196k;
        }
        return interfaceC1368g0;
    }

    /* JADX INFO: renamed from: h */
    public InterfaceC1349c0 m95858h() {
        synchronized (this.f100187b) {
            try {
                InterfaceC1368g0 interfaceC1368g0 = this.f100196k;
                if (interfaceC1368g0 == null) {
                    return InterfaceC1349c0.f6258a;
                }
                return interfaceC1368g0.mo7293e();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public String m95859i() {
        return ((InterfaceC1368g0) C18595i.m90008h(m95857g(), "No camera attached to use case: " + this)).mo7299k().mo7276b();
    }

    /* JADX INFO: renamed from: j */
    public InterfaceC1357d3<?> m95860j() {
        return this.f100191f;
    }

    /* JADX INFO: renamed from: k */
    public abstract InterfaceC1357d3<?> mo3020k(boolean z10, InterfaceC1362e3 interfaceC1362e3);

    /* JADX INFO: renamed from: l */
    public AbstractC20324n m95861l() {
        return this.f100198m;
    }

    /* JADX INFO: renamed from: m */
    public int m95862m() {
        return this.f100191f.mo7212c();
    }

    /* JADX INFO: renamed from: n */
    public int m95863n() {
        return ((InterfaceC1385k1) this.f100191f).m7388X(-1);
    }

    /* JADX INFO: renamed from: o */
    public String m95864o() {
        String strM72095t = this.f100191f.m72095t("<UnknownUseCase-" + hashCode() + ">");
        Objects.requireNonNull(strM72095t);
        return strM72095t;
    }

    /* JADX INFO: renamed from: p */
    public String m95865p() {
        return this.f100199n;
    }

    /* JADX INFO: renamed from: q */
    public int m95866q(InterfaceC1368g0 interfaceC1368g0) {
        return m95867r(interfaceC1368g0, false);
    }

    /* JADX INFO: renamed from: r */
    public int m95867r(InterfaceC1368g0 interfaceC1368g0, boolean z10) {
        int iMo7286j = interfaceC1368g0.mo7299k().mo7286j(m95873y());
        return (interfaceC1368g0.mo7302o() || !z10) ? iMo7286j : C2083q.m8957u(-iMo7286j);
    }

    /* JADX INFO: renamed from: s */
    public InterfaceC1368g0 m95868s() {
        InterfaceC1368g0 interfaceC1368g0;
        synchronized (this.f100187b) {
            interfaceC1368g0 = this.f100197l;
        }
        return interfaceC1368g0;
    }

    /* JADX INFO: renamed from: t */
    public String m95869t() {
        if (m95868s() == null) {
            return null;
        }
        return m95868s().mo7299k().mo7276b();
    }

    /* JADX INFO: renamed from: u */
    public C1398n2 m95870u() {
        return this.f100201p;
    }

    /* JADX INFO: renamed from: v */
    public Matrix m95871v() {
        return this.f100195j;
    }

    /* JADX INFO: renamed from: w */
    public C1398n2 m95872w() {
        return this.f100200o;
    }

    /* JADX INFO: renamed from: x */
    public Set<Integer> mo3032x() {
        return Collections.EMPTY_SET;
    }

    @SuppressLint({"WrongConstant"})
    /* JADX INFO: renamed from: y */
    public int m95873y() {
        return ((InterfaceC1385k1) this.f100191f).m7383E(0);
    }

    /* JADX INFO: renamed from: z */
    public abstract InterfaceC1357d3.a<?, ?, ?> mo3035z(InterfaceC1420t0 interfaceC1420t0);
}
