package p290dp;

import bo.InterfaceC2014e;
import bo.InterfaceC2018i;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.C15526s;
import p002a1.C0063b;
import p314eo.InterfaceC13434e;
import p490n6.C16412h0;
import p739xn.C20221e0;
import p766yo.AbstractC20819b1;
import p766yo.AbstractC20858j0;
import p766yo.AbstractC20864k1;
import p766yo.C20821b3;
import p766yo.C20823c0;
import p766yo.C20850h2;
import p766yo.C20876n;
import p766yo.C20893r0;
import p766yo.InterfaceC20867l;

/* JADX INFO: renamed from: dp.i */
/* JADX INFO: loaded from: classes5.dex */
public final class C13192i<T> extends AbstractC20819b1<T> implements InterfaceC13434e, InterfaceC2014e<T> {

    /* JADX INFO: renamed from: h */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f74290h = AtomicReferenceFieldUpdater.newUpdater(C13192i.class, Object.class, "_reusableCancellableContinuation$volatile");
    private volatile /* synthetic */ Object _reusableCancellableContinuation$volatile;

    /* JADX INFO: renamed from: d */
    public final AbstractC20858j0 f74291d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC2014e<T> f74292e;

    /* JADX INFO: renamed from: f */
    public Object f74293f;

    /* JADX INFO: renamed from: g */
    public final Object f74294g;

    /* JADX WARN: Multi-variable type inference failed */
    public C13192i(AbstractC20858j0 abstractC20858j0, InterfaceC2014e<? super T> interfaceC2014e) {
        super(-1);
        this.f74291d = abstractC20858j0;
        this.f74292e = interfaceC2014e;
        this.f74293f = C13194j.f74295a;
        this.f74294g = C13199l0.m70899e(getContext());
    }

    @Override // p766yo.AbstractC20819b1
    /* JADX INFO: renamed from: c */
    public InterfaceC2014e<T> mo70865c() {
        return this;
    }

    @Override // p314eo.InterfaceC13434e
    public InterfaceC13434e getCallerFrame() {
        InterfaceC2014e<T> interfaceC2014e = this.f74292e;
        if (interfaceC2014e instanceof InterfaceC13434e) {
            return (InterfaceC13434e) interfaceC2014e;
        }
        return null;
    }

    @Override // bo.InterfaceC2014e
    public InterfaceC2018i getContext() {
        return this.f74292e.getContext();
    }

    @Override // p766yo.AbstractC20819b1
    /* JADX INFO: renamed from: j */
    public Object mo70866j() {
        Object obj = this.f74293f;
        this.f74293f = C13194j.f74295a;
        return obj;
    }

    /* JADX INFO: renamed from: k */
    public final void m70867k() {
        while (f74290h.get(this) == C13194j.f74296b) {
        }
    }

    /* JADX INFO: renamed from: m */
    public final C20876n<T> m70868m() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f74290h;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                f74290h.set(this, C13194j.f74296b);
                return null;
            }
            if (obj instanceof C20876n) {
                if (C0063b.m260a(f74290h, this, obj, C13194j.f74296b)) {
                    return (C20876n) obj;
                }
            } else if (obj != C13194j.f74296b && !(obj instanceof Throwable)) {
                C20850h2.m97858a("Inconsistent state ", obj);
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m70869n(InterfaceC2018i interfaceC2018i, T t10) {
        this.f74293f = t10;
        this.f102023c = 1;
        this.f74291d.mo70894x1(interfaceC2018i, this);
    }

    /* JADX INFO: renamed from: r */
    public final C20876n<?> m70870r() {
        Object obj = f74290h.get(this);
        if (obj instanceof C20876n) {
            return (C20876n) obj;
        }
        return null;
    }

    @Override // bo.InterfaceC2014e
    public void resumeWith(Object obj) {
        Object objM97785b = C20823c0.m97785b(obj);
        if (C13194j.m70878d(this.f74291d, getContext())) {
            this.f74293f = objM97785b;
            this.f102023c = 0;
            C13194j.m70877c(this.f74291d, getContext(), this);
            return;
        }
        AbstractC20864k1 abstractC20864k1M97780b = C20821b3.f102026a.m97780b();
        if (abstractC20864k1M97780b.m97952J1()) {
            this.f74293f = objM97785b;
            this.f102023c = 0;
            abstractC20864k1M97780b.m97949F1(this);
            return;
        }
        abstractC20864k1M97780b.m97951H1(true);
        try {
            InterfaceC2018i context = getContext();
            Object objM70900f = C13199l0.m70900f(context, this.f74294g);
            try {
                this.f74292e.resumeWith(obj);
                C20221e0 c20221e0 = C20221e0.f100007a;
                C13199l0.m70898d(context, objM70900f);
                while (abstractC20864k1M97780b.m97955M1()) {
                }
            } catch (Throwable th2) {
                C13199l0.m70898d(context, objM70900f);
                throw th2;
            }
        } catch (Throwable th3) {
            try {
                m97772f(th3);
            } finally {
                abstractC20864k1M97780b.m97947C1(true);
            }
        }
    }

    /* JADX INFO: renamed from: t */
    public final boolean m70871t() {
        return f74290h.get(this) != null;
    }

    public String toString() {
        return "DispatchedContinuation[" + this.f74291d + ", " + C20893r0.m98040c(this.f74292e) + ']';
    }

    /* JADX INFO: renamed from: v */
    public final boolean m70872v(Throwable th2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f74290h;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            C13185e0 c13185e0 = C13194j.f74296b;
            if (C15526s.m79938b(obj, c13185e0)) {
                if (C0063b.m260a(f74290h, this, c13185e0, th2)) {
                    return true;
                }
            } else {
                if (obj instanceof Throwable) {
                    return true;
                }
                if (C0063b.m260a(f74290h, this, obj, null)) {
                    return false;
                }
            }
        }
    }

    /* JADX INFO: renamed from: w */
    public final void m70873w() {
        m70867k();
        C20876n<?> c20876nM70870r = m70870r();
        if (c20876nM70870r != null) {
            c20876nM70870r.m98012v();
        }
    }

    /* JADX INFO: renamed from: x */
    public final Throwable m70874x(InterfaceC20867l<?> interfaceC20867l) {
        C13185e0 c13185e0;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f74290h;
        do {
            Object obj = atomicReferenceFieldUpdater.get(this);
            c13185e0 = C13194j.f74296b;
            if (obj != c13185e0) {
                if (!(obj instanceof Throwable)) {
                    C20850h2.m97858a("Inconsistent state ", obj);
                    return null;
                }
                if (C0063b.m260a(f74290h, this, obj, null)) {
                    return (Throwable) obj;
                }
                C16412h0.m82600a("Failed requirement.");
                return null;
            }
        } while (!C0063b.m260a(f74290h, this, c13185e0, interfaceC20867l));
        return null;
    }
}
