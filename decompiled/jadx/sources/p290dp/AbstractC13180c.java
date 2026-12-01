package p290dp;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p002a1.C0063b;
import p290dp.AbstractC13180c;

/* JADX INFO: renamed from: dp.c */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC13180c<N extends AbstractC13180c<N>> {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f74280a = AtomicReferenceFieldUpdater.newUpdater(AbstractC13180c.class, Object.class, "_next$volatile");

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f74281b = AtomicReferenceFieldUpdater.newUpdater(AbstractC13180c.class, Object.class, "_prev$volatile");
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ Object _prev$volatile;

    public AbstractC13180c(N n10) {
        this._prev$volatile = n10;
    }

    /* JADX INFO: renamed from: c */
    public final void m70829c() {
        f74281b.set(this, null);
    }

    /* JADX INFO: renamed from: d */
    public final N m70830d() {
        N n10 = (N) m70834h();
        while (n10 != null && n10.mo70822k()) {
            n10 = (N) f74281b.get(n10);
        }
        return n10;
    }

    /* JADX INFO: renamed from: e */
    public final N m70831e() {
        AbstractC13180c abstractC13180cM70832f;
        N n10 = (N) m70832f();
        n10.getClass();
        while (n10.mo70822k() && (abstractC13180cM70832f = n10.m70832f()) != null) {
            n10 = (N) abstractC13180cM70832f;
        }
        return n10;
    }

    /* JADX INFO: renamed from: f */
    public final N m70832f() {
        Object objM70833g = m70833g();
        if (objM70833g == C13178b.f74277a) {
            return null;
        }
        return (N) objM70833g;
    }

    /* JADX INFO: renamed from: g */
    public final Object m70833g() {
        return f74280a.get(this);
    }

    /* JADX INFO: renamed from: h */
    public final N m70834h() {
        return (N) f74281b.get(this);
    }

    /* JADX INFO: renamed from: k */
    public abstract boolean mo70822k();

    /* JADX INFO: renamed from: l */
    public final boolean m70835l() {
        return m70832f() == null;
    }

    /* JADX INFO: renamed from: m */
    public final boolean m70836m() {
        return C0063b.m260a(f74280a, this, null, C13178b.f74277a);
    }

    /* JADX INFO: renamed from: n */
    public final void m70837n() {
        Object obj;
        if (m70835l()) {
            return;
        }
        while (true) {
            AbstractC13180c abstractC13180cM70830d = m70830d();
            AbstractC13180c abstractC13180cM70831e = m70831e();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f74281b;
            do {
                obj = atomicReferenceFieldUpdater.get(abstractC13180cM70831e);
            } while (!C0063b.m260a(atomicReferenceFieldUpdater, abstractC13180cM70831e, obj, ((AbstractC13180c) obj) == null ? null : abstractC13180cM70830d));
            if (abstractC13180cM70830d != null) {
                f74280a.set(abstractC13180cM70830d, abstractC13180cM70831e);
            }
            if (!abstractC13180cM70831e.mo70822k() || abstractC13180cM70831e.m70835l()) {
                if (abstractC13180cM70830d == null || !abstractC13180cM70830d.mo70822k()) {
                    return;
                }
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public final boolean m70838o(N n10) {
        return C0063b.m260a(f74280a, this, null, n10);
    }
}
