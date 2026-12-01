package p766yo;

import bo.InterfaceC2014e;
import bo.InterfaceC2018i;
import java.util.concurrent.CancellationException;
import p290dp.C13192i;
import p290dp.C13199l0;
import p338fp.AbstractRunnableC13791h;
import p739xn.C20221e0;
import p739xn.C20233o;
import p739xn.C20234p;

/* JADX INFO: renamed from: yo.b1 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC20819b1<T> extends AbstractRunnableC13791h {

    /* JADX INFO: renamed from: c */
    public int f102023c;

    public AbstractC20819b1(int i10) {
        this.f102023c = i10;
    }

    /* JADX INFO: renamed from: b */
    public void mo97769b(Object obj, Throwable th2) {
    }

    /* JADX INFO: renamed from: c */
    public abstract InterfaceC2014e<T> mo70865c();

    /* JADX INFO: renamed from: d */
    public Throwable mo97770d(Object obj) {
        C20813a0 c20813a0 = obj instanceof C20813a0 ? (C20813a0) obj : null;
        if (c20813a0 != null) {
            return c20813a0.f102020a;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: e */
    public <T> T mo97771e(Object obj) {
        return obj;
    }

    /* JADX INFO: renamed from: f */
    public final void m97772f(Throwable th2) {
        C20868l0.m97957a(mo70865c().getContext(), new C20889q0("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th2));
    }

    /* JADX INFO: renamed from: j */
    public abstract Object mo70866j();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            InterfaceC2014e<T> interfaceC2014eMo70865c = mo70865c();
            interfaceC2014eMo70865c.getClass();
            C13192i c13192i = (C13192i) interfaceC2014eMo70865c;
            InterfaceC2014e<T> interfaceC2014e = c13192i.f74292e;
            Object obj = c13192i.f74294g;
            InterfaceC2018i context = interfaceC2014e.getContext();
            Object objM70900f = C13199l0.m70900f(context, obj);
            InterfaceC20820b2 interfaceC20820b2 = null;
            C20851h3<?> c20851h3M97857j = objM70900f != C13199l0.f74306a ? C20848h0.m97857j(interfaceC2014e, context, objM70900f) : null;
            try {
                InterfaceC2018i context2 = interfaceC2014e.getContext();
                Object objMo70866j = mo70866j();
                Throwable thMo97770d = mo97770d(objMo70866j);
                if (thMo97770d == null && C20824c1.m97788b(this.f102023c)) {
                    interfaceC20820b2 = (InterfaceC20820b2) context2.mo6504j(InterfaceC20820b2.f102024q1);
                }
                if (interfaceC20820b2 != null && !interfaceC20820b2.isActive()) {
                    CancellationException cancellationExceptionMo76747F = interfaceC20820b2.mo76747F();
                    mo97769b(objMo70866j, cancellationExceptionMo76747F);
                    C20233o.a aVar = C20233o.f100018b;
                    interfaceC2014e.resumeWith(C20233o.m95611b(C20234p.m95620a(cancellationExceptionMo76747F)));
                } else if (thMo97770d != null) {
                    C20233o.a aVar2 = C20233o.f100018b;
                    interfaceC2014e.resumeWith(C20233o.m95611b(C20234p.m95620a(thMo97770d)));
                } else {
                    C20233o.a aVar3 = C20233o.f100018b;
                    interfaceC2014e.resumeWith(C20233o.m95611b(mo97771e(objMo70866j)));
                }
                C20221e0 c20221e0 = C20221e0.f100007a;
            } finally {
                if (c20851h3M97857j == null || c20851h3M97857j.m97859W0()) {
                    C13199l0.m70898d(context, objM70900f);
                }
            }
        } catch (C20925z0 e10) {
            C20868l0.m97957a(mo70865c().getContext(), e10.getCause());
        } catch (Throwable th2) {
            m97772f(th2);
        }
    }
}
