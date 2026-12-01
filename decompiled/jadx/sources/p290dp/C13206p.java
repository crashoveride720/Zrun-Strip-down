package p290dp;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.C15496c0;
import p002a1.C0063b;
import p766yo.C20893r0;

/* JADX INFO: renamed from: dp.p */
/* JADX INFO: loaded from: classes5.dex */
public class C13206p {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f74315a = AtomicReferenceFieldUpdater.newUpdater(C13206p.class, Object.class, "_next$volatile");

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f74316b = AtomicReferenceFieldUpdater.newUpdater(C13206p.class, Object.class, "_prev$volatile");

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f74317c = AtomicReferenceFieldUpdater.newUpdater(C13206p.class, Object.class, "_removedRef$volatile");
    private volatile /* synthetic */ Object _next$volatile = this;
    private volatile /* synthetic */ Object _prev$volatile = this;
    private volatile /* synthetic */ Object _removedRef$volatile;

    /* JADX INFO: renamed from: d */
    public final boolean m70910d(C13206p c13206p, int i10) {
        C13206p c13206pM70919m;
        do {
            c13206pM70919m = m70919m();
            if (c13206pM70919m instanceof C13202n) {
                return (((C13202n) c13206pM70919m).f74313d & i10) == 0 && c13206pM70919m.m70910d(c13206p, i10);
            }
        } while (!c13206pM70919m.m70911e(c13206p, this));
        return true;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m70911e(C13206p c13206p, C13206p c13206p2) {
        f74316b.set(c13206p, this);
        f74315a.set(c13206p, c13206p2);
        if (!C0063b.m260a(f74315a, this, c13206p2, c13206p)) {
            return false;
        }
        c13206p.m70916j(c13206p2);
        return true;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m70912f(C13206p c13206p) {
        f74316b.set(c13206p, this);
        f74315a.set(c13206p, this);
        while (m70917k() == this) {
            if (C0063b.m260a(f74315a, this, this, c13206p)) {
                c13206p.m70916j(this);
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    public final void m70913g(int i10) {
        m70910d(new C13202n(i10), i10);
    }

    /* JADX INFO: renamed from: h */
    public final C13206p m70914h() {
        C13206p c13206p;
        Object obj;
        while (true) {
            C13206p c13206p2 = (C13206p) f74316b.get(this);
            c13206p = c13206p2;
            while (true) {
                C13206p c13206p3 = null;
                while (true) {
                    obj = f74315a.get(c13206p);
                    if (obj == this) {
                        if (c13206p2 != c13206p && !C0063b.m260a(f74316b, this, c13206p2, c13206p)) {
                            break;
                        }
                        break;
                    }
                    if (mo70905q()) {
                        return null;
                    }
                    if (!(obj instanceof C13219y)) {
                        obj.getClass();
                        c13206p3 = c13206p;
                        c13206p = (C13206p) obj;
                    } else {
                        if (c13206p3 != null) {
                            break;
                        }
                        c13206p = (C13206p) f74316b.get(c13206p);
                    }
                }
                if (!C0063b.m260a(f74315a, c13206p3, c13206p, ((C13219y) obj).f74339a)) {
                    break;
                }
                c13206p = c13206p3;
            }
        }
        return c13206p;
    }

    /* JADX INFO: renamed from: i */
    public final C13206p m70915i(C13206p c13206p) {
        while (c13206p.mo70905q()) {
            c13206p = (C13206p) f74316b.get(c13206p);
        }
        return c13206p;
    }

    /* JADX INFO: renamed from: j */
    public final void m70916j(C13206p c13206p) {
        C13206p c13206p2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f74316b;
        do {
            c13206p2 = (C13206p) atomicReferenceFieldUpdater.get(c13206p);
            if (m70917k() != c13206p) {
                return;
            }
        } while (!C0063b.m260a(f74316b, c13206p, c13206p2, this));
        if (mo70905q()) {
            c13206p.m70914h();
        }
    }

    /* JADX INFO: renamed from: k */
    public final Object m70917k() {
        return f74315a.get(this);
    }

    /* JADX INFO: renamed from: l */
    public final C13206p m70918l() {
        C13206p c13206p;
        Object objM70917k = m70917k();
        C13219y c13219y = objM70917k instanceof C13219y ? (C13219y) objM70917k : null;
        if (c13219y != null && (c13206p = c13219y.f74339a) != null) {
            return c13206p;
        }
        objM70917k.getClass();
        return (C13206p) objM70917k;
    }

    /* JADX INFO: renamed from: m */
    public final C13206p m70919m() {
        C13206p c13206pM70914h = m70914h();
        return c13206pM70914h == null ? m70915i((C13206p) f74316b.get(this)) : c13206pM70914h;
    }

    /* JADX INFO: renamed from: q */
    public boolean mo70905q() {
        return m70917k() instanceof C13219y;
    }

    /* JADX INFO: renamed from: r */
    public boolean m70920r() {
        return m70921s() == null;
    }

    /* JADX INFO: renamed from: s */
    public final C13206p m70921s() {
        Object objM70917k;
        C13206p c13206p;
        do {
            objM70917k = m70917k();
            if (objM70917k instanceof C13219y) {
                return ((C13219y) objM70917k).f74339a;
            }
            if (objM70917k == this) {
                return (C13206p) objM70917k;
            }
            objM70917k.getClass();
            c13206p = (C13206p) objM70917k;
        } while (!C0063b.m260a(f74315a, this, objM70917k, c13206p.m70922t()));
        c13206p.m70914h();
        return null;
    }

    /* JADX INFO: renamed from: t */
    public final C13219y m70922t() {
        C13219y c13219y = (C13219y) f74317c.get(this);
        if (c13219y != null) {
            return c13219y;
        }
        C13219y c13219y2 = new C13219y(this);
        f74317c.set(this, c13219y2);
        return c13219y2;
    }

    public String toString() {
        return new C15496c0(this) { // from class: dp.p.a
            @Override // kotlin.reflect.InterfaceC15543i
            public Object get() {
                return C20893r0.m98038a(this.receiver);
            }
        } + '@' + C20893r0.m98039b(this);
    }
}
