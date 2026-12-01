package p267cp;

import bo.C2019j;
import bo.InterfaceC2014e;
import bo.InterfaceC2018i;
import co.C2524c;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16571p;
import no.InterfaceC16572q;
import p035bp.InterfaceC2028e;
import p314eo.AbstractC13433d;
import p314eo.C13437h;
import p314eo.InterfaceC13434e;
import p687vo.C19633v;
import p739xn.C20221e0;
import p739xn.C20233o;
import p766yo.C20835e2;

/* JADX INFO: renamed from: cp.v */
/* JADX INFO: loaded from: classes5.dex */
public final class C12902v<T> extends AbstractC13433d implements InterfaceC2028e<T>, InterfaceC13434e {

    /* JADX INFO: renamed from: h */
    public final InterfaceC2028e<T> f73140h;

    /* JADX INFO: renamed from: i */
    public final InterfaceC2018i f73141i;

    /* JADX INFO: renamed from: j */
    public final int f73142j;

    /* JADX INFO: renamed from: k */
    public InterfaceC2018i f73143k;

    /* JADX INFO: renamed from: l */
    public InterfaceC2014e<? super C20221e0> f73144l;

    /* JADX WARN: Multi-variable type inference failed */
    public C12902v(InterfaceC2028e<? super T> interfaceC2028e, InterfaceC2018i interfaceC2018i) {
        super(C12898r.f73134a, C2019j.f9277a);
        this.f73140h = interfaceC2028e;
        this.f73141i = interfaceC2018i;
        this.f73142j = ((Number) interfaceC2018i.mo6502d(0, new InterfaceC16571p() { // from class: cp.u
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(C12902v.m69736j(((Integer) obj).intValue(), (InterfaceC2018i.b) obj2));
            }
        })).intValue();
    }

    /* JADX INFO: renamed from: j */
    public static int m69736j(int i10, InterfaceC2018i.b bVar) {
        return i10 + 1;
    }

    @Override // p035bp.InterfaceC2028e
    public Object emit(T t10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        try {
            Object objM69738m = m69738m(interfaceC2014e, t10);
            if (objM69738m == C2524c.m10689f()) {
                C13437h.m71971c(interfaceC2014e);
            }
            return objM69738m == C2524c.m10689f() ? objM69738m : C20221e0.f100007a;
        } catch (Throwable th2) {
            this.f73143k = new C12893m(th2, interfaceC2014e.getContext());
            throw th2;
        }
    }

    @Override // p314eo.AbstractC13430a, p314eo.InterfaceC13434e
    public InterfaceC13434e getCallerFrame() {
        InterfaceC2014e<? super C20221e0> interfaceC2014e = this.f73144l;
        if (interfaceC2014e instanceof InterfaceC13434e) {
            return (InterfaceC13434e) interfaceC2014e;
        }
        return null;
    }

    @Override // p314eo.AbstractC13433d, bo.InterfaceC2014e
    public InterfaceC2018i getContext() {
        InterfaceC2018i interfaceC2018i = this.f73143k;
        return interfaceC2018i == null ? C2019j.f9277a : interfaceC2018i;
    }

    @Override // p314eo.AbstractC13430a
    public StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // p314eo.AbstractC13430a
    public Object invokeSuspend(Object obj) {
        Throwable thM95614e = C20233o.m95614e(obj);
        if (thM95614e != null) {
            this.f73143k = new C12893m(thM95614e, getContext());
        }
        InterfaceC2014e<? super C20221e0> interfaceC2014e = this.f73144l;
        if (interfaceC2014e != null) {
            interfaceC2014e.resumeWith(obj);
        }
        return C2524c.m10689f();
    }

    /* JADX INFO: renamed from: k */
    public final void m69737k(InterfaceC2018i interfaceC2018i, InterfaceC2018i interfaceC2018i2, T t10) {
        if (interfaceC2018i2 instanceof C12893m) {
            m69739n((C12893m) interfaceC2018i2, t10);
        }
        C12905y.m69743b(this, interfaceC2018i);
    }

    /* JADX INFO: renamed from: m */
    public final Object m69738m(InterfaceC2014e<? super C20221e0> interfaceC2014e, T t10) {
        InterfaceC2018i context = interfaceC2014e.getContext();
        C20835e2.m97812f(context);
        InterfaceC2018i interfaceC2018i = this.f73143k;
        if (interfaceC2018i != context) {
            m69737k(context, interfaceC2018i, t10);
            this.f73143k = context;
        }
        this.f73144l = interfaceC2014e;
        InterfaceC16572q interfaceC16572q = C12903w.f73145a;
        InterfaceC2028e<T> interfaceC2028e = this.f73140h;
        interfaceC2028e.getClass();
        Object objInvoke = interfaceC16572q.invoke(interfaceC2028e, t10, this);
        if (!C15526s.m79938b(objInvoke, C2524c.m10689f())) {
            this.f73144l = null;
        }
        return objInvoke;
    }

    /* JADX INFO: renamed from: n */
    public final void m69739n(C12893m c12893m, Object obj) {
        throw new IllegalStateException(C19633v.m94005n("\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + c12893m.f73133b + ", but then emission attempt of value '" + obj + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ").toString());
    }

    @Override // p314eo.AbstractC13433d, p314eo.AbstractC13430a
    public void releaseIntercepted() {
        super.releaseIntercepted();
    }
}
