package p766yo;

import bo.InterfaceC2018i;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p002a1.C0063b;
import p290dp.C13207p0;
import p290dp.C13210r;
import p290dp.InterfaceC13209q0;
import p490n6.C16412h0;
import p614rp.C18248r0;
import p739xn.C20221e0;
import to.C18912h;

/* JADX INFO: renamed from: yo.l1 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC20869l1 extends AbstractC20874m1 implements InterfaceC20913w0 {

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f102087f = AtomicReferenceFieldUpdater.newUpdater(AbstractC20869l1.class, Object.class, "_queue$volatile");

    /* JADX INFO: renamed from: g */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f102088g = AtomicReferenceFieldUpdater.newUpdater(AbstractC20869l1.class, Object.class, "_delayed$volatile");

    /* JADX INFO: renamed from: h */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f102089h = AtomicIntegerFieldUpdater.newUpdater(AbstractC20869l1.class, "_isCompleted$volatile");
    private volatile /* synthetic */ Object _delayed$volatile;
    private volatile /* synthetic */ int _isCompleted$volatile;
    private volatile /* synthetic */ Object _queue$volatile;

    /* JADX INFO: renamed from: yo.l1$a */
    public final class a extends c {

        /* JADX INFO: renamed from: c */
        public final InterfaceC20867l<C20221e0> f102090c;

        /* JADX WARN: Multi-variable type inference failed */
        public a(long j10, InterfaceC20867l<? super C20221e0> interfaceC20867l) {
            super(j10);
            this.f102090c = interfaceC20867l;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f102090c.mo75286p(AbstractC20869l1.this, C20221e0.f100007a);
        }

        @Override // p766yo.AbstractC20869l1.c
        public String toString() {
            return super.toString() + this.f102090c;
        }
    }

    /* JADX INFO: renamed from: yo.l1$b */
    public static final class b extends c {

        /* JADX INFO: renamed from: c */
        public final Runnable f102092c;

        public b(long j10, Runnable runnable) {
            super(j10);
            this.f102092c = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f102092c.run();
        }

        @Override // p766yo.AbstractC20869l1.c
        public String toString() {
            return super.toString() + this.f102092c;
        }
    }

    /* JADX INFO: renamed from: yo.l1$c */
    public static abstract class c implements Runnable, Comparable<c>, InterfaceC20844g1, InterfaceC13209q0 {
        private volatile Object _heap;

        /* JADX INFO: renamed from: a */
        public long f102093a;

        /* JADX INFO: renamed from: b */
        public int f102094b = -1;

        public c(long j10) {
            this.f102093a = j10;
        }

        @Override // p290dp.InterfaceC13209q0
        /* JADX INFO: renamed from: b */
        public C13207p0<?> mo70942b() {
            Object obj = this._heap;
            if (obj instanceof C13207p0) {
                return (C13207p0) obj;
            }
            return null;
        }

        @Override // p766yo.InterfaceC20844g1
        /* JADX INFO: renamed from: c */
        public final void mo8674c() {
            synchronized (this) {
                try {
                    Object obj = this._heap;
                    if (obj == C20882o1.f102106a) {
                        return;
                    }
                    d dVar = obj instanceof d ? (d) obj : null;
                    if (dVar != null) {
                        dVar.m70930h(this);
                    }
                    this._heap = C20882o1.f102106a;
                    C20221e0 c20221e0 = C20221e0.f100007a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // p290dp.InterfaceC13209q0
        /* JADX INFO: renamed from: d */
        public void mo70943d(C13207p0<?> c13207p0) {
            if (this._heap != C20882o1.f102106a) {
                this._heap = c13207p0;
            } else {
                C16412h0.m82600a("Failed requirement.");
            }
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public int compareTo(c cVar) {
            long j10 = this.f102093a - cVar.f102093a;
            if (j10 > 0) {
                return 1;
            }
            return j10 < 0 ? -1 : 0;
        }

        /* JADX INFO: renamed from: f */
        public final int m97978f(long j10, d dVar, AbstractC20869l1 abstractC20869l1) {
            synchronized (this) {
                if (this._heap == C20882o1.f102106a) {
                    return 2;
                }
                synchronized (dVar) {
                    try {
                        c cVarM70925b = dVar.m70925b();
                        if (abstractC20869l1.m97963g()) {
                            return 1;
                        }
                        if (cVarM70925b == null) {
                            dVar.f102095c = j10;
                        } else {
                            long j11 = cVarM70925b.f102093a;
                            if (j11 - j10 < 0) {
                                j10 = j11;
                            }
                            if (j10 - dVar.f102095c > 0) {
                                dVar.f102095c = j10;
                            }
                        }
                        long j12 = this.f102093a;
                        long j13 = dVar.f102095c;
                        if (j12 - j13 < 0) {
                            this.f102093a = j13;
                        }
                        dVar.m70924a(this);
                        return 0;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        }

        /* JADX INFO: renamed from: g */
        public final boolean m97979g(long j10) {
            return j10 - this.f102093a >= 0;
        }

        @Override // p290dp.InterfaceC13209q0
        public int getIndex() {
            return this.f102094b;
        }

        @Override // p290dp.InterfaceC13209q0
        public void setIndex(int i10) {
            this.f102094b = i10;
        }

        public String toString() {
            return "Delayed[nanos=" + this.f102093a + ']';
        }
    }

    /* JADX INFO: renamed from: yo.l1$d */
    public static final class d extends C13207p0<c> {

        /* JADX INFO: renamed from: c */
        public long f102095c;

        public d(long j10) {
            this.f102095c = j10;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public final boolean m97963g() {
        return f102089h.get(this) == 1;
    }

    @Override // p766yo.AbstractC20864k1
    /* JADX INFO: renamed from: G1 */
    public long mo97950G1() {
        c cVarM70928f;
        if (super.mo97950G1() == 0) {
            return 0L;
        }
        Object obj = f102087f.get(this);
        if (obj != null) {
            if (!(obj instanceof C13210r)) {
                return obj == C20882o1.f102107b ? Long.MAX_VALUE : 0L;
            }
            if (!((C13210r) obj).m70953j()) {
                return 0L;
            }
        }
        d dVar = (d) f102088g.get(this);
        if (dVar == null || (cVarM70928f = dVar.m70928f()) == null) {
            return Long.MAX_VALUE;
        }
        long j10 = cVarM70928f.f102093a;
        C20822c.m97783a();
        return C18912h.m91893e(j10 - System.nanoTime(), 0L);
    }

    @Override // p766yo.InterfaceC20913w0
    /* JADX INFO: renamed from: I0 */
    public InterfaceC20844g1 mo70890I0(long j10, Runnable runnable, InterfaceC2018i interfaceC2018i) {
        return InterfaceC20913w0.a.m98058a(this, j10, runnable, interfaceC2018i);
    }

    @Override // p766yo.AbstractC20864k1
    /* JADX INFO: renamed from: L1 */
    public long mo97954L1() {
        if (m97955M1()) {
            return 0L;
        }
        m97967V1();
        Runnable runnableM97965T1 = m97965T1();
        if (runnableM97965T1 == null) {
            return mo97950G1();
        }
        runnableM97965T1.run();
        return 0L;
    }

    /* JADX INFO: renamed from: S1 */
    public final void m97964S1() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f102087f;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                if (C0063b.m260a(f102087f, this, null, C20882o1.f102107b)) {
                    return;
                }
            } else if (obj instanceof C13210r) {
                ((C13210r) obj).m70949d();
                return;
            } else {
                if (obj == C20882o1.f102107b) {
                    return;
                }
                C13210r c13210r = new C13210r(8, true);
                c13210r.m70946a((Runnable) obj);
                if (C0063b.m260a(f102087f, this, obj, c13210r)) {
                    return;
                }
            }
        }
    }

    /* JADX INFO: renamed from: T1 */
    public final Runnable m97965T1() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f102087f;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                return null;
            }
            if (obj instanceof C13210r) {
                C13210r c13210r = (C13210r) obj;
                Object objM70956m = c13210r.m70956m();
                if (objM70956m != C13210r.f74324h) {
                    return (Runnable) objM70956m;
                }
                C0063b.m260a(f102087f, this, obj, c13210r.m70955l());
            } else {
                if (obj == C20882o1.f102107b) {
                    return null;
                }
                if (C0063b.m260a(f102087f, this, obj, null)) {
                    return (Runnable) obj;
                }
            }
        }
    }

    /* JADX INFO: renamed from: U1 */
    public void mo97966U1(Runnable runnable) {
        m97967V1();
        if (m97968W1(runnable)) {
            m97982Q1();
        } else {
            RunnableC20897s0.f102120i.mo97966U1(runnable);
        }
    }

    /* JADX INFO: renamed from: V1 */
    public final void m97967V1() {
        c cVarM70931i;
        d dVar = (d) f102088g.get(this);
        if (dVar == null || dVar.m70927e()) {
            return;
        }
        C20822c.m97783a();
        long jNanoTime = System.nanoTime();
        do {
            synchronized (dVar) {
                try {
                    c cVarM70925b = dVar.m70925b();
                    cVarM70931i = null;
                    if (cVarM70925b != null) {
                        c cVar = cVarM70925b;
                        cVarM70931i = cVar.m97979g(jNanoTime) ? m97968W1(cVar) : false ? dVar.m70931i(0) : null;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } while (cVarM70931i != null);
    }

    /* JADX INFO: renamed from: W1 */
    public final boolean m97968W1(Runnable runnable) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f102087f;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (m97963g()) {
                return false;
            }
            if (obj == null) {
                if (C0063b.m260a(f102087f, this, null, runnable)) {
                    return true;
                }
            } else if (obj instanceof C13210r) {
                C13210r c13210r = (C13210r) obj;
                int iM70946a = c13210r.m70946a(runnable);
                if (iM70946a == 0) {
                    return true;
                }
                if (iM70946a == 1) {
                    C0063b.m260a(f102087f, this, obj, c13210r.m70955l());
                } else if (iM70946a == 2) {
                    return false;
                }
            } else {
                if (obj == C20882o1.f102107b) {
                    return false;
                }
                C13210r c13210r2 = new C13210r(8, true);
                c13210r2.m70946a((Runnable) obj);
                c13210r2.m70946a(runnable);
                if (C0063b.m260a(f102087f, this, obj, c13210r2)) {
                    return true;
                }
            }
        }
    }

    /* JADX INFO: renamed from: a2 */
    public boolean m97969a2() {
        if (!m97953K1()) {
            return false;
        }
        d dVar = (d) f102088g.get(this);
        if (dVar != null && !dVar.m70927e()) {
            return false;
        }
        Object obj = f102087f.get(this);
        if (obj == null) {
            return true;
        }
        if (obj instanceof C13210r) {
            return ((C13210r) obj).m70953j();
        }
        return obj == C20882o1.f102107b;
    }

    /* JADX INFO: renamed from: b2 */
    public final void m97970b2() {
        c cVarM70932j;
        C20822c.m97783a();
        long jNanoTime = System.nanoTime();
        while (true) {
            d dVar = (d) f102088g.get(this);
            if (dVar == null || (cVarM70932j = dVar.m70932j()) == null) {
                return;
            } else {
                mo97981P1(jNanoTime, cVarM70932j);
            }
        }
    }

    /* JADX INFO: renamed from: c2 */
    public final void m97971c2() {
        f102087f.set(this, null);
        f102088g.set(this, null);
    }

    /* JADX INFO: renamed from: d2 */
    public final void m97972d2(long j10, c cVar) {
        int iM97973e2 = m97973e2(j10, cVar);
        if (iM97973e2 == 0) {
            if (m97976h2(cVar)) {
                m97982Q1();
            }
        } else if (iM97973e2 == 1) {
            mo97981P1(j10, cVar);
        } else {
            if (iM97973e2 == 2) {
                return;
            }
            C18248r0.m88772a("unexpected result");
        }
    }

    /* JADX INFO: renamed from: e2 */
    public final int m97973e2(long j10, c cVar) {
        if (m97963g()) {
            return 1;
        }
        d dVar = (d) f102088g.get(this);
        if (dVar == null) {
            C0063b.m260a(f102088g, this, null, new d(j10));
            Object obj = f102088g.get(this);
            obj.getClass();
            dVar = (d) obj;
        }
        return cVar.m97978f(j10, dVar, this);
    }

    /* JADX INFO: renamed from: f2 */
    public final InterfaceC20844g1 m97974f2(long j10, Runnable runnable) {
        long jM98027d = C20882o1.m98027d(j10);
        if (jM98027d >= 4611686018427387903L) {
            return C20887p2.f102116a;
        }
        C20822c.m97783a();
        long jNanoTime = System.nanoTime();
        b bVar = new b(jM98027d + jNanoTime, runnable);
        m97972d2(jNanoTime, bVar);
        return bVar;
    }

    /* JADX INFO: renamed from: g2 */
    public final void m97975g2(boolean z10) {
        f102089h.set(this, z10 ? 1 : 0);
    }

    /* JADX INFO: renamed from: h2 */
    public final boolean m97976h2(c cVar) {
        d dVar = (d) f102088g.get(this);
        return (dVar != null ? dVar.m70928f() : null) == cVar;
    }

    @Override // p766yo.InterfaceC20913w0
    /* JADX INFO: renamed from: p0 */
    public void mo70892p0(long j10, InterfaceC20867l<? super C20221e0> interfaceC20867l) {
        long jM98027d = C20882o1.m98027d(j10);
        if (jM98027d < 4611686018427387903L) {
            C20822c.m97783a();
            long jNanoTime = System.nanoTime();
            a aVar = new a(jM98027d + jNanoTime, interfaceC20867l);
            m97972d2(jNanoTime, aVar);
            C20884p.m98028a(interfaceC20867l, aVar);
        }
    }

    @Override // p766yo.AbstractC20864k1
    public void shutdown() {
        C20821b3.f102026a.m97781c();
        m97975g2(true);
        m97964S1();
        while (mo97954L1() <= 0) {
        }
        m97970b2();
    }

    @Override // p766yo.AbstractC20858j0
    /* JADX INFO: renamed from: w1 */
    public final void mo70893w1(InterfaceC2018i interfaceC2018i, Runnable runnable) {
        mo97966U1(runnable);
    }
}
