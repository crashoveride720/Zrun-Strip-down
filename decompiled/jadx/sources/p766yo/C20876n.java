package p766yo;

import bo.InterfaceC2014e;
import bo.InterfaceC2018i;
import co.C2524c;
import com.artillery.ctc.uitls.MemoryConstants;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import no.InterfaceC16567l;
import no.InterfaceC16572q;
import p002a1.C0063b;
import p290dp.AbstractC13179b0;
import p290dp.C13185e0;
import p290dp.C13192i;
import p314eo.InterfaceC13434e;
import p614rp.C18237m;
import p614rp.C18248r0;
import p687vo.C19620j0;
import p739xn.C20221e0;

/* JADX INFO: renamed from: yo.n */
/* JADX INFO: loaded from: classes5.dex */
public class C20876n<T> extends AbstractC20819b1<T> implements InterfaceC20867l<T>, InterfaceC13434e, InterfaceC20861j3 {

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f102100f = AtomicIntegerFieldUpdater.newUpdater(C20876n.class, "_decisionAndIndex$volatile");

    /* JADX INFO: renamed from: g */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f102101g = AtomicReferenceFieldUpdater.newUpdater(C20876n.class, Object.class, "_state$volatile");

    /* JADX INFO: renamed from: h */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f102102h = AtomicReferenceFieldUpdater.newUpdater(C20876n.class, Object.class, "_parentHandle$volatile");
    private volatile /* synthetic */ int _decisionAndIndex$volatile;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    /* JADX INFO: renamed from: d */
    public final InterfaceC2014e<T> f102103d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC2018i f102104e;

    /* JADX WARN: Multi-variable type inference failed */
    public C20876n(InterfaceC2014e<? super T> interfaceC2014e, int i10) {
        super(i10);
        this.f102103d = interfaceC2014e;
        this.f102104e = interfaceC2014e.getContext();
        this._decisionAndIndex$volatile = 536870911;
        this._state$volatile = C20827d.f102032a;
    }

    /* JADX INFO: renamed from: R */
    public static /* synthetic */ void m97988R(C20876n c20876n, Object obj, int i10, InterfaceC16572q interfaceC16572q, int i11, Object obj2) {
        if (obj2 != null) {
            C18237m.m88688a("Super calls with default arguments not supported in this target, function: resumeImpl");
            return;
        }
        if ((i11 & 4) != 0) {
            interfaceC16572q = null;
        }
        c20876n.m98002Q(obj, i10, interfaceC16572q);
    }

    /* JADX INFO: renamed from: k */
    public static C20221e0 m97989k(InterfaceC16567l interfaceC16567l, Throwable th2, Object obj, InterfaceC2018i interfaceC2018i) {
        interfaceC16567l.invoke(th2);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: A */
    public final Object m97990A() {
        InterfaceC20820b2 interfaceC20820b2;
        boolean zM97997K = m97997K();
        if (m98006V()) {
            if (m98015z() == null) {
                m97994H();
            }
            if (zM97997K) {
                m98000O();
            }
            return C2524c.m10689f();
        }
        if (zM97997K) {
            m98000O();
        }
        Object objM97991B = m97991B();
        if (objM97991B instanceof C20813a0) {
            throw ((C20813a0) objM97991B).f102020a;
        }
        if (!C20824c1.m97788b(this.f102023c) || (interfaceC20820b2 = (InterfaceC20820b2) getContext().mo6504j(InterfaceC20820b2.f102024q1)) == null || interfaceC20820b2.isActive()) {
            return mo97771e(objM97991B);
        }
        CancellationException cancellationExceptionMo76747F = interfaceC20820b2.mo76747F();
        mo97769b(objM97991B, cancellationExceptionMo76747F);
        throw cancellationExceptionMo76747F;
    }

    /* JADX INFO: renamed from: B */
    public final Object m97991B() {
        return f102101g.get(this);
    }

    /* JADX INFO: renamed from: C */
    public final String m97992C() {
        Object objM97991B = m97991B();
        if (objM97991B instanceof InterfaceC20891q2) {
            return "Active";
        }
        return objM97991B instanceof C20888q ? "Cancelled" : "Completed";
    }

    /* JADX INFO: renamed from: G */
    public void m97993G() {
        InterfaceC20844g1 interfaceC20844g1M97994H = m97994H();
        if (interfaceC20844g1M97994H != null && mo75280g()) {
            interfaceC20844g1M97994H.mo8674c();
            f102102h.set(this, C20887p2.f102116a);
        }
    }

    /* JADX INFO: renamed from: H */
    public final InterfaceC20844g1 m97994H() {
        InterfaceC20820b2 interfaceC20820b2 = (InterfaceC20820b2) getContext().mo6504j(InterfaceC20820b2.f102024q1);
        if (interfaceC20820b2 == null) {
            return null;
        }
        InterfaceC20844g1 interfaceC20844g1M97828j = C20840f2.m97828j(interfaceC20820b2, false, new C20892r(this), 1, null);
        C0063b.m260a(f102102h, this, null, interfaceC20844g1M97828j);
        return interfaceC20844g1M97828j;
    }

    /* JADX INFO: renamed from: I */
    public final void m97995I(Object obj) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f102101g;
        while (true) {
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 instanceof C20827d) {
                if (C0063b.m260a(f102101g, this, obj2, obj)) {
                    return;
                }
            } else if ((obj2 instanceof InterfaceC20862k) || (obj2 instanceof AbstractC13179b0)) {
                m97998L(obj, obj2);
            } else {
                if (obj2 instanceof C20813a0) {
                    C20813a0 c20813a0 = (C20813a0) obj2;
                    if (!c20813a0.m97761c()) {
                        m97998L(obj, obj2);
                    }
                    if (obj2 instanceof C20888q) {
                        Throwable th2 = c20813a0.f102020a;
                        if (obj instanceof InterfaceC20862k) {
                            m98008n((InterfaceC20862k) obj, th2);
                            return;
                        } else {
                            obj.getClass();
                            m98010s((AbstractC13179b0) obj, th2);
                            return;
                        }
                    }
                    return;
                }
                if (obj2 instanceof C20924z) {
                    C20924z c20924z = (C20924z) obj2;
                    if (c20924z.f102137b != null) {
                        m97998L(obj, obj2);
                    }
                    if (obj instanceof AbstractC13179b0) {
                        return;
                    }
                    obj.getClass();
                    InterfaceC20862k interfaceC20862k = (InterfaceC20862k) obj;
                    if (c20924z.m98076c()) {
                        m98008n(interfaceC20862k, c20924z.f102140e);
                        return;
                    } else {
                        if (C0063b.m260a(f102101g, this, obj2, C20924z.m98074b(c20924z, null, interfaceC20862k, null, null, null, 29, null))) {
                            return;
                        }
                    }
                } else {
                    if (obj instanceof AbstractC13179b0) {
                        return;
                    }
                    obj.getClass();
                    if (C0063b.m260a(f102101g, this, obj2, new C20924z(obj2, (InterfaceC20862k) obj, null, null, null, 28, null))) {
                        return;
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: J */
    public final void m97996J(InterfaceC20862k interfaceC20862k) {
        m97995I(interfaceC20862k);
    }

    /* JADX INFO: renamed from: K */
    public final boolean m97997K() {
        if (!C20824c1.m97789c(this.f102023c)) {
            return false;
        }
        InterfaceC2014e<T> interfaceC2014e = this.f102103d;
        interfaceC2014e.getClass();
        return ((C13192i) interfaceC2014e).m70871t();
    }

    /* JADX INFO: renamed from: L */
    public final void m97998L(Object obj, Object obj2) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + obj + ", already has " + obj2).toString());
    }

    /* JADX INFO: renamed from: M */
    public String mo97918M() {
        return "CancellableContinuation";
    }

    /* JADX INFO: renamed from: N */
    public final void m97999N(Throwable th2) {
        if (m98011t(th2)) {
            return;
        }
        mo75284l(th2);
        m98013w();
    }

    /* JADX INFO: renamed from: O */
    public final void m98000O() {
        Throwable thM70874x;
        InterfaceC2014e<T> interfaceC2014e = this.f102103d;
        C13192i c13192i = interfaceC2014e instanceof C13192i ? (C13192i) interfaceC2014e : null;
        if (c13192i == null || (thM70874x = c13192i.m70874x(this)) == null) {
            return;
        }
        m98012v();
        mo75284l(thM70874x);
    }

    /* JADX INFO: renamed from: P */
    public final boolean m98001P() {
        Object obj = f102101g.get(this);
        if ((obj instanceof C20924z) && ((C20924z) obj).f102139d != null) {
            m98012v();
            return false;
        }
        f102100f.set(this, 536870911);
        f102101g.set(this, C20827d.f102032a);
        return true;
    }

    /* JADX INFO: renamed from: Q */
    public final <R> void m98002Q(R r10, int i10, InterfaceC16572q<? super Throwable, ? super R, ? super InterfaceC2018i, C20221e0> interfaceC16572q) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f102101g;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof InterfaceC20891q2)) {
                R r11 = r10;
                InterfaceC16572q<? super Throwable, ? super R, ? super InterfaceC2018i, C20221e0> interfaceC16572q2 = interfaceC16572q;
                if (obj instanceof C20888q) {
                    C20888q c20888q = (C20888q) obj;
                    if (c20888q.m98037e()) {
                        if (interfaceC16572q2 != null) {
                            m98009r(interfaceC16572q2, c20888q.f102020a, r11);
                            return;
                        }
                        return;
                    }
                }
                m98007m(r11);
                C19620j0.m93943a();
                return;
            }
            R r12 = r10;
            int i11 = i10;
            InterfaceC16572q<? super Throwable, ? super R, ? super InterfaceC2018i, C20221e0> interfaceC16572q3 = interfaceC16572q;
            if (C0063b.m260a(f102101g, this, obj, m98003S((InterfaceC20891q2) obj, r12, i11, interfaceC16572q3, null))) {
                m98013w();
                m98014x(i11);
                return;
            } else {
                r10 = r12;
                i10 = i11;
                interfaceC16572q = interfaceC16572q3;
            }
        }
    }

    /* JADX INFO: renamed from: S */
    public final <R> Object m98003S(InterfaceC20891q2 interfaceC20891q2, R r10, int i10, InterfaceC16572q<? super Throwable, ? super R, ? super InterfaceC2018i, C20221e0> interfaceC16572q, Object obj) {
        if (r10 instanceof C20813a0) {
            return r10;
        }
        if ((C20824c1.m97788b(i10) || obj != null) && !(interfaceC16572q == null && !(interfaceC20891q2 instanceof InterfaceC20862k) && obj == null)) {
            return new C20924z(r10, interfaceC20891q2 instanceof InterfaceC20862k ? (InterfaceC20862k) interfaceC20891q2 : null, interfaceC16572q, obj, null, 16, null);
        }
        return r10;
    }

    /* JADX INFO: renamed from: T */
    public final boolean m98004T() {
        int i10;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f102100f;
        do {
            i10 = atomicIntegerFieldUpdater.get(this);
            int i11 = i10 >> 29;
            if (i11 != 0) {
                if (i11 == 1) {
                    return false;
                }
                C18248r0.m88772a("Already resumed");
                return false;
            }
        } while (!f102100f.compareAndSet(this, i10, MemoryConstants.f12967GB + (536870911 & i10)));
        return true;
    }

    /* JADX INFO: renamed from: U */
    public final <R> C13185e0 m98005U(R r10, Object obj, InterfaceC16572q<? super Throwable, ? super R, ? super InterfaceC2018i, C20221e0> interfaceC16572q) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f102101g;
        while (true) {
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (!(obj2 instanceof InterfaceC20891q2)) {
                Object obj3 = obj;
                if ((obj2 instanceof C20924z) && obj3 != null && ((C20924z) obj2).f102139d == obj3) {
                    return C20880o.f102105a;
                }
                return null;
            }
            R r11 = r10;
            Object obj4 = obj;
            InterfaceC16572q<? super Throwable, ? super R, ? super InterfaceC2018i, C20221e0> interfaceC16572q2 = interfaceC16572q;
            if (C0063b.m260a(f102101g, this, obj2, m98003S((InterfaceC20891q2) obj2, r11, this.f102023c, interfaceC16572q2, obj4))) {
                m98013w();
                return C20880o.f102105a;
            }
            r10 = r11;
            interfaceC16572q = interfaceC16572q2;
            obj = obj4;
        }
    }

    /* JADX INFO: renamed from: V */
    public final boolean m98006V() {
        int i10;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f102100f;
        do {
            i10 = atomicIntegerFieldUpdater.get(this);
            int i11 = i10 >> 29;
            if (i11 != 0) {
                if (i11 == 2) {
                    return false;
                }
                C18248r0.m88772a("Already suspended");
                return false;
            }
        } while (!f102100f.compareAndSet(this, i10, 536870912 + (536870911 & i10)));
        return true;
    }

    @Override // p766yo.InterfaceC20861j3
    /* JADX INFO: renamed from: a */
    public void mo7059a(AbstractC13179b0<?> abstractC13179b0, int i10) {
        int i11;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f102100f;
        do {
            i11 = atomicIntegerFieldUpdater.get(this);
            if ((i11 & 536870911) != 536870911) {
                C18248r0.m88772a("invokeOnCancellation should be called at most once");
                return;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i11, ((i11 >> 29) << 29) + i10));
        m97995I(abstractC13179b0);
    }

    @Override // p766yo.AbstractC20819b1
    /* JADX INFO: renamed from: b */
    public void mo97769b(Object obj, Throwable th2) {
        Throwable th3;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f102101g;
        while (true) {
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 instanceof InterfaceC20891q2) {
                C18248r0.m88772a("Not completed");
                return;
            }
            if (obj2 instanceof C20813a0) {
                return;
            }
            if (obj2 instanceof C20924z) {
                C20924z c20924z = (C20924z) obj2;
                if (c20924z.m98076c()) {
                    C18248r0.m88772a("Must be called at most once");
                    return;
                }
                Throwable th4 = th2;
                th3 = th4;
                if (C0063b.m260a(f102101g, this, obj2, C20924z.m98074b(c20924z, null, null, null, null, th4, 15, null))) {
                    c20924z.m98077d(this, th3);
                    return;
                }
            } else {
                th3 = th2;
                if (C0063b.m260a(f102101g, this, obj2, new C20924z(obj2, null, null, null, th3, 14, null))) {
                    return;
                }
            }
            th2 = th3;
        }
    }

    @Override // p766yo.AbstractC20819b1
    /* JADX INFO: renamed from: c */
    public final InterfaceC2014e<T> mo70865c() {
        return this.f102103d;
    }

    @Override // p766yo.AbstractC20819b1
    /* JADX INFO: renamed from: d */
    public Throwable mo97770d(Object obj) {
        Throwable thMo97770d = super.mo97770d(obj);
        if (thMo97770d != null) {
            return thMo97770d;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p766yo.AbstractC20819b1
    /* JADX INFO: renamed from: e */
    public <T> T mo97771e(Object obj) {
        return obj instanceof C20924z ? (T) ((C20924z) obj).f102136a : obj;
    }

    @Override // p766yo.InterfaceC20867l
    /* JADX INFO: renamed from: g */
    public boolean mo75280g() {
        return !(m97991B() instanceof InterfaceC20891q2);
    }

    @Override // p314eo.InterfaceC13434e
    public InterfaceC13434e getCallerFrame() {
        InterfaceC2014e<T> interfaceC2014e = this.f102103d;
        if (interfaceC2014e instanceof InterfaceC13434e) {
            return (InterfaceC13434e) interfaceC2014e;
        }
        return null;
    }

    @Override // bo.InterfaceC2014e
    public InterfaceC2018i getContext() {
        return this.f102104e;
    }

    @Override // p766yo.InterfaceC20867l
    /* JADX INFO: renamed from: h */
    public void mo75281h(T t10, final InterfaceC16567l<? super Throwable, C20221e0> interfaceC16567l) {
        m98002Q(t10, this.f102023c, interfaceC16567l != null ? new InterfaceC16572q() { // from class: yo.m
            @Override // no.InterfaceC16572q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return C20876n.m97989k(interfaceC16567l, (Throwable) obj, obj2, (InterfaceC2018i) obj3);
            }
        } : null);
    }

    @Override // p766yo.InterfaceC20867l
    /* JADX INFO: renamed from: i */
    public <R extends T> Object mo75282i(R r10, Object obj, InterfaceC16572q<? super Throwable, ? super R, ? super InterfaceC2018i, C20221e0> interfaceC16572q) {
        return m98005U(r10, obj, interfaceC16572q);
    }

    @Override // p766yo.InterfaceC20867l
    public boolean isActive() {
        return m97991B() instanceof InterfaceC20891q2;
    }

    @Override // p766yo.AbstractC20819b1
    /* JADX INFO: renamed from: j */
    public Object mo70866j() {
        return m97991B();
    }

    @Override // p766yo.InterfaceC20867l
    /* JADX INFO: renamed from: l */
    public boolean mo75284l(Throwable th2) {
        Object obj;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f102101g;
        do {
            obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof InterfaceC20891q2)) {
                return false;
            }
        } while (!C0063b.m260a(f102101g, this, obj, new C20888q(this, th2, (obj instanceof InterfaceC20862k) || (obj instanceof AbstractC13179b0))));
        InterfaceC20891q2 interfaceC20891q2 = (InterfaceC20891q2) obj;
        if (interfaceC20891q2 instanceof InterfaceC20862k) {
            m98008n((InterfaceC20862k) obj, th2);
        } else if (interfaceC20891q2 instanceof AbstractC13179b0) {
            m98010s((AbstractC13179b0) obj, th2);
        }
        m98013w();
        m98014x(this.f102023c);
        return true;
    }

    /* JADX INFO: renamed from: m */
    public final Void m98007m(Object obj) {
        throw new IllegalStateException(("Already resumed, but proposed with update " + obj).toString());
    }

    /* JADX INFO: renamed from: n */
    public final void m98008n(InterfaceC20862k interfaceC20862k, Throwable th2) {
        try {
            interfaceC20862k.mo74045b(th2);
        } catch (Throwable th3) {
            C20868l0.m97957a(getContext(), new C20818b0("Exception in invokeOnCancellation handler for " + this, th3));
        }
    }

    @Override // p766yo.InterfaceC20867l
    /* JADX INFO: renamed from: o */
    public <R extends T> void mo75285o(R r10, InterfaceC16572q<? super Throwable, ? super R, ? super InterfaceC2018i, C20221e0> interfaceC16572q) {
        m98002Q(r10, this.f102023c, interfaceC16572q);
    }

    @Override // p766yo.InterfaceC20867l
    /* JADX INFO: renamed from: p */
    public void mo75286p(AbstractC20858j0 abstractC20858j0, T t10) {
        InterfaceC2014e<T> interfaceC2014e = this.f102103d;
        C13192i c13192i = interfaceC2014e instanceof C13192i ? (C13192i) interfaceC2014e : null;
        m97988R(this, t10, (c13192i != null ? c13192i.f74291d : null) == abstractC20858j0 ? 4 : this.f102023c, null, 4, null);
    }

    @Override // p766yo.InterfaceC20867l
    /* JADX INFO: renamed from: q */
    public void mo75287q(InterfaceC16567l<? super Throwable, C20221e0> interfaceC16567l) {
        C20884p.m98030c(this, new InterfaceC20862k.a(interfaceC16567l));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: r */
    public final <R> void m98009r(InterfaceC16572q<? super Throwable, ? super R, ? super InterfaceC2018i, C20221e0> interfaceC16572q, Throwable th2, R r10) {
        try {
            interfaceC16572q.invoke(th2, r10, getContext());
        } catch (Throwable th3) {
            C20868l0.m97957a(getContext(), new C20818b0("Exception in resume onCancellation handler for " + this, th3));
        }
    }

    @Override // bo.InterfaceC2014e
    public void resumeWith(Object obj) {
        m97988R(this, C20823c0.m97786c(obj, this), this.f102023c, null, 4, null);
    }

    /* JADX INFO: renamed from: s */
    public final void m98010s(AbstractC13179b0<?> abstractC13179b0, Throwable th2) {
        int i10 = f102100f.get(this) & 536870911;
        if (i10 == 536870911) {
            C18248r0.m88772a("The index for Segment.onCancellation(..) is broken");
            return;
        }
        try {
            abstractC13179b0.mo7129s(i10, th2, getContext());
        } catch (Throwable th3) {
            C20868l0.m97957a(getContext(), new C20818b0("Exception in invokeOnCancellation handler for " + this, th3));
        }
    }

    /* JADX INFO: renamed from: t */
    public final boolean m98011t(Throwable th2) {
        if (!m97997K()) {
            return false;
        }
        InterfaceC2014e<T> interfaceC2014e = this.f102103d;
        interfaceC2014e.getClass();
        return ((C13192i) interfaceC2014e).m70872v(th2);
    }

    public String toString() {
        return mo97918M() + '(' + C20893r0.m98040c(this.f102103d) + "){" + m97992C() + "}@" + C20893r0.m98039b(this);
    }

    @Override // p766yo.InterfaceC20867l
    /* JADX INFO: renamed from: u */
    public void mo75288u(Object obj) {
        m98014x(this.f102023c);
    }

    /* JADX INFO: renamed from: v */
    public final void m98012v() {
        InterfaceC20844g1 interfaceC20844g1M98015z = m98015z();
        if (interfaceC20844g1M98015z == null) {
            return;
        }
        interfaceC20844g1M98015z.mo8674c();
        f102102h.set(this, C20887p2.f102116a);
    }

    /* JADX INFO: renamed from: w */
    public final void m98013w() {
        if (m97997K()) {
            return;
        }
        m98012v();
    }

    /* JADX INFO: renamed from: x */
    public final void m98014x(int i10) {
        if (m98004T()) {
            return;
        }
        C20824c1.m97787a(this, i10);
    }

    /* JADX INFO: renamed from: y */
    public Throwable mo97919y(InterfaceC20820b2 interfaceC20820b2) {
        return interfaceC20820b2.mo76747F();
    }

    /* JADX INFO: renamed from: z */
    public final InterfaceC20844g1 m98015z() {
        return (InterfaceC20844g1) f102102h.get(this);
    }
}
