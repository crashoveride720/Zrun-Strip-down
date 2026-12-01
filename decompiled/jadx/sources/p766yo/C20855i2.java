package p766yo;

import bo.InterfaceC2014e;
import bo.InterfaceC2018i;
import co.C2523b;
import co.C2524c;
import com.baidu.p055ar.C3119f0;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.C15510j0;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import p002a1.C0063b;
import p290dp.C13206p;
import p314eo.C13437h;
import p614rp.C18237m;
import p614rp.C18248r0;
import p739xn.C20220e;
import p739xn.C20221e0;

/* JADX INFO: renamed from: yo.i2 */
/* JADX INFO: loaded from: classes5.dex */
public class C20855i2 implements InterfaceC20820b2, InterfaceC20904u, InterfaceC20895r2 {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f102056a = AtomicReferenceFieldUpdater.newUpdater(C20855i2.class, Object.class, "_state$volatile");

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f102057b = AtomicReferenceFieldUpdater.newUpdater(C20855i2.class, Object.class, "_parentHandle$volatile");
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    /* JADX INFO: renamed from: yo.i2$a */
    public static final class a<T> extends C20876n<T> {

        /* JADX INFO: renamed from: i */
        public final C20855i2 f102058i;

        public a(InterfaceC2014e<? super T> interfaceC2014e, C20855i2 c20855i2) {
            super(interfaceC2014e, 1);
            this.f102058i = c20855i2;
        }

        @Override // p766yo.C20876n
        /* JADX INFO: renamed from: M */
        public String mo97918M() {
            return "AwaitContinuation";
        }

        @Override // p766yo.C20876n
        /* JADX INFO: renamed from: y */
        public Throwable mo97919y(InterfaceC20820b2 interfaceC20820b2) {
            Throwable thM97926e;
            Object objM97900Y = this.f102058i.m97900Y();
            if (!(objM97900Y instanceof c) || (thM97926e = ((c) objM97900Y).m97926e()) == null) {
                return objM97900Y instanceof C20813a0 ? ((C20813a0) objM97900Y).f102020a : interfaceC20820b2.mo76747F();
            }
            return thM97926e;
        }
    }

    /* JADX INFO: renamed from: yo.i2$b */
    public static final class b extends AbstractC20845g2 {

        /* JADX INFO: renamed from: e */
        public final C20855i2 f102059e;

        /* JADX INFO: renamed from: f */
        public final c f102060f;

        /* JADX INFO: renamed from: g */
        public final C20900t f102061g;

        /* JADX INFO: renamed from: h */
        public final Object f102062h;

        public b(C20855i2 c20855i2, c cVar, C20900t c20900t, Object obj) {
            this.f102059e = c20855i2;
            this.f102060f = cVar;
            this.f102061g = c20900t;
            this.f102062h = obj;
        }

        @Override // p766yo.AbstractC20845g2
        /* JADX INFO: renamed from: v */
        public boolean mo97766v() {
            return false;
        }

        @Override // p766yo.AbstractC20845g2
        /* JADX INFO: renamed from: w */
        public void mo97767w(Throwable th2) {
            this.f102059e.m97885L(this.f102060f, this.f102061g, this.f102062h);
        }
    }

    /* JADX INFO: renamed from: yo.i2$c */
    public static final class c implements InterfaceC20914w1 {

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ AtomicIntegerFieldUpdater f102063b = AtomicIntegerFieldUpdater.newUpdater(c.class, "_isCompleting$volatile");

        /* JADX INFO: renamed from: c */
        public static final /* synthetic */ AtomicReferenceFieldUpdater f102064c = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "_rootCause$volatile");

        /* JADX INFO: renamed from: d */
        public static final /* synthetic */ AtomicReferenceFieldUpdater f102065d = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "_exceptionsHolder$volatile");
        private volatile /* synthetic */ Object _exceptionsHolder$volatile;
        private volatile /* synthetic */ int _isCompleting$volatile;
        private volatile /* synthetic */ Object _rootCause$volatile;

        /* JADX INFO: renamed from: a */
        public final C20879n2 f102066a;

        public c(C20879n2 c20879n2, boolean z10, Throwable th2) {
            this.f102066a = c20879n2;
            this._isCompleting$volatile = z10 ? 1 : 0;
            this._rootCause$volatile = th2;
        }

        /* JADX INFO: renamed from: a */
        public final void m97923a(Throwable th2) {
            Throwable thM97926e = m97926e();
            if (thM97926e == null) {
                m97933o(th2);
                return;
            }
            if (th2 == thM97926e) {
                return;
            }
            Object objM97925d = m97925d();
            if (objM97925d == null) {
                m97932n(th2);
                return;
            }
            if (!(objM97925d instanceof Throwable)) {
                if (objM97925d instanceof ArrayList) {
                    ((ArrayList) objM97925d).add(th2);
                    return;
                } else {
                    C20850h2.m97858a("State is ", objM97925d);
                    return;
                }
            }
            if (th2 == objM97925d) {
                return;
            }
            ArrayList<Throwable> arrayListM97924c = m97924c();
            arrayListM97924c.add(objM97925d);
            arrayListM97924c.add(th2);
            m97932n(arrayListM97924c);
        }

        @Override // p766yo.InterfaceC20914w1
        /* JADX INFO: renamed from: b */
        public C20879n2 mo97843b() {
            return this.f102066a;
        }

        /* JADX INFO: renamed from: c */
        public final ArrayList<Throwable> m97924c() {
            return new ArrayList<>(4);
        }

        /* JADX INFO: renamed from: d */
        public final Object m97925d() {
            return f102065d.get(this);
        }

        /* JADX INFO: renamed from: e */
        public final Throwable m97926e() {
            return (Throwable) f102064c.get(this);
        }

        /* JADX INFO: renamed from: i */
        public final boolean m97927i() {
            return m97926e() != null;
        }

        @Override // p766yo.InterfaceC20914w1
        public boolean isActive() {
            return m97926e() == null;
        }

        /* JADX INFO: renamed from: j */
        public final boolean m97928j() {
            return f102063b.get(this) == 1;
        }

        /* JADX INFO: renamed from: k */
        public final boolean m97929k() {
            return m97925d() == C20860j2.f102075e;
        }

        /* JADX INFO: renamed from: l */
        public final List<Throwable> m97930l(Throwable th2) {
            ArrayList<Throwable> arrayListM97924c;
            Object objM97925d = m97925d();
            if (objM97925d == null) {
                arrayListM97924c = m97924c();
            } else if (objM97925d instanceof Throwable) {
                ArrayList<Throwable> arrayListM97924c2 = m97924c();
                arrayListM97924c2.add(objM97925d);
                arrayListM97924c = arrayListM97924c2;
            } else {
                if (!(objM97925d instanceof ArrayList)) {
                    C20850h2.m97858a("State is ", objM97925d);
                    return null;
                }
                arrayListM97924c = (ArrayList) objM97925d;
            }
            Throwable thM97926e = m97926e();
            if (thM97926e != null) {
                arrayListM97924c.add(0, thM97926e);
            }
            if (th2 != null && !C15526s.m79938b(th2, thM97926e)) {
                arrayListM97924c.add(th2);
            }
            m97932n(C20860j2.f102075e);
            return arrayListM97924c;
        }

        /* JADX INFO: renamed from: m */
        public final void m97931m(boolean z10) {
            f102063b.set(this, z10 ? 1 : 0);
        }

        /* JADX INFO: renamed from: n */
        public final void m97932n(Object obj) {
            f102065d.set(this, obj);
        }

        /* JADX INFO: renamed from: o */
        public final void m97933o(Throwable th2) {
            f102064c.set(this, th2);
        }

        public String toString() {
            return "Finishing[cancelling=" + m97927i() + ", completing=" + m97928j() + ", rootCause=" + m97926e() + ", exceptions=" + m97925d() + ", list=" + mo97843b() + ']';
        }
    }

    public C20855i2(boolean z10) {
        this._state$volatile = z10 ? C20860j2.f102077g : C20860j2.f102076f;
    }

    /* JADX INFO: renamed from: K0 */
    public static /* synthetic */ CancellationException m97867K0(C20855i2 c20855i2, Throwable th2, String str, int i10, Object obj) {
        if (obj != null) {
            C18237m.m88688a("Super calls with default arguments not supported in this target, function: toCancellationException");
            return null;
        }
        if ((i10 & 1) != 0) {
            str = null;
        }
        return c20855i2.m97883I0(th2, str);
    }

    /* JADX INFO: renamed from: A */
    public final Object m97872A(InterfaceC2014e<Object> interfaceC2014e) {
        a aVar = new a(C2523b.m10686c(interfaceC2014e), this);
        aVar.m97993G();
        C20884p.m98028a(aVar, C20840f2.m97828j(this, false, new C20899s2(aVar), 1, null));
        Object objM97990A = aVar.m97990A();
        if (objM97990A == C2524c.m10689f()) {
            C13437h.m71971c(interfaceC2014e);
        }
        return objM97990A;
    }

    /* JADX INFO: renamed from: B */
    public final boolean m97873B(Throwable th2) {
        return m97875C(th2);
    }

    /* JADX INFO: renamed from: B0 */
    public final void m97874B0(AbstractC20845g2 abstractC20845g2) {
        abstractC20845g2.m70912f(new C20879n2());
        C0063b.m260a(f102056a, this, abstractC20845g2, abstractC20845g2.m70918l());
    }

    /* JADX INFO: renamed from: C */
    public final boolean m97875C(Object obj) throws Throwable {
        Object objM97907n0 = C20860j2.f102071a;
        if (mo97801T() && (objM97907n0 = m97879G(obj)) == C20860j2.f102072b) {
            return true;
        }
        if (objM97907n0 == C20860j2.f102071a) {
            objM97907n0 = m97907n0(obj);
        }
        if (objM97907n0 == C20860j2.f102071a || objM97907n0 == C20860j2.f102072b) {
            return true;
        }
        if (objM97907n0 == C20860j2.f102074d) {
            return false;
        }
        mo70817y(objM97907n0);
        return true;
    }

    /* JADX INFO: renamed from: C0 */
    public final void m97876C0(AbstractC20845g2 abstractC20845g2) {
        Object objM97900Y;
        do {
            objM97900Y = m97900Y();
            if (!(objM97900Y instanceof AbstractC20845g2)) {
                if (!(objM97900Y instanceof InterfaceC20914w1) || ((InterfaceC20914w1) objM97900Y).mo97843b() == null) {
                    return;
                }
                abstractC20845g2.m70920r();
                return;
            }
            if (objM97900Y != abstractC20845g2) {
                return;
            }
        } while (!C0063b.m260a(f102056a, this, objM97900Y, C20860j2.f102077g));
    }

    @Override // p766yo.InterfaceC20820b2
    /* JADX INFO: renamed from: D */
    public final Object mo76746D(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        if (m97905l0()) {
            Object objM97906m0 = m97906m0(interfaceC2014e);
            return objM97906m0 == C2524c.m10689f() ? objM97906m0 : C20221e0.f100007a;
        }
        C20835e2.m97812f(interfaceC2014e.getContext());
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: D0 */
    public final void m97877D0(InterfaceC20896s interfaceC20896s) {
        f102057b.set(this, interfaceC20896s);
    }

    /* JADX INFO: renamed from: E */
    public void mo7100E(Throwable th2) throws Throwable {
        m97875C(th2);
    }

    @Override // p766yo.InterfaceC20820b2
    /* JADX INFO: renamed from: F */
    public final CancellationException mo76747F() {
        Object objM97900Y = m97900Y();
        if (!(objM97900Y instanceof c)) {
            if (objM97900Y instanceof InterfaceC20914w1) {
                C20850h2.m97858a("Job is still new or active: ", this);
                return null;
            }
            if (objM97900Y instanceof C20813a0) {
                return m97867K0(this, ((C20813a0) objM97900Y).f102020a, null, 1, null);
            }
            return new C20825c2(C20893r0.m98038a(this) + " has completed normally", null, this);
        }
        Throwable thM97926e = ((c) objM97900Y).m97926e();
        if (thM97926e != null) {
            CancellationException cancellationExceptionM97883I0 = m97883I0(thM97926e, C20893r0.m98038a(this) + " is cancelling");
            if (cancellationExceptionM97883I0 != null) {
                return cancellationExceptionM97883I0;
            }
        }
        C20850h2.m97858a("Job is still new or active: ", this);
        return null;
    }

    /* JADX INFO: renamed from: F0 */
    public final int m97878F0(Object obj) {
        if (obj instanceof C20859j1) {
            if (((C20859j1) obj).isActive()) {
                return 0;
            }
            if (!C0063b.m260a(f102056a, this, obj, C20860j2.f102077g)) {
                return -1;
            }
            mo97915y0();
            return 1;
        }
        if (!(obj instanceof C20910v1)) {
            return 0;
        }
        if (!C0063b.m260a(f102056a, this, obj, ((C20910v1) obj).mo97843b())) {
            return -1;
        }
        mo97915y0();
        return 1;
    }

    /* JADX INFO: renamed from: G */
    public final Object m97879G(Object obj) {
        Object objM97892O0;
        do {
            Object objM97900Y = m97900Y();
            if (!(objM97900Y instanceof InterfaceC20914w1) || ((objM97900Y instanceof c) && ((c) objM97900Y).m97928j())) {
                return C20860j2.f102071a;
            }
            objM97892O0 = m97892O0(objM97900Y, new C20813a0(m97887M(obj), false, 2, null));
        } while (objM97892O0 == C20860j2.f102073c);
        return objM97892O0;
    }

    /* JADX INFO: renamed from: G0 */
    public final String m97880G0(Object obj) {
        if (!(obj instanceof c)) {
            if (obj instanceof InterfaceC20914w1) {
                return ((InterfaceC20914w1) obj).isActive() ? "Active" : "New";
            }
            return obj instanceof C20813a0 ? "Cancelled" : "Completed";
        }
        c cVar = (c) obj;
        if (cVar.m97927i()) {
            return "Cancelling";
        }
        return cVar.m97928j() ? "Completing" : "Active";
    }

    /* JADX INFO: renamed from: H */
    public final boolean m97881H(Throwable th2) {
        if (mo70816k0()) {
            return true;
        }
        boolean z10 = th2 instanceof CancellationException;
        InterfaceC20896s interfaceC20896sM97899X = m97899X();
        if (interfaceC20896sM97899X == null || interfaceC20896sM97899X == C20887p2.f102116a) {
            return z10;
        }
        return interfaceC20896sM97899X.mo98035a(th2) || z10;
    }

    @Override // p766yo.InterfaceC20904u
    /* JADX INFO: renamed from: H0 */
    public final void mo97882H0(InterfaceC20895r2 interfaceC20895r2) throws Throwable {
        m97875C(interfaceC20895r2);
    }

    /* JADX INFO: renamed from: I */
    public String mo97754I() {
        return "Job was cancelled";
    }

    /* JADX INFO: renamed from: I0 */
    public final CancellationException m97883I0(Throwable th2, String str) {
        CancellationException c20825c2 = th2 instanceof CancellationException ? (CancellationException) th2 : null;
        if (c20825c2 == null) {
            if (str == null) {
                str = mo97754I();
            }
            c20825c2 = new C20825c2(str, th2, this);
        }
        return c20825c2;
    }

    /* JADX INFO: renamed from: J */
    public boolean mo69732J(Throwable th2) {
        if (th2 instanceof CancellationException) {
            return true;
        }
        return m97875C(th2) && mo97800S();
    }

    /* JADX INFO: renamed from: K */
    public final void m97884K(InterfaceC20914w1 interfaceC20914w1, Object obj) throws Throwable {
        InterfaceC20896s interfaceC20896sM97899X = m97899X();
        if (interfaceC20896sM97899X != null) {
            interfaceC20896sM97899X.mo8674c();
            m97877D0(C20887p2.f102116a);
        }
        C20813a0 c20813a0 = obj instanceof C20813a0 ? (C20813a0) obj : null;
        Throwable th2 = c20813a0 != null ? c20813a0.f102020a : null;
        if (!(interfaceC20914w1 instanceof AbstractC20845g2)) {
            C20879n2 c20879n2Mo97843b = interfaceC20914w1.mo97843b();
            if (c20879n2Mo97843b != null) {
                m97912u0(c20879n2Mo97843b, th2);
                return;
            }
            return;
        }
        try {
            ((AbstractC20845g2) interfaceC20914w1).mo97767w(th2);
        } catch (Throwable th3) {
            mo97756g0(new C20818b0("Exception in completion handler " + interfaceC20914w1 + " for " + this, th3));
        }
    }

    /* JADX INFO: renamed from: L */
    public final void m97885L(c cVar, C20900t c20900t, Object obj) {
        C20900t c20900tM97910s0 = m97910s0(c20900t);
        if (c20900tM97910s0 == null || !m97895Q0(cVar, c20900tM97910s0, obj)) {
            cVar.mo97843b().m70913g(2);
            C20900t c20900tM97910s1 = m97910s0(c20900t);
            if (c20900tM97910s1 == null || !m97895Q0(cVar, c20900tM97910s1, obj)) {
                mo70817y(m97889N(cVar, obj));
            }
        }
    }

    /* JADX INFO: renamed from: L0 */
    public final String m97886L0() {
        return mo97757r0() + '{' + m97880G0(m97900Y()) + '}';
    }

    /* JADX INFO: renamed from: M */
    public final Throwable m97887M(Object obj) {
        if (obj == null ? true : obj instanceof Throwable) {
            Throwable th2 = (Throwable) obj;
            return th2 == null ? new C20825c2(mo97754I(), null, this) : th2;
        }
        obj.getClass();
        return ((InterfaceC20895r2) obj).mo97903i0();
    }

    /* JADX INFO: renamed from: M0 */
    public final boolean m97888M0(InterfaceC20914w1 interfaceC20914w1, Object obj) throws Throwable {
        if (!C0063b.m260a(f102056a, this, interfaceC20914w1, C20860j2.m97943g(obj))) {
            return false;
        }
        m97913v0(null);
        mo97758w0(obj);
        m97884K(interfaceC20914w1, obj);
        return true;
    }

    /* JADX INFO: renamed from: N */
    public final Object m97889N(c cVar, Object obj) throws Throwable {
        boolean zM97927i;
        Throwable thM97896R;
        C20813a0 c20813a0 = obj instanceof C20813a0 ? (C20813a0) obj : null;
        Throwable th2 = c20813a0 != null ? c20813a0.f102020a : null;
        synchronized (cVar) {
            zM97927i = cVar.m97927i();
            List<Throwable> listM97930l = cVar.m97930l(th2);
            thM97896R = m97896R(cVar, listM97930l);
            if (thM97896R != null) {
                m97914x(thM97896R, listM97930l);
            }
        }
        if (thM97896R != null && thM97896R != th2) {
            obj = new C20813a0(thM97896R, false, 2, null);
        }
        if (thM97896R != null && (m97881H(thM97896R) || mo97901d0(thM97896R))) {
            obj.getClass();
            ((C20813a0) obj).m97761c();
        }
        if (!zM97927i) {
            m97913v0(thM97896R);
        }
        mo97758w0(obj);
        C0063b.m260a(f102056a, this, cVar, C20860j2.m97943g(obj));
        m97884K(cVar, obj);
        return obj;
    }

    /* JADX INFO: renamed from: N0 */
    public final boolean m97890N0(InterfaceC20914w1 interfaceC20914w1, Throwable th2) throws Throwable {
        C20879n2 c20879n2M97897U = m97897U(interfaceC20914w1);
        if (c20879n2M97897U == null) {
            return false;
        }
        if (!C0063b.m260a(f102056a, this, interfaceC20914w1, new c(c20879n2M97897U, false, th2))) {
            return false;
        }
        m97911t0(c20879n2M97897U, th2);
        return true;
    }

    /* JADX INFO: renamed from: O */
    public final Object m97891O() throws Throwable {
        Object objM97900Y = m97900Y();
        if (objM97900Y instanceof InterfaceC20914w1) {
            C18248r0.m88772a("This job has not completed yet");
            return null;
        }
        if (objM97900Y instanceof C20813a0) {
            throw ((C20813a0) objM97900Y).f102020a;
        }
        return C20860j2.m97944h(objM97900Y);
    }

    /* JADX INFO: renamed from: O0 */
    public final Object m97892O0(Object obj, Object obj2) {
        if (!(obj instanceof InterfaceC20914w1)) {
            return C20860j2.f102071a;
        }
        if ((!(obj instanceof C20859j1) && !(obj instanceof AbstractC20845g2)) || (obj instanceof C20900t) || (obj2 instanceof C20813a0)) {
            return m97893P0((InterfaceC20914w1) obj, obj2);
        }
        return m97888M0((InterfaceC20914w1) obj, obj2) ? obj2 : C20860j2.f102073c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [T, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX INFO: renamed from: P0 */
    public final Object m97893P0(InterfaceC20914w1 interfaceC20914w1, Object obj) throws Throwable {
        C20879n2 c20879n2M97897U = m97897U(interfaceC20914w1);
        if (c20879n2M97897U == null) {
            return C20860j2.f102073c;
        }
        c cVar = interfaceC20914w1 instanceof c ? (c) interfaceC20914w1 : null;
        if (cVar == null) {
            cVar = new c(c20879n2M97897U, false, null);
        }
        C15510j0 c15510j0 = new C15510j0();
        synchronized (cVar) {
            if (cVar.m97928j()) {
                return C20860j2.f102071a;
            }
            cVar.m97931m(true);
            if (cVar != interfaceC20914w1 && !C0063b.m260a(f102056a, this, interfaceC20914w1, cVar)) {
                return C20860j2.f102073c;
            }
            boolean zM97927i = cVar.m97927i();
            C20813a0 c20813a0 = obj instanceof C20813a0 ? (C20813a0) obj : null;
            if (c20813a0 != null) {
                cVar.m97923a(c20813a0.f102020a);
            }
            ?? M97926e = zM97927i ? 0 : cVar.m97926e();
            c15510j0.f83335a = M97926e;
            C20221e0 c20221e0 = C20221e0.f100007a;
            if (M97926e != 0) {
                m97911t0(c20879n2M97897U, M97926e);
            }
            C20900t c20900tM97910s0 = m97910s0(c20879n2M97897U);
            if (c20900tM97910s0 != null && m97895Q0(cVar, c20900tM97910s0, obj)) {
                return C20860j2.f102072b;
            }
            c20879n2M97897U.m70913g(2);
            C20900t c20900tM97910s1 = m97910s0(c20879n2M97897U);
            return (c20900tM97910s1 == null || !m97895Q0(cVar, c20900tM97910s1, obj)) ? m97889N(cVar, obj) : C20860j2.f102072b;
        }
    }

    /* JADX INFO: renamed from: Q */
    public final Throwable m97894Q(Object obj) {
        C20813a0 c20813a0 = obj instanceof C20813a0 ? (C20813a0) obj : null;
        if (c20813a0 != null) {
            return c20813a0.f102020a;
        }
        return null;
    }

    /* JADX INFO: renamed from: Q0 */
    public final boolean m97895Q0(c cVar, C20900t c20900t, Object obj) {
        while (C20835e2.m97815i(c20900t.f102124e, false, new b(this, cVar, c20900t, obj)) == C20887p2.f102116a) {
            c20900t = m97910s0(c20900t);
            if (c20900t == null) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: R */
    public final Throwable m97896R(c cVar, List<? extends Throwable> list) {
        Object next;
        Object obj = null;
        if (list.isEmpty()) {
            if (cVar.m97927i()) {
                return new C20825c2(mo97754I(), null, this);
            }
            return null;
        }
        List<? extends Throwable> list2 = list;
        Iterator<T> it = list2.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((Throwable) next) instanceof CancellationException);
        Throwable th2 = (Throwable) next;
        if (th2 != null) {
            return th2;
        }
        Throwable th3 = list.get(0);
        if (th3 instanceof C20831d3) {
            for (Object obj2 : list2) {
                Throwable th4 = (Throwable) obj2;
                if (th4 != th3 && (th4 instanceof C20831d3)) {
                    obj = obj2;
                    break;
                }
            }
            Throwable th5 = (Throwable) obj;
            if (th5 != null) {
                return th5;
            }
        }
        return th3;
    }

    /* JADX INFO: renamed from: S */
    public boolean mo97800S() {
        return true;
    }

    /* JADX INFO: renamed from: T */
    public boolean mo97801T() {
        return false;
    }

    /* JADX INFO: renamed from: U */
    public final C20879n2 m97897U(InterfaceC20914w1 interfaceC20914w1) {
        C20879n2 c20879n2Mo97843b = interfaceC20914w1.mo97843b();
        if (c20879n2Mo97843b != null) {
            return c20879n2Mo97843b;
        }
        if (interfaceC20914w1 instanceof C20859j1) {
            return new C20879n2();
        }
        if (interfaceC20914w1 instanceof AbstractC20845g2) {
            m97874B0((AbstractC20845g2) interfaceC20914w1);
            return null;
        }
        C20850h2.m97858a("State should have list: ", interfaceC20914w1);
        return null;
    }

    /* JADX INFO: renamed from: V */
    public InterfaceC20820b2 m97898V() {
        InterfaceC20896s interfaceC20896sM97899X = m97899X();
        if (interfaceC20896sM97899X != null) {
            return interfaceC20896sM97899X.getParent();
        }
        return null;
    }

    /* JADX INFO: renamed from: X */
    public final InterfaceC20896s m97899X() {
        return (InterfaceC20896s) f102057b.get(this);
    }

    /* JADX INFO: renamed from: Y */
    public final Object m97900Y() {
        return f102056a.get(this);
    }

    @Override // bo.InterfaceC2018i.b, bo.InterfaceC2018i
    /* JADX INFO: renamed from: c */
    public InterfaceC2018i mo6501c(InterfaceC2018i.c<?> cVar) {
        return InterfaceC20820b2.a.m97777d(this, cVar);
    }

    @Override // bo.InterfaceC2018i.b, bo.InterfaceC2018i
    /* JADX INFO: renamed from: d */
    public <R> R mo6502d(R r10, InterfaceC16571p<? super R, ? super InterfaceC2018i.b, ? extends R> interfaceC16571p) {
        return (R) InterfaceC20820b2.a.m97775b(this, r10, interfaceC16571p);
    }

    /* JADX INFO: renamed from: d0 */
    public boolean mo97901d0(Throwable th2) {
        return false;
    }

    @Override // p766yo.InterfaceC20820b2, p020ap.InterfaceC1327w
    /* JADX INFO: renamed from: e */
    public void mo7028e(CancellationException cancellationException) throws Throwable {
        if (cancellationException == null) {
            cancellationException = new C20825c2(mo97754I(), null, this);
        }
        mo7100E(cancellationException);
    }

    @Override // bo.InterfaceC2018i
    /* JADX INFO: renamed from: f1 */
    public InterfaceC2018i mo6503f1(InterfaceC2018i interfaceC2018i) {
        return InterfaceC20820b2.a.m97778e(this, interfaceC2018i);
    }

    @Override // p766yo.InterfaceC20820b2
    /* JADX INFO: renamed from: g */
    public final boolean mo97773g() {
        return !(m97900Y() instanceof InterfaceC20914w1);
    }

    /* JADX INFO: renamed from: g0 */
    public void mo97756g0(Throwable th2) throws Throwable {
        throw th2;
    }

    @Override // p766yo.InterfaceC20820b2
    /* JADX INFO: renamed from: g1 */
    public final InterfaceC20896s mo76748g1(InterfaceC20904u interfaceC20904u) {
        C20900t c20900t = new C20900t(interfaceC20904u);
        c20900t.m97845x(this);
        while (true) {
            Object objM97900Y = m97900Y();
            if (objM97900Y instanceof C20859j1) {
                C20859j1 c20859j1 = (C20859j1) objM97900Y;
                if (!c20859j1.isActive()) {
                    m97917z0(c20859j1);
                } else if (C0063b.m260a(f102056a, this, objM97900Y, c20900t)) {
                    return c20900t;
                }
            } else {
                Throwable thM97926e = null;
                if (!(objM97900Y instanceof InterfaceC20914w1)) {
                    Object objM97900Y2 = m97900Y();
                    C20813a0 c20813a0 = objM97900Y2 instanceof C20813a0 ? (C20813a0) objM97900Y2 : null;
                    c20900t.mo97767w(c20813a0 != null ? c20813a0.f102020a : null);
                    return C20887p2.f102116a;
                }
                C20879n2 c20879n2Mo97843b = ((InterfaceC20914w1) objM97900Y).mo97843b();
                if (c20879n2Mo97843b != null) {
                    if (!c20879n2Mo97843b.m70910d(c20900t, 7)) {
                        boolean zM70910d = c20879n2Mo97843b.m70910d(c20900t, 3);
                        Object objM97900Y3 = m97900Y();
                        if (objM97900Y3 instanceof c) {
                            thM97926e = ((c) objM97900Y3).m97926e();
                        } else {
                            C20813a0 c20813a1 = objM97900Y3 instanceof C20813a0 ? (C20813a0) objM97900Y3 : null;
                            if (c20813a1 != null) {
                                thM97926e = c20813a1.f102020a;
                            }
                        }
                        c20900t.mo97767w(thM97926e);
                        if (!zM70910d) {
                            return C20887p2.f102116a;
                        }
                    }
                    return c20900t;
                }
                m97874B0((AbstractC20845g2) objM97900Y);
            }
        }
    }

    @Override // bo.InterfaceC2018i.b
    public final InterfaceC2018i.c<?> getKey() {
        return InterfaceC20820b2.f102024q1;
    }

    /* JADX INFO: renamed from: h0 */
    public final void m97902h0(InterfaceC20820b2 interfaceC20820b2) {
        if (interfaceC20820b2 == null) {
            m97877D0(C20887p2.f102116a);
            return;
        }
        interfaceC20820b2.start();
        InterfaceC20896s interfaceC20896sMo76748g1 = interfaceC20820b2.mo76748g1(this);
        m97877D0(interfaceC20896sMo76748g1);
        if (mo97773g()) {
            interfaceC20896sMo76748g1.mo8674c();
            m97877D0(C20887p2.f102116a);
        }
    }

    @Override // p766yo.InterfaceC20820b2
    /* JADX INFO: renamed from: h1 */
    public final InterfaceC20844g1 mo76749h1(InterfaceC16567l<? super Throwable, C20221e0> interfaceC16567l) {
        return m97904j0(true, new C20815a2(interfaceC16567l));
    }

    @Override // p766yo.InterfaceC20895r2
    /* JADX INFO: renamed from: i0 */
    public CancellationException mo97903i0() {
        Throwable thM97926e;
        Object objM97900Y = m97900Y();
        if (objM97900Y instanceof c) {
            thM97926e = ((c) objM97900Y).m97926e();
        } else if (objM97900Y instanceof C20813a0) {
            thM97926e = ((C20813a0) objM97900Y).f102020a;
        } else {
            if (objM97900Y instanceof InterfaceC20914w1) {
                C20850h2.m97858a("Cannot be cancelling child in this state: ", objM97900Y);
                return null;
            }
            thM97926e = null;
        }
        CancellationException cancellationException = thM97926e instanceof CancellationException ? (CancellationException) thM97926e : null;
        if (cancellationException != null) {
            return cancellationException;
        }
        return new C20825c2("Parent job is " + m97880G0(objM97900Y), thM97926e, this);
    }

    @Override // p766yo.InterfaceC20820b2
    public boolean isActive() {
        Object objM97900Y = m97900Y();
        return (objM97900Y instanceof InterfaceC20914w1) && ((InterfaceC20914w1) objM97900Y).isActive();
    }

    @Override // p766yo.InterfaceC20820b2
    public final boolean isCancelled() {
        Object objM97900Y = m97900Y();
        if (objM97900Y instanceof C20813a0) {
            return true;
        }
        return (objM97900Y instanceof c) && ((c) objM97900Y).m97927i();
    }

    @Override // bo.InterfaceC2018i.b, bo.InterfaceC2018i
    /* JADX INFO: renamed from: j */
    public <E extends InterfaceC2018i.b> E mo6504j(InterfaceC2018i.c<E> cVar) {
        return (E) InterfaceC20820b2.a.m97776c(this, cVar);
    }

    /* JADX INFO: renamed from: j0 */
    public final InterfaceC20844g1 m97904j0(boolean z10, AbstractC20845g2 abstractC20845g2) {
        boolean z11;
        boolean zM70910d;
        abstractC20845g2.m97845x(this);
        while (true) {
            Object objM97900Y = m97900Y();
            z11 = true;
            if (!(objM97900Y instanceof C20859j1)) {
                if (!(objM97900Y instanceof InterfaceC20914w1)) {
                    z11 = false;
                    break;
                }
                InterfaceC20914w1 interfaceC20914w1 = (InterfaceC20914w1) objM97900Y;
                C20879n2 c20879n2Mo97843b = interfaceC20914w1.mo97843b();
                if (c20879n2Mo97843b == null) {
                    m97874B0((AbstractC20845g2) objM97900Y);
                } else {
                    if (abstractC20845g2.mo97766v()) {
                        c cVar = interfaceC20914w1 instanceof c ? (c) interfaceC20914w1 : null;
                        Throwable thM97926e = cVar != null ? cVar.m97926e() : null;
                        if (thM97926e != null) {
                            if (z10) {
                                abstractC20845g2.mo97767w(thM97926e);
                            }
                            return C20887p2.f102116a;
                        }
                        zM70910d = c20879n2Mo97843b.m70910d(abstractC20845g2, 5);
                    } else {
                        zM70910d = c20879n2Mo97843b.m70910d(abstractC20845g2, 1);
                    }
                    if (zM70910d) {
                        break;
                    }
                }
            } else {
                C20859j1 c20859j1 = (C20859j1) objM97900Y;
                if (!c20859j1.isActive()) {
                    m97917z0(c20859j1);
                } else if (C0063b.m260a(f102056a, this, objM97900Y, abstractC20845g2)) {
                    break;
                }
            }
        }
        if (z11) {
            return abstractC20845g2;
        }
        if (z10) {
            Object objM97900Y2 = m97900Y();
            C20813a0 c20813a0 = objM97900Y2 instanceof C20813a0 ? (C20813a0) objM97900Y2 : null;
            abstractC20845g2.mo97767w(c20813a0 != null ? c20813a0.f102020a : null);
        }
        return C20887p2.f102116a;
    }

    /* JADX INFO: renamed from: k0 */
    public boolean mo70816k0() {
        return false;
    }

    /* JADX INFO: renamed from: l0 */
    public final boolean m97905l0() {
        Object objM97900Y;
        do {
            objM97900Y = m97900Y();
            if (!(objM97900Y instanceof InterfaceC20914w1)) {
                return false;
            }
        } while (m97878F0(objM97900Y) < 0);
        return true;
    }

    /* JADX INFO: renamed from: m0 */
    public final Object m97906m0(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        C20876n c20876n = new C20876n(C2523b.m10686c(interfaceC2014e), 1);
        c20876n.m97993G();
        C20884p.m98028a(c20876n, C20840f2.m97828j(this, false, new C20903t2(c20876n), 1, null));
        Object objM97990A = c20876n.m97990A();
        if (objM97990A == C2524c.m10689f()) {
            C13437h.m71971c(interfaceC2014e);
        }
        return objM97990A == C2524c.m10689f() ? objM97990A : C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: n0 */
    public final Object m97907n0(Object obj) throws Throwable {
        Throwable thM97887M = null;
        while (true) {
            Object objM97900Y = m97900Y();
            if (objM97900Y instanceof c) {
                synchronized (objM97900Y) {
                    if (((c) objM97900Y).m97929k()) {
                        return C20860j2.f102074d;
                    }
                    boolean zM97927i = ((c) objM97900Y).m97927i();
                    if (obj != null || !zM97927i) {
                        if (thM97887M == null) {
                            thM97887M = m97887M(obj);
                        }
                        ((c) objM97900Y).m97923a(thM97887M);
                    }
                    Throwable thM97926e = zM97927i ? null : ((c) objM97900Y).m97926e();
                    if (thM97926e != null) {
                        m97911t0(((c) objM97900Y).mo97843b(), thM97926e);
                    }
                    return C20860j2.f102071a;
                }
            }
            if (!(objM97900Y instanceof InterfaceC20914w1)) {
                return C20860j2.f102074d;
            }
            if (thM97887M == null) {
                thM97887M = m97887M(obj);
            }
            InterfaceC20914w1 interfaceC20914w1 = (InterfaceC20914w1) objM97900Y;
            if (!interfaceC20914w1.isActive()) {
                Object objM97892O0 = m97892O0(objM97900Y, new C20813a0(thM97887M, false, 2, null));
                if (objM97892O0 == C20860j2.f102071a) {
                    C20850h2.m97858a("Cannot happen in ", objM97900Y);
                    return null;
                }
                if (objM97892O0 != C20860j2.f102073c) {
                    return objM97892O0;
                }
            } else if (m97890N0(interfaceC20914w1, thM97887M)) {
                return C20860j2.f102071a;
            }
        }
    }

    /* JADX INFO: renamed from: p0 */
    public final boolean m97908p0(Object obj) {
        Object objM97892O0;
        do {
            objM97892O0 = m97892O0(m97900Y(), obj);
            if (objM97892O0 == C20860j2.f102071a) {
                return false;
            }
            if (objM97892O0 == C20860j2.f102072b) {
                return true;
            }
        } while (objM97892O0 == C20860j2.f102073c);
        mo70817y(objM97892O0);
        return true;
    }

    /* JADX INFO: renamed from: q0 */
    public final Object m97909q0(Object obj) {
        Object objM97892O0;
        do {
            objM97892O0 = m97892O0(m97900Y(), obj);
            if (objM97892O0 == C20860j2.f102071a) {
                C3119f0.m13693a("Job " + this + " is already complete or completing, but is being completed with " + obj, m97894Q(obj));
                return null;
            }
        } while (objM97892O0 == C20860j2.f102073c);
        return objM97892O0;
    }

    /* JADX INFO: renamed from: r0 */
    public String mo97757r0() {
        return C20893r0.m98038a(this);
    }

    /* JADX INFO: renamed from: s0 */
    public final C20900t m97910s0(C13206p c13206p) {
        while (c13206p.mo70905q()) {
            c13206p = c13206p.m70919m();
        }
        while (true) {
            c13206p = c13206p.m70918l();
            if (!c13206p.mo70905q()) {
                if (c13206p instanceof C20900t) {
                    return (C20900t) c13206p;
                }
                if (c13206p instanceof C20879n2) {
                    return null;
                }
            }
        }
    }

    @Override // p766yo.InterfaceC20820b2
    public final boolean start() {
        int iM97878F0;
        do {
            iM97878F0 = m97878F0(m97900Y());
            if (iM97878F0 == 0) {
                return false;
            }
        } while (iM97878F0 != 1);
        return true;
    }

    /* JADX INFO: renamed from: t0 */
    public final void m97911t0(C20879n2 c20879n2, Throwable th2) throws Throwable {
        m97913v0(th2);
        c20879n2.m70913g(4);
        Object objM70917k = c20879n2.m70917k();
        objM70917k.getClass();
        C20818b0 c20818b0 = null;
        for (C13206p c13206pM70918l = (C13206p) objM70917k; !C15526s.m79938b(c13206pM70918l, c20879n2); c13206pM70918l = c13206pM70918l.m70918l()) {
            if ((c13206pM70918l instanceof AbstractC20845g2) && ((AbstractC20845g2) c13206pM70918l).mo97766v()) {
                try {
                    ((AbstractC20845g2) c13206pM70918l).mo97767w(th2);
                } catch (Throwable th3) {
                    if (c20818b0 != null) {
                        C20220e.m95598a(c20818b0, th3);
                    } else {
                        c20818b0 = new C20818b0("Exception in completion handler " + c13206pM70918l + " for " + this, th3);
                        C20221e0 c20221e0 = C20221e0.f100007a;
                    }
                }
            }
        }
        if (c20818b0 != null) {
            mo97756g0(c20818b0);
        }
        m97881H(th2);
    }

    public String toString() {
        return m97886L0() + '@' + C20893r0.m98039b(this);
    }

    /* JADX INFO: renamed from: u0 */
    public final void m97912u0(C20879n2 c20879n2, Throwable th2) throws Throwable {
        c20879n2.m70913g(1);
        Object objM70917k = c20879n2.m70917k();
        objM70917k.getClass();
        C20818b0 c20818b0 = null;
        for (C13206p c13206pM70918l = (C13206p) objM70917k; !C15526s.m79938b(c13206pM70918l, c20879n2); c13206pM70918l = c13206pM70918l.m70918l()) {
            if (c13206pM70918l instanceof AbstractC20845g2) {
                try {
                    ((AbstractC20845g2) c13206pM70918l).mo97767w(th2);
                } catch (Throwable th3) {
                    if (c20818b0 != null) {
                        C20220e.m95598a(c20818b0, th3);
                    } else {
                        c20818b0 = new C20818b0("Exception in completion handler " + c13206pM70918l + " for " + this, th3);
                        C20221e0 c20221e0 = C20221e0.f100007a;
                    }
                }
            }
        }
        if (c20818b0 != null) {
            mo97756g0(c20818b0);
        }
    }

    /* JADX INFO: renamed from: v0 */
    public void m97913v0(Throwable th2) {
    }

    /* JADX INFO: renamed from: w0 */
    public void mo97758w0(Object obj) {
    }

    /* JADX INFO: renamed from: x */
    public final void m97914x(Throwable th2, List<? extends Throwable> list) throws IllegalAccessException, InvocationTargetException {
        if (list.size() <= 1) {
            return;
        }
        Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap(list.size()));
        for (Throwable th3 : list) {
            if (th3 != th2 && th3 != th2 && !(th3 instanceof CancellationException) && setNewSetFromMap.add(th3)) {
                C20220e.m95598a(th2, th3);
            }
        }
    }

    @Override // p766yo.InterfaceC20820b2
    /* JADX INFO: renamed from: x0 */
    public final InterfaceC20844g1 mo76752x0(boolean z10, boolean z11, InterfaceC16567l<? super Throwable, C20221e0> interfaceC16567l) {
        return m97904j0(z11, z10 ? new C20926z1(interfaceC16567l) : new C20815a2(interfaceC16567l));
    }

    /* JADX INFO: renamed from: y */
    public void mo70817y(Object obj) {
    }

    /* JADX INFO: renamed from: y0 */
    public void mo97915y0() {
    }

    /* JADX INFO: renamed from: z */
    public final Object m97916z(InterfaceC2014e<Object> interfaceC2014e) throws Throwable {
        Object objM97900Y;
        do {
            objM97900Y = m97900Y();
            if (!(objM97900Y instanceof InterfaceC20914w1)) {
                if (objM97900Y instanceof C20813a0) {
                    throw ((C20813a0) objM97900Y).f102020a;
                }
                return C20860j2.m97944h(objM97900Y);
            }
        } while (m97878F0(objM97900Y) < 0);
        return m97872A(interfaceC2014e);
    }

    /* JADX INFO: renamed from: z0 */
    public final void m97917z0(C20859j1 c20859j1) {
        C20879n2 c20879n2 = new C20879n2();
        Object c20910v1 = c20879n2;
        if (!c20859j1.isActive()) {
            c20910v1 = new C20910v1(c20879n2);
        }
        C0063b.m260a(f102056a, this, c20859j1, c20910v1);
    }
}
